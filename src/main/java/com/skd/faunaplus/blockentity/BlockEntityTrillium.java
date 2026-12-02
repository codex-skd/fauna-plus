/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.blockentity;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.init.ModBlockEntities;
import com.skd.faunaplus.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class BlockEntityTrillium extends BlockEntity {

    public static final ResourceLocation TEXTURE_BASE = ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/flora/trillium_base.png");
    public static final ResourceLocation TEXTURE_YELLOW = ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/flora/trillium_yellow.png");
    public static final ResourceLocation TEXTURE_PURPLE = ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/flora/trillium_purple.png");

    private static final String keyType = "trilliumType";
    private static final String keyModel = "trilliumModel";
    private int typeNum;
    private int modelNum;

    public BlockEntityTrillium(BlockPos pos, BlockState state) {
        super(ModBlockEntities.TRILLIUM_TYPE.get(), pos, state);
        this.setType(RandomSource.create().nextInt(5));
        this.setModelNum(RandomSource.create().nextInt(3));
    }

    public ResourceLocation getTexture() {
        return this.typeNum == 0 ? TEXTURE_YELLOW : TEXTURE_PURPLE;
    }

    public void setType(int i) {
        this.typeNum = i;
        this.setChanged();
    }

    public int typeValue() {
        return this.typeNum;
    }

    @Override
    protected void loadAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.loadAdditional(compound, registries);
        if (compound.contains(keyType)) {
            this.typeNum = compound.getInt(keyType);
        } else {
            this.setType(RandomSource.create().nextInt(5)); // 1/5 chance
        }
        if (compound.contains(keyModel)) {
            this.modelNum = compound.getInt(keyModel);
        } else {
            this.setModelNum(RandomSource.create().nextInt(3));
        }
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag, HolderLookup.Provider registries) {
        super.saveAdditional(compoundTag, registries);
        compoundTag.putInt(keyType, this.typeNum);
        compoundTag.putInt(keyModel, this.modelNum);
    }

    public float getRotation() {
        if (this.level != null) {
            BlockState state = this.level.getBlockState(this.worldPosition);
            if (state.getBlock() == ModBlocks.TRILLIUM.get()) {
                Direction facing = state.getValue(HorizontalDirectionalBlock.FACING).getOpposite();
                return switch (facing) {
                    case NORTH -> 0F;
                    case EAST -> 90F;
                    case SOUTH -> 180F;
                    case WEST -> 270F;
                    default -> 0F;
                };
            }
        }
        return 0F;
    }

    public int getModelNum() {
        return this.modelNum;
    }

    public void setModelNum(int i) {
        this.modelNum = i;
        this.setChanged();
    }

    @Override
    public void setChanged() {
        super.setChanged();
        this.sync();
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag nbt = super.getUpdateTag(registries);
        saveAdditional(nbt, registries);
        return nbt;
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public void sync() {
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }
}
