/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public abstract class ModelHoofedBase<T extends LivingEntity> extends ModelBAP<T> {

    protected enum Kind { MOOSE, REINDEER, BOAR, GAZELLE }

    // tempo: beats per step; gain: how soon the stride opens; amp: its width; at, over: where it starts to run; flee: gallops when it runs;
    // graze: neck, upper neck and head; charge: neck and head; tail: raised when it gallops; stot: stots instead of leaping
    protected record Gait(Kind kind, float tempo, float gain, float amp, float at, float over, float flee, float leap,
                          float grazeNeck, float grazeUpper, float grazeHead, float chargeNeck, float chargeHead,
                          float tail, boolean stot) {
    }

    private final Gait gait;
    private final ModelPart root;
    private final ModelPart animal;
    private final ModelPart body;
    private final ModelPart rump;
    private final ModelPart tail;
    private final ModelPart neck;
    private final ModelPart neckUpper;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart lEar;
    private final ModelPart rEar;
    private final ModelPart lLid;
    private final ModelPart rLid;
    private final ModelPart lArm;
    private final ModelPart rArm;
    private final ModelPart lForeLeg;
    private final ModelPart rForeLeg;
    private final ModelPart lHoof;
    private final ModelPart rHoof;
    private final ModelPart lThigh;
    private final ModelPart rThigh;
    private final ModelPart lShin;
    private final ModelPart rShin;
    private final ModelPart lCannon;
    private final ModelPart rCannon;
    private final ModelPart lHindHoof;
    private final ModelPart rHindHoof;
    private final ModelPart bell;
    private final ModelPart lAntler;
    private final ModelPart rAntler;
    private final ModelPart lHorn;
    private final ModelPart rHorn;

    protected ModelHoofedBase(ModelPart root, Gait gait) {
        this.gait = gait;
        this.root = root;
        this.animal = root.getChild("animal");
        this.body = animal.getChild("body");
        ModelPart loin = body.getChild("loin");
        this.rump = loin.getChild("rump");
        this.tail = rump.getChild("tail");
        this.neck = body.getChild("neck");
        this.neckUpper = neck.getChild("neckUpper");
        this.head = neckUpper.getChild("head");
        this.jaw = head.getChild("jaw");
        this.lEar = head.getChild("lEar");
        this.rEar = head.getChild("rEar");
        this.lLid = head.getChild("lLid");
        this.rLid = head.getChild("rLid");
        this.bell = optional(head, "bell");
        this.lAntler = optional(head, "lAntler");
        this.rAntler = optional(head, "rAntler");
        this.lHorn = optional(head, "lHorn");
        this.rHorn = optional(head, "rHorn");
        this.lArm = animal.getChild("lArm");
        this.lForeLeg = lArm.getChild("lForeLeg");
        this.lHoof = lForeLeg.getChild("lHoof");
        this.lThigh = animal.getChild("lThigh");
        this.lShin = lThigh.getChild("lShin");
        this.lCannon = lShin.getChild("lCannon");
        this.lHindHoof = lCannon.getChild("lHindHoof");
        this.rArm = animal.getChild("rArm");
        this.rForeLeg = rArm.getChild("rForeLeg");
        this.rHoof = rForeLeg.getChild("rHoof");
        this.rThigh = animal.getChild("rThigh");
        this.rShin = rThigh.getChild("rShin");
        this.rCannon = rShin.getChild("rCannon");
        this.rHindHoof = rCannon.getChild("rHindHoof");
    }

    private static ModelPart optional(ModelPart parent, String name) {
        return parent.hasChild(name) ? parent.getChild(name) : null;
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, float graze, float charge,
                        float attack, float rear, float mouth, boolean young, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        // Fawns of reindeer and gazelles have no antlers or horns; the model is shared and resetPose keeps visibility.
        boolean showAntlers = !(young && (gait.kind() == Kind.REINDEER || gait.kind() == Kind.GAZELLE));
        setVisible(lAntler, showAntlers);
        setVisible(rAntler, showAntlers);
        setVisible(lHorn, showAntlers);
        setVisible(rHorn, showAntlers);

        float t = age + seed;
        float p = swing * 0.666F * gait.tempo();
        float run = AnimMath.smooth((amount - gait.at()) / gait.over());
        float free = 1F - rear;
        float gallop = run * Math.max(gait.flee(), charge) * free;
        float walk = Math.min(1F, amount * gait.gain()) * (1F - gallop) * free;
        float still = (1F - Math.min(1F, amount * 4F)) * free;
        float rooting = gait.kind() == Kind.BOAR ? AnimMath.pulse(t, 460F, 230F, 70F) * still * (1F - charge) : 0F;
        float stot = AnimMath.smooth((Mth.sin(p * 0.25F) - 0.1F) / 0.4F) * (gait.stot() ? 1F : 0F) * gallop; // the springbok breaks the flight with stiff springs
        float bound = gallop - stot;

        // walk in four beats; faster, it becomes a trot on diagonal pairs
        float lag = Mth.PI / 2F * (1F + run);
        walkLeg(lArm, lForeLeg, lHoof, null, p - lag, 1.1F, gait, walk);
        walkLeg(lThigh, lCannon, lHindHoof, lShin, p, -0.35F, gait, walk);
        walkLeg(rArm, rForeLeg, rHoof, null, p + Mth.PI - lag, 1.1F, gait, walk);
        walkLeg(rThigh, rCannon, rHindHoof, rShin, p + Mth.PI, -0.35F, gait, walk);
        animal.y -= 0.7F * (1F - Mth.cos(2F * p)) * 0.5F * walk * run;
        neck.xRot += 0.05F * Mth.cos(2F * p) * walk;
        head.xRot -= 0.04F * Mth.cos(2F * p) * walk;
        body.zRot += 0.02F * Mth.sin(p) * walk;

        // gallop: bounds with a flexing spine
        animal.y -= gait.leap() * Math.max(0F, Mth.sin(p)) * bound;
        body.xRot += 0.09F * Mth.cos(p) * bound;
        rump.xRot -= 0.12F * Mth.sin(p) * bound;
        gallopLeg(lArm, lForeLeg, lHoof, lThigh, lShin, lCannon, p, bound);
        gallopLeg(rArm, rForeLeg, rHoof, rThigh, rShin, rCannon, p + 0.5F, bound);
        float low = bound * (1F - charge);
        neck.xRot += (0.2F - 0.1F * Mth.cos(p)) * low;
        head.xRot += (-0.18F + 0.06F * Mth.cos(p)) * low;
        tail.xRot += gait.tail() * gallop;

        // stotting: straight up on stiff legs, head low and back arched
        float hop = Math.max(0F, Mth.sin(p)) * stot;
        animal.y -= 9F * hop;
        lArm.xRot += 0.3F * hop;
        rArm.xRot += 0.3F * hop;
        lThigh.xRot -= 0.25F * hop;
        rThigh.xRot -= 0.25F * hop;
        rump.xRot -= 0.25F * hop;
        neck.xRot += 0.35F * hop;

        // head down: grazing, or digging with the snout
        float g = Math.max(graze, rooting);
        neck.xRot += gait.grazeNeck() * g;
        neckUpper.xRot += gait.grazeUpper() * g;
        head.xRot += (gait.grazeHead() + 0.06F * Mth.sin(t * 0.45F)) * g;
        if (gait.kind() == Kind.MOOSE) { // long legs: the forelegs open and the chest drops
            animal.y += 0.8F * g;
            body.xRot += 0.07F * g;
            lArm.xRot -= 0.34F * g;
            rArm.xRot += 0.34F * g;
            lForeLeg.xRot += 0.1F * g;
            rForeLeg.xRot += 0.1F * g;
            lShin.xRot += 0.1F * g;
            rShin.xRot += 0.1F * g;
            lThigh.xRot -= 0.08F * g;
            rThigh.xRot -= 0.08F * g;
        }
        head.xRot += 0.16F * Mth.sin(t * 0.5F) * rooting;
        head.yRot += 0.22F * Mth.sin(t * 0.21F) * rooting;
        float chew = Math.max(AnimMath.pulse(t, 260F, 60F, 45F) * still, g);
        jaw.xRot += 0.15F * Math.max(0F, Mth.sin(t * 0.55F)) * chew + 0.2F * mouth;
        jaw.yRot += 0.06F * Mth.cos(t * 0.55F) * chew;
        if (gait.kind() == Kind.REINDEER) { // paws the snow to uncover the lichen
            float dig = AnimMath.pulse(t, 90F, 45F, 30F) * graze;
            rArm.xRot -= (0.35F + 0.35F * Mth.sin(t * 0.6F)) * dig;
            rForeLeg.xRot += (0.5F - 0.3F * Mth.sin(t * 0.6F)) * dig;
        }

        // charge: antlers or tusks lowered, and a toss upwards with the blow
        float blow = Mth.sin(Mth.PI * AnimMath.clamp01(attack));
        blow *= blow;
        neck.xRot += gait.chargeNeck() * charge - 0.6F * blow;
        head.xRot += gait.chargeHead() * charge - 0.55F * blow;

        // rearing: the trunk turns around the hips and the forelegs strike the air
        if (rear > 0F) {
            float a = -0.72F * rear;
            float hy = lThigh.y;
            float hz = lThigh.z;
            hinge(body, hy, hz, a);
            hinge(lArm, hy, hz, a);
            hinge(rArm, hy, hz, a);
            body.xRot += a;
            rump.xRot -= 0.35F * a;
            neck.xRot -= 0.45F * a;
            head.xRot -= 0.4F * a;
            rearLeg(lArm, lForeLeg, lHoof, lThigh, 1F, t, rear);
            rearLeg(rArm, rForeLeg, rHoof, rThigh, -1F, t, rear);
        }

        // looking around, shared between neck and head
        float see = (1F - g) * (1F - 0.7F * charge);
        neckUpper.yRot += yaw * Mth.DEG_TO_RAD * 0.35F * see;
        head.yRot += yaw * Mth.DEG_TO_RAD * 0.55F * see;
        head.xRot += pitch * Mth.DEG_TO_RAD * 0.8F * see;

        // small life: breath, ears one at a time, tail, blinking
        neck.xRot += 0.02F * Mth.sin(t * 0.09F);
        lEar.yRot += 0.7F * AnimMath.pulse(t, 97F, 20F, 5F) - 0.5F * AnimMath.pulse(t, 97F, 60F, 14F) + 0.4F * Math.max(gallop, charge);
        rEar.yRot -= 0.7F * AnimMath.pulse(t, 113F, 44F, 5F) - 0.5F * AnimMath.pulse(t, 113F, 90F, 14F) + 0.4F * Math.max(gallop, charge);
        tail.zRot += 0.5F * Mth.sin(t * 1.2F) * AnimMath.pulse(t, 140F, 30F, 12F) * (1F - gallop);
        float shut = AnimMath.pulse(t, 71F, 35F, 3F);
        lLid.x += 0.42F * shut;
        rLid.x -= 0.42F * shut;
        body.y += 0.12F * Mth.sin(t * 0.09F) * still;
        if (bell != null) { // the bell swings with the step
            bell.xRot += 0.3F * Mth.sin(2F * p - 0.8F) * Math.min(1F, amount) + 0.05F * Mth.sin(t * 0.07F);
            bell.zRot += 0.12F * Mth.sin(p) * Math.min(1F, amount);
        }
    }

    private static void setVisible(ModelPart part, boolean visible) {
        if (part != null) {
            part.visible = visible;
        }
    }

    private static void walkLeg(ModelPart leg, ModelPart low, ModelPart foot, ModelPart shin, float a, float bend, Gait gait, float walk) {
        float fold = Math.max(0F, -Mth.sin(a)) * walk;
        leg.xRot -= gait.amp() * Mth.cos(a) * walk;
        low.xRot += bend * fold;
        foot.xRot += 0.5F * fold;
        if (shin != null) {
            shin.xRot += 0.55F * fold;
        }
    }

    private static void gallopLeg(ModelPart arm, ModelPart foreLeg, ModelPart hoof, ModelPart thigh, ModelPart shin, ModelPart cannon, float a, float bound) {
        arm.xRot -= 0.9F * Mth.sin(a) * bound;
        foreLeg.xRot += 1.1F * Math.max(0F, Mth.cos(a)) * bound;
        hoof.xRot += 0.5F * Math.max(0F, Mth.cos(a)) * bound;
        thigh.xRot += 0.85F * Mth.sin(a) * bound;
        shin.xRot += 0.5F * Math.max(0F, -Mth.cos(a)) * bound;
        cannon.xRot += 0.5F * (Math.max(0F, Mth.sin(a)) - Math.max(0F, -Mth.cos(a))) * bound;
    }

    private static void rearLeg(ModelPart arm, ModelPart foreLeg, ModelPart hoof, ModelPart thigh, float s, float t, float rear) {
        arm.xRot += (-0.75F + 0.35F * s * Mth.sin(t * 0.6F)) * rear;
        foreLeg.xRot += (1.25F - 0.3F * s * Mth.sin(t * 0.6F)) * rear;
        hoof.xRot += 0.4F * rear;
        thigh.xRot -= 0.12F * rear;
    }

    /** Moves the pivot of a part around a sideways axis. */
    private static void hinge(ModelPart part, float hy, float hz, float a) {
        float y = part.y - hy;
        float z = part.z - hz;
        part.y = hy + y * Mth.cos(a) - z * Mth.sin(a);
        part.z = hz + y * Mth.sin(a) + z * Mth.cos(a);
    }

    protected static float grazing(float eatTime) {
        return eatTime > 0F ? AnimMath.smooth(Math.min(40F - eatTime, eatTime) / 7F) : 0F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
