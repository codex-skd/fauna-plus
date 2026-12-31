/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client.renderer.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.faunaplus.client.model.entity.ModelGoose;
import com.skd.faunaplus.client.renderer.state.BAPRenderState;
import com.skd.faunaplus.imdlib.client.util.RenderUtil;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.Mob;

public class GooseItemLayerRenderer<T extends Mob, A extends EntityModel<BAPRenderState>> extends RenderLayer<BAPRenderState, A> {

    public GooseItemLayerRenderer(RenderLayerParent<BAPRenderState, A> renderer) {
        super(renderer);
    }

    @Override
    public void submit(PoseStack stack, SubmitNodeCollector submitNodeCollector, int packedLightIn, BAPRenderState state, float yRot, float xRot) {
        if (!state.mainHandItem.isEmpty()) {
            stack.pushPose();
            {
                RenderUtil.partTranslateRotate(stack, this.model().body, this.model().neck00, this.model().neck01, this.model().neck02, this.model().neck03, this.model().head, this.model().billUpper);
                stack.translate(0F, 0.15F, 0F);
                stack.scale(0.75F, 0.75F, 0.75F);
                state.mainHandItemState.submit(stack, submitNodeCollector, packedLightIn, LivingEntityRenderer.getOverlayCoords(state, 0.0F), state.outlineColor);
            }
            stack.popPose();
        }
    }

    @SuppressWarnings("unchecked")
    private ModelGoose<? extends Mob> model() {
        return (ModelGoose<? extends Mob>) this.getParentModel();
    }

}
