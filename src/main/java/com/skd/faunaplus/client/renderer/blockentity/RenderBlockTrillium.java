/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client.renderer.blockentity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.blockentity.BlockEntityTrillium;
import com.skd.faunaplus.client.model.block.ModelTrillium;
import com.skd.faunaplus.client.model.block.ModelTrilliumMulti;
import com.skd.faunaplus.client.model.block.ModelTrilliumMulti2;
import com.skd.faunaplus.client.renderer.state.BAPRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class RenderBlockTrillium implements BlockEntityRenderer<BlockEntityTrillium, RenderBlockTrillium.TrilliumRenderState> {

    public static final ModelLayerLocation TRILLIUM_SINGLE = new ModelLayerLocation(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_single"), "main");
    public static final ModelLayerLocation TRILLIUM_DOUBLE = new ModelLayerLocation(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_double"), "main");
    public static final ModelLayerLocation TRILLIUM_TRIPLE = new ModelLayerLocation(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_triple"), "main");

    public ModelTrillium<Entity> singleT;
    public ModelTrilliumMulti<Entity> doubleT;
    public ModelTrilliumMulti2<Entity> tripleT;

    public RenderBlockTrillium(BlockEntityRendererProvider.Context ctx) {
        singleT = new ModelTrillium<>(ctx.bakeLayer(TRILLIUM_SINGLE));
        doubleT = new ModelTrilliumMulti<>(ctx.bakeLayer(TRILLIUM_DOUBLE));
        tripleT = new ModelTrilliumMulti2<>(ctx.bakeLayer(TRILLIUM_TRIPLE));
    }

    @Override
    public TrilliumRenderState createRenderState() {
        return new TrilliumRenderState();
    }

    @Override
    public void extractRenderState(BlockEntityTrillium blockEntity, TrilliumRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
        state.rotation = 0F;
        if (blockEntity.getLevel() != null && !blockEntity.getLevel().isEmptyBlock(blockEntity.getBlockPos())) {
            state.rotation = blockEntity.getRotation();
        }
        state.modelNum = blockEntity.getModelNum();
        state.texture = blockEntity.getTexture();
        int grassColor = 0x91BD59;
        if (blockEntity.getLevel() instanceof ClientLevel clientLevel) {
            grassColor = BiomeColors.getAverageGrassColor(clientLevel, blockEntity.getBlockPos());
        }
        int r = Mth.clamp(((grassColor >> 16) & 0xFF) - 20, 0, 255);
        int g = Mth.clamp(((grassColor >> 8) & 0xFF) - 20, 0, 255);
        int b = Mth.clamp((grassColor & 0xFF) - 20, 0, 255);
        state.grassColor = ARGB.color(255, r, g, b);
        state.modelState.yRot = state.rotation;
        state.modelState.walkAnimationPos = 0F;
        state.modelState.walkAnimationSpeed = 0F;
    }

    @Override
    public void submit(TrilliumRenderState state, PoseStack matrixStackIn, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        EntityModel<BAPRenderState> mainModel = (state.modelNum == 0 ? doubleT : (state.modelNum == 1 ? singleT : tripleT));

        matrixStackIn.pushPose();
        {
            matrixStackIn.translate(0.5F, 1.5F, 0.5F);
            matrixStackIn.mulPose(Axis.ZP.rotationDegrees(180F));

            submitNodeCollector.submitModel(mainModel, state.modelState, matrixStackIn, RenderTypes.entityCutout(BlockEntityTrillium.TEXTURE_BASE), state.lightCoords, OverlayTexture.NO_OVERLAY, state.grassColor, null, 0, null);
            submitNodeCollector.submitModel(mainModel, state.modelState, matrixStackIn, RenderTypes.entityCutout(state.texture), state.lightCoords, OverlayTexture.NO_OVERLAY, -1, null, 0, null);
        }
        matrixStackIn.popPose();
    }

    public static class TrilliumRenderState extends BlockEntityRenderState {

        public float rotation;
        public int modelNum;
        public int grassColor = -1;
        public Identifier texture;
        public final BAPRenderState modelState = new BAPRenderState();
    }

}
