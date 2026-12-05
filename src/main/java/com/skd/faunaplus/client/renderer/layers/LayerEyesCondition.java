/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client.renderer.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.faunaplus.client.renderer.state.BAPRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

import java.util.function.Predicate;

public class LayerEyesCondition<T extends Mob, A extends EntityModel<BAPRenderState>> extends LayerEyes<T, A> {

    protected final Predicate<T> condition;

    public LayerEyesCondition(RenderLayerParent<BAPRenderState, A> baseRenderer, Identifier texture, Predicate<T> showLayer) {
        super(baseRenderer, texture);
        this.condition = showLayer;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void submit(PoseStack matrixStackIn, SubmitNodeCollector submitNodeCollector, int packedLightIn, BAPRenderState state, float yRot, float xRot) {
        if (condition.test((T) state.entity)) {
            super.submit(matrixStackIn, submitNodeCollector, packedLightIn, state, yRot, xRot);
        }
    }

}
