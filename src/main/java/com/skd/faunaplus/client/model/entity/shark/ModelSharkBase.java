/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityShark;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public abstract class ModelSharkBase extends ModelBAP<EntityShark> {

    private static final float[] TAIL_AMPLITUDE = {0.13F, 0.22F, 0.27F, 0.24F};

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart snout;
    private final ModelPart jaw;
    private final ModelPart tail0;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart caudal;
    private final ModelPart lPectoral;
    private final ModelPart rPectoral;
    private final ModelPart lPelvic;
    private final ModelPart rPelvic;
    private final ModelPart[] tailParts;
    private final float tempo;
    private final float sieve;
    private final boolean shoot;

    protected ModelSharkBase(ModelPart root, float tempo) {
        this(root, tempo, 0F, false);
    }

    protected ModelSharkBase(ModelPart root, float tempo, float sieve, boolean shoot) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = body.getChild("head");
        this.snout = head.getChild("snout");
        this.jaw = head.getChild("jaw");
        this.lPectoral = body.getChild("lPectoral");
        this.rPectoral = body.getChild("rPectoral");
        this.tail0 = body.getChild("tail0");
        this.lPelvic = tail0.getChild("lPelvic");
        this.rPelvic = tail0.getChild("rPelvic");
        this.tail1 = tail0.getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.caudal = tail2.getChild("caudal");
        this.tailParts = new ModelPart[]{tail0, tail1, tail2, caudal};
        this.tempo = tempo;
        this.sieve = sieve;
        this.shoot = shoot;
    }

    /** rotX: interpolated lastRotX/rotX in radians. held: it carries a prey (getPassengers() is not empty). */
    public void animate(float swing, float amount, float age, float yaw, float rotX, boolean held, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float p = (t * 0.13F + swing * 0.42F) * tempo; // never stops: a shark has to keep swimming
        float k = 0.55F + 0.6F * Math.min(1F, amount);
        float turn = Math.max(-1F, Math.min(1F, yaw / 45F));

        body.xRot += rotX;
        body.yRot += 0.05F * k * Mth.sin(p);
        body.zRot += 0.05F * k * Mth.cos(p) - 0.16F * turn;
        body.y += 0.5F * Mth.sin(t * 0.06F);
        head.yRot += -0.1F * k * Mth.sin(p + 0.5F) + 0.3F * turn;
        for (int i = 0; i < 4; i++) {
            tailParts[i].yRot += TAIL_AMPLITUDE[i] * k * Mth.sin(p - 0.7F * (i + 1)) - 0.12F * turn;
        }
        tail0.xRot -= 0.35F * rotX;
        head.xRot += 0.25F * rotX;

        // pectorals trim the dive, bank in the turns and tremble a little
        lPectoral.zRot += 1F * (0.06F * Mth.sin(p + 1F) - 0.1F * Math.min(1F, amount)) + 0.14F * turn;
        rPectoral.zRot += -1F * (0.06F * Mth.sin(p + 1F) - 0.1F * Math.min(1F, amount)) + 0.14F * turn;
        lPectoral.xRot += 0.5F * rotX;
        rPectoral.xRot += 0.5F * rotX;
        lPelvic.zRot += 1F * 0.05F * Mth.sin(p - 1F);
        rPelvic.zRot += -1F * 0.05F * Mth.sin(p - 1F);

        if (held) {
            // clamps the prey and thrashes in bursts
            float th = 0.35F + 0.65F * AnimMath.pulse(t, 46F, 23F, 18F);
            float w = t * 0.95F;
            jaw.xRot += 0.5F + 0.1F * Mth.sin(t * 0.8F);
            snout.xRot -= 0.24F;
            head.xRot -= 0.14F;
            head.yRot += 0.3F * th * Mth.sin(w);
            body.yRot += 0.14F * th * Mth.sin(w - 0.6F);
            body.zRot += 0.16F * th * Mth.cos(w * 0.5F);
            tail1.yRot += 0.2F * th * Mth.sin(w - 1.6F);
        } else {
            // breathing, and now and then a slow gape
            float gape = AnimMath.pulse(t, 330F, 40F, 16F);
            jaw.xRot += 0.035F + 0.03F * Mth.sin(t * 0.1F) + 0.5F * gape;
            snout.xRot -= 0.16F * gape;
        }

        if (sieve > 0F) {
            // mouth open for a while, taking in plankton
            float f = (float) Math.sqrt(AnimMath.pulse(t, 520F, 260F, 130F));
            jaw.xRot += sieve * f;
            head.xRot -= 0.1F * f;
        }

        if (shoot) {
            // the jaws leave the head
            float f = held ? 1F : AnimMath.pulse(t, 330F, 40F, 16F);
            jaw.z -= 6.5F * f;
            jaw.y += 1.2F * f;
            snout.xRot += 0.2F * f;
        }
    }

    @Override
    public void setupAnim(EntityShark entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float rotX = Mth.lerp(partial, entity.lastRotX, entity.rotX);
        boolean held = !entity.getPassengers().isEmpty();
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, rotX, held, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
