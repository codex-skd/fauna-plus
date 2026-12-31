/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.util;

import com.mojang.serialization.MapCodec;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.entity.EntityRegistrarHandler;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.util.registry.RegistrarManager;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.apache.logging.log4j.LogManager;

import java.util.Optional;

public final class IMDBiomeModifier implements BiomeModifier {

    public static final IMDBiomeModifier INSTANCE = new IMDBiomeModifier();
    public static final MapCodec<IMDBiomeModifier> CODEC = MapCodec.unit(INSTANCE);

    private static boolean serializerRegistered = false;

    private IMDBiomeModifier() {
    }

    public static synchronized void register(IEventBus eventBus) {
        if (serializerRegistered) {
            return;
        }
        String modid = IMDLib.getRegistries().map(RegistrarManager::getModId).orElse("fauna_plus");
        DeferredRegister<MapCodec<? extends BiomeModifier>> register = DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, modid);
        register.register("spawns", () -> CODEC);
        register.register(eventBus);
        serializerRegistered = true;
    }

    @Override
    public void modify(RegistryAccess registries, Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.ADD) {
            return;
        }
        Optional<ResourceKey<Biome>> biomeKey = biome.unwrapKey();
        if (biomeKey.isEmpty()) {
            return;
        }
        var spawns = builder.getMobSpawnSettings();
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
                    spawns.addSpawn(container.getEntityType(), container.getDefinition().getSpawnClassification(), config.spawnWeight.get(), container.getSpawnEntry().count());
                }
                if (config.useSpawnCosts.get() && config.spawnCostPer.get() != 0 && config.spawnMaxCost.get() != 0
                        && container.getSpawnCostBiomes().contains(biomeKey.get())) {
                    spawns.addMobSpawnCost(container.getEntityType(), config.spawnCostPer.get(), config.spawnMaxCost.get());
                }
            } catch (RuntimeException e) {
                LogManager.getLogger().warn("Failed to inject spawns for entity {} into biome {}", container.getEntityName(), biomeKey.get().identifier(), e);
            }
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}
