/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 26.3 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.util;

import com.skd.faunaplus.imdlib.entity.EntityRegistrarHandler;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.resources.Identifier;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.biome.MobSpawnSettings;
import org.apache.logging.log4j.LogManager;

/**
 * Fabric replacement of the NeoForge data-driven biome modifier (previously registered as
 * {@code fauna_plus:spawns}). One {@link BiomeModifications} entry is created per container;
 * the selector and the modification callback read the live configuration, so the same spawn
 * weights/counts/biome selection as the NeoForge version are applied.
 */
public final class IMDBiomeModifier {

    private static boolean registered = false;

    private IMDBiomeModifier() {
    }

    public static synchronized void register() {
        if (registered) {
            return;
        }
        registered = true;
        for (EntityTypeContainer<?> container : EntityRegistrarHandler.getAllContainers()) {
            addSpawns(container);
        }
        addTrilliumFeatures();
    }

    /**
     * Fabric replacement of the NeoForge {@code neoforge:add_features} biome modifier JSONs
     * ({@code data/fauna_plus/neoforge/biome_modifier/trillium*.json}): the placed features
     * {@code fauna_plus:trillium} and {@code fauna_plus:trillium_dense} are injected into
     * swamps and the mangrove swamp respectively, in the vegetal decoration step.
     */
    private static void addTrilliumFeatures() {
        TagKey<Biome> swamps = TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("c", "is_swamp"));
        BiomeModifications.addFeature(BiomeSelectors.tag(swamps), GenerationStep.Decoration.VEGETAL_DECORATION,
                placedFeature("trillium"));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.MANGROVE_SWAMP),
                GenerationStep.Decoration.VEGETAL_DECORATION, placedFeature("trillium_dense"));
    }

    private static ResourceKey<PlacedFeature> placedFeature(String id) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath("fauna_plus", id));
    }

    private static <T extends Mob> void addSpawns(EntityTypeContainer<T> container) {
        Identifier id = Identifier.fromNamespaceAndPath(container.getModId(), container.getEntityName() + "_spawns");
        BiomeModifications.create(id).add(ModificationPhase.ADDITIONS,
                ctx -> shouldSpawnIn(ctx, container),
                (sel, mod) -> applySpawns(sel, mod, container));
    }

    private static boolean shouldSpawnIn(BiomeSelectionContext ctx, EntityTypeContainer<?> container) {
        try {
            if (!container.hasSpawns() || container.getConfiguration() == null) {
                return false;
            }
            EntityTypeContainer<?>.EntityConfiguration config = container.getConfiguration();
            if (config.doSpawning == null || !config.doSpawning.get() || config.spawnWeight.get() <= 0) {
                return false;
            }
            return container.getSpawnBiomes().contains(ctx.getBiomeKey());
        } catch (RuntimeException e) {
            LogManager.getLogger().warn("Failed to check spawn selection for entity {} in biome {}", container.getEntityName(), ctx.getBiomeKey(), e);
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    private static void applySpawns(BiomeSelectionContext sel, net.fabricmc.fabric.api.biome.v1.BiomeModificationContext ctx, EntityTypeContainer<?> container) {
        try {
            EntityTypeContainer<?>.EntityConfiguration config = container.getConfiguration();
            var spawns = ctx.getMobSpawnSettings();
            // NOTE(port): SpawnerData carries an IntProvider count in 26.x; weight is passed
            // separately to addSpawn, reading the live config values.
            spawns.addSpawn(container.getDefinition().getSpawnClassification(),
                    new MobSpawnSettings.SpawnerData((EntityType<? extends Mob>) container.getEntityType(),
                            new UniformInt(config.spawnMinGroup.get(), config.spawnMaxGroup.get())),
                    config.spawnWeight.get());
            if (config.useSpawnCosts.get() && config.spawnCostPer.get() != 0 && config.spawnMaxCost.get() != 0
                    && container.getSpawnCostBiomes().contains(sel.getBiomeKey())) {
                spawns.addMobCharge(container.getEntityType(), config.spawnCostPer.get(), config.spawnMaxCost.get());
            }
        } catch (RuntimeException e) {
            LogManager.getLogger().warn("Failed to inject spawns for entity {} into biome {}", container.getEntityName(), sel.getBiomeKey(), e);
        }
    }
}
