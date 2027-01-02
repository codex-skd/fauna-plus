/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.util.abstracts.EntityCrocidilian;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public abstract class ModelCrocodilian<T extends LivingEntity> extends ModelBAP<T> {

    private static final int TAIL_SEGMENTS = 9;

    protected final ModelPart root;
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart[] lids;
    private final ModelPart[][] legs = new ModelPart[2][2];
    private final ModelPart[][] shins = new ModelPart[2][2];
    private final ModelPart[][] feet = new ModelPart[2][2];
    private final ModelPart[] tails;

    protected ModelCrocodilian(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.neck = body.getChild("neck");
        this.head = neck.getChild("head");
        this.jaw = head.getChild("jaw");
        this.lids = new ModelPart[]{head.getChild("lLid"), head.getChild("rLid")};
        String[] sides = {"l", "r"};
        String[] legNames = {"Front", "Hind"};
        for (int side = 0; side < 2; side++) {
            for (int i = 0; i < 2; i++) {
                legs[side][i] = body.getChild(sides[side] + legNames[i]);
                shins[side][i] = legs[side][i].getChild(sides[side] + legNames[i] + "Shin");
                feet[side][i] = shins[side][i].getChild(sides[side] + legNames[i] + "Foot");
            }
        }
        this.tails = new ModelPart[TAIL_SEGMENTS];
        tails[0] = body.getChild("tail0");
        for (int i = 1; i < TAIL_SEGMENTS; i++) {
            tails[i] = tails[i - 1].getChild("tail" + i);
        }
    }

    /** swim: 0..1, eased when it enters the water. bite: 0..1, progress of an attack that lasts 14 ticks (0 = none). */
    public void animate(float swing, float amount, float age, float yaw, float pitch, float swim, float bite, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float land = 1F - swim;
        float go = AnimMath.smooth(amount * 4F);
        float walk = go * land;
        float still = land * (1F - go);
        float p = swing * 0.55F;
        float w = t * 0.2F; // strokes in the water
        // one opening at the start of the attack, then shut and shaking
        float wide = AnimMath.smooth(bite / 0.16F) * AnimMath.smooth((0.42F - bite) / 0.12F);
        float hold = AnimMath.smooth((bite - 0.36F) / 0.08F) * AnimMath.smooth((1F - bite) / 0.2F);
        float shake = Mth.sin(bite * 28F) * hold;
        float bask = AnimMath.pulse(t, 420F, 210F, 90F) * still * (1F - AnimMath.smooth(bite * 10F)); // mouth left open in the sun
        float gape = Math.min(1F, bask * 1.7F);

        body.y += 0.15F * Mth.sin(t * 0.07F) * still - (1.6F + 0.25F * Mth.sin(2F * p)) * walk - (3F + 0.4F * Mth.sin(w * 0.5F)) * swim;
        body.z += 2F * wide - 4F * hold;
        body.yRot += 0.07F * Mth.sin(p) * walk + 0.05F * Mth.sin(w + 1F) * swim - 0.08F * shake;
        float turn = Math.max(-0.7F, Math.min(0.7F, yaw / 57.3F));
        float nod = Math.max(-0.5F, Math.min(0.5F, pitch / 57.3F));
        neck.xRot += -0.14F * gape - 0.16F * wide + 0.3F * nod;
        neck.yRot += 0.4F * turn - 0.1F * Mth.sin(p + 0.4F) * walk - 0.08F * Mth.sin(w + 1F) * swim + 0.3F * shake;
        head.xRot += -0.3F * gape - 0.4F * wide + 0.3F * nod;
        head.yRot += 0.35F * turn - 0.05F * Mth.sin(p + 0.4F) * walk + 0.2F * shake;
        head.zRot += 0.25F * shake;
        jaw.xRot += 0.56F * gape + 0.85F * wide + 0.12F * hold + 0.02F * Mth.sin(t * 0.07F);
        float shut = Math.max(AnimMath.pulse(t, 97F, 20F, 4F), AnimMath.smooth(hold * 2F));
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            lids[side].x += s * 0.62F * shut;
            for (int i = 0; i < 2; i++) {
                ModelPart leg = legs[side][i];
                ModelPart shin = shins[side][i];
                ModelPart foot = feet[side][i];
                float o = i == 0 ? 0F : Mth.PI;
                float a = p + o + (s > 0F ? 0F : Mth.PI);
                float up = Math.max(0F, Mth.sin(a));
                // high walk: diagonal pairs
                leg.yRot += 0.48F * Mth.cos(a) * walk;
                leg.zRot += s * (0.26F - 0.42F * up) * walk;
                shin.zRot += s * (0.12F - 0.1F * up) * walk;
                foot.yRot -= 0.3F * Mth.cos(a) * walk;
                foot.zRot -= s * (0.36F - 0.4F * up) * walk;
                // swimming: folded back, the feet trail
                leg.yRot -= s * 1.05F * swim;
                leg.zRot -= s * 0.1F * swim;
                shin.xRot += (1.25F + 0.06F * Mth.sin(w + s + o)) * swim;
                shin.yRot += s * 0.5F * swim;
                foot.xRot += 1.35F * swim;
            }
        }
        float twitch = AnimMath.pulse(t, 260F, 60F, 14F) * still;
        for (int i = 0; i < TAIL_SEGMENTS; i++) { // the bend travels from the hips to the tip
            float k = 1F + i / 8F;
            tails[i].yRot += (0.035F * Mth.sin(t * 0.05F - 0.55F * i) * still + 0.07F * k * Mth.sin(p + 1F - 0.55F * i) * walk
                    + (0.07F + 0.09F * go) * k * Mth.sin(w - 0.55F * i) * swim + 0.06F * k * Mth.sin(bite * 14F - 0.55F * i) * hold
                    + 0.05F * k * Mth.sin(t * 0.5F - 0.7F * i) * twitch);
            tails[i].xRot += (0.012F * (4 - i)) * swim; // level in the water
        }
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = ageInTicks - entity.tickCount;
        float swim = 0F;
        float bite = 0F;
        if (entity instanceof EntityCrocidilian) {
            EntityCrocidilian croc = (EntityCrocidilian) entity;
            swim = AnimMath.smooth(croc.getSwimAmount(partial));
            bite = croc.getBiteProgress(partial);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, swim, bite, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
