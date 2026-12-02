/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.client.renderer.blockentity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.blockentity.BlockEntityTrillium;
import com.skd.faunaplus.client.model.block.ModelTrillium;
import com.skd.faunaplus.client.model.block.ModelTrilliumMulti;
import com.skd.faunaplus.client.model.block.ModelTrilliumMulti2;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class RenderBlockTrillium implements BlockEntityRenderer<BlockEntityTrillium> {

    public static final ModelLayerLocation TRILLIUM_SINGLE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_single"), "main");
    public static final ModelLayerLocation TRILLIUM_DOUBLE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_double"), "main");
    public static final ModelLayerLocation TRILLIUM_TRIPLE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_triple"), "main");

    public ModelTrillium<Entity> singleT;
    public ModelTrilliumMulti<Entity> doubleT;
    public ModelTrilliumMulti2<Entity> tripleT;

    public RenderBlockTrillium(BlockEntityRendererProvider.Context ctx) {
        singleT = new ModelTrillium<>(ctx.bakeLayer(TRILLIUM_SINGLE));
        doubleT = new ModelTrilliumMulti<>(ctx.bakeLayer(TRILLIUM_DOUBLE));
        tripleT = new ModelTrilliumMulti2<>(ctx.bakeLayer(TRILLIUM_TRIPLE));
    }

    @Override
    public void render(BlockEntityTrillium blockEntity, float partialTicks, PoseStack matrixStackIn, MultiBufferSource bufferIn, int combinedLightIn, int combinedOverlayIn) {
        float rotate = 0F;
        if (blockEntity.getLevel() != null && !blockEntity.getLevel().isEmptyBlock(blockEntity.getBlockPos())) {
            rotate = blockEntity.getRotation();
        }
        int modelNum = blockEntity.getModelNum();
        EntityModel<Entity> mainModel = (modelNum == 0 ? doubleT : (modelNum == 1 ? singleT : tripleT));

        matrixStackIn.pushPose();
        {
            matrixStackIn.translate(0.5F, 1.5F, 0.5F);
            matrixStackIn.mulPose(Axis.ZP.rotationDegrees(180F));

            matrixStackIn.pushPose();
            {
                int grassColor = BiomeColors.getAverageGrassColor(blockEntity.getLevel(), blockEntity.getBlockPos());
                int r = Mth.clamp(((grassColor >> 16) & 0xFF) - 20, 0, 255);
                int g = Mth.clamp(((grassColor >> 8) & 0xFF) - 20, 0, 255);
                int b = Mth.clamp((grassColor & 0xFF) - 20, 0, 255);
                int color = FastColor.ARGB32.color(255, r, g, b);
                mainModel.setupAnim(null, 0F, 0F, 0F, rotate, 0F);
                mainModel.renderToBuffer(matrixStackIn, bufferIn.getBuffer(RenderType.entityCutout(BlockEntityTrillium.TEXTURE_BASE)), combinedLightIn, combinedOverlayIn, color);
            }
            matrixStackIn.popPose();

            matrixStackIn.pushPose();
            {
                mainModel.setupAnim(null, 0F, 0F, 0F, rotate, 0F);
                mainModel.renderToBuffer(matrixStackIn, bufferIn.getBuffer(RenderType.entityCutout(blockEntity.getTexture())), combinedLightIn, combinedOverlayIn, -1);
            }
            matrixStackIn.popPose();
        }
        matrixStackIn.popPose();
    }

}
