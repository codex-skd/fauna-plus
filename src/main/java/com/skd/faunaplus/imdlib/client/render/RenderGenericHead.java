/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.20.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.faunaplus.imdlib.block.GenericSkullBlock;
import com.skd.faunaplus.imdlib.blockentity.HeadBlockEntity;
import com.skd.faunaplus.imdlib.item.ItemBlockHeadType;
import com.skd.faunaplus.imdlib.util.HeadType;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;

public class RenderGenericHead implements BlockEntityRenderer<HeadBlockEntity> {

    public HashMap<HeadType, HashMap<String, EntityModel<?>>> modelMap = new HashMap<>();

    public RenderGenericHead(BlockEntityRendererProvider.Context ctx) {
        for (HeadType type : HeadType.values()) {
            modelMap.computeIfAbsent(type, t -> new HashMap<>());
            HashMap<String, EntityModel<?>> typeMap = modelMap.get(type);
            if (type.getModelSupplier() == null) {
                continue;
            }
            for (RegistrySupplier<ItemBlockHeadType> regObj : type.getItemObjects()) {
                ItemBlockHeadType headItem = regObj.getOrNull();
                if (headItem == null) {
                    continue;
                }
                typeMap.put(headItem.id, type.getModelSupplier().get().apply(headItem.id).apply(ctx.bakeLayer(new ModelLayerLocation(new ResourceLocation(type.getMod(), type.getModelLocation().apply(headItem.id)), "main"))));
            }
        }
    }

    @Override
    public void render(HeadBlockEntity te, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int combinedLightIn, int combinedOverlayIn) {
        BlockState state = te.getBlockState();
        if (!(state.getBlock() instanceof GenericSkullBlock)) {
            return;
        }
        Direction dir = te.getDirection();
        dir = dir == null ? Direction.NORTH : dir;
        float rotation = -dir.toYRot();
        rotation = (dir == Direction.NORTH || dir == Direction.SOUTH) ? dir.getOpposite().toYRot() : rotation;
        rotation = (dir == Direction.UP) ? te.getTopRotation() : rotation;
        GenericSkullBlock block = (GenericSkullBlock) state.getBlock();
        this.render(matrixStackIn, bufferIn, combinedLightIn, combinedOverlayIn, dir, rotation, te.getTexture(), modelMap.get(te.getHeadType()).get(block.id));
    }

    public void render(PoseStack matrixStackIn, MultiBufferSource bufferIn, int packedLightIn, int packedOverlayIn, @Nullable Direction facing, float skullRotation, ResourceLocation texture, EntityModel<? extends Entity> model) {
        matrixStackIn.pushPose();
        if (model instanceof HeadModel) {
            matrixStackIn.translate(0F, ((HeadModel) model).globalOffsetY() * 0.0625F, 0F);
        }
        if (facing == Direction.UP) {
            matrixStackIn.translate(0.5D, 0.0D, 0.5D);
        } else {
            if (model instanceof HeadModel) {
                HeadModel m = (HeadModel) model;
                matrixStackIn.translate(0.5F - (float) facing.getStepX() * 0.25F - ((float) facing.getStepX() * m.wallOffsetX() * 0.0625F), 0.25D + m.wallOffsetY() * 0.0625F, 0.5F - (float) facing.getStepZ() * 0.25F - ((float) facing.getStepZ() * m.wallOffsetZ() * 0.0625F));
            } else {
                matrixStackIn.translate(0.5F - (float) facing.getStepX() * 0.25F, 0.25D, 0.5F - (float) facing.getStepZ() * 0.25F);
            }
        }
        matrixStackIn.scale(-1.0F, -1.0F, 1.0F);
        float rotX = 0F;
        if (facing != null) {
            rotX = facing == Direction.UP ? -90F : 0.0F;
        }
        model.setupAnim(null, skullRotation, rotX, 0.0F, 0.0F, 0.0F);
        model.renderToBuffer(matrixStackIn, bufferIn.getBuffer(RenderType.entityCutoutNoCull(texture)), packedLightIn, packedOverlayIn, 1.0F, 1.0F, 1.0F, 1.0F);
        matrixStackIn.popPose();
    }
}
