/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.blockentity;

import com.google.common.base.Suppliers;
import com.skd.faunaplus.imdlib.block.AnimalSkullBlock;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.imdlib.util.HeadType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Arrays;
import java.util.HashSet;
import java.util.function.Supplier;

public class HeadBlockEntity extends BlockEntity {

    // TODO(T3): client model hook, port to 26.1.2 render states (BlockEntityType.Builder was removed in 26.1.2)
    public static final Supplier<BlockEntityType<HeadBlockEntity>> HEAD_TYPE = Suppliers.memoize(() -> new BlockEntityType<>(HeadBlockEntity::new, new HashSet<>(Arrays.asList(HeadType.getAllBlocks()))));
    private HeadType cachedType = null;
    private IVariant cachedVariant = null;

    public HeadBlockEntity(HeadType type, BlockPos pos, BlockState state) {
        super(HEAD_TYPE.get(), pos, state);
        this.cachedType = type;
    }

    public HeadBlockEntity(BlockPos pos, BlockState state) {
        super(HEAD_TYPE.get(), pos, state);
    }

    public static void registerTypeRender() {
        // NOTE(port): registration now happens in IMDLibClient#registerRenderers via EntityRenderersEvent.RegisterRenderers.
    }

    private Block getBlock() {
        return this.getBlockState().getBlock();
    }

    public HeadType getHeadType() {
        if (cachedType == null) {
            cachedType = HeadType.valueOf(this.getBlock());
        }
        return cachedType;
    }

    public Identifier getTexture() {
        return this.getHeadVariant().getTexture(null);
    }

    public IVariant getHeadVariant() {
        if (cachedVariant == null) {
            cachedVariant = this.getHeadType().getVariantForBlock(this.getBlock());
        }
        return cachedVariant;
    }

    public Direction getDirection() {
        return this.getBlockState().getValue(AnimalSkullBlock.FACING_EXCEPT_DOWN);
    }

    public Direction getTopDirection() {
        return this.getBlockState().getValue(AnimalSkullBlock.TOP_FACING);
    }

    public float getTopRotation() {
        return this.getTopDirection().toYRot();
    }
}
