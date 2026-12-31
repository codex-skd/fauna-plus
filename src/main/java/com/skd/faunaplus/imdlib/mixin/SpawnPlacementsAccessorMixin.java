/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.21.1 in Fauna Plus.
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
 * Fabric API has no spawn-placement registration hook. This invoker keeps the IMDLib spawn
 * placements registrable on 1.21.1 through the vanilla {@code SpawnPlacements.register}
 * signature (EntityType, SpawnPlacementType, Heightmap.Types, SpawnPredicate).
 */
@Mixin(SpawnPlacements.class)
public interface SpawnPlacementsAccessorMixin {

    @Invoker("register")
    static <T extends Mob> void invokeRegister(EntityType<T> entityType, SpawnPlacementType placementType,
            Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
        throw new AssertionError();
    }
}
