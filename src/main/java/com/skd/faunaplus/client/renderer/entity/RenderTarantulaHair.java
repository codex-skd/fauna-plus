/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.projectile.EntityTarantulaHair;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class RenderTarantulaHair extends EntityRenderer<EntityTarantulaHair, RenderTarantulaHair.TarantulaHairRenderState> {

    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/projectile/tarantula_hair.png");
    private static final RenderType RENDER_TYPE = RenderTypes.entityCutout(TEXTURE);

    public RenderTarantulaHair(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public TarantulaHairRenderState createRenderState() {
        return new TarantulaHairRenderState();
    }

    @Override
    public void extractRenderState(EntityTarantulaHair entity, TarantulaHairRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.yRot = Mth.lerp(partialTicks, entity.yRotO, entity.getYRot());
        state.xRot = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
    }

    @Override
    public void submit(TarantulaHairRenderState state, PoseStack matrixStackIn, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        matrixStackIn.pushPose();
        matrixStackIn.mulPose(Axis.YP.rotationDegrees(state.yRot - 90.0F));
        matrixStackIn.mulPose(Axis.ZP.rotationDegrees(state.xRot));
        matrixStackIn.mulPose(Axis.XP.rotationDegrees(45.0F));
        matrixStackIn.scale(0.05625F, 0.05625F, 0.05625F);
        matrixStackIn.translate(-4.0D, 0.0D, 0.0D);
        int packedLightIn = state.lightCoords;
        submitNodeCollector.submitCustomGeometry(matrixStackIn, RENDER_TYPE, (pose, buffer) -> {
            this.vert(pose, buffer, -7, -2, -2, 0.0F, 0.15625F, -1, 0, 0, packedLightIn);
            this.vert(pose, buffer, -7, -2, 2, 0.15625F, 0.15625F, -1, 0, 0, packedLightIn);
            this.vert(pose, buffer, -7, 2, 2, 0.15625F, 0.3125F, -1, 0, 0, packedLightIn);
            this.vert(pose, buffer, -7, 2, -2, 0.0F, 0.3125F, -1, 0, 0, packedLightIn);
            this.vert(pose, buffer, -7, 2, -2, 0.0F, 0.15625F, 1, 0, 0, packedLightIn);
            this.vert(pose, buffer, -7, 2, 2, 0.15625F, 0.15625F, 1, 0, 0, packedLightIn);
            this.vert(pose, buffer, -7, -2, 2, 0.15625F, 0.3125F, 1, 0, 0, packedLightIn);
            this.vert(pose, buffer, -7, -2, -2, 0.0F, 0.3125F, 1, 0, 0, packedLightIn);
        });
        for (int j = 0; j < 4; ++j) {
            matrixStackIn.mulPose(Axis.XP.rotationDegrees(90.0F));
            submitNodeCollector.submitCustomGeometry(matrixStackIn, RENDER_TYPE, (pose, buffer) -> {
                this.vert(pose, buffer, -8, -2, 0, 0.0F, 0.0F, 0, 1, 0, packedLightIn);
                this.vert(pose, buffer, 8, -2, 0, 0.5F, 0.0F, 0, 1, 0, packedLightIn);
                this.vert(pose, buffer, 8, 2, 0, 0.5F, 0.15625F, 0, 1, 0, packedLightIn);
                this.vert(pose, buffer, -8, 2, 0, 0.0F, 0.15625F, 0, 1, 0, packedLightIn);
            });
        }
        matrixStackIn.popPose();
        super.submit(state, matrixStackIn, submitNodeCollector, camera);
    }

    public void vert(PoseStack.Pose pose, VertexConsumer vertexBuilder, int x, int y, int z, float texU, float texV, int normX, int normZ, int normY, int light) {
        vertexBuilder.addVertex(pose, (float) x, (float) y, (float) z).setColor(255, 255, 255, 255).setUv(texU, texV).setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, (float) normX, (float) normY, (float) normZ);
    }

    public static class TarantulaHairRenderState extends EntityRenderState {

        public float yRot;
        public float xRot;
    }
}
