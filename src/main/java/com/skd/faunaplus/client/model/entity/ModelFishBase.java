/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

import java.util.ArrayList;
import java.util.List;

public abstract class ModelFishBase<T extends LivingEntity> extends ModelBAP<T> {

    protected final ModelPart root;
    protected final ModelPart body;
    protected final ModelPart head;
    protected final ModelPart jaw;
    protected final ModelPart[] tails;
    protected final ModelPart fluke;
    protected final ModelPart[] frontFins = new ModelPart[2];
    protected final ModelPart[] pelvicFins = new ModelPart[2];
    private final boolean sculls;

    protected ModelFishBase(ModelPart root, boolean sculls) {
        this.root = root;
        this.sculls = sculls;
        this.body = root.getChild("body");
        this.head = body.getChild("head");
        this.jaw = head.getChild("jaw");
        List<ModelPart> tailList = new ArrayList<>();
        ModelPart tail = body.getChild("tail0");
        while (true) {
            tailList.add(tail);
            int next = tailList.size();
            if (!tail.hasChild("tail" + next)) {
                break;
            }
            tail = tail.getChild("tail" + next);
        }
        this.tails = tailList.toArray(new ModelPart[0]);
        this.fluke = this.tails[this.tails.length - 1].getChild("fluke");
        String[] sides = {"l", "r"};
        for (int side = 0; side < 2; side++) {
            frontFins[side] = findSidePart(sides[side] + "Fin");
            pelvicFins[side] = findSidePart(sides[side] + "Pelvic");
        }
    }

    private ModelPart findSidePart(String name) {
        if (body.hasChild(name)) {
            return body.getChild(name);
        }
        for (ModelPart tail : tails) {
            if (tail.hasChild(name)) {
                return tail.getChild(name);
            }
        }
        return null;
    }

    /**
     * The wave that swims: it grows towards the tail, and the head cancels the sway of the body. w in radians.
     * Stranded (side) the tail only bends upwards, away from the ground, in one slap per beat.
     */
    protected void current(float w, float amp, float grow, float lag, float yaw, float side) {
        int n = tails.length;
        float slap = Math.max(0F, Mth.sin(w)) * side;
        body.yRot += yaw * Mth.sin(w) * (1F - side);
        head.yRot += -yaw * 1.3F * Mth.sin(w - 0.3F) * (1F - side) + 0.16F * slap;
        for (int i = 0; i < n; i++) {
            tails[i].yRot += amp * (1F + (grow - 1F) * i / Math.max(1, n - 1))
                    * (Mth.sin(w - lag * (i + 1)) * (1F - side) - slap);
        }
        fluke.yRot += amp * grow * 1.1F * (Mth.sin(w - lag * (n + 1.4F)) * (1F - side) - slap);
    }

    /**
     * Common to the four. bite: 0..1, progress of an attack of 14 ticks (0 = none). side: 0..1, eased when it is stranded.
     * half: half width of the body. beat: beats per tick when calm. amp: strength of the wave.
     * Returns t and go for the subclasses.
     */
    protected float[] fish(float swing, float amount, float age, float pitch, float bite, float side, float half, float beat, float amp, float wideBy, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float go = AnimMath.smooth(amount * 2.5F);
        float w = t * beat + swing * 0.9F + t * 0.9F * side; // swing and age only grow, so the wave never jumps
        float wide = AnimMath.smooth(bite / 0.3F) * AnimMath.smooth((0.62F - bite) / 0.16F);
        float snap = AnimMath.smooth((bite - 0.5F) / 0.12F) * AnimMath.smooth((1F - bite) / 0.38F);
        current(w, amp * (0.45F + 0.75F * go + 0.9F * side + 0.5F * snap), 2.2F, 0.75F, 0.02F + 0.05F * go, side);
        // side fins scull while it hovers and fold when it hurries
        for (int sideIndex = 0; sideIndex < 2; sideIndex++) {
            float s = sideIndex == 0 ? 1F : -1F;
            for (int n = 0; n < 2; n++) {
                float k = n == 0 ? 0F : 1F;
                ModelPart f = n == 0 ? frontFins[sideIndex] : pelvicFins[sideIndex];
                if (f != null && sculls) {
                    f.zRot += s * (0.26F - 0.16F * go) * Mth.sin(t * 0.22F + k + s * 0.3F);
                    f.yRot -= s * 0.3F * go;
                }
            }
        }
        ModelPart b = body;
        float wet = 1F - side;
        b.xRot += Mth.clamp(pitch / 57.3F, -0.7F, 0.7F) * 0.8F * wet - 0.06F * wide;
        b.y += 0.4F * Mth.sin(t * 0.06F) * wet * (1F - go);
        b.z += 2.5F * AnimMath.smooth(bite / 0.2F) * AnimMath.smooth((0.45F - bite) / 0.2F) - 4F * snap;
        b.zRot += Mth.PI / 2F * side; // stranded: on its flank
        b.y += (24F - half - b.y) * side - 1.4F * Math.max(0F, Mth.sin(w - 0.5F)) * side;
        head.xRot -= 0.3F * wide * wideBy;
        jaw.xRot += wideBy * wide + 0.035F * (1F + Mth.sin(t * 0.13F)) + 0.16F * side * (1F + Mth.sin(t * 0.3F));
        return new float[]{t, go};
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
