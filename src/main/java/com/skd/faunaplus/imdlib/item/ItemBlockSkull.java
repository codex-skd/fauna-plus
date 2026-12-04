/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.item;

import com.skd.faunaplus.imdlib.block.AnimalSkullBlock;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.imdlib.util.HeadType.PlacementType;
import com.skd.faunaplus.imdlib.util.registry.CreativeTabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ItemBlockSkull extends StandingAndWallBlockItem {

    public final PlacementType placement;
    public final String id;
    public final IVariant variant;

    public ItemBlockSkull(Block block, PlacementType placement, String id, IVariant variant, CreativeTabRegistry.TabSupplier group) {
        this(block, placement, id, variant, new Item.Properties());
        CreativeTabRegistry.registerItem(group, this);
    }

    public ItemBlockSkull(Block block, PlacementType placement, String id, IVariant variant, CreativeModeTab group) {
        this(block, placement, id, variant, new Item.Properties());
        CreativeTabRegistry.registerItem(group, this);
    }

    public ItemBlockSkull(Block block, PlacementType placement, String id, IVariant variant, Properties prop) {
        super(block, block, Direction.DOWN, prop);
        this.placement = placement;
        this.id = id;
        this.variant = variant;
    }

    @Override
    @Nullable
    protected BlockState getPlacementState(BlockPlaceContext ctx) {
        BlockState returnedState = null;
        Level world = ctx.getLevel();
        BlockPos clickPos = ctx.getClickedPos();
        for (Direction side : ctx.getNearestLookingDirections()) {
            BlockState newState;
            if (side == Direction.DOWN && placement != PlacementType.FLOOR_AND_WALL) {
                return null;
            }
            newState = this.getBlock().getStateForPlacement(ctx);
            if (newState == null || !newState.canSurvive(world, clickPos) || (newState.getValue(AnimalSkullBlock.FACING_EXCEPT_DOWN) == Direction.UP && placement != PlacementType.FLOOR_AND_WALL)) {
                continue;
            }
            returnedState = newState;
            break;
        }
        return returnedState;
    }
}
