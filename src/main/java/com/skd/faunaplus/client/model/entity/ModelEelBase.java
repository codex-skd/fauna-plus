/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.util.FishVisuals;
import com.skd.faunaplus.entity.util.IFishVisuals;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public abstract class ModelEelBase<T extends LivingEntity> extends ModelBAP<T> {

    private static final int TAIL_SEGMENTS = 7;
    private static final float[] COIL_TAIL = {0.55F, -0.6F, -0.5F, 0.35F};

    protected final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart mouth;
    private final ModelPart[] tails;
    private final ModelPart[] fins = new ModelPart[2];
    private final ModelPart[] horns = new ModelPart[2];
    private final float drop;

    protected ModelEelBase(ModelPart root, float drop) {
        this.root = root;
        this.drop = drop;
        this.body = root.getChild("body");
        this.head = body.getChild("head");
        this.jaw = head.hasChild("jaw") ? head.getChild("jaw") : null;
        this.mouth = head.hasChild("mouth") ? head.getChild("mouth") : null;
        this.tails = new ModelPart[TAIL_SEGMENTS];
        tails[0] = body.getChild("tail0");
        for (int i = 1; i < TAIL_SEGMENTS; i++) {
            tails[i] = tails[i - 1].getChild("tail" + i);
        }
        String[] sides = {"l", "r"};
        for (int side = 0; side < 2; side++) {
            fins[side] = body.hasChild(sides[side] + "Fin") ? body.getChild(sides[side] + "Fin") : null;
            horns[side] = head.hasChild(sides[side] + "Horn") ? head.getChild(sides[side] + "Horn") : null;
        }
    }

    /**
     * bite: 0..1, progress of an attack of 14 ticks (0 = none). land: 0..1, eased out of the water. latch: 0..1, eased while the
     * lamprey rides its prey. drop: distance from the belly to the ground, one number per mesh (`belly`).
     */
    public void animate(float swing, float amount, float age, float yaw, float pitch, float bite, float land, float latch, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float go = AnimMath.smooth(amount * 2.5F);
        float w = t * 0.16F + swing * 0.7F + t * 0.14F * land; // swing and age only grow, so the wave never jumps
        float a = 0.1F + 0.12F * go + 0.05F * land - 0.03F * latch;
        float coil = AnimMath.smooth(bite / 0.22F) * AnimMath.smooth((0.5F - bite) / 0.16F); // S shaped recoil...
        float lunge = AnimMath.smooth((bite - 0.34F) / 0.14F) * AnimMath.smooth((1F - bite) / 0.4F); // ...and the strike
        float wide = AnimMath.smooth((bite - 0.22F) / 0.16F) * AnimMath.smooth((0.74F - bite) / 0.12F);
        ModelPart b = body;
        ModelPart h = head;
        b.yRot += (0.04F + 0.08F * go) * Mth.sin(w) + 0.3F * coil;
        h.yRot -= (0.05F + 0.1F * go) * Mth.sin(w - 0.3F) + 0.55F * coil;
        for (int i = 0; i < TAIL_SEGMENTS; i++) { // the wave runs from the neck to the tip
            tails[i].yRot += a * (1F + 0.7F * i / 6F) * Mth.sin(w - 0.8F * (i + 1)) * (1F - 0.5F * coil);
            tails[i].xRot += 0.03F * Mth.sin(t * 0.05F - 0.7F * i) * (1F - land) * (1F - go);
        }
        for (int i = 0; i < COIL_TAIL.length; i++) {
            tails[i].yRot += COIL_TAIL[i] * coil;
        }
        float look = Mth.clamp(yaw / 57.3F, -0.6F, 0.6F) * (1F - latch);
        float tilt = Mth.clamp(pitch / 57.3F, -0.7F, 0.7F) * (1F - land) * (1F - latch);
        b.xRot += 0.7F * tilt;
        h.xRot += 0.2F * tilt - 0.28F * wide - 0.1F * land;
        h.yRot += 0.4F * look;
        b.y += drop * land + 0.4F * Mth.sin(t * 0.06F) * (1F - land) * (1F - go) * (1F - latch);
        b.z += 4F * coil - 6F * lunge;
        float breath = 0.5F + 0.5F * Mth.sin(t * 0.11F);
        if (jaw != null) {
            jaw.xRot += 0.05F + 0.11F * breath + 0.75F * wide; // they breathe by gaping
        }
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            if (fins[side] != null) {
                fins[side].zRot += s * (0.25F - 0.12F * go) * Mth.sin(t * 0.2F + s);
                fins[side].yRot -= s * 0.25F * go;
            }
            if (horns[side] != null) {
                horns[side].xRot += 0.12F * Mth.sin(t * 0.11F - 1F) + 0.2F * go;
            }
        }
        if (mouth != null) { // the sucker flares, and pumps once it is on
            mouth.xRot += 0.1F * breath * (1F - latch) - 0.12F * latch;
            mouth.z += 0.45F * Mth.sin(t * 0.5F) * latch;
        }
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = ageInTicks - entity.tickCount;
        float bite = 0F;
        float land = 0F;
        float latch = 0F;
        if (entity instanceof IFishVisuals visuals) {
            FishVisuals v = visuals.getFishVisuals();
            bite = v.getBite(partial);
            land = AnimMath.smooth(v.getStranded(partial));
            latch = AnimMath.smooth(v.getLatched(partial));
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, bite, land, latch, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
