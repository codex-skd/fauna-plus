/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Forge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.util;

import com.mojang.serialization.Codec;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.entity.EntityRegistrarHandler;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.util.registry.RegistrarManager;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ModifiableBiomeInfo;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.apache.logging.log4j.LogManager;

import java.util.Optional;

public final class IMDBiomeModifier implements BiomeModifier {

    public static final IMDBiomeModifier INSTANCE = new IMDBiomeModifier();
    // 1.20.1 Forge biome modifier serializers use Codec, not MapCodec.
    public static final Codec<IMDBiomeModifier> CODEC = Codec.unit(INSTANCE);

    private static boolean serializerRegistered = false;

    private IMDBiomeModifier() {
    }

    public static synchronized void register(IEventBus eventBus) {
        if (serializerRegistered) {
            return;
        }
        String modid = IMDLib.getRegistries().map(RegistrarManager::getModId).orElse("fauna_plus");
        DeferredRegister<Codec<? extends BiomeModifier>> register = DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, modid);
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
                    spawns.addSpawn(container.getDefinition().getSpawnClassification(), container.getSpawnEntry());
                }
                if (config.useSpawnCosts.get() && config.spawnCostPer.get() != 0 && config.spawnMaxCost.get() != 0
                        && container.getSpawnCostBiomes().contains(biomeKey.get())) {
                    spawns.addMobCharge(container.getEntityType(), config.spawnCostPer.get(), config.spawnMaxCost.get());
                }
            } catch (RuntimeException e) {
                LogManager.getLogger().warn("Failed to inject spawns for entity {} into biome {}", container.getEntityName(), biomeKey.get().location(), e);
            }
        }
    }

    @Override
    public Codec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}
