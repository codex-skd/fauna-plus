/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.faunaplus.client.renderer.state.BAPRenderState;
import com.skd.faunaplus.imdlib.block.GenericSkullBlock;
import com.skd.faunaplus.imdlib.blockentity.HeadBlockEntity;
import com.skd.faunaplus.imdlib.item.ItemBlockHeadType;
import com.skd.faunaplus.imdlib.util.HeadType;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;

public class RenderGenericHead implements BlockEntityRenderer<HeadBlockEntity, RenderGenericHead.HeadRenderState> {

    public HashMap<HeadType, HashMap<String, EntityModel<BAPRenderState>>> modelMap = new HashMap<>();

    @SuppressWarnings("unchecked")
    public RenderGenericHead(BlockEntityRendererProvider.Context ctx) {
        for (HeadType type : HeadType.values()) {
            modelMap.computeIfAbsent(type, t -> new HashMap<>());
            HashMap<String, EntityModel<BAPRenderState>> typeMap = modelMap.get(type);
            if (type.getModelSupplier() == null) {
                continue;
            }
            for (RegistrySupplier<ItemBlockHeadType> regObj : type.getItemObjects()) {
                ItemBlockHeadType headItem = regObj.getOrNull();
                if (headItem == null) {
                    continue;
                }
                Object model = type.getModelSupplier().get().apply(headItem.id).apply(ctx.bakeLayer(new ModelLayerLocation(Identifier.fromNamespaceAndPath(type.getMod(), type.getModelLocation().apply(headItem.id)), "main")));
                typeMap.put(headItem.id, (EntityModel<BAPRenderState>) model);
            }
        }
    }

    @Override
    public HeadRenderState createRenderState() {
        return new HeadRenderState();
    }

    @Override
    public void extractRenderState(HeadBlockEntity te, HeadRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(te, state, partialTicks, cameraPosition, breakProgress);
        state.model = null;
        state.texture = null;
        BlockState blockState = te.getBlockState();
        if (!(blockState.getBlock() instanceof GenericSkullBlock block)) {
            return;
        }
        Direction dir = te.getDirection();
        dir = dir == null ? Direction.NORTH : dir;
        float rotation = -dir.toYRot();
        rotation = (dir == Direction.NORTH || dir == Direction.SOUTH) ? dir.getOpposite().toYRot() : rotation;
        rotation = (dir == Direction.UP) ? te.getTopRotation() : rotation;
        HashMap<String, EntityModel<BAPRenderState>> typeMap = modelMap.get(te.getHeadType());
        state.model = typeMap == null ? null : typeMap.get(block.id);
        state.texture = te.getTexture();
        state.facing = dir;
        state.skullRotation = rotation;
    }

    @Override
    public void submit(HeadRenderState state, PoseStack matrixStackIn, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        EntityModel<BAPRenderState> model = state.model;
        Identifier texture = state.texture;
        if (model == null || texture == null) {
            return;
        }
        Direction facing = state.facing;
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
        float rotX = facing == Direction.UP ? -90F : 0.0F;
        state.modelState.walkAnimationPos = state.skullRotation;
        state.modelState.walkAnimationSpeed = rotX;
        submitNodeCollector.submitModel(model, state.modelState, matrixStackIn, RenderTypes.entityCutout(texture), state.lightCoords, OverlayTexture.NO_OVERLAY, 0, null, 0);
        matrixStackIn.popPose();
    }

    // TODO(T3): the old public render(PoseStack, MultiBufferSource, int, int, Direction, float, Identifier, EntityModel) helper was removed with the state-based API; re-add as needed for external callers.

    public static class HeadRenderState extends BlockEntityRenderState {

        public EntityModel<BAPRenderState> model;
        public Identifier texture;
        public Direction facing = Direction.NORTH;
        public float skullRotation;
        public final BAPRenderState modelState = new BAPRenderState();
    }
}
