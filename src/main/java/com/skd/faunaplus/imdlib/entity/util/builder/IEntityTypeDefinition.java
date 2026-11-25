/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.util.builder;

import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.function.Supplier;

public interface IEntityTypeDefinition<T extends Mob> {

    String getModId();

    Class<T> getEntityClass();

    EntityType.EntityFactory<T> getEntityFactory();

    String getEntityName();

    MobCategory getSpawnClassification();

    boolean hasEgg();

    int getEggSolidColor();

    int getEggSpotColor();

    boolean hasSpawns();

    int getSpawnWeight();

    int getSpawnMinGroup();

    int getSpawnMaxGroup();

    boolean useSpawnCosts();

    double getSpawnCostPer();

    double getSpawnMaxCost();

    float getWidth();

    float getHeight();

    boolean despawns();

    int getVariantAmount();

    IVariant[] getVariants();

    @Nullable
    EntityTypeContainer.CustomConfigurationLoad getCustomConfigLoad();

    @Nullable
    EntityTypeContainer.CustomConfigurationInit getCustomConfigInit();

    @Nullable
    EntityTypeContainer.CustomConfigurationLoad getCustomClientConfigLoad();

    @Nullable
    EntityTypeContainer.CustomConfigurationInit getCustomClientConfigInit();

    Supplier<Set<ResourceKey<Biome>>> getDefaultSpawnBiomes();

    SpawnPlacementType getPlacementType();

    Heightmap.Types getPlacementHeightMapType();

    SpawnPlacements.SpawnPredicate<T> getPlacementPredicate();

    Supplier<AttributeSupplier.Builder> getAttributeMap();
}
