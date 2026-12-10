/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client.renderer.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.faunaplus.client.renderer.state.BAPRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

public class LayerEyes<T extends Mob, A extends EntityModel<BAPRenderState>> extends RenderLayer<BAPRenderState, A> {

    protected RenderType GLOW_STATE;

    public LayerEyes(RenderLayerParent<BAPRenderState, A> baseRenderer, Identifier texture) {
        super(baseRenderer);
        this.GLOW_STATE = RenderTypes.eyes(texture);
    }

    @Override
    public void submit(PoseStack matrixStackIn, SubmitNodeCollector submitNodeCollector, int packedLightIn, BAPRenderState state, float yRot, float xRot) {
        if (!state.isInvisible && !state.isBaby) {
            submitNodeCollector.submitModel(this.getParentModel(), state, matrixStackIn, GLOW_STATE, 15728640, OverlayTexture.NO_OVERLAY, 0, null, 0);
        }
    }
}
