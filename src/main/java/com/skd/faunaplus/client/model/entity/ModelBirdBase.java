/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public abstract class ModelBirdBase<T extends LivingEntity> extends ModelBAP<T> {

    protected enum Family { FOWL, GOOSE, SONGBIRD, VULTURE }

    // tempo: beats per step; gain: how soon the stride opens; amp: its width; lift: bend of the raised leg; bob: nod of the neck; roll: sway of the body
    // peck: tip of the body, bend of the neck, turn of the head; beat: wing speed; stroke: its width; hop: moves with both feet
    protected record Gait(Family family, float tempo, float gain, float amp, float lift, float bob, float roll,
                          float peckTip, float peckBend, float peckHead, float beat, float stroke, float hop) {
    }

    private final Gait gait;
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart neck0;
    private final ModelPart neck1;
    private final ModelPart neck2;
    private final ModelPart head;
    private final ModelPart beak;
    private final ModelPart lLid;
    private final ModelPart rLid;
    private final ModelPart snood;
    private final ModelPart beard;
    private final ModelPart crest;
    private final ModelPart lLeg;
    private final ModelPart lShank;
    private final ModelPart lFoot;
    private final ModelPart rLeg;
    private final ModelPart rShank;
    private final ModelPart rFoot;
    private final ModelPart lWing;
    private final ModelPart lWingTip;
    private final ModelPart rWing;
    private final ModelPart rWingTip;
    private final ModelPart tail;
    private final ModelPart[] necks;
    private final ModelPart[] plumes;
    private final float rest;

    protected ModelBirdBase(ModelPart root, Gait gait) {
        this.gait = gait;
        this.root = root;
        this.body = root.getChild("body");
        this.neck0 = body.getChild("neck0");
        this.neck1 = optional(neck0, "neck1");
        this.neck2 = optional(neck1, "neck2");
        ModelPart lastNeck = neck2 != null ? neck2 : neck1 != null ? neck1 : neck0;
        if (neck2 != null) {
            this.necks = new ModelPart[]{neck0, neck1, neck2};
        } else if (neck1 != null) {
            this.necks = new ModelPart[]{neck0, neck1};
        } else {
            this.necks = new ModelPart[]{neck0};
        }
        this.head = lastNeck.getChild("head");
        this.beak = head.getChild("beak");
        this.lLid = head.getChild("lLid");
        this.rLid = head.getChild("rLid");
        this.snood = optional(head, "snood");
        this.crest = optional(head, "crest");
        this.beard = optional(body, "beard");
        this.lLeg = body.getChild("lLeg");
        this.lShank = lLeg.getChild("lShank");
        this.lFoot = lShank.getChild("lFoot");
        this.rLeg = body.getChild("rLeg");
        this.rShank = rLeg.getChild("rShank");
        this.rFoot = rShank.getChild("rFoot");
        this.lWing = body.getChild("lWing");
        this.lWingTip = lWing.getChild("lWingTip");
        this.rWing = body.getChild("rWing");
        this.rWingTip = rWing.getChild("rWingTip");
        this.tail = body.getChild("tail");
        ModelPart[] found = new ModelPart[11];
        int count = 0;
        for (int i = 0; i < found.length; i++) {
            String name = "tail" + i;
            if (tail.hasChild(name)) {
                found[count++] = tail.getChild(name);
            }
        }
        this.plumes = new ModelPart[count];
        System.arraycopy(found, 0, this.plumes, 0, count);
        this.rest = Math.max(restDrop(body, lLeg, lShank, lFoot), restDrop(body, rLeg, rShank, rFoot));
    }

    private static ModelPart optional(ModelPart parent, String name) {
        return parent != null && parent.hasChild(name) ? parent.getChild(name) : null;
    }

    /** Height of the ankle below the origin of the body in the mesh, from the sideways turns only. */
    private static float restDrop(ModelPart body, ModelPart leg, ModelPart shank, ModelPart foot) {
        float y = 0F;
        float a = body.getInitialPose().xRot;
        ModelPart[] parts = {leg, shank, foot};
        for (ModelPart p : parts) {
            PartPose pose = p.getInitialPose();
            y += pose.y * Mth.cos(a) - pose.z * Mth.sin(a);
            a += pose.xRot;
        }
        return y;
    }

    /** Height of the ankle below the origin of the body, from the sideways turns only. */
    private static float drop(ModelPart body, ModelPart leg, ModelPart shank, ModelPart foot) {
        float y = 0F;
        float a = body.xRot;
        ModelPart[] parts = {leg, shank, foot};
        for (ModelPart p : parts) {
            y += p.y * Mth.cos(a) - p.z * Mth.sin(a);
            a += p.xRot;
        }
        return y;
    }

    /** air, peck, strut, hiss, swim, sit and carry: 0 to 1, already smoothed. glide: 1 with the wings still. dive: turn of the flying body, radians. attack: progress of the blow, 0 to 1.
     * young: 1 for the chicks of fowl and geese, with a shorter neck. cocked: 1 for the wren, which carries its tail upright. yaw and pitch in degrees. */
    public void animate(float swing, float amount, float age, float yaw, float pitch, float air, float peck, float strut,
                        float hiss, float swim, float sit, float carry, float glide, float dive, float attack, float young,
                        float cocked, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        Family family = gait.family();
        boolean fowl = family == Family.FOWL;
        boolean singer = family == Family.SONGBIRD;
        float t = age + seed;
        float ground = (1F - air) * (1F - swim);
        float step = Math.min(1F, amount * gait.gain()) * ground * (1F - sit);
        float still = (1F - Math.min(1F, amount * 4F)) * (1F - air);
        float calm = still * (1F - peck) * (1F - strut) * (1F - hiss) * (1F - sit) * (1F - swim);
        float p = swing * 0.666F * gait.tempo();

        // gestures of their own accord
        float look = AnimMath.pulse(t, 310F, 60F, 22F) - AnimMath.pulse(t, 310F, 110F, 20F);
        float preen = AnimMath.pulse(t, 620F, 400F, 50F) * calm;
        if (singer) {
            peck = Math.max(peck, AnimMath.pulse(t, 230F, 120F, 26F) * calm);
        }
        if (family == Family.GOOSE) {
            peck = Math.max(peck, AnimMath.pulse(t, 360F, 200F, 70F) * calm);
        }
        if (family == Family.VULTURE) {
            peck = Math.max(peck, AnimMath.pulse(t, 540F, 200F, 50F) * calm);
        }
        float shake = AnimMath.pulse(t, 900F, 650F, 30F) * calm * (singer ? 0F : 1F); // stretches and beats the wings on the spot
        float song = AnimMath.pulse(t, 420F, 300F, 34F) * calm * (singer ? 1F : 0F);
        float stoop = gait.peckTip() * peck + (0.12F - 0.2F * swim) * hiss - 0.12F * strut - 0.2F * song - 0.25F * shake;
        float pick = Math.max(0F, Mth.sin(t * (singer ? 0.9F : 0.55F))) * peck;

        if (young != 0F) {
            for (int i = 1; i < necks.length; i++) {
                necks[i].y *= 1F - 0.4F * young;
            }
            head.y *= 1F - 0.4F * young;
        }

        // body, neck and head: the head keeps its pitch, whatever carries it
        float roll = gait.roll() * Mth.sin(p) * step;
        float level = (1F - swim) * air * (-0.05F - body.xRot) + air * dive + sit * 0.2F + swim * 0.06F;
        float tip = level + stoop;
        float blow = Mth.sin(Mth.PI * AnimMath.clamp01(attack));
        blow *= blow;
        float bow = gait.peckBend() * peck + 0.25F * pick + 1.15F * hiss - 0.35F * strut
                + gait.bob() * Mth.sin(2F * p) * step * (1F - gait.hop()) - 0.2F * shake - 0.3F * sit
                + (fowl ? 0.8F : 0.35F) * blow;
        body.xRot += tip;
        body.zRot += roll;
        for (ModelPart n : necks) {
            n.xRot += bow / necks.length;
            n.zRot -= roll / necks.length;
            n.yRot += rad(yaw) * 0.4F / necks.length * (1F - peck);
        }
        head.xRot += -tip - bow + gait.peckHead() * peck + 0.2F * pick + 0.12F * hiss - 0.42F * song
                + 0.25F * air * (family == Family.VULTURE ? 1F : 0F) + rad(pitch) * 0.7F * (1F - peck);
        head.yRot += rad(yaw) * 0.6F * (1F - peck) + 0.6F * look * calm + 0.2F * Mth.sin(t * 0.25F) * hiss;
        beak.xRot += 0.3F * Math.max(0F, Mth.sin(t * 1.1F + 1F)) * peck + 0.42F * hiss
                + (0.35F + 0.25F * Mth.sin(t * 1.9F)) * song + 0.5F * blow;
        if (necks.length > 1) { // preening: the neck turns back and the bill works on the wing
            float[] bend = {0.1F, 0.25F, 0.3F};
            for (int i = 0; i < necks.length; i++) {
                necks[i].yRot += 0.75F * preen;
                necks[i].xRot += bend[i] * preen;
            }
            head.yRot += 0.7F * preen;
            head.xRot += (0.35F + 0.1F * Mth.sin(t * 0.8F)) * preen;
            beak.xRot += 0.2F * Math.max(0F, Mth.sin(t * 0.8F)) * preen;
        }

        // legs: walkers put one foot after the other, small birds hop with both
        float jump = Math.max(0F, Mth.sin(p)) * step * gait.hop();
        for (int side = 0; side < 2; side++) {
            ModelPart leg = side == 0 ? lLeg : rLeg;
            ModelPart shank = side == 0 ? lShank : rShank;
            ModelPart foot = side == 0 ? lFoot : rFoot;
            float o = side == 0 ? 0F : Mth.PI;
            float a = gait.hop() != 0F ? p : p + o;
            float up = Math.max(0F, -Mth.cos(a)) * step * (1F - gait.hop()); // raised while it comes forwards
            leg.xRot += gait.amp() * Mth.sin(a) * step * (gait.hop() != 0F ? 0.6F : 1F) - 0.8F * gait.lift() * up - tip * (1F - air);
            shank.xRot += gait.lift() * 1.9F * up - 0.35F * gait.amp() * Mth.sin(a) * step * gait.hop();
            leg.xRot += -0.75F * sit - 0.6F * peck * (singer ? 1F : 0F) + swim * (0.55F + 0.5F * Mth.sin(t * 0.35F + o)) + air * (1.1F - 0.9F * carry);
            shank.xRot += 1.5F * sit + 1.2F * peck * (singer ? 1F : 0F) + swim * (0.5F - 0.4F * Mth.cos(t * 0.35F + o)) + 0.3F * air * (1F - carry);
            float flatfoot = -(body.xRot + leg.xRot + shank.xRot);
            foot.xRot = flatfoot * ground + (foot.xRot + 1.1F * (1F - carry) + 0.5F * carry) * air
                    + (0.9F + 0.5F * Mth.sin(t * 0.35F + o)) * swim + 0.4F * up;
        }
        body.y += (rest - Math.max(drop(body, lLeg, lShank, lFoot), drop(body, rLeg, rShank, rFoot))) * (1F - air) * (1F - swim) - 3.4F * jump;
        body.y += (1.2F + 0.25F * Mth.sin(t * 0.12F)) * swim;
        body.zRot += 0.04F * Mth.sin(t * 0.1F) * swim;
        body.z -= 2F * blow;
        tail.xRot += 0.25F * jump;

        // wings: folded in the mesh; w takes them from there to the stroke
        float spread = Math.max(Math.max(air, 0.8F * shake), Math.max(0.38F * hiss, 0.85F * blow * (fowl ? 0F : 1F)));
        float w = t * gait.beat();
        float row = (1F - glide) * Math.max(air, shake);
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart wing = side == 0 ? lWing : rWing;
            ModelPart hand = side == 0 ? lWingTip : rWingTip;
            float ty = s * 0.1F;
            float tz = -s * (0.13F + 0.04F * Mth.sin(t * 0.1F) * glide + gait.stroke() * Mth.sin(w) * row + 0.35F * hiss + 0.06F * hiss * Mth.sin(t * 1.2F));
            float ey = -s * (0.3F * Math.max(0F, Mth.cos(w)) * row + 0.22F * glide);
            float ez = -s * (0.05F + 0.11F * glide + 0.6F * gait.stroke() * Mth.sin(w - 1F) * row);
            wing.xRot += (0F - wing.xRot) * spread;
            wing.yRot += (ty - wing.yRot) * spread;
            wing.zRot += (tz - wing.zRot) * spread;
            hand.xRot += (0F - hand.xRot) * spread;
            hand.yRot += (ey - hand.yRot) * spread;
            hand.zRot += (ez - hand.zRot) * spread;
            wing.zRot -= s * (0.16F * strut + 0.1F * AnimMath.pulse(t, 260F, 200F, 8F) * calm);
        }
        body.y += 0.8F * Mth.cos(w) * row * air;
        body.zRot += 0.16F * Mth.sin(t * 0.045F) * glide * air; // banks as it soars
        tail.zRot += 0.22F * Mth.sin(t * 0.045F - 0.5F) * glide * air;

        // tail: closed, open in flight, or up in a full fan
        tail.xRot += (0.05F - tail.xRot) * air + 1.25F * strut - 0.28F * peck + 0.9F * cocked * (1F - air)
                + 0.3F * AnimMath.pulse(t, 140F, 40F, 6F) * (singer ? 1F : 0F) * (1F - air) - 0.18F * song;
        tail.yRot += 0.08F * Mth.sin(p) * step + 0.22F * Mth.sin(t * 0.9F) * AnimMath.pulse(t, 200F, 90F, 16F) * (1F - air);
        for (int i = 0; i < plumes.length; i++) {
            ModelPart f = plumes[i];
            float u = 2F * i / (plumes.length - 1) - 1F;
            f.yRot += f.yRot * 0.7F * air - u * (1.06F + 0.03F * Mth.sin(t * 2.6F)) * strut;
        }

        // small life
        for (ModelPart n : new ModelPart[]{snood, beard}) {
            if (n != null) {
                n.zRot += 0.12F * Mth.sin(t * 0.13F) + 0.3F * Mth.sin(2F * p) * step + 0.4F * Mth.sin(t * 0.5F) * strut;
            }
        }
        if (crest != null) {
            crest.xRot += 0.35F * song - 0.2F * air + 0.12F * AnimMath.pulse(t, 170F, 30F, 14F);
        }
        float shut = AnimMath.pulse(t, 71F, 35F, 3F);
        lLid.x += 0.42F * shut;
        rLid.x -= 0.42F * shut;
        body.y += 0.1F * Mth.sin(t * 0.09F) * still * (1F - swim);
    }

    public void toBeak(PoseStack stack) {
        root.translateAndRotate(stack);
        body.translateAndRotate(stack);
        neck0.translateAndRotate(stack);
        if (neck1 != null) {
            neck1.translateAndRotate(stack);
        }
        if (neck2 != null) {
            neck2.translateAndRotate(stack);
        }
        head.translateAndRotate(stack);
        beak.translateAndRotate(stack);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
