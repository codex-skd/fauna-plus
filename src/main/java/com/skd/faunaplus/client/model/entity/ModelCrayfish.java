/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityCrayfish;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelCrayfish<T extends LivingEntity> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart lArm;
    private final ModelPart rArm;
    private final ModelPart lFinger;
    private final ModelPart rFinger;
    private final ModelPart lAntenna;
    private final ModelPart rAntenna;
    private final ModelPart lAntennaTip;
    private final ModelPart rAntennaTip;
    private final ModelPart lFeeler;
    private final ModelPart rFeeler;
    private final ModelPart lEye;
    private final ModelPart rEye;
    private final ModelPart[] lLeg = new ModelPart[4];
    private final ModelPart[] rLeg = new ModelPart[4];
    private final ModelPart[] tail = new ModelPart[6];
    private final ModelPart[][] swim = new ModelPart[6][2];
    private final ModelPart[] lFan = new ModelPart[2];
    private final ModelPart[] rFan = new ModelPart[2];

    public ModelCrayfish(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.lArm = body.getChild("lArm");
        this.lFinger = lArm.getChild("lHand").getChild("lFinger");
        this.rArm = body.getChild("rArm");
        this.rFinger = rArm.getChild("rHand").getChild("rFinger");
        this.lAntenna = body.getChild("lAntenna");
        this.lAntennaTip = lAntenna.getChild("lAntennaTip");
        this.rAntenna = body.getChild("rAntenna");
        this.rAntennaTip = rAntenna.getChild("rAntennaTip");
        this.lFeeler = body.getChild("lFeeler");
        this.rFeeler = body.getChild("rFeeler");
        this.lEye = body.getChild("lEye");
        this.rEye = body.getChild("rEye");
        for (int i = 0; i < 4; i++) {
            this.lLeg[i] = body.getChild("lLeg" + i);
            this.rLeg[i] = body.getChild("rLeg" + i);
        }
        this.tail[0] = body.getChild("tail0");
        for (int i = 0; i < 6; i++) {
            if (i > 0) {
                this.tail[i] = tail[i - 1].getChild("tail" + i);
            }
            this.swim[i][0] = tail[i].getChild("swim" + i + "1");
            this.swim[i][1] = tail[i].getChild("swim" + i + "m1");
        }
        ModelPart fan = tail[5].getChild("fan");
        for (int k = 0; k < 2; k++) {
            this.lFan[k] = fan.getChild("lFan" + k);
            this.rFan[k] = fan.getChild("rFan" + k);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.0F, -2.3F, -4.8F, 4.0F, 4.0F, 8.0F, new CubeDeformation(-0.1F, 0.1F, 0.2F))
                .texOffs(24, 0).addBox(-2.5F, -1.7F, -4.52F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.0F, 0.0F, -0.12F))
                .texOffs(16, 19).addBox(-1.5F, -2.9F, -3.2F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F, -0.1F, 0.2F))
                .texOffs(40, 54).addBox(-1.5F, -2.2F, -6.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.2F))
                .texOffs(56, 54).addBox(-0.5F, -2.55F, -7.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.15F, 0.1F))
                .texOffs(12, 58).addBox(-0.5F, -2.75F, -8.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.1F))
                .texOffs(24, 11).addBox(-1.5F, 1.25F, -4.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.1F, -0.15F, 0.0F)),
                PartPose.offset(0.0F, 20.1002F, 0.0F));
        body.addOrReplaceChild("lEye", CubeListBuilder.create()
                .texOffs(16, 58).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, 0.2F))
                .texOffs(20, 58).addBox(-0.5F, -0.55F, -1.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.15F, 0.05F)),
                PartPose.offsetAndRotation(1.3F, -1.9F, -6.0F, 0.0F, -0.5F, 0.0F));
        PartDefinition lAntenna = body.addOrReplaceChild("lAntenna", CubeListBuilder.create()
                .texOffs(0, 55).addBox(-0.5F, -0.5F, -1.8F, 1.0F, 1.0F, 2.0F)
                .texOffs(24, 26).addBox(-0.5F, -0.5F, -6.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.25F, -0.25F, -0.1F)),
                PartPose.offsetAndRotation(1.1F, -0.4F, -6.4F, 0.25F, -0.55F, 0.0F));
        lAntenna.addOrReplaceChild("lAntennaTip", CubeListBuilder.create()
                .texOffs(44, 11).addBox(-0.5F, -0.5F, -6.9F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.3F, -0.3F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.2F, -0.35F, -0.5F, 0.0F));
        body.addOrReplaceChild("lFeeler", CubeListBuilder.create()
                .texOffs(0, 33).addBox(-0.5F, -0.5F, -3.6F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.3F, -0.3F, -0.2F)),
                PartPose.offsetAndRotation(0.6F, -1.2F, -6.6F, 0.5F, -0.2F, 0.0F));
        PartDefinition lLeg0 = body.addOrReplaceChild("lLeg0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.0F, 0.9F, -2.8F, 0.0F, 0.45F, 0.0F));
        lLeg0.addOrReplaceChild("lLeg0Rod0", CubeListBuilder.create()
                .texOffs(58, 41).addBox(-0.5F, -3.85F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0808F));
        PartDefinition lShin0 = lLeg0.addOrReplaceChild("lShin0", CubeListBuilder.create(),
                PartPose.offset(3.0F, -1.6F, 0.0F));
        lShin0.addOrReplaceChild("lShin0Rod0", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-0.5F, -4.9759F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F, -0.0241F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.6972F));
        PartDefinition lLeg1 = body.addOrReplaceChild("lLeg1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.0F, 0.9F, -1.0F, 0.0F, 0.1F, 0.0F));
        lLeg1.addOrReplaceChild("lLeg1Rod0", CubeListBuilder.create()
                .texOffs(28, 42).addBox(-0.5F, -3.85F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0808F));
        PartDefinition lShin1 = lLeg1.addOrReplaceChild("lShin1", CubeListBuilder.create(),
                PartPose.offset(3.0F, -1.6F, 0.0F));
        lShin1.addOrReplaceChild("lShin1Rod0", CubeListBuilder.create()
                .texOffs(60, 6).addBox(-0.5F, -4.9759F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F, -0.0241F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.6972F));
        PartDefinition lLeg2 = body.addOrReplaceChild("lLeg2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.0F, 0.9F, 0.8F, 0.0F, -0.25F, 0.0F));
        lLeg2.addOrReplaceChild("lLeg2Rod0", CubeListBuilder.create()
                .texOffs(32, 42).addBox(-0.5F, -3.85F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0808F));
        PartDefinition lShin2 = lLeg2.addOrReplaceChild("lShin2", CubeListBuilder.create(),
                PartPose.offset(3.0F, -1.6F, 0.0F));
        lShin2.addOrReplaceChild("lShin2Rod0", CubeListBuilder.create()
                .texOffs(60, 12).addBox(-0.5F, -4.9759F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F, -0.0241F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.6972F));
        PartDefinition lLeg3 = body.addOrReplaceChild("lLeg3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.0F, 0.9F, 2.6F, 0.0F, -0.6F, 0.0F));
        lLeg3.addOrReplaceChild("lLeg3Rod0", CubeListBuilder.create()
                .texOffs(36, 42).addBox(-0.5F, -3.85F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0808F));
        PartDefinition lShin3 = lLeg3.addOrReplaceChild("lShin3", CubeListBuilder.create(),
                PartPose.offset(3.0F, -1.6F, 0.0F));
        lShin3.addOrReplaceChild("lShin3Rod0", CubeListBuilder.create()
                .texOffs(60, 18).addBox(-0.5F, -4.9759F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F, -0.0241F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.6972F));
        PartDefinition lArm = body.addOrReplaceChild("lArm", CubeListBuilder.create(),
                PartPose.offset(1.9F, 0.6F, -4.0F));
        lArm.addOrReplaceChild("lArmRod0", CubeListBuilder.create()
                .texOffs(50, 19).addBox(-1.0F, -4.8226F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F, -0.1774F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.9765F, 0.0F, 1.4056F));
        PartDefinition lHand = lArm.addOrReplaceChild("lHand", CubeListBuilder.create()
                .texOffs(34, 19).addBox(-1.5F, -1.0F, -4.2F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.2F, 0.1F, -0.2F))
                .texOffs(36, 26).addBox(-1.5F, -1.5F, -3.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, -0.1F, 0.1F))
                .texOffs(28, 32).addBox(-0.15F, -0.5F, -8.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.184F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(2.4F, -0.4F, -3.6F, 0.08F, 0.3F, 0.12F));
        lHand.addOrReplaceChild("lFinger", CubeListBuilder.create()
                .texOffs(10, 33).addBox(-0.5F, -0.5F, -3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.18F, 0.1F, 0.1F)),
                PartPose.offsetAndRotation(-0.952F, 0.0F, -3.8F, 0.0F, 0.22F, 0.0F));
        body.addOrReplaceChild("rEye", CubeListBuilder.create()
                .texOffs(24, 58).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, 0.2F))
                .texOffs(28, 58).addBox(-0.5F, -0.55F, -1.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.15F, 0.05F)),
                PartPose.offsetAndRotation(-1.3F, -1.9F, -6.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition rAntenna = body.addOrReplaceChild("rAntenna", CubeListBuilder.create()
                .texOffs(6, 55).addBox(-0.5F, -0.5F, -1.8F, 1.0F, 1.0F, 2.0F)
                .texOffs(48, 26).addBox(-0.5F, -0.5F, -6.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.25F, -0.25F, -0.1F)),
                PartPose.offsetAndRotation(-1.1F, -0.4F, -6.4F, 0.25F, 0.55F, 0.0F));
        rAntenna.addOrReplaceChild("rAntennaTip", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-0.5F, -0.5F, -6.9F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.3F, -0.3F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.2F, -0.35F, 0.5F, 0.0F));
        body.addOrReplaceChild("rFeeler", CubeListBuilder.create()
                .texOffs(52, 36).addBox(-0.5F, -0.5F, -3.6F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.3F, -0.3F, -0.2F)),
                PartPose.offsetAndRotation(-0.6F, -1.2F, -6.6F, 0.5F, 0.2F, 0.0F));
        PartDefinition rLeg0 = body.addOrReplaceChild("rLeg0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.0F, 0.9F, -2.8F, 0.0F, -0.45F, 0.0F));
        rLeg0.addOrReplaceChild("rLeg0Rod0", CubeListBuilder.create()
                .texOffs(40, 42).addBox(-0.5F, -3.85F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0808F));
        PartDefinition rShin0 = rLeg0.addOrReplaceChild("rShin0", CubeListBuilder.create(),
                PartPose.offset(-3.0F, -1.6F, 0.0F));
        rShin0.addOrReplaceChild("rShin0Rod0", CubeListBuilder.create()
                .texOffs(60, 24).addBox(-0.5F, -4.9759F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F, -0.0241F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.6972F));
        PartDefinition rLeg1 = body.addOrReplaceChild("rLeg1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.0F, 0.9F, -1.0F, 0.0F, -0.1F, 0.0F));
        rLeg1.addOrReplaceChild("rLeg1Rod0", CubeListBuilder.create()
                .texOffs(44, 42).addBox(-0.5F, -3.85F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0808F));
        PartDefinition rShin1 = rLeg1.addOrReplaceChild("rShin1", CubeListBuilder.create(),
                PartPose.offset(-3.0F, -1.6F, 0.0F));
        rShin1.addOrReplaceChild("rShin1Rod0", CubeListBuilder.create()
                .texOffs(12, 27).addBox(-0.5F, -4.9759F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F, -0.0241F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.6972F));
        PartDefinition rLeg2 = body.addOrReplaceChild("rLeg2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.0F, 0.9F, 0.8F, 0.0F, 0.25F, 0.0F));
        rLeg2.addOrReplaceChild("rLeg2Rod0", CubeListBuilder.create()
                .texOffs(0, 43).addBox(-0.5F, -3.85F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0808F));
        PartDefinition rShin2 = rLeg2.addOrReplaceChild("rShin2", CubeListBuilder.create(),
                PartPose.offset(-3.0F, -1.6F, 0.0F));
        rShin2.addOrReplaceChild("rShin2Rod0", CubeListBuilder.create()
                .texOffs(60, 30).addBox(-0.5F, -4.9759F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F, -0.0241F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.6972F));
        PartDefinition rLeg3 = body.addOrReplaceChild("rLeg3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.0F, 0.9F, 2.6F, 0.0F, 0.6F, 0.0F));
        rLeg3.addOrReplaceChild("rLeg3Rod0", CubeListBuilder.create()
                .texOffs(4, 43).addBox(-0.5F, -3.85F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0808F));
        PartDefinition rShin3 = rLeg3.addOrReplaceChild("rShin3", CubeListBuilder.create(),
                PartPose.offset(-3.0F, -1.6F, 0.0F));
        rShin3.addOrReplaceChild("rShin3Rod0", CubeListBuilder.create()
                .texOffs(24, 32).addBox(-0.5F, -4.9759F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F, -0.0241F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -2.6972F));
        PartDefinition rArm = body.addOrReplaceChild("rArm", CubeListBuilder.create(),
                PartPose.offset(-1.9F, 0.6F, -4.0F));
        rArm.addOrReplaceChild("rArmRod0", CubeListBuilder.create()
                .texOffs(16, 26).addBox(-1.0F, -4.8226F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F, -0.1774F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.9765F, 0.0F, -1.4056F));
        PartDefinition rHand = rArm.addOrReplaceChild("rHand", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-1.5F, -1.0F, -4.2F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.2F, 0.1F, -0.2F))
                .texOffs(0, 27).addBox(-1.5F, -1.5F, -3.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, -0.1F, 0.1F))
                .texOffs(40, 32).addBox(-1.85F, -0.5F, -8.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.184F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(-2.4F, -0.4F, -3.6F, 0.08F, -0.3F, -0.12F));
        rHand.addOrReplaceChild("rFinger", CubeListBuilder.create()
                .texOffs(28, 37).addBox(-0.5F, -0.5F, -3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.18F, 0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.952F, 0.0F, -3.8F, 0.0F, -0.22F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(38, 37).addBox(-1.5F, -1.6F, -0.2F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(8, 43).addBox(-2.0F, -1.0F, -0.15F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, 0.1F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 3.2F, -0.03F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("swim01", CubeListBuilder.create()
                .texOffs(16, 55).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(1.5F, 1.0F, 0.8F, 0.0F, 0.0F, -0.2F));
        tail0.addOrReplaceChild("swim0m1", CubeListBuilder.create()
                .texOffs(12, 55).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(-1.5F, 1.0F, 0.8F, 0.0F, 0.0F, 0.2F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-1.5F, -1.6F, -0.2F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.06F, 0.02F, 0.0F))
                .texOffs(48, 46).addBox(-2.0F, -1.0F, -0.15F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.06F, 0.1F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 1.75F, -0.048F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("swim11", CubeListBuilder.create()
                .texOffs(24, 55).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(1.36F, 1.0F, 0.8F, 0.0F, 0.0F, -0.2F));
        tail1.addOrReplaceChild("swim1m1", CubeListBuilder.create()
                .texOffs(20, 55).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(-1.36F, 1.0F, 0.8F, 0.0F, 0.0F, 0.2F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(10, 38).addBox(-1.5F, -1.6F, -0.2F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.08F, -0.06F, 0.0F))
                .texOffs(8, 47).addBox(-2.0F, -1.0F, -0.15F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.08F, 0.1F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 1.75F, -0.066F, 0.0F, 0.0F));
        tail2.addOrReplaceChild("swim21", CubeListBuilder.create()
                .texOffs(32, 55).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(1.22F, 1.0F, 0.8F, 0.0F, 0.0F, -0.2F));
        tail2.addOrReplaceChild("swim2m1", CubeListBuilder.create()
                .texOffs(28, 55).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(-1.22F, 1.0F, 0.8F, 0.0F, 0.0F, 0.2F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(48, 41).addBox(-1.5F, -1.6F, -0.2F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.22F, -0.14F, 0.0F))
                .texOffs(20, 47).addBox(-2.0F, -1.0F, -0.15F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.22F, 0.1F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 1.75F, -0.084F, 0.0F, 0.0F));
        tail3.addOrReplaceChild("swim31", CubeListBuilder.create()
                .texOffs(56, 57).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(1.08F, 1.0F, 0.8F, 0.0F, 0.0F, -0.2F));
        tail3.addOrReplaceChild("swim3m1", CubeListBuilder.create()
                .texOffs(36, 55).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(-1.08F, 1.0F, 0.8F, 0.0F, 0.0F, 0.2F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-1.0F, -1.6F, -0.2F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.14F, -0.22F, 0.0F))
                .texOffs(20, 51).addBox(-1.5F, -1.0F, -0.15F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.14F, 0.1F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 1.75F, -0.102F, 0.0F, 0.0F));
        tail4.addOrReplaceChild("swim41", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(0.94F, 1.0F, 0.8F, 0.0F, 0.0F, -0.2F));
        tail4.addOrReplaceChild("swim4m1", CubeListBuilder.create()
                .texOffs(60, 57).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(-0.94F, 1.0F, 0.8F, 0.0F, 0.0F, 0.2F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(48, 54).addBox(-1.0F, -1.12F, -0.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, 0.18F, 0.0F))
                .texOffs(30, 51).addBox(-1.5F, -1.0F, -0.15F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, 0.1F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 1.75F, -0.12F, 0.0F, 0.0F));
        tail5.addOrReplaceChild("swim51", CubeListBuilder.create()
                .texOffs(8, 58).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(0.8F, 1.0F, 0.8F, 0.0F, 0.0F, -0.2F));
        tail5.addOrReplaceChild("swim5m1", CubeListBuilder.create()
                .texOffs(4, 58).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(-0.8F, 1.0F, 0.8F, 0.0F, 0.0F, 0.2F));
        PartDefinition fan = tail5.addOrReplaceChild("fan", CubeListBuilder.create()
                .texOffs(32, 47).addBox(-1.0F, -0.45F, 0.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.04F, -0.15F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.6F, 0.1F, 0.0F, 0.0F));
        fan.addOrReplaceChild("lFan0", CubeListBuilder.create()
                .texOffs(42, 50).addBox(-1.0F, -0.5F, 0.15F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.25F, 0.15F)),
                PartPose.offsetAndRotation(0.9F, 0.1F, 0.1F, 0.0F, 0.4F, 0.0F));
        fan.addOrReplaceChild("lFan1", CubeListBuilder.create()
                .texOffs(52, 50).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(0.9F, 0.2F, 0.1F, 0.0F, 0.82F, 0.0F));
        fan.addOrReplaceChild("rFan0", CubeListBuilder.create()
                .texOffs(0, 51).addBox(-1.0F, -0.5F, 0.15F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.29F, 0.15F)),
                PartPose.offsetAndRotation(-0.9F, 0.1F, 0.1F, 0.0F, -0.4F, 0.0F));
        fan.addOrReplaceChild("rFan1", CubeListBuilder.create()
                .texOffs(10, 51).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(-0.9F, 0.2F, 0.1F, 0.0F, -0.82F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, float threat, float flick, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float go = AnimMath.smooth(amount * 5F);
        float p = swing * 1.6F;
        body.zRot += 0.03F * Mth.sin(2F * p) * go;
        body.xRot -= 0.14F * threat;
        body.y -= 0.5F * threat + 8.5F * flick;
        float snap = 0.6F + 0.4F * Mth.sin(t * 0.9F);
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart[] legs = side == 0 ? lLeg : rLeg;
            for (int i = 0; i < 4; i++) {
                float a = 2F * p - i * 1.5F + (s > 0F ? 0F : Mth.PI);
                legs[i].yRot += 0.28F * Mth.cos(a) * go;
                legs[i].zRot -= s * (0.3F * Math.max(0F, Mth.sin(a)) * go + 0.5F * flick);
            }
            ModelPart arm = side == 0 ? lArm : rArm;
            ModelPart finger = side == 0 ? lFinger : rFinger;
            ModelPart antenna = side == 0 ? lAntenna : rAntenna;
            ModelPart antennaTip = side == 0 ? lAntennaTip : rAntennaTip;
            ModelPart feeler = side == 0 ? lFeeler : rFeeler;
            ModelPart eye = side == 0 ? lEye : rEye;
            arm.xRot += -0.55F * threat + 0.3F * flick + 0.03F * Mth.sin(t * 0.09F + s);
            arm.yRot += 0.06F * Mth.sin(p + s) * go - s * (0.55F * threat - 0.4F * flick);
            finger.yRot += s * (0.35F * snap * threat + 0.12F * AnimMath.pulse(t, 130F, 40F + 25F * s, 9F));
            antenna.yRot += 0.3F * Mth.sin(t * 0.08F + s * 1.2F) + s * 0.5F * flick;
            antenna.xRot += 0.18F * Mth.sin(t * 0.16F + s);
            antennaTip.yRot += 0.25F * Mth.sin(t * 0.08F + s * 1.2F - 0.8F);
            feeler.xRot += 0.2F * Mth.sin(t * 0.4F + s);
            eye.yRot += 0.12F * Mth.sin(t * 0.08F - s);
        }
        for (int i = 0; i < 6; i++) {
            tail[i].xRot += -0.4F * flick + 0.05F * threat + 0.015F * Mth.sin(t * 0.1F - i * 0.5F);
            tail[i].yRot += 0.04F * Mth.sin(p - i * 0.5F) * go;
            for (int k = 0; k < 2; k++) {
                swim[i][k].xRot += 0.3F * Mth.sin(t * 0.35F - i * 0.9F);
            }
        }
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart[] fan = side == 0 ? lFan : rFan;
            for (int k = 0; k < 2; k++) {
                fan[k].yRot += s * 0.25F * flick;
            }
        }
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float threat = 0F;
        float flick = 0F;
        float partial = ageInTicks - entity.tickCount;
        if (entity instanceof EntityCrayfish) {
            EntityCrayfish crayfish = (EntityCrayfish) entity;
            threat = AnimMath.smooth(crayfish.getThreatAmount(partial));
            flick = entity.hurtTime > 0 ? Mth.sin(Mth.PI * Mth.clamp((entity.hurtTime - partial) / 10F, 0F, 1F)) : 0F;
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, threat, flick, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
