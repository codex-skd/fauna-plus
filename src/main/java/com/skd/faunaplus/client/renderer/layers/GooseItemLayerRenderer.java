/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.client.renderer.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.faunaplus.client.model.entity.ModelGoose;
import com.skd.faunaplus.imdlib.client.util.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class GooseItemLayerRenderer<T extends Mob, A extends EntityModel<T>> extends RenderLayer<T, A> {

    public GooseItemLayerRenderer(RenderLayerParent<T, A> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack stack, MultiBufferSource bufferIn, int packedLightIn, T goose, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        ItemStack itemstack = goose.getItemBySlot(EquipmentSlot.MAINHAND);
        if (!itemstack.isEmpty()) {
            stack.pushPose();
            {
                RenderUtil.partTranslateRotate(stack, this.model().body, this.model().neck00, this.model().neck01, this.model().neck02, this.model().neck03, this.model().head, this.model().billUpper);
                stack.translate(0F, 0.15F, 0F);
                stack.scale(0.75F, 0.75F, 0.75F);
                Minecraft.getInstance().getItemRenderer().renderStatic(goose, itemstack, ItemDisplayContext.GROUND, false, stack, bufferIn, goose.level(), packedLightIn, LivingEntityRenderer.getOverlayCoords(goose, 0.0F), 0);
            }
            stack.popPose();
        }
    }

    @SuppressWarnings("unchecked")
    private ModelGoose<T> model() {
        return (ModelGoose<T>) this.getParentModel();
    }

}
