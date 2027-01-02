/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public abstract class ModelFurredBase<T extends LivingEntity> extends ModelBAP<T> {

    protected enum Family { BEAR, BADGER, SQUIRREL, DOG }

    // tempo: beats per step; gain: how soon the stride opens; amp: its width; at, over: where it starts to run; leap: height of the bounds;
    // sole: walks on flat feet; drop: neck, upper neck and head with the nose on the ground; k: size
    protected record Gait(Family family, float tempo, float gain, float amp, float at, float over, float leap,
                          boolean sole, float dropNeck, float dropUpper, float dropHead, float k) {
    }

    private final Gait gait;
    private final ModelPart root;
    private final ModelPart animal;
    private final ModelPart body;
    private final ModelPart rump;
    private final ModelPart tail;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart tail4;
    private final ModelPart tail5;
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

    protected ModelFurredBase(ModelPart root, Gait gait) {
        this.gait = gait;
        this.root = root;
        this.animal = root.getChild("animal");
        this.body = animal.getChild("body");
        ModelPart loin = body.getChild("loin");
        this.rump = loin.getChild("rump");
        this.tail = rump.getChild("tail");
        this.tail2 = optional(tail, "tail2");
        this.tail3 = optional(tail2, "tail3");
        this.tail4 = optional(tail3, "tail4");
        this.tail5 = optional(tail4, "tail5");
        this.neck = body.getChild("neck");
        this.neckUpper = neck.getChild("neckUpper");
        this.head = neckUpper.getChild("head");
        this.jaw = head.getChild("jaw");
        this.lEar = head.getChild("lEar");
        this.rEar = head.getChild("rEar");
        this.lLid = head.getChild("lLid");
        this.rLid = head.getChild("rLid");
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
        return parent != null && parent.hasChild(name) ? parent.getChild(name) : null;
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, float graze, float rear, float climb,
                        float sit, float tailRot, float tame, float snarl, float attack, float dig, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float p = swing * 0.666F * gait.tempo();
        float free = (1F - rear) * (1F - sit);
        float gallop = AnimMath.smooth((amount - gait.at()) / gait.over()) * free;
        float walk = Math.min(1F, amount * gait.gain()) * (1F - gallop) * free;
        float still = (1F - Math.min(1F, amount * 4F)) * (1F - rear) * (1F - climb);
        float calm = still * (1F - sit) * (1F - snarl);

        // walk in four beats
        walkLeg(lArm, lForeLeg, lHoof, null, p - Mth.PI / 2F, 1F, walk);
        walkLeg(lThigh, lCannon, lHindHoof, lShin, p, -0.3F, walk);
        walkLeg(rArm, rForeLeg, rHoof, null, p + Mth.PI - Mth.PI / 2F, 1F, walk);
        walkLeg(rThigh, rCannon, rHindHoof, rShin, p + Mth.PI, -0.3F, walk);
        if (gait.sole()) {
            animal.y -= 0.35F * walk + 0.6F * gallop;
        }
        neck.xRot += 0.05F * Mth.cos(2F * p) * walk;
        head.xRot -= 0.04F * Mth.cos(2F * p) * walk;
        body.zRot += (gait.sole() ? 0.05F : 0.02F) * Mth.sin(p) * walk; // heavy walkers roll
        rump.yRot += 0.05F * Mth.sin(p) * walk;

        // gallop: bounds with a flexing spine
        animal.y -= gait.leap() * Math.max(0F, Mth.sin(p)) * gallop;
        body.xRot += 0.08F * Mth.cos(p) * gallop;
        rump.xRot -= 0.14F * Mth.sin(p) * gallop;
        gallopLeg(lArm, lForeLeg, lHoof, lThigh, lShin, lCannon, p, gallop);
        gallopLeg(rArm, rForeLeg, rHoof, rThigh, rShin, rCannon, p + 0.5F, gallop);
        neck.xRot += (0.16F - 0.1F * Mth.cos(p)) * gallop;
        head.xRot += (-0.14F + 0.06F * Mth.cos(p)) * gallop;
        float tailLift = switch (gait.family()) {
            case BEAR -> 0.2F;
            case BADGER -> 0.4F;
            case SQUIRREL -> -0.5F;
            case DOG -> 0.6F;
        };
        tail.xRot += tailLift * gallop;
        if (gait.sole()) { // the soles land flat: each foot undoes the turn of its leg
            lHoof.xRot -= (offRest(lArm) + offRest(lForeLeg)) * (walk + gallop);
            lHindHoof.xRot -= (offRest(lThigh) + offRest(lShin) + offRest(lCannon)) * (walk + gallop);
            rHoof.xRot -= (offRest(rArm) + offRest(rForeLeg)) * (walk + gallop);
            rHindHoof.xRot -= (offRest(rThigh) + offRest(rShin) + offRest(rCannon)) * (walk + gallop);
        }

        // nose on the ground: feeding, or sniffing about from time to time
        boolean sniffer = gait.family() == Family.BEAR || gait.family() == Family.DOG;
        float sniff = AnimMath.pulse(t, 520F, 260F, 60F) * calm * (sniffer ? 1F : 0F);
        float g = Math.max(graze, sniff);
        neck.xRot += gait.dropNeck() * g;
        neckUpper.xRot += gait.dropUpper() * g;
        head.xRot += (gait.dropHead() + 0.05F * Mth.sin(t * 0.4F)) * g;
        neck.yRot += 0.22F * Mth.sin(t * 0.1F) * g;
        jaw.xRot += 0.16F * Math.max(0F, Mth.sin(t * 0.5F)) * graze;

        // bears: the trunk turns around the hips, the paws strike in turn and the mouth opens
        if (rear > 0F) {
            float a = -1.16F * rear;
            float hy = lThigh.y;
            float hz = lThigh.z;
            hinge(body, hy, hz, a);
            hinge(lArm, hy, hz, a);
            hinge(rArm, hy, hz, a);
            body.xRot += a;
            rump.xRot += 0.2F * rear;
            lArm.xRot -= (0.75F + 0.3F * Mth.sin(t * 0.45F)) * rear;
            lArm.zRot -= 0.25F * rear;
            lForeLeg.xRot -= 0.55F * rear;
            lHoof.xRot += 0.5F * rear;
            rArm.xRot -= (0.75F - 0.3F * Mth.sin(t * 0.45F)) * rear;
            rArm.zRot += 0.25F * rear;
            rForeLeg.xRot -= 0.55F * rear;
            rHoof.xRot += 0.5F * rear;
            neck.xRot += 0.3F * rear;
            head.xRot += 0.62F * rear;
            jaw.xRot += (0.55F + 0.06F * Mth.sin(t * 0.9F)) * rear;
        }

        // badger: both forepaws throw earth backwards
        if (gait.family() == Family.BADGER) {
            float e = Math.max(dig, AnimMath.pulse(t, 700F, 350F, 50F) * calm);
            lArm.xRot += (-0.5F + 0.7F * Mth.sin(t * 0.9F)) * e;
            lForeLeg.xRot -= 0.3F * Math.max(0F, Mth.cos(t * 0.9F)) * e;
            rArm.xRot += (-0.5F + 0.7F * Mth.sin(t * 0.9F + Mth.PI)) * e;
            rForeLeg.xRot -= 0.3F * Math.max(0F, Mth.cos(t * 0.9F + Mth.PI)) * e;
            body.xRot += 0.12F * e;
            head.xRot += 0.2F * e;
            rump.yRot += 0.09F * Mth.sin(t * 0.9F) * e;
            tail.xRot += 0.3F * e;
        }

        // squirrel: sits up to gnaw; flat against the trunk when it climbs
        if (gait.family() == Family.SQUIRREL) {
            float e = AnimMath.pulse(t, 340F, 170F, 90F) * calm;
            float a = -0.95F * e;
            float y = body.y;
            float z = body.z;
            hinge(lArm, y, z, a);
            lArm.y -= 2.6F * e;
            lArm.z += 2.6F * e;
            lArm.xRot -= (1.05F - 0.06F * Mth.sin(t * 1.3F)) * e;
            lArm.yRot += 0.3F * e;
            lArm.zRot += 0.3F * e;
            lForeLeg.xRot -= 0.75F * e;
            hinge(rArm, y, z, a);
            rArm.y -= 2.6F * e;
            rArm.z += 2.6F * e;
            rArm.xRot -= (1.05F - 0.06F * Mth.sin(t * 1.3F)) * e;
            rArm.yRot -= 0.3F * e;
            rArm.zRot -= 0.3F * e;
            rForeLeg.xRot -= 0.75F * e;
            body.y -= 2.6F * e;
            body.z += 2.6F * e;
            body.xRot += a;
            neck.xRot += 0.55F * e;
            head.xRot += 0.3F * e;
            jaw.xRot += 0.16F * Math.max(0F, Mth.sin(t * 1.6F)) * e;
            tail.xRot += (0.9F - 0.1F * Mth.sin(t * 0.2F)) * e;
            // the tail ripples and flicks
            float ripple = Mth.sin(t * 0.14F) + 2F * Mth.sin(t * 0.9F) * AnimMath.pulse(t, 130F, 40F, 14F);
            if (tail3 != null) {
                tail3.xRot += 0.1F * ripple * (1F - 0.6F * gallop) - 0.1F * Mth.sin(p) * gallop;
            }
            if (tail4 != null) {
                tail4.xRot += 0.16F * ripple * (1F - 0.6F * gallop) - 0.16F * Mth.sin(p) * gallop;
            }
            if (tail5 != null) {
                tail5.xRot += 0.22F * ripple * (1F - 0.6F * gallop) - 0.22F * Mth.sin(p) * gallop;
            }
            animal.xRot -= Mth.PI / 2F * climb;
            animal.y += 15F * climb;
            animal.z += 14F * climb;
            head.xRot -= 0.5F * climb;
            tail.xRot -= 0.9F * climb;
        }

        // coyote and wolf
        float howl = 0F;
        if (gait.family() == Family.DOG) {
            if (sit > 0F) { // the trunk turns around the shoulders and the hind legs fold
                float a = -0.7F * sit;
                float hy = lArm.y;
                float hz = lArm.z;
                hinge(body, hy, hz, a);
                hinge(lThigh, hy, hz, a);
                hinge(rThigh, hy, hz, a);
                body.xRot += a;
                rump.xRot -= 0.1F * sit;
                lThigh.y += 0.1F * gait.k() * sit;
                lThigh.xRot -= 1.3F * sit;
                lThigh.yRot -= 0.22F * sit;
                lShin.xRot += 1.75F * sit;
                lCannon.xRot -= 1.95F * sit;
                lHindHoof.xRot += 1.5F * sit;
                rThigh.y += 0.1F * gait.k() * sit;
                rThigh.xRot -= 1.3F * sit;
                rThigh.yRot += 0.22F * sit;
                rShin.xRot += 1.75F * sit;
                rCannon.xRot -= 1.95F * sit;
                rHindHoof.xRot += 1.5F * sit;
                neck.xRot += 0.3F * sit;
                head.xRot += 0.4F * sit;
                tail.xRot += 1.5F * sit;
            }
            tail.xRot += tailRot * (1F - sit) * (1F - gallop);
            float wag = tame * (0.55F * Mth.sin(t * 0.55F) * AnimMath.pulse(t, 260F, 130F, 90F) * (1F - Math.min(1F, amount * 4F))
                    + 0.5F * Mth.cos(p) * Math.min(1F, amount));
            tail.yRot += wag;
            if (tail2 != null) {
                tail2.yRot += 0.5F * wag;
            }
            if (tail3 != null) {
                tail3.xRot += 0.08F * Mth.sin(t * 0.1F);
            }
            rump.yRot += 0.08F * wag;

            howl = AnimMath.pulse(t, 2400F, 1200F, 55F) * still * (1F - snarl);
            neck.xRot -= 0.3F * howl;
            neckUpper.xRot -= 0.25F * howl;
            head.xRot -= 0.72F * howl;
            jaw.xRot += (0.34F + 0.05F * Mth.sin(t * 0.5F)) * howl;

            // snarl: head low, ears back, teeth out; the bite throws the body forwards
            float bite = Mth.sin(Mth.PI * AnimMath.clamp01(attack));
            bite *= bite;
            neck.xRot += 0.3F * snarl - 0.2F * bite;
            head.xRot -= 0.2F * snarl + 0.1F * bite;
            float lunge = Mth.sin(2F * Mth.PI * AnimMath.clamp01(attack));
            lunge *= lunge;
            jaw.xRot += (0.26F + 0.04F * Mth.sin(t * 0.8F)) * snarl * (1F - bite) + 0.5F * lunge;
            animal.z -= 2.5F * gait.k() * bite;
            body.xRot += 0.06F * snarl - 0.1F * bite;
            lEar.xRot -= 0.5F * Math.max(snarl, 0.8F * howl);
            lEar.yRot += 0.4F * snarl;
            rEar.xRot -= 0.5F * Math.max(snarl, 0.8F * howl);
            rEar.yRot -= 0.4F * snarl;
        }

        // looking around, shared between neck and head
        float see = (1F - 0.8F * g) * (1F - howl) * (1F - 0.5F * climb);
        neckUpper.yRot += yaw * Mth.DEG_TO_RAD * 0.35F * see;
        head.yRot += yaw * Mth.DEG_TO_RAD * 0.5F * see;
        head.xRot += pitch * Mth.DEG_TO_RAD * 0.8F * see;

        // small life: breath, ears one at a time, tail, blinking
        neck.xRot += 0.02F * Mth.sin(t * 0.09F);
        lEar.yRot += 0.5F * AnimMath.pulse(t, 97F, 20F, 5F) - 0.3F * AnimMath.pulse(t, 97F, 60F, 14F);
        rEar.yRot -= 0.5F * AnimMath.pulse(t, 113F, 44F, 5F) - 0.3F * AnimMath.pulse(t, 113F, 90F, 14F);
        if (gait.family() != Family.DOG) {
            tail.yRot += 0.3F * Mth.sin(t * 0.8F) * AnimMath.pulse(t, 150F, 30F, 20F);
        }
        float shut = AnimMath.pulse(t, 71F, 35F, 3F);
        lLid.x += 0.42F * shut;
        rLid.x -= 0.42F * shut;
        if (gait.family() == Family.BEAR || gait.family() == Family.DOG) {
            lLid.z -= 0.42F * shut;
            rLid.z -= 0.42F * shut;
        }
        body.y += 0.12F * Mth.sin(t * 0.09F) * still;
    }

    private static float offRest(ModelPart part) {
        return part.xRot - part.getInitialPose().xRot;
    }

    private void walkLeg(ModelPart leg, ModelPart lower, ModelPart foot, ModelPart shin, float a, float bend, float walk) {
        float fold = Math.max(0F, -Mth.sin(a)) * walk;
        leg.xRot -= gait.amp() * Mth.cos(a) * walk;
        lower.xRot += bend * fold;
        foot.xRot += (gait.sole() ? 0.1F : 0.4F) * fold;
        if (shin != null) {
            shin.xRot += 0.5F * fold;
        }
    }

    private static void gallopLeg(ModelPart arm, ModelPart foreLeg, ModelPart hoof, ModelPart thigh, ModelPart shin,
                                  ModelPart cannon, float a, float gallop) {
        arm.xRot -= 0.8F * Mth.sin(a) * gallop;
        foreLeg.xRot += 0.9F * Math.max(0F, Mth.cos(a)) * gallop;
        hoof.xRot += 0.4F * Math.max(0F, Mth.cos(a)) * gallop;
        thigh.xRot += 0.75F * Mth.sin(a) * gallop;
        shin.xRot += 0.45F * Math.max(0F, -Mth.cos(a)) * gallop;
        cannon.xRot += 0.45F * (Math.max(0F, Mth.sin(a)) - Math.max(0F, -Mth.cos(a))) * gallop;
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
