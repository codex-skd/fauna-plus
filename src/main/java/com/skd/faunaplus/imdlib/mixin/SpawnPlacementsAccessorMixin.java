/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 26.3 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * 26.1 made {@code SpawnPlacements.register} private, and Fabric API has no spawn-placement
 * registration hook. This invoker keeps the IMDLib spawn placements registrable without
 * changing the public API of the library (same approach as the reference Fabric mods).
 */
@Mixin(SpawnPlacements.class)
public interface SpawnPlacementsAccessorMixin {

    @Invoker("register")
    static <T extends Mob> void invokeRegister(EntityType<T> entityType, SpawnPlacementType placementType,
            Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
        throw new AssertionError();
    }
}
