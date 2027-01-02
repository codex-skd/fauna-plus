/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityButterfly;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;

public class ModelButterfly<T extends Entity> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart thorax;
    private final ModelPart head;
    private final ModelPart lAntenna;
    private final ModelPart rAntenna;
    private final ModelPart tongue;
    private final ModelPart tongueTip;
    private final ModelPart abdomen;
    private final ModelPart lForeWing;
    private final ModelPart rForeWing;
    private final ModelPart lHindWing;
    private final ModelPart rHindWing;
    private final ModelPart[] lLeg = new ModelPart[3];
    private final ModelPart[] rLeg = new ModelPart[3];
    private final ModelPart[] lShin = new ModelPart[3];
    private final ModelPart[] rShin = new ModelPart[3];
    private double shiftX;
    private double shiftZ;

    public ModelButterfly(ModelPart root) {
        this.root = root;
        this.thorax = root.getChild("thorax");
        this.head = thorax.getChild("head");
        this.lAntenna = head.getChild("lAntenna");
        this.rAntenna = head.getChild("rAntenna");
        this.tongue = head.getChild("tongue");
        this.tongueTip = tongue.getChild("tongueTip");
        this.abdomen = thorax.getChild("abdomen");
        this.lForeWing = thorax.getChild("lForeWing");
        this.rForeWing = thorax.getChild("rForeWing");
        this.lHindWing = thorax.getChild("lHindWing");
        this.rHindWing = thorax.getChild("rHindWing");
        for (int i = 0; i < 3; i++) {
            this.lLeg[i] = thorax.getChild("lLeg" + i);
            this.rLeg[i] = thorax.getChild("rLeg" + i);
            this.lShin[i] = lLeg[i].getChild("lShin" + i);
            this.rShin[i] = rLeg[i].getChild("rShin" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition thorax = root.addOrReplaceChild("thorax", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5F, -1.5F, -2.8F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F, -0.2F, -0.2F))
                .texOffs(116, 0).addBox(-1.0F, -1.5F, -1.8F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, 0.1F, 0.2F)),
                PartPose.offset(0.0F, 19.309F, 0.0F));
        PartDefinition head = thorax.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(98, 7).addBox(-1.0F, -1.0F, -1.65F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, 0.0F, -0.05F))
                .texOffs(106, 7).addBox(-1.55F, -1.15F, -1.65F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F, -0.25F, -0.25F))
                .texOffs(72, 8).addBox(0.55F, -1.15F, -1.65F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F, -0.25F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -0.1F, -2.6F, 0.1F, 0.0F, 0.0F));
        head.addOrReplaceChild("lAntenna", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5F, -0.5F, -6.05F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.32F, -0.32F, 0.15F))
                .texOffs(122, 13).addBox(-0.5F, -0.5F, -7.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, 0.2F)),
                PartPose.offsetAndRotation(0.5F, -0.8F, -1.3F, 0.5F, -0.42F, 0.0F));
        head.addOrReplaceChild("rAntenna", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-0.5F, -0.5F, -6.05F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.32F, -0.32F, 0.15F))
                .texOffs(86, 14).addBox(-0.5F, -0.5F, -7.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, 0.2F)),
                PartPose.offsetAndRotation(-0.5F, -0.8F, -1.3F, 0.5F, 0.42F, 0.0F));
        PartDefinition tongue = head.addOrReplaceChild("tongue", CubeListBuilder.create()
                .texOffs(112, 7).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.25F, -0.3F)),
                PartPose.offsetAndRotation(0.0F, 0.8F, -1.5F, 0.2F, 0.0F, 0.0F));
        tongue.addOrReplaceChild("tongueTip", CubeListBuilder.create()
                .texOffs(78, 8).addBox(-0.5F, -0.25F, -0.525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.39F, -0.25F, -0.325F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, 0.0F, 1.2F, 0.0F, 0.0F));
        PartDefinition abdomen = thorax.addOrReplaceChild("abdomen", CubeListBuilder.create()
                .texOffs(116, 6).addBox(-1.0F, -0.9F, 0.2F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.9F, -0.06F, 0.0F, 0.0F));
        abdomen.addOrReplaceChild("abdomenTip", CubeListBuilder.create()
                .texOffs(88, 7).addBox(-1.0F, -0.9F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F))
                .texOffs(118, 13).addBox(-0.5F, -0.4F, 3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.2F, -0.08F, 0.0F, 0.0F));
        thorax.addOrReplaceChild("lForeWing", CubeListBuilder.create()
                .texOffs(0, 42).addBox(0.0F, -0.5F, -13.0F, 19.0F, 1.0F, 16.0F, new CubeDeformation(0.0F, -0.44F, 0.0F)),
                PartPose.offset(0.9F, -0.95F, -0.6F));
        thorax.addOrReplaceChild("rForeWing", CubeListBuilder.create()
                .texOffs(0, 59).addBox(-19.0F, -0.5F, -13.0F, 19.0F, 1.0F, 16.0F, new CubeDeformation(0.0F, -0.44F, 0.0F)),
                PartPose.offset(-0.9F, -0.95F, -0.6F));
        thorax.addOrReplaceChild("lHindWing", CubeListBuilder.create()
                .texOffs(0, 0).addBox(0.0F, -0.5F, -2.0F, 16.0F, 1.0F, 20.0F, new CubeDeformation(0.0F, -0.44F, 0.0F)),
                PartPose.offset(0.9F, 0.1F, 1.0F));
        thorax.addOrReplaceChild("rHindWing", CubeListBuilder.create()
                .texOffs(0, 21).addBox(-16.0F, -0.5F, -2.0F, 16.0F, 1.0F, 20.0F, new CubeDeformation(0.0F, -0.44F, 0.0F)),
                PartPose.offset(-0.9F, 0.1F, 1.0F));
        PartDefinition lLeg0 = thorax.addOrReplaceChild("lLeg0", CubeListBuilder.create()
                .texOffs(78, 11).addBox(-0.2F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(0.8F, 1.1F, -1.6F, 0.0F, 0.7F, 0.55F));
        lLeg0.addOrReplaceChild("lShin0", CubeListBuilder.create()
                .texOffs(122, 11).addBox(0.2F, -0.495F, -0.495F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.375F, -0.415F)),
                PartPose.offsetAndRotation(2.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.65F));
        PartDefinition rLeg0 = thorax.addOrReplaceChild("rLeg0", CubeListBuilder.create()
                .texOffs(114, 11).addBox(-2.8F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(-0.8F, 1.1F, -1.6F, 0.0F, -0.7F, -0.55F));
        rLeg0.addOrReplaceChild("rShin0", CubeListBuilder.create()
                .texOffs(100, 13).addBox(-2.2F, -0.495F, -0.495F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.375F, -0.415F)),
                PartPose.offsetAndRotation(-2.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.65F));
        PartDefinition lLeg1 = thorax.addOrReplaceChild("lLeg1", CubeListBuilder.create()
                .texOffs(98, 11).addBox(-0.2F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(0.8F, 1.1F, -0.4F, 0.0F, -0.05F, 0.55F));
        lLeg1.addOrReplaceChild("lShin1", CubeListBuilder.create()
                .texOffs(80, 13).addBox(0.2F, -0.495F, -0.515F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.375F, -0.395F)),
                PartPose.offsetAndRotation(2.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.65F));
        PartDefinition rLeg1 = thorax.addOrReplaceChild("rLeg1", CubeListBuilder.create()
                .texOffs(86, 12).addBox(-2.8F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(-0.8F, 1.1F, -0.4F, 0.0F, 0.05F, -0.55F));
        rLeg1.addOrReplaceChild("rShin1", CubeListBuilder.create()
                .texOffs(106, 13).addBox(-2.2F, -0.495F, -0.515F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.375F, -0.395F)),
                PartPose.offsetAndRotation(-2.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.65F));
        PartDefinition lLeg2 = thorax.addOrReplaceChild("lLeg2", CubeListBuilder.create()
                .texOffs(106, 11).addBox(-0.2F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(0.8F, 1.1F, 0.8F, 0.0F, -0.8F, 0.55F));
        lLeg2.addOrReplaceChild("lShin2", CubeListBuilder.create()
                .texOffs(94, 13).addBox(0.2F, -0.495F, -0.495F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.375F, -0.415F)),
                PartPose.offsetAndRotation(2.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.65F));
        PartDefinition rLeg2 = thorax.addOrReplaceChild("rLeg2", CubeListBuilder.create()
                .texOffs(72, 13).addBox(-2.8F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(-0.8F, 1.1F, 0.8F, 0.0F, 0.8F, -0.55F));
        rLeg2.addOrReplaceChild("rShin2", CubeListBuilder.create()
                .texOffs(112, 13).addBox(-2.2F, -0.495F, -0.495F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.375F, -0.415F)),
                PartPose.offsetAndRotation(-2.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.65F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    private void wings(float fore, float hind, float sweep, float hsweep) {
        lForeWing.yRot = sweep;
        lForeWing.zRot = -fore;
        rForeWing.yRot = -sweep;
        rForeWing.zRot = fore;
        lHindWing.yRot = hsweep;
        lHindWing.zRot = -hind;
        rHindWing.yRot = -hsweep;
        rHindWing.zRot = hind;
    }

    /** Legs hanging in flight. */
    private void trail() {
        for (int i = 0; i < 3; i++) {
            lLeg[i].zRot += 0.35F;
            rLeg[i].zRot -= 0.35F;
            lShin[i].zRot += 0.4F;
            rShin[i].zRot -= 0.4F;
        }
    }

    /** landed: 0 or 1. The turn and the shift of a butterfly on a wall go in the model, before this. */
    public void animate(float age, float landed, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        if (landed != 0F) { // wings held up, opened slowly now and then, tongue unrolled
            float k = Math.max(AnimMath.pulse(t, 90F, 30F, 24F), 0.8F * AnimMath.pulse(t, 230F, 190F, 40F));
            float o = 1.42F - 1.25F * k + 0.03F * Mth.sin(t * 0.3F);
            wings(o, o - 0.08F, 0.18F, -0.12F);
            head.xRot += 0.25F;
            tongue.xRot += 0.1F + 0.1F * Mth.sin(t * 0.4F);
            tongueTip.xRot = 0.2F;
        } else { // deep strokes; the hind wings follow and the body drops as the wings rise
            float w = t * 0.85F;
            float rest = 0.6F * AnimMath.pulse(t, 70F, 40F, 9F); // a short glide
            float a = (0.95F + 0.1F * Mth.sin(t * 0.07F)) * (1F - rest);
            wings(0.35F + a * Mth.sin(w), 0.3F + 0.9F * a * Mth.sin(w - 0.5F), 0.1F * Mth.cos(w), 0F);
            float y = Mth.sin(w + 0.3F) * (1F - rest);
            thorax.y += 1.5F * y - 2F;
            thorax.xRot += -0.18F - 0.12F * y;
            thorax.zRot += 0.16F * Mth.sin(t * 0.13F);
            abdomen.xRot -= 0.2F * y;
            tongueTip.xRot = 1.9F;
            trail();
        }
        lAntenna.xRot += 0.12F * Mth.sin(t * 0.21F + 1F);
        lAntenna.yRot += 0.1F * Mth.sin(t * 0.31F + 1F);
        rAntenna.xRot += 0.12F * Mth.sin(t * 0.21F - 1F);
        rAntenna.yRot += 0.1F * Mth.sin(t * 0.31F - 1F);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        shiftX = 0D;
        shiftZ = 0D;
        if (entity instanceof EntityButterfly butterfly) {
            float landed = butterfly.isLanded() ? 1F : 0F;
            animate(ageInTicks, landed, AnimMath.seed(butterfly));
            Direction side = Direction.from3DDataValue(butterfly.getLandedInteger());
            if (landed != 0F && side != Direction.DOWN) {
                thorax.xRot = rad(-90F);
                thorax.yRot = rad(side.toYRot());
                // An entity on a wall stays 0.14 blocks away from it, and the legs must touch.
                double scale = butterfly.getDimensions(Pose.STANDING).width();
                double reach = 0.14D / scale - 4.69D / 16D;
                shiftX = side.getStepX() * reach;
                shiftZ = -side.getStepZ() * reach;
            }
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        poseStack.pushPose();
        poseStack.translate(shiftX, 0D, shiftZ);
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        poseStack.popPose();
    }
}
