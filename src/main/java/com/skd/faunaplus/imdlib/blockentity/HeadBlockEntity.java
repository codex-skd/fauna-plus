/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.blockentity;

import com.skd.faunaplus.imdlib.block.AnimalSkullBlock;
import com.skd.faunaplus.imdlib.client.render.RenderGenericHead;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.imdlib.util.HeadType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.LazyLoadedValue;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class HeadBlockEntity extends BlockEntity {

    public static final LazyLoadedValue<BlockEntityType<HeadBlockEntity>> HEAD_TYPE = new LazyLoadedValue(() -> BlockEntityType.Builder.of(HeadBlockEntity::new, HeadType.getAllBlocks()).build(null));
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

    public ResourceLocation getTexture() {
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
