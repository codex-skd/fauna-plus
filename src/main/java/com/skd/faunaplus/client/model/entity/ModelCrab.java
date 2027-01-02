/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityCrab;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelCrab<T extends LivingEntity> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart lArm;
    private final ModelPart rArm;
    private final ModelPart lHand;
    private final ModelPart rHand;
    private final ModelPart lFinger;
    private final ModelPart rFinger;
    private final ModelPart lEye;
    private final ModelPart rEye;
    private final ModelPart[] lLeg = new ModelPart[4];
    private final ModelPart[] rLeg = new ModelPart[4];
    private final ModelPart[] lShin = new ModelPart[4];
    private final ModelPart[] rShin = new ModelPart[4];

    public ModelCrab(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.lEye = body.getChild("lEye");
        this.rEye = body.getChild("rEye");
        this.lArm = body.getChild("lArm");
        this.lHand = lArm.getChild("lHand");
        this.lFinger = lHand.getChild("lFinger");
        this.rArm = body.getChild("rArm");
        this.rHand = rArm.getChild("rHand");
        this.rFinger = rHand.getChild("rFinger");
        for (int i = 0; i < 4; i++) {
            this.lLeg[i] = body.getChild("lLeg" + i);
            this.lShin[i] = lLeg[i].getChild("lShin" + i);
            this.rLeg[i] = body.getChild("rLeg" + i);
            this.rShin[i] = rLeg[i].getChild("rShin" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-5.0F, -2.3F, -3.2F, 10.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, 0.1F, 0.0F))
                .texOffs(40, 7).addBox(-4.5F, -2.42F, -1.0F, 9.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F, 0.18F, 0.0F))
                .texOffs(0, 25).addBox(-3.5F, -2.3F, 1.6F, 7.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F, -0.1F, 0.0F))
                .texOffs(0, 20).addBox(-3.5F, -3.1F, -2.4F, 7.0F, 1.0F, 4.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(40, 13).addBox(-3.0F, 0.6F, -2.8F, 6.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, 0.0F, 0.0F))
                .texOffs(28, 33).addBox(4.6F, -2.2F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.2F))
                .texOffs(32, 33).addBox(-5.6F, -2.2F, -3.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.2F))
                .texOffs(24, 30).addBox(-1.5F, -0.6F, -4.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.2F, -0.1F)),
                PartPose.offset(0.0F, 19.8342F, 0.0F));
        body.addOrReplaceChild("lEye", CubeListBuilder.create()
                .texOffs(16, 30).addBox(-0.5F, -2.8F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.2F, -0.1F))
                .texOffs(58, 30).addBox(-0.5F, -4.55F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.25F, 0.2F)),
                PartPose.offsetAndRotation(1.7F, -2.0F, -3.1F, 0.2F, 0.0F, 0.14F));
        PartDefinition lLeg0 = body.addOrReplaceChild("lLeg0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.4F, -0.2F, -2.0F, 0.0F, 0.42F, 0.0F));
        lLeg0.addOrReplaceChild("lLeg0Rod0", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-0.5F, -4.7853F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.15F, -0.2147F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9162F));
        PartDefinition lShin0 = lLeg0.addOrReplaceChild("lShin0", CubeListBuilder.create(),
                PartPose.offset(3.388F, -2.6F, 0.0F));
        lShin0.addOrReplaceChild("lShin0Rod0", CubeListBuilder.create()
                .texOffs(30, 20).addBox(-0.5F, -3.8193F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.1807F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.4635F));
        lShin0.addOrReplaceChild("lShin0Rod1", CubeListBuilder.create()
                .texOffs(18, 25).addBox(-0.5F, -4.1839F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F, 0.1839F, -0.1F)),
                PartPose.offsetAndRotation(2.0944F, 2.6F, 0.0F, 0.0F, 0.0F, 2.9589F));
        PartDefinition lLeg1 = body.addOrReplaceChild("lLeg1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.4F, -0.2F, -0.3F, 0.0F, 0.1F, 0.0F));
        lLeg1.addOrReplaceChild("lLeg1Rod0", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-0.5F, -4.982F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.15F, -0.018F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9795F));
        PartDefinition lShin1 = lLeg1.addOrReplaceChild("lShin1", CubeListBuilder.create(),
                PartPose.offset(3.872F, -2.6F, 0.0F));
        lShin1.addOrReplaceChild("lShin1Rod0", CubeListBuilder.create()
                .texOffs(22, 25).addBox(-0.5F, -3.917F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.083F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3975F));
        lShin1.addOrReplaceChild("lShin1Rod1", CubeListBuilder.create()
                .texOffs(26, 25).addBox(-0.5F, -4.1941F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F, 0.1941F, -0.1F)),
                PartPose.offsetAndRotation(2.3936F, 2.6F, 0.0F, 0.0F, 0.0F, 2.9335F));
        PartDefinition lLeg2 = body.addOrReplaceChild("lLeg2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.4F, -0.2F, 1.4F, 0.0F, -0.24F, 0.0F));
        lLeg2.addOrReplaceChild("lLeg2Rod0", CubeListBuilder.create()
                .texOffs(16, 7).addBox(-0.5F, -4.932F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.15F, -0.068F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9647F));
        PartDefinition lShin2 = lLeg2.addOrReplaceChild("lShin2", CubeListBuilder.create(),
                PartPose.offset(3.751F, -2.6F, 0.0F));
        lShin2.addOrReplaceChild("lShin2Rod0", CubeListBuilder.create()
                .texOffs(30, 25).addBox(-0.5F, -3.8919F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.1081F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.4133F));
        lShin2.addOrReplaceChild("lShin2Rod1", CubeListBuilder.create()
                .texOffs(34, 25).addBox(-0.5F, -4.1914F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F, 0.1914F, -0.1F)),
                PartPose.offsetAndRotation(2.3188F, 2.6F, 0.0F, 0.0F, 0.0F, 2.9398F));
        PartDefinition lLeg3 = body.addOrReplaceChild("lLeg3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.4F, -0.2F, 3.1F, 0.0F, -0.6F, 0.0F));
        lLeg3.addOrReplaceChild("lLeg3Rod0", CubeListBuilder.create()
                .texOffs(50, 19).addBox(-0.5F, -4.1907F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.15F, 0.1907F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8801F));
        PartDefinition lShin3 = lLeg3.addOrReplaceChild("lShin3", CubeListBuilder.create(),
                PartPose.offset(3.146F, -2.6F, 0.0F));
        lShin3.addOrReplaceChild("lShin3Rod0", CubeListBuilder.create()
                .texOffs(38, 25).addBox(-0.5F, -3.7734F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.2266F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.4994F));
        lShin3.addOrReplaceChild("lShin3Rod1", CubeListBuilder.create()
                .texOffs(42, 25).addBox(-0.5F, -4.1792F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F, 0.1792F, -0.1F)),
                PartPose.offsetAndRotation(1.9448F, 2.6F, 0.0F, 0.0F, 0.0F, 2.9716F));
        PartDefinition lArm = body.addOrReplaceChild("lArm", CubeListBuilder.create(),
                PartPose.offset(3.8F, -0.2F, -3.0F));
        lArm.addOrReplaceChild("lArmRod0", CubeListBuilder.create()
                .texOffs(26, 14).addBox(-1.0F, -3.8263F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F, -0.1737F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5668F, 0.0F, 1.4289F));
        PartDefinition lHand = lArm.addOrReplaceChild("lHand", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.8F, -2.6F, -4.0F, 3.0F, 5.0F, 5.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F))
                .texOffs(34, 19).addBox(-1.3F, -2.1F, -5.6F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.1F, -0.1F, -0.2F))
                .texOffs(32, 0).addBox(-1.3F, 0.8F, -10.8F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, 0.2F, -0.2F))
                .texOffs(32, 30).addBox(-1.3F, 0.0F, -11.6F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, 0.1F, -0.2F)),
                PartPose.offsetAndRotation(2.8F, -0.4F, -1.8F, 0.1F, 0.9F, 0.0F));
        lHand.addOrReplaceChild("lFinger", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-1.0F, -0.6F, -5.5F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F, 0.2F, -0.1F))
                .texOffs(40, 30).addBox(-0.5F, -0.25F, -6.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, 0.15F, -0.2F)),
                PartPose.offsetAndRotation(-0.4F, -1.5F, -5.0F, -0.12F, 0.0F, 0.0F));
        body.addOrReplaceChild("rEye", CubeListBuilder.create()
                .texOffs(20, 30).addBox(-0.5F, -2.8F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.2F, -0.1F))
                .texOffs(24, 33).addBox(-0.5F, -4.55F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.25F, 0.2F)),
                PartPose.offsetAndRotation(-1.7F, -2.0F, -3.1F, 0.2F, 0.0F, -0.14F));
        PartDefinition rLeg0 = body.addOrReplaceChild("rLeg0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.4F, -0.2F, -2.0F, 0.0F, -0.42F, 0.0F));
        rLeg0.addOrReplaceChild("rLeg0Rod0", CubeListBuilder.create()
                .texOffs(22, 7).addBox(-0.5F, -4.7853F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.15F, -0.2147F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9162F));
        PartDefinition rShin0 = rLeg0.addOrReplaceChild("rShin0", CubeListBuilder.create(),
                PartPose.offset(-3.388F, -2.6F, 0.0F));
        rShin0.addOrReplaceChild("rShin0Rod0", CubeListBuilder.create()
                .texOffs(46, 25).addBox(-0.5F, -3.8193F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.1807F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4635F));
        rShin0.addOrReplaceChild("rShin0Rod1", CubeListBuilder.create()
                .texOffs(50, 25).addBox(-0.5F, -4.1839F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F, 0.1839F, -0.1F)),
                PartPose.offsetAndRotation(-2.0944F, 2.6F, 0.0F, 0.0F, 0.0F, -2.9589F));
        PartDefinition rLeg1 = body.addOrReplaceChild("rLeg1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.4F, -0.2F, -0.3F, 0.0F, -0.1F, 0.0F));
        rLeg1.addOrReplaceChild("rLeg1Rod0", CubeListBuilder.create()
                .texOffs(28, 7).addBox(-0.5F, -4.982F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.15F, -0.018F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9795F));
        PartDefinition rShin1 = rLeg1.addOrReplaceChild("rShin1", CubeListBuilder.create(),
                PartPose.offset(-3.872F, -2.6F, 0.0F));
        rShin1.addOrReplaceChild("rShin1Rod0", CubeListBuilder.create()
                .texOffs(54, 25).addBox(-0.5F, -3.917F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.083F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.3975F));
        rShin1.addOrReplaceChild("rShin1Rod1", CubeListBuilder.create()
                .texOffs(58, 25).addBox(-0.5F, -4.1941F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F, 0.1941F, -0.1F)),
                PartPose.offsetAndRotation(-2.3936F, 2.6F, 0.0F, 0.0F, 0.0F, -2.9335F));
        PartDefinition rLeg2 = body.addOrReplaceChild("rLeg2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.4F, -0.2F, 1.4F, 0.0F, 0.24F, 0.0F));
        rLeg2.addOrReplaceChild("rLeg2Rod0", CubeListBuilder.create()
                .texOffs(34, 7).addBox(-0.5F, -4.932F, -1.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.15F, -0.068F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9647F));
        PartDefinition rShin2 = rLeg2.addOrReplaceChild("rShin2", CubeListBuilder.create(),
                PartPose.offset(-3.751F, -2.6F, 0.0F));
        rShin2.addOrReplaceChild("rShin2Rod0", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-0.5F, -3.8919F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.1081F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4133F));
        rShin2.addOrReplaceChild("rShin2Rod1", CubeListBuilder.create()
                .texOffs(4, 30).addBox(-0.5F, -4.1914F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F, 0.1914F, -0.1F)),
                PartPose.offsetAndRotation(-2.3188F, 2.6F, 0.0F, 0.0F, 0.0F, -2.9398F));
        PartDefinition rLeg3 = body.addOrReplaceChild("rLeg3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.4F, -0.2F, 3.1F, 0.0F, 0.6F, 0.0F));
        rLeg3.addOrReplaceChild("rLeg3Rod0", CubeListBuilder.create()
                .texOffs(56, 19).addBox(-0.5F, -4.1907F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.15F, 0.1907F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8801F));
        PartDefinition rShin3 = rLeg3.addOrReplaceChild("rShin3", CubeListBuilder.create(),
                PartPose.offset(-3.146F, -2.6F, 0.0F));
        rShin3.addOrReplaceChild("rShin3Rod0", CubeListBuilder.create()
                .texOffs(8, 30).addBox(-0.5F, -3.7734F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.2266F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.4994F));
        rShin3.addOrReplaceChild("rShin3Rod1", CubeListBuilder.create()
                .texOffs(12, 30).addBox(-0.5F, -4.1792F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F, 0.1792F, -0.1F)),
                PartPose.offsetAndRotation(-1.9448F, 2.6F, 0.0F, 0.0F, 0.0F, -2.9716F));
        PartDefinition rArm = body.addOrReplaceChild("rArm", CubeListBuilder.create(),
                PartPose.offset(-3.8F, -0.2F, -3.0F));
        rArm.addOrReplaceChild("rArmRod0", CubeListBuilder.create()
                .texOffs(42, 19).addBox(-1.0F, -3.8263F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.15F, -0.1737F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5668F, 0.0F, -1.4289F));
        PartDefinition rHand = rArm.addOrReplaceChild("rHand", CubeListBuilder.create()
                .texOffs(22, 20).addBox(-0.5F, -1.0F, -2.6F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, -0.2F, 0.0F))
                .texOffs(52, 30).addBox(-0.5F, -0.2F, -4.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(-2.8F, -0.4F, -1.8F, 0.35F, -0.8F, 0.0F));
        rHand.addOrReplaceChild("rFinger", CubeListBuilder.create()
                .texOffs(46, 30).addBox(-0.5F, -0.6F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.2F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, -2.4F, -0.15F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** r: 0 resting in front of the mouth, 1 held high. */
    private void raiseClaw(boolean big, float r, float open) {
        // big = left claw
        ModelPart arm = big ? lArm : rArm;
        ModelPart hand = big ? lHand : rHand;
        ModelPart finger = big ? lFinger : rFinger;
        float s = big ? 1F : -1F;
        arm.zRot -= s * 0.5F * r;
        arm.xRot -= r;
        hand.yRot -= s * 0.5F * r;
        finger.xRot -= 0.5F * r * open;
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, int rave, float snip, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float beat = age / 2.5F; // shared by every crab, so they dance together
        float b = Mth.sin(beat);

        if (rave == 1) {
            // side to side, both claws waving overhead
            body.x += 3F * b;
            body.zRot += 0.12F * b;
            raiseClaw(true, 1F, Math.abs(b));
            raiseClaw(false, 1.2F, Math.abs(b));
            lArm.zRot += 0.35F * b;
            rArm.zRot += 0.35F * b;
            for (int i = 0; i < 4; i++) {
                lLeg[i].zRot -= 0.12F * b;
                lShin[i].zRot += 0.42F * b;
                rLeg[i].zRot -= 0.12F * b;
                rShin[i].zRot += 0.42F * b;
            }
        } else if (rave == 2) {
            // back and forth, throwing one claw at a time
            body.z += 2.6F * b;
            body.xRot += 0.1F * b;
            raiseClaw(true, 0.25F + 0.6F * Math.max(0F, b), 1F);
            raiseClaw(false, 0.25F + 0.9F * Math.max(0F, -b), 1F);
            for (int i = 0; i < 4; i++) {
                lLeg[i].yRot += 1F * 0.42F * b;
                rLeg[i].yRot += -1F * 0.42F * b;
            }
        } else if (rave == 3) {
            // push-ups with snapping claws
            float up = 0.5F + 0.5F * b;
            body.y += 1.2F - 3F * up;
            body.yRot += 0.3F * Mth.sin(beat / 2F);
            raiseClaw(true, 0.6F + 0.4F * up, 1F - up);
            raiseClaw(false, 0.7F + 0.5F * up, 1F - up);
            for (int i = 0; i < 4; i++) {
                lLeg[i].zRot += 1F * (0.5F * up - 0.2F);
                rLeg[i].zRot += -1F * (0.5F * up - 0.2F);
            }
        } else {
            // sideways: the body turns a quarter so that the crab travels along its own left side
            float go = AnimMath.smooth(amount * 9F);
            body.yRot += (Mth.PI / 2F) * go;
            float p = swing * 1.8F;
            body.y -= 0.3F * Math.abs(Mth.sin(p)) * go;
            body.zRot += 0.05F * Mth.sin(2F * p) * go;
            for (int i = 0; i < 4; i++) {
                float aL = p + Mth.PI * (i % 2);
                lShin[i].zRot -= 0.42F * Mth.cos(aL) * go;
                lLeg[i].zRot -= 1F * 0.34F * Math.max(0F, -Mth.sin(aL)) * go;
                float aR = p + Mth.PI * ((i + 1) % 2);
                rShin[i].zRot -= 0.42F * Mth.cos(aR) * go;
                rLeg[i].zRot -= -1F * 0.34F * Math.max(0F, -Mth.sin(aR)) * go;
            }
            float still = 1F - go;
            // courtship: two waves of the big claw, then the small one picks food from the sand
            float wave = Math.max(AnimMath.pulse(t, 150F, 22F, 13F), AnimMath.pulse(t, 150F, 46F, 13F)) * still;
            raiseClaw(true, wave, 1F);
            body.xRot -= 0.1F * wave;
            float eat = AnimMath.smooth(AnimMath.pulse(t, 150F, 105F, 32F) * 2F) * still;
            rArm.xRot += (0.12F + 0.22F * Mth.sin(t * 0.5F)) * eat;
            rHand.xRot += 0.3F * Mth.sin(t * 0.5F) * eat;
            rFinger.xRot -= 0.3F * Math.max(0F, Mth.sin(t * 0.5F + 1F)) * eat;
            body.y += 0.12F * Mth.sin(t * 0.1F) * still;
        }
        if (snip > 0F) {
            // threat: both claws forward, three quick snaps
            float s = AnimMath.smooth(Math.min(snip, 20F - snip) / 4F);
            float c = Math.abs(Mth.sin(snip * 0.47F)) * s;
            snapClaw(lArm, lFinger, s, c, snip);
            snapClaw(rArm, rFinger, s, c, snip);
        }
        float look = Math.max(-1F, Math.min(1F, yaw / 60F));
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart eye = side == 0 ? lEye : rEye;
            eye.zRot += 0.1F * Mth.sin(t * 0.11F + s) + 0.25F * look;
            eye.xRot += 0.1F * Mth.sin(t * 0.07F + 2F * s);
        }
    }

    private static void snapClaw(ModelPart arm, ModelPart finger, float s, float c, float snip) {
        arm.z -= 1.1F * c;
        finger.xRot -= 0.5F * (1F - Math.abs(Mth.sin(snip * 0.47F))) * s;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        int rave = 0;
        float snip = 0F;
        float age = ageInTicks;
        float partial = ageInTicks - entity.tickCount;
        if (entity instanceof EntityCrab) {
            EntityCrab crab = (EntityCrab) entity;
            rave = crab.getIsCrabRave();
            snip = crab.snipTime > 0 ? Math.max(0F, crab.snipTime - partial) : 0F;
            if (rave != 0) {
                age = (entity.level().getGameTime() % 100000L) + partial;
            }
        }
        animate(limbSwing, limbSwingAmount, age, netHeadYaw, headPitch, rave, snip, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
