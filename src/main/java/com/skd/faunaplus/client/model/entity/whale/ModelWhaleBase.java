/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.whale;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityWhale;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public abstract class ModelWhaleBase<T extends EntityWhale> extends ModelBAP<T> {

    protected enum Idle { LOOK, DIVE, ROLL, JOUST, FILTER, GULP }
    protected enum Hit { RAM, BITE, JOUST }

    protected record Style(float tempo, float size, Idle idle, Hit hit, float splay) {
    }

    private static final float[] TAIL_GAIN = {0.04F, 0.09F, 0.13F, 0.17F};

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart tail0;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart flukes;
    private final ModelPart lFlipper;
    private final ModelPart rFlipper;
    private final ModelPart lFlipperTip;
    private final ModelPart rFlipperTip;
    private final Style style;

    protected ModelWhaleBase(ModelPart root, Style style) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = body.getChild("head");
        this.jaw = head.getChild("jaw");
        this.tail0 = body.getChild("tail0");
        this.tail1 = tail0.getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
        this.flukes = tail3.getChild("flukes");
        this.lFlipper = findFlipper("lFlipper");
        this.rFlipper = findFlipper("rFlipper");
        this.lFlipperTip = lFlipper.getChild("lFlipperTip");
        this.rFlipperTip = rFlipper.getChild("rFlipperTip");
        this.style = style;
    }

    private ModelPart findFlipper(String name) {
        for (ModelPart part : new ModelPart[]{body, head, tail0}) {
            if (part.hasChild(name)) {
                return part.getChild(name);
            }
        }
        throw new IllegalStateException("Missing whale part: " + name);
    }

    /** turn: -1..1, smoothed speed of the turn (positive to the right). beach: 0..1, out of the water. charge, blow: of ChargeVisuals. */
    public void animate(float swing, float amount, float age, float yaw, float pitch, float turn, float beach, float charge, float blow, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float wet = 1F - beach;
        float w = (t * 0.06F + swing * 0.1F) * style.tempo();
        float a = (0.35F + 0.65F * Math.min(1F, amount)) * wet;
        animateCruise(t, w, a, wet, yaw, pitch, turn);
        animateIdle(t, wet * (1F - charge));
        animateHit(blow, charge, wet);
        if (beach > 0F) {
            animateBeach(t, beach);
        }
    }

    // cruise: a wave up and down that grows towards the flukes; the head stays nearly level
    private void animateCruise(float t, float w, float a, float wet, float yaw, float pitch, float turn) {
        body.xRot += Mth.clamp((float) Math.toRadians(pitch), -0.785F, 0.785F) * wet + 0.03F * a * Mth.sin(w);
        body.yRot += (float) Math.toRadians(yaw) * wet;
        body.zRot -= 0.12F * turn * wet;
        head.xRot -= 0.05F * a * Mth.sin(w - 0.3F);
        head.yRot += 0.1F * turn * wet;
        ModelPart[] tails = {tail0, tail1, tail2, tail3};
        for (int i = 0; i < 4; i++) {
            tails[i].xRot += TAIL_GAIN[i] * a * Mth.sin(w - 0.55F * (i + 1));
            tails[i].yRot -= (0.05F + 0.02F * i) * turn * wet;
        }
        flukes.xRot += 0.34F * a * Mth.sin(w - 3.5F);
        animateFlipper(lFlipper, lFlipperTip, 1F, t, w, a, wet, turn);
        animateFlipper(rFlipper, rFlipperTip, -1F, t, w, a, wet, turn);
    }

    private void animateFlipper(ModelPart flipper, ModelPart tip, float s, float t, float w, float a, float wet, float turn) {
        flipper.zRot += s * (0.05F * Mth.sin(t * 0.05F) * wet + 0.1F * a * Mth.sin(w + 0.6F));
        flipper.yRot -= s * 0.25F * Math.max(0F, s * turn) * wet; // the one inside the turn folds back
        tip.zRot += s * 0.08F * a * Mth.sin(w);
    }

    private void animateIdle(float t, float calm) {
        switch (style.idle()) {
            case LOOK -> { // the only whale with a free neck
                float l = AnimMath.pulse(t, 420F, 90F, 30F) * calm;
                float r = AnimMath.pulse(t, 420F, 160F, 30F) * calm;
                head.yRot += 0.6F * (l - r);
                head.zRot += 0.2F * (l - r);
                jaw.xRot += 0.2F * Math.max(l, r);
            }
            case DIVE -> { // rounds the back and lifts the flukes
                float f = AnimMath.pulse(t, 640F, 200F, 42F) * calm;
                body.xRot += 0.42F * f;
                head.xRot += 0.22F * f;
                tail0.xRot -= 0.2F * f;
                tail1.xRot -= 0.2F * f;
                tail2.xRot += 0.32F * f;
                tail3.xRot += 0.32F * f;
            }
            case ROLL -> { // shows the belly to one side
                float f = AnimMath.pulse(t, 560F, 180F, 50F) * calm;
                body.zRot += 0.6F * f;
                head.yRot += 0.08F * f;
                lFlipper.zRot -= 0.3F * f;
                rFlipper.zRot -= 0.3F * f;
            }
            case JOUST -> { // lifts the tusk out of the water
                float f = AnimMath.pulse(t, 480F, 150F, 34F) * calm;
                head.xRot -= 0.34F * f;
                head.yRot += 0.22F * f;
                body.xRot -= 0.16F * f;
            }
            case FILTER -> {
                float f = (float) Math.sqrt(AnimMath.pulse(t, 900F, 450F, 130F)) * calm;
                jaw.xRot += 0.3F * f;
                head.xRot -= 0.1F * f;
            }
            case GULP -> { // one gulp of krill
                float f = AnimMath.pulse(t, 760F, 300F, 46F) * calm;
                jaw.xRot += 0.5F * f;
                head.xRot -= 0.1F * f;
            }
        }
    }

    private void animateHit(float blow, float charge, float wet) {
        float hit = Mth.sin(Mth.PI * AnimMath.clamp01(blow));
        body.z -= style.size() * hit * wet;
        tail2.xRot += 0.16F * hit;
        tail3.xRot += 0.2F * hit;
        switch (style.hit()) {
            case BITE -> {
                float g = charge * (0.5F + 0.5F * Mth.sin(Mth.PI * AnimMath.clamp01(blow * 2F)) - (blow > 0.5F ? 0.5F * hit : 0F));
                jaw.xRot += 0.5F * g;
                head.xRot -= 0.14F * g;
            }
            case JOUST -> head.xRot += 0.1F * charge - 0.5F * hit; // levels the tusk, then flicks it up
            case RAM -> head.xRot += 0.14F * charge - 0.1F * hit;
        }
    }

    // out of the water it lies on its belly, breathes slowly and beats the tail from time to time
    private void animateBeach(float t, float beach) {
        float slap = AnimMath.pulse(t, 130F, 60F, 14F) * beach;
        head.xRot -= 0.025F * beach * (1F + Mth.sin(t * 0.07F));
        jaw.xRot += 0.05F * beach * (1F + Mth.sin(t * 0.07F));
        for (ModelPart tail : new ModelPart[]{tail0, tail1, tail2, tail3}) {
            tail.xRot += 0.09F * slap;
        }
        flukes.xRot += 0.25F * slap - 0.1F * beach;
        animateBeachFlipper(lFlipper, 1F, beach, slap);
        animateBeachFlipper(rFlipper, -1F, beach, slap);
    }

    private void animateBeachFlipper(ModelPart flipper, float s, float beach, float slap) {
        flipper.zRot -= s * (style.splay() + 0.08F * slap) * beach;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch,
                entity.getTurn(partial),
                entity.getBeachPose().get(partial),
                entity.getChargeVisuals().getCharge(partial),
                entity.getChargeVisuals().getBlow(partial),
                AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
