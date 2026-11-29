/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.pathfinder.AmphibiousNodeEvaluator;
import net.minecraft.world.level.pathfinder.PathFinder;

import java.util.function.Predicate;

public class HybridPathNavigator<T extends Mob> extends WaterBoundPathNavigation {

    private final Predicate<T> shouldPathAsWater;
    private final T entity;

    public HybridPathNavigator(T entity, Level world, Predicate<T> shouldPathAsWater) {
        super(entity, world);
        this.shouldPathAsWater = shouldPathAsWater;
        this.entity = entity;
    }

    @Override
    protected boolean canUpdatePath() {
        return true;
    }

    @Override
    protected PathFinder createPathFinder(int maxVisitedNodes) {
        this.nodeEvaluator = new AmphibiousNodeEvaluator(true);
        return new PathFinder(this.nodeEvaluator, maxVisitedNodes);
    }

    @Override
    public boolean isStableDestination(BlockPos pos) {
        if (shouldPathAsWater.test(entity)) {
            return this.level.getBlockState(pos).getBlock() == Blocks.WATER;
        }
        return !this.level.isEmptyBlock(pos.below());
    }
}
