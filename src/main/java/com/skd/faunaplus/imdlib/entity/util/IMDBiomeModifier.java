/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Forge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.util;

import com.mojang.serialization.MapCodec;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.entity.EntityRegistrarHandler;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.util.registry.RegistrarManager;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.modifier.MobSpawnSettingsModifier;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.MobSpawnSettingsBuilder;
import net.minecraftforge.common.world.ModifiableBiomeInfo;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.apache.logging.log4j.LogManager;

import java.util.Optional;

public final class IMDBiomeModifier implements BiomeModifier {

    public static final IMDBiomeModifier INSTANCE = new IMDBiomeModifier();
    public static final MapCodec<IMDBiomeModifier> CODEC = MapCodec.unit(INSTANCE);

    private static boolean serializerRegistered = false;

    private IMDBiomeModifier() {
    }

    public static synchronized void register(BusGroup eventBus) {
        if (serializerRegistered) {
            return;
        }
        String modid = IMDLib.getRegistries().map(RegistrarManager::getModId).orElse("fauna_plus");
        DeferredRegister<MapCodec<? extends BiomeModifier>> register = DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, modid);
        register.register("spawns", () -> CODEC);
        register.register(eventBus);
        serializerRegistered = true;
    }

    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.ADD) {
            return;
        }
        Optional<ResourceKey<Biome>> biomeKey = biome.unwrapKey();
        if (biomeKey.isEmpty()) {
            return;
        }
        // NOTE(port): in 26.3 mob spawns are an environment attribute instead of a MobSpawnSettings builder.
        var entry = builder.attributes().get(EnvironmentAttributes.NATURAL_MOB_SPAWNS);
        if (entry == null || entry.modifier() != MobSpawnSettingsModifier.overlay()) {
            return;
        }
        var spawns = new MobSpawnSettingsBuilder(entry.cast(MobSpawnSettingsModifier.overlay()));
        for (EntityTypeContainer<?> container : EntityRegistrarHandler.getAllContainers()) {
            if (!container.hasSpawns() || container.getConfiguration() == null) {
                continue;
            }
            EntityTypeContainer<?>.EntityConfiguration config = container.getConfiguration();
            if (config.doSpawning == null || !config.doSpawning.get() || config.spawnWeight.get() <= 0) {
                continue;
            }
            try {
                if (container.getSpawnBiomes().contains(biomeKey.get())) {
                    container.registerPlacement();
                    // NOTE(port): MobSpawnSettings.Builder#addSpawn now takes the EntityType directly, plus weight and count.
                    spawns.addSpawn(container.getEntityType(), config.spawnWeight.get(), container.getSpawnEntry().count());
                }
                if (config.useSpawnCosts.get() && config.spawnCostPer.get() != 0 && config.spawnMaxCost.get() != 0
                        && container.getSpawnCostBiomes().contains(biomeKey.get())) {
                    spawns.addMobSpawnCost(container.getEntityType(), config.spawnCostPer.get(), config.spawnMaxCost.get());
                }
            } catch (RuntimeException e) {
                LogManager.getLogger().warn("Failed to inject spawns for entity {} into biome {}", container.getEntityName(), biomeKey.get().identifier(), e);
            }
        }
        builder.attributes().modify(EnvironmentAttributes.NATURAL_MOB_SPAWNS, MobSpawnSettingsModifier.overlay(), spawns.build());
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}
