/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityTarantula;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelTarantula<T extends LivingEntity> extends ModelBAP<T> {

    private static final float REAR_Y = 1.08F;
    private static final float REAR_HOLD2 = -0.184F;
    private static final float REAR_HOLD3 = -0.5F;

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart abdomen;
    private final ModelPart lJaw;
    private final ModelPart rJaw;
    private final ModelPart lFang;
    private final ModelPart rFang;
    private final ModelPart lPalp;
    private final ModelPart rPalp;
    private final ModelPart lPalpKnee;
    private final ModelPart rPalpKnee;
    private final ModelPart lSpinneret;
    private final ModelPart rSpinneret;
    private final ModelPart[] lLeg = new ModelPart[4];
    private final ModelPart[] rLeg = new ModelPart[4];
    private final ModelPart[] lFemur = new ModelPart[4];
    private final ModelPart[] rFemur = new ModelPart[4];
    private final ModelPart[] lKnee = new ModelPart[4];
    private final ModelPart[] rKnee = new ModelPart[4];
    private final ModelPart[] lShin = new ModelPart[4];
    private final ModelPart[] rShin = new ModelPart[4];

    public ModelTarantula(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = body.getChild("head");
        this.abdomen = body.getChild("abdomen");
        this.lJaw = head.getChild("lJaw");
        this.lFang = lJaw.getChild("lFang");
        this.rJaw = head.getChild("rJaw");
        this.rFang = rJaw.getChild("rFang");
        this.lPalp = head.getChild("lPalp");
        this.lPalpKnee = lPalp.getChild("lPalpKnee");
        this.rPalp = head.getChild("rPalp");
        this.rPalpKnee = rPalp.getChild("rPalpKnee");
        this.lSpinneret = abdomen.getChild("lSpinneret");
        this.rSpinneret = abdomen.getChild("rSpinneret");
        for (int i = 0; i < 4; i++) {
            this.lLeg[i] = body.getChild("lLeg" + i);
            this.lFemur[i] = lLeg[i].getChild("lFemur" + i);
            this.lKnee[i] = lFemur[i].getChild("lKnee" + i);
            this.lShin[i] = lKnee[i].getChild("lShin" + i);
            this.rLeg[i] = body.getChild("rLeg" + i);
            this.rFemur[i] = rLeg[i].getChild("rFemur" + i);
            this.rKnee[i] = rFemur[i].getChild("rKnee" + i);
            this.rShin[i] = rKnee[i].getChild("rShin" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-3.5F, -1.5F, -7.2F, 7.0F, 3.0F, 8.0F, new CubeDeformation(-0.1F, 0.1F, -0.2F))
                .texOffs(0, 0).addBox(-2.5F, -2.1F, -7.7F, 5.0F, 4.0F, 9.0F, new CubeDeformation(0.1F, 0.0F, -0.1F))
                .texOffs(32, 35).addBox(-1.5F, -2.6F, -4.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.1F, 0.0F)),
                PartPose.offset(0.0F, 16.4F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(108, 7).addBox(-2.0F, -2.15F, -1.3F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F, -0.05F, 0.0F))
                .texOffs(20, 50).addBox(-1.0F, -2.8F, -1.25F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F, 0.0F, -0.25F))
                .texOffs(124, 52).addBox(-0.05F, -2.825F, -1.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.225F, -0.225F, -0.4F))
                .texOffs(26, 53).addBox(-0.95F, -2.825F, -1.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.225F, -0.225F, -0.4F))
                .texOffs(30, 53).addBox(0.35F, -2.225F, -1.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.325F, -0.325F, -0.4F))
                .texOffs(34, 53).addBox(-1.35F, -2.225F, -1.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.325F, -0.325F, -0.4F))
                .texOffs(38, 53).addBox(-0.25F, -2.275F, -1.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.325F, -0.325F, -0.4F))
                .texOffs(42, 53).addBox(-0.75F, -2.275F, -1.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.325F, -0.325F, -0.4F)),
                PartPose.offset(0.0F, -0.3F, -6.8F));
        PartDefinition lJaw = head.addOrReplaceChild("lJaw", CubeListBuilder.create()
                .texOffs(10, 13).addBox(-1.0F, -0.85F, -2.85F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.05F, 0.15F, 0.05F))
                .texOffs(54, 47).addBox(-1.0F, 0.1F, -3.35F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.05F)),
                PartPose.offsetAndRotation(1.15F, -0.2F, -1.0F, 0.15F, 0.0F, 0.0F));
        lJaw.addOrReplaceChild("lFang", CubeListBuilder.create()
                .texOffs(86, 50).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.15F, -0.15F))
                .texOffs(46, 53).addBox(-0.5F, 1.4F, -0.395F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F, -0.1F, -0.295F)),
                PartPose.offsetAndRotation(0.0F, 1.0F, -2.4F, 1.15F, 0.0F, 0.0F));
        PartDefinition lPalp = head.addOrReplaceChild("lPalp", CubeListBuilder.create()
                .texOffs(0, 36).addBox(0.2F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.25F)),
                PartPose.offsetAndRotation(2.5F, 0.3F, -0.6F, 0.0F, 1.12F, -0.35F));
        PartDefinition lPalpKnee = lPalp.addOrReplaceChild("lPalpKnee", CubeListBuilder.create()
                .texOffs(44, 43).addBox(-0.3F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.2F, -0.2F))
                .texOffs(10, 53).addBox(1.4F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8F));
        lPalpKnee.addOrReplaceChild("lPalpTip", CubeListBuilder.create()
                .texOffs(104, 39).addBox(-0.1F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, -0.25F, -0.25F)),
                PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F));
        PartDefinition rJaw = head.addOrReplaceChild("rJaw", CubeListBuilder.create()
                .texOffs(100, 22).addBox(-1.0F, -0.85F, -2.85F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.05F, 0.15F, 0.05F))
                .texOffs(34, 50).addBox(-1.0F, 0.1F, -3.35F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.05F)),
                PartPose.offsetAndRotation(-1.15F, -0.2F, -1.0F, 0.15F, 0.0F, 0.0F));
        rJaw.addOrReplaceChild("rFang", CubeListBuilder.create()
                .texOffs(90, 50).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.15F, -0.15F))
                .texOffs(4, 55).addBox(-0.5F, 1.4F, -0.395F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F, -0.1F, -0.295F)),
                PartPose.offsetAndRotation(0.0F, 1.0F, -2.4F, 1.15F, 0.0F, 0.0F));
        PartDefinition rPalp = head.addOrReplaceChild("rPalp", CubeListBuilder.create()
                .texOffs(92, 38).addBox(-4.2F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.25F)),
                PartPose.offsetAndRotation(-2.5F, 0.3F, -0.6F, 0.0F, -1.12F, 0.35F));
        PartDefinition rPalpKnee = rPalp.addOrReplaceChild("rPalpKnee", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-1.7F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.2F, -0.2F))
                .texOffs(18, 53).addBox(-4.4F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8F));
        rPalpKnee.addOrReplaceChild("rPalpTip", CubeListBuilder.create()
                .texOffs(74, 42).addBox(-2.9F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, -0.25F, -0.25F)),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.75F));
        PartDefinition abdomen = body.addOrReplaceChild("abdomen", CubeListBuilder.create()
                .texOffs(84, 42).addBox(-1.0F, -0.9F, -0.8F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.16F, 0.0F, -0.2F))
                .texOffs(118, 0).addBox(-1.0F, -3.3F, 0.4F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.0F))
                .texOffs(68, 34).addBox(-2.5F, -1.8F, 0.4F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, -0.04F))
                .texOffs(28, 0).addBox(-2.5F, -4.8F, 2.2F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.0F, 0.0F, 0.2F))
                .texOffs(80, 0).addBox(-4.0F, -3.3F, 2.2F, 8.0F, 4.0F, 6.0F, new CubeDeformation(0.0F, 0.0F, 0.16F))
                .texOffs(108, 0).addBox(-1.5F, -3.6F, 8.1F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.1F, 0.2F, 0.1F))
                .texOffs(36, 31).addBox(-3.0F, -2.1F, 8.1F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, 0.2F, 0.06F))
                .texOffs(124, 35).addBox(-0.5F, -2.3F, 9.9F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.2F, 0.1F))
                .texOffs(118, 50).addBox(-2.0F, -1.3F, 9.9F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.3F, 0.06F)),
                PartPose.offsetAndRotation(0.0F, -0.5F, 1.4F, 0.1F, 0.0F, 0.0F));
        abdomen.addOrReplaceChild("bristle0", CubeListBuilder.create()
                .texOffs(46, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(-2.4F, -4.36F, 3.0F, -0.75F, 0.0F, -0.288F));
        abdomen.addOrReplaceChild("bristle1", CubeListBuilder.create()
                .texOffs(50, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, -4.6F, 2.4F, -0.75F, 0.0F, 0.0F));
        abdomen.addOrReplaceChild("bristle2", CubeListBuilder.create()
                .texOffs(54, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(2.4F, -4.36F, 3.4F, -0.75F, 0.0F, 0.288F));
        abdomen.addOrReplaceChild("bristle3", CubeListBuilder.create()
                .texOffs(58, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(-3.0F, -4.3F, 6.0F, -0.75F, 0.0F, -0.36F));
        abdomen.addOrReplaceChild("bristle4", CubeListBuilder.create()
                .texOffs(62, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(-0.9F, -4.51F, 5.2F, -0.75F, 0.0F, -0.108F));
        abdomen.addOrReplaceChild("bristle5", CubeListBuilder.create()
                .texOffs(66, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(1.2F, -4.48F, 6.2F, -0.75F, 0.0F, 0.144F));
        abdomen.addOrReplaceChild("bristle6", CubeListBuilder.create()
                .texOffs(70, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(3.0F, -4.3F, 6.6F, -0.75F, 0.0F, 0.36F));
        abdomen.addOrReplaceChild("bristle7", CubeListBuilder.create()
                .texOffs(74, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(-1.8F, -4.42F, 8.4F, -0.75F, 0.0F, -0.216F));
        abdomen.addOrReplaceChild("bristle8", CubeListBuilder.create()
                .texOffs(78, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(0.6F, -4.54F, 8.6F, -0.75F, 0.0F, 0.072F));
        abdomen.addOrReplaceChild("bristle9", CubeListBuilder.create()
                .texOffs(82, 50).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.35F)),
                PartPose.offsetAndRotation(2.2F, -4.38F, 9.2F, -0.75F, 0.0F, 0.264F));
        abdomen.addOrReplaceChild("lSpinneret", CubeListBuilder.create()
                .texOffs(28, 50).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.7F, -0.1F, 10.8F, -0.15F, 0.2F, 0.0F));
        abdomen.addOrReplaceChild("rSpinneret", CubeListBuilder.create()
                .texOffs(40, 50).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(-0.7F, -0.1F, 10.8F, -0.15F, -0.2F, 0.0F));
        PartDefinition lLeg0 = body.addOrReplaceChild("lLeg0", CubeListBuilder.create()
                .texOffs(92, 42).addBox(-0.5F, -0.95F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.05F, -0.1F)),
                PartPose.offsetAndRotation(2.9F, 0.1F, -5.6F, 0.0F, 0.82F, 0.0F));
        PartDefinition lFemur0 = lLeg0.addOrReplaceChild("lFemur0", CubeListBuilder.create()
                .texOffs(110, 27).addBox(-0.334F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(-0.134F, -0.025F, -0.025F)),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5928F));
        lFemur0.addOrReplaceChild("lFemur0Hair0", CubeListBuilder.create()
                .texOffs(80, 10).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(2.142F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lFemur0.addOrReplaceChild("lFemur0Tuft0", CubeListBuilder.create()
                .texOffs(50, 53).addBox(-0.05F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.942F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lFemur0.addOrReplaceChild("lFemur0Hair1", CubeListBuilder.create()
                .texOffs(90, 10).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(4.59F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lFemur0.addOrReplaceChild("lFemur0Tuft1", CubeListBuilder.create()
                .texOffs(54, 53).addBox(-0.05F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(5.39F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        PartDefinition lKnee0 = lFemur0.addOrReplaceChild("lKnee0", CubeListBuilder.create()
                .texOffs(24, 39).addBox(-0.47F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.03F, 0.014F, 0.014F))
                .texOffs(44, 35).addBox(2.59F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.244F, -0.142F, -0.142F))
                .texOffs(8, 44).addBox(5.712F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.0835F, -0.0835F)),
                PartPose.offsetAndRotation(6.324F, 0.0F, 0.0F, 0.0F, 0.0F, 1.24F));
        lKnee0.addOrReplaceChild("lKnee0Hair0", CubeListBuilder.create()
                .texOffs(20, 13).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(2.2134F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lKnee0.addOrReplaceChild("lKnee0Tuft0", CubeListBuilder.create()
                .texOffs(82, 53).addBox(-0.05F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(3.0134F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lKnee0.addOrReplaceChild("lKnee0Hair1", CubeListBuilder.create()
                .texOffs(30, 13).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(4.743F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lKnee0.addOrReplaceChild("lKnee0Tuft1", CubeListBuilder.create()
                .texOffs(86, 53).addBox(-0.05F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(5.543F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        PartDefinition lShin0 = lKnee0.addOrReplaceChild("lShin0", CubeListBuilder.create()
                .texOffs(0, 51).addBox(-0.158F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.142F, 0.241F, 0.241F)),
                PartPose.offsetAndRotation(6.528F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9F));
        lShin0.addOrReplaceChild("lShin0Hair0", CubeListBuilder.create()
                .texOffs(100, 17).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.159F)),
                PartPose.offsetAndRotation(1.3566F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lShin0.addOrReplaceChild("lShin0Tuft0", CubeListBuilder.create()
                .texOffs(114, 54).addBox(-0.05F, -1.641F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.1566F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lShin0.addOrReplaceChild("lFoot0", CubeListBuilder.create()
                .texOffs(44, 47).addBox(0.034F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.234F, 0.124F, -0.22F)),
                PartPose.offsetAndRotation(3.774F, 0.0F, 0.0F, 0.0F, 0.0F, -0.12F));
        PartDefinition rLeg0 = body.addOrReplaceChild("rLeg0", CubeListBuilder.create()
                .texOffs(52, 43).addBox(-1.5F, -0.95F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.05F, -0.1F)),
                PartPose.offsetAndRotation(-2.9F, 0.1F, -5.6F, 0.0F, -0.82F, 0.0F));
        PartDefinition rFemur0 = rLeg0.addOrReplaceChild("rFemur0", CubeListBuilder.create()
                .texOffs(18, 28).addBox(-6.666F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(-0.134F, -0.025F, -0.025F)),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5928F));
        rFemur0.addOrReplaceChild("rFemur0Hair0", CubeListBuilder.create()
                .texOffs(20, 18).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(-2.142F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFemur0.addOrReplaceChild("rFemur0Tuft0", CubeListBuilder.create()
                .texOffs(8, 55).addBox(-0.95F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.942F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rFemur0.addOrReplaceChild("rFemur0Hair1", CubeListBuilder.create()
                .texOffs(30, 18).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(-4.59F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFemur0.addOrReplaceChild("rFemur0Tuft1", CubeListBuilder.create()
                .texOffs(12, 55).addBox(-0.95F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-5.39F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        PartDefinition rKnee0 = rFemur0.addOrReplaceChild("rKnee0", CubeListBuilder.create()
                .texOffs(114, 39).addBox(-2.53F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.03F, 0.014F, 0.014F))
                .texOffs(12, 36).addBox(-6.59F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.244F, -0.142F, -0.142F))
                .texOffs(72, 46).addBox(-6.712F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.0835F, -0.0835F)),
                PartPose.offsetAndRotation(-6.324F, 0.0F, 0.0F, 0.0F, 0.0F, -1.24F));
        rKnee0.addOrReplaceChild("rKnee0Hair0", CubeListBuilder.create()
                .texOffs(110, 22).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(-2.2134F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rKnee0.addOrReplaceChild("rKnee0Tuft0", CubeListBuilder.create()
                .texOffs(40, 55).addBox(-0.95F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-3.0134F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rKnee0.addOrReplaceChild("rKnee0Hair1", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(-4.743F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rKnee0.addOrReplaceChild("rKnee0Tuft1", CubeListBuilder.create()
                .texOffs(44, 55).addBox(-0.95F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-5.543F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        PartDefinition rShin0 = rKnee0.addOrReplaceChild("rShin0", CubeListBuilder.create()
                .texOffs(104, 52).addBox(-3.842F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.142F, 0.241F, 0.241F)),
                PartPose.offsetAndRotation(-6.528F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9F));
        rShin0.addOrReplaceChild("rShin0Hair0", CubeListBuilder.create()
                .texOffs(50, 26).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.159F)),
                PartPose.offsetAndRotation(-1.3566F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rShin0.addOrReplaceChild("rShin0Tuft0", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-0.95F, -1.641F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.1566F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rShin0.addOrReplaceChild("rFoot0", CubeListBuilder.create()
                .texOffs(116, 47).addBox(-3.034F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.234F, 0.124F, -0.22F)),
                PartPose.offsetAndRotation(-3.774F, 0.0F, 0.0F, 0.0F, 0.0F, 0.12F));
        PartDefinition lLeg1 = body.addOrReplaceChild("lLeg1", CubeListBuilder.create()
                .texOffs(20, 43).addBox(-0.5F, -0.95F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.09F, -0.1F)),
                PartPose.offsetAndRotation(2.9F, 0.1F, -3.7F, 0.0F, 0.28F, 0.0F));
        PartDefinition lFemur1 = lLeg1.addOrReplaceChild("lFemur1", CubeListBuilder.create()
                .texOffs(52, 31).addBox(-0.098F, -1.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.102F, -0.025F, -0.025F)),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5286F));
        lFemur1.addOrReplaceChild("lFemur1Hair0", CubeListBuilder.create()
                .texOffs(50, 11).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(1.974F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lFemur1.addOrReplaceChild("lFemur1Tuft0", CubeListBuilder.create()
                .texOffs(58, 53).addBox(-0.05F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.774F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lFemur1.addOrReplaceChild("lFemur1Hair1", CubeListBuilder.create()
                .texOffs(60, 11).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(4.23F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lFemur1.addOrReplaceChild("lFemur1Tuft1", CubeListBuilder.create()
                .texOffs(62, 53).addBox(-0.05F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(5.03F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        PartDefinition lKnee1 = lFemur1.addOrReplaceChild("lKnee1", CubeListBuilder.create()
                .texOffs(34, 39).addBox(-0.59F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.09F, 0.014F, 0.014F))
                .texOffs(56, 35).addBox(2.23F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.068F, -0.142F, -0.142F))
                .texOffs(14, 44).addBox(5.264F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.0835F, -0.0835F)),
                PartPose.offsetAndRotation(5.828F, 0.0F, 0.0F, 0.0F, 0.0F, 1.24F));
        lKnee1.addOrReplaceChild("lKnee1Hair0", CubeListBuilder.create()
                .texOffs(40, 13).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(2.0398F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lKnee1.addOrReplaceChild("lKnee1Tuft0", CubeListBuilder.create()
                .texOffs(90, 53).addBox(-0.05F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.8398F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lKnee1.addOrReplaceChild("lKnee1Hair1", CubeListBuilder.create()
                .texOffs(80, 15).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(4.371F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lKnee1.addOrReplaceChild("lKnee1Tuft1", CubeListBuilder.create()
                .texOffs(94, 54).addBox(-0.05F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(5.171F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        PartDefinition lShin1 = lKnee1.addOrReplaceChild("lShin1", CubeListBuilder.create()
                .texOffs(10, 51).addBox(-0.326F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.026F, 0.241F, 0.241F)),
                PartPose.offsetAndRotation(6.016F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9F));
        lShin1.addOrReplaceChild("lShin1Hair0", CubeListBuilder.create()
                .texOffs(110, 17).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.159F)),
                PartPose.offsetAndRotation(1.2502F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lShin1.addOrReplaceChild("lShin1Tuft0", CubeListBuilder.create()
                .texOffs(118, 54).addBox(-0.05F, -1.641F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.0502F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lShin1.addOrReplaceChild("lFoot1", CubeListBuilder.create()
                .texOffs(96, 47).addBox(-0.102F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.098F, 0.124F, -0.22F)),
                PartPose.offsetAndRotation(3.478F, 0.0F, 0.0F, 0.0F, 0.0F, -0.12F));
        PartDefinition rLeg1 = body.addOrReplaceChild("rLeg1", CubeListBuilder.create()
                .texOffs(100, 43).addBox(-1.5F, -0.95F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.09F, -0.1F)),
                PartPose.offsetAndRotation(-2.9F, 0.1F, -3.7F, 0.0F, -0.28F, 0.0F));
        PartDefinition rFemur1 = rLeg1.addOrReplaceChild("rFemur1", CubeListBuilder.create()
                .texOffs(0, 32).addBox(-5.902F, -1.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.102F, -0.025F, -0.025F)),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5286F));
        rFemur1.addOrReplaceChild("rFemur1Hair0", CubeListBuilder.create()
                .texOffs(40, 18).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(-1.974F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFemur1.addOrReplaceChild("rFemur1Tuft0", CubeListBuilder.create()
                .texOffs(16, 55).addBox(-0.95F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.774F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rFemur1.addOrReplaceChild("rFemur1Hair1", CubeListBuilder.create()
                .texOffs(80, 20).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(-4.23F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFemur1.addOrReplaceChild("rFemur1Tuft1", CubeListBuilder.create()
                .texOffs(20, 55).addBox(-0.95F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-5.03F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        PartDefinition rKnee1 = rFemur1.addOrReplaceChild("rKnee1", CubeListBuilder.create()
                .texOffs(0, 40).addBox(-2.41F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.09F, 0.014F, 0.014F))
                .texOffs(68, 38).addBox(-6.23F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.068F, -0.142F, -0.142F))
                .texOffs(78, 46).addBox(-6.264F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.0835F, -0.0835F)),
                PartPose.offsetAndRotation(-5.828F, 0.0F, 0.0F, 0.0F, 0.0F, -1.24F));
        rKnee1.addOrReplaceChild("rKnee1Hair0", CubeListBuilder.create()
                .texOffs(10, 23).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(-2.0398F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rKnee1.addOrReplaceChild("rKnee1Tuft0", CubeListBuilder.create()
                .texOffs(48, 55).addBox(-0.95F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.8398F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rKnee1.addOrReplaceChild("rKnee1Hair1", CubeListBuilder.create()
                .texOffs(20, 23).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(-4.371F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rKnee1.addOrReplaceChild("rKnee1Tuft1", CubeListBuilder.create()
                .texOffs(52, 55).addBox(-0.95F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-5.171F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        PartDefinition rShin1 = rKnee1.addOrReplaceChild("rShin1", CubeListBuilder.create()
                .texOffs(114, 52).addBox(-3.674F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.026F, 0.241F, 0.241F)),
                PartPose.offsetAndRotation(-6.016F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9F));
        rShin1.addOrReplaceChild("rShin1Hair0", CubeListBuilder.create()
                .texOffs(60, 26).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.159F)),
                PartPose.offsetAndRotation(-1.2502F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rShin1.addOrReplaceChild("rShin1Tuft0", CubeListBuilder.create()
                .texOffs(76, 55).addBox(-0.95F, -1.641F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.0502F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rShin1.addOrReplaceChild("rFoot1", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-2.898F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.098F, 0.124F, -0.22F)),
                PartPose.offsetAndRotation(-3.478F, 0.0F, 0.0F, 0.0F, 0.0F, 0.12F));
        PartDefinition lLeg2 = body.addOrReplaceChild("lLeg2", CubeListBuilder.create()
                .texOffs(28, 43).addBox(-0.5F, -0.95F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.13F, -0.1F)),
                PartPose.offsetAndRotation(2.9F, 0.1F, -1.8F, 0.0F, -0.3F, 0.0F));
        PartDefinition lFemur2 = lLeg2.addOrReplaceChild("lFemur2", CubeListBuilder.create()
                .texOffs(110, 31).addBox(-0.164F, -1.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.036F, -0.025F, -0.025F)),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.5101F));
        lFemur2.addOrReplaceChild("lFemur2Hair0", CubeListBuilder.create()
                .texOffs(70, 11).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(1.932F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lFemur2.addOrReplaceChild("lFemur2Tuft0", CubeListBuilder.create()
                .texOffs(66, 53).addBox(-0.05F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.732F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lFemur2.addOrReplaceChild("lFemur2Hair1", CubeListBuilder.create()
                .texOffs(100, 12).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(4.14F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lFemur2.addOrReplaceChild("lFemur2Tuft1", CubeListBuilder.create()
                .texOffs(70, 53).addBox(-0.05F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(4.94F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        PartDefinition lKnee2 = lFemur2.addOrReplaceChild("lKnee2", CubeListBuilder.create()
                .texOffs(44, 39).addBox(-0.62F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.12F, 0.014F, 0.014F))
                .texOffs(110, 35).addBox(2.1F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.142F, -0.142F))
                .texOffs(60, 46).addBox(5.152F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.0835F, -0.0835F)),
                PartPose.offsetAndRotation(5.704F, 0.0F, 0.0F, 0.0F, 0.0F, 1.24F));
        lKnee2.addOrReplaceChild("lKnee2Hair0", CubeListBuilder.create()
                .texOffs(90, 15).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(1.9964F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lKnee2.addOrReplaceChild("lKnee2Tuft0", CubeListBuilder.create()
                .texOffs(98, 54).addBox(-0.05F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.7964F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lKnee2.addOrReplaceChild("lKnee2Hair1", CubeListBuilder.create()
                .texOffs(50, 16).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(4.278F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lKnee2.addOrReplaceChild("lKnee2Tuft1", CubeListBuilder.create()
                .texOffs(102, 54).addBox(-0.05F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(5.078F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        PartDefinition lShin2 = lKnee2.addOrReplaceChild("lShin2", CubeListBuilder.create()
                .texOffs(94, 52).addBox(-0.368F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.068F, 0.241F, 0.241F)),
                PartPose.offsetAndRotation(5.888F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9F));
        lShin2.addOrReplaceChild("lShin2Hair0", CubeListBuilder.create()
                .texOffs(0, 18).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.159F)),
                PartPose.offsetAndRotation(1.2236F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lShin2.addOrReplaceChild("lShin2Tuft0", CubeListBuilder.create()
                .texOffs(122, 54).addBox(-0.05F, -1.641F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.0236F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lShin2.addOrReplaceChild("lFoot2", CubeListBuilder.create()
                .texOffs(106, 47).addBox(-0.136F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.064F, 0.124F, -0.22F)),
                PartPose.offsetAndRotation(3.404F, 0.0F, 0.0F, 0.0F, 0.0F, -0.12F));
        PartDefinition rLeg2 = body.addOrReplaceChild("rLeg2", CubeListBuilder.create()
                .texOffs(108, 43).addBox(-1.5F, -0.95F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.13F, -0.1F)),
                PartPose.offsetAndRotation(-2.9F, 0.1F, -1.8F, 0.0F, 0.3F, 0.0F));
        PartDefinition rFemur2 = rLeg2.addOrReplaceChild("rFemur2", CubeListBuilder.create()
                .texOffs(16, 32).addBox(-5.836F, -1.0F, -1.0F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.036F, -0.025F, -0.025F)),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5101F));
        rFemur2.addOrReplaceChild("rFemur2Hair0", CubeListBuilder.create()
                .texOffs(90, 20).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(-1.932F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFemur2.addOrReplaceChild("rFemur2Tuft0", CubeListBuilder.create()
                .texOffs(24, 55).addBox(-0.95F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.732F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rFemur2.addOrReplaceChild("rFemur2Hair1", CubeListBuilder.create()
                .texOffs(50, 21).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(-4.14F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFemur2.addOrReplaceChild("rFemur2Tuft1", CubeListBuilder.create()
                .texOffs(28, 55).addBox(-0.95F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-4.94F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        PartDefinition rKnee2 = rFemur2.addOrReplaceChild("rKnee2", CubeListBuilder.create()
                .texOffs(10, 40).addBox(-2.38F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.12F, 0.014F, 0.014F))
                .texOffs(80, 38).addBox(-6.1F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.142F, -0.142F))
                .texOffs(84, 46).addBox(-6.152F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.0835F, -0.0835F)),
                PartPose.offsetAndRotation(-5.704F, 0.0F, 0.0F, 0.0F, 0.0F, -1.24F));
        rKnee2.addOrReplaceChild("rKnee2Hair0", CubeListBuilder.create()
                .texOffs(30, 23).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(-1.9964F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rKnee2.addOrReplaceChild("rKnee2Tuft0", CubeListBuilder.create()
                .texOffs(56, 55).addBox(-0.95F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.7964F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rKnee2.addOrReplaceChild("rKnee2Hair1", CubeListBuilder.create()
                .texOffs(40, 23).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(-4.278F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rKnee2.addOrReplaceChild("rKnee2Tuft1", CubeListBuilder.create()
                .texOffs(60, 55).addBox(-0.95F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-5.078F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        PartDefinition rShin2 = rKnee2.addOrReplaceChild("rShin2", CubeListBuilder.create()
                .texOffs(0, 53).addBox(-3.632F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.068F, 0.241F, 0.241F)),
                PartPose.offsetAndRotation(-5.888F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9F));
        rShin2.addOrReplaceChild("rShin2Hair0", CubeListBuilder.create()
                .texOffs(70, 26).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.159F)),
                PartPose.offsetAndRotation(-1.2236F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rShin2.addOrReplaceChild("rShin2Tuft0", CubeListBuilder.create()
                .texOffs(80, 55).addBox(-0.95F, -1.641F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.0236F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rShin2.addOrReplaceChild("rFoot2", CubeListBuilder.create()
                .texOffs(10, 48).addBox(-2.864F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.064F, 0.124F, -0.22F)),
                PartPose.offsetAndRotation(-3.404F, 0.0F, 0.0F, 0.0F, 0.0F, 0.12F));
        PartDefinition lLeg3 = body.addOrReplaceChild("lLeg3", CubeListBuilder.create()
                .texOffs(36, 43).addBox(-0.5F, -0.95F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.17F, -0.1F)),
                PartPose.offsetAndRotation(2.9F, 0.1F, 0.1F, 0.0F, -0.86F, 0.0F));
        PartDefinition lFemur3 = lLeg3.addOrReplaceChild("lFemur3", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-0.07F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.13F, -0.025F, -0.025F)),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.6448F));
        lFemur3.addOrReplaceChild("lFemur3Hair0", CubeListBuilder.create()
                .texOffs(110, 12).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(2.31F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lFemur3.addOrReplaceChild("lFemur3Tuft0", CubeListBuilder.create()
                .texOffs(74, 53).addBox(-0.05F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(3.11F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lFemur3.addOrReplaceChild("lFemur3Hair1", CubeListBuilder.create()
                .texOffs(0, 13).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(4.95F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lFemur3.addOrReplaceChild("lFemur3Tuft1", CubeListBuilder.create()
                .texOffs(78, 53).addBox(-0.05F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(5.75F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        PartDefinition lKnee3 = lFemur3.addOrReplaceChild("lKnee3", CubeListBuilder.create()
                .texOffs(54, 39).addBox(-0.35F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.15F, 0.014F, 0.014F))
                .texOffs(82, 34).addBox(2.45F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(-0.08F, -0.142F, -0.142F))
                .texOffs(66, 46).addBox(6.16F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.0835F, -0.0835F)),
                PartPose.offsetAndRotation(6.82F, 0.0F, 0.0F, 0.0F, 0.0F, 1.24F));
        lKnee3.addOrReplaceChild("lKnee3Hair0", CubeListBuilder.create()
                .texOffs(60, 16).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(2.387F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lKnee3.addOrReplaceChild("lKnee3Tuft0", CubeListBuilder.create()
                .texOffs(106, 54).addBox(-0.05F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(3.187F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lKnee3.addOrReplaceChild("lKnee3Hair1", CubeListBuilder.create()
                .texOffs(70, 16).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(5.115F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lKnee3.addOrReplaceChild("lKnee3Tuft1", CubeListBuilder.create()
                .texOffs(110, 54).addBox(-0.05F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(5.915F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        PartDefinition lShin3 = lKnee3.addOrReplaceChild("lShin3", CubeListBuilder.create()
                .texOffs(94, 50).addBox(-0.49F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.19F, 0.241F, 0.241F)),
                PartPose.offsetAndRotation(7.04F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9F));
        lShin3.addOrReplaceChild("lShin3Hair0", CubeListBuilder.create()
                .texOffs(10, 18).addBox(0.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.159F)),
                PartPose.offsetAndRotation(1.463F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        lShin3.addOrReplaceChild("lShin3Tuft0", CubeListBuilder.create()
                .texOffs(0, 55).addBox(-0.05F, -1.641F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(2.263F, 0.0F, 0.0F, 0.0F, 0.0F, 0.45F));
        lShin3.addOrReplaceChild("lFoot3", CubeListBuilder.create()
                .texOffs(20, 47).addBox(-0.33F, -0.5F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.13F, 0.124F, -0.22F)),
                PartPose.offsetAndRotation(4.07F, 0.0F, 0.0F, 0.0F, 0.0F, -0.12F));
        PartDefinition rLeg3 = body.addOrReplaceChild("rLeg3", CubeListBuilder.create()
                .texOffs(116, 43).addBox(-1.5F, -0.95F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.17F, -0.1F)),
                PartPose.offsetAndRotation(-2.9F, 0.1F, 0.1F, 0.0F, 0.86F, 0.0F));
        PartDefinition rFemur3 = rLeg3.addOrReplaceChild("rFemur3", CubeListBuilder.create()
                .texOffs(80, 30).addBox(-6.93F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.13F, -0.025F, -0.025F)),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.6448F));
        rFemur3.addOrReplaceChild("rFemur3Hair0", CubeListBuilder.create()
                .texOffs(60, 21).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(-2.31F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFemur3.addOrReplaceChild("rFemur3Tuft0", CubeListBuilder.create()
                .texOffs(32, 55).addBox(-0.95F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-3.11F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rFemur3.addOrReplaceChild("rFemur3Hair1", CubeListBuilder.create()
                .texOffs(70, 21).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, 0.075F)),
                PartPose.offsetAndRotation(-4.95F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFemur3.addOrReplaceChild("rFemur3Tuft1", CubeListBuilder.create()
                .texOffs(36, 55).addBox(-0.95F, -1.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-5.75F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        PartDefinition rKnee3 = rFemur3.addOrReplaceChild("rKnee3", CubeListBuilder.create()
                .texOffs(64, 42).addBox(-2.65F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.15F, 0.014F, 0.014F))
                .texOffs(96, 34).addBox(-7.45F, -1.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(-0.08F, -0.142F, -0.142F))
                .texOffs(90, 46).addBox(-7.16F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.0835F, -0.0835F)),
                PartPose.offsetAndRotation(-6.82F, 0.0F, 0.0F, 0.0F, 0.0F, -1.24F));
        rKnee3.addOrReplaceChild("rKnee3Hair0", CubeListBuilder.create()
                .texOffs(80, 25).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(-2.387F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rKnee3.addOrReplaceChild("rKnee3Tuft0", CubeListBuilder.create()
                .texOffs(64, 55).addBox(-0.95F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-3.187F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rKnee3.addOrReplaceChild("rKnee3Hair1", CubeListBuilder.create()
                .texOffs(90, 25).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.003F)),
                PartPose.offsetAndRotation(-5.115F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rKnee3.addOrReplaceChild("rKnee3Tuft1", CubeListBuilder.create()
                .texOffs(68, 55).addBox(-0.95F, -1.797F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-5.915F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        PartDefinition rShin3 = rKnee3.addOrReplaceChild("rShin3", CubeListBuilder.create()
                .texOffs(106, 50).addBox(-4.51F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.19F, 0.241F, 0.241F)),
                PartPose.offsetAndRotation(-7.04F, 0.0F, 0.0F, 0.0F, 0.0F, -0.9F));
        rShin3.addOrReplaceChild("rShin3Hair0", CubeListBuilder.create()
                .texOffs(100, 27).addBox(-1.05F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.38F, -0.159F)),
                PartPose.offsetAndRotation(-1.463F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rShin3.addOrReplaceChild("rShin3Tuft0", CubeListBuilder.create()
                .texOffs(84, 55).addBox(-0.95F, -1.641F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.38F)),
                PartPose.offsetAndRotation(-2.263F, 0.0F, 0.0F, 0.0F, 0.0F, -0.45F));
        rShin3.addOrReplaceChild("rFoot3", CubeListBuilder.create()
                .texOffs(32, 47).addBox(-3.67F, -0.5F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.13F, 0.124F, -0.22F)),
                PartPose.offsetAndRotation(-4.07F, 0.0F, 0.0F, 0.0F, 0.0F, 0.12F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** threat: 0 to 1, already smoothed. attack: progress of the bite. climb: 1 on a wall. yaw and pitch in degrees. */
    public void animate(float swing, float amount, float age, float yaw, float pitch, float threat, float attack, float climb, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float p = swing * 0.666F * 2F;
        float step = Math.min(1F, amount * 1.5F);
        float still = (1F - Math.min(1F, amount * 4F)) * (1F - threat) * (1F - climb);
        float k = threat * (1F - 0.7F * step); // lowers the front to run
        float bite = Mth.sin(Mth.PI * AnimMath.clamp01(attack));
        bite *= bite;
        float shiver = 0.05F * Mth.sin(t * 0.8F) * k;
        float groom = AnimMath.pulse(t, 480F, 240F, 50F) * still;
        float a = -0.5F * k;

        // alternate tetrapods: four legs carry while the other four reach
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart[] leg = side == 0 ? lLeg : rLeg;
            ModelPart[] femur = side == 0 ? lFemur : rFemur;
            ModelPart[] shin = side == 0 ? lShin : rShin;
            for (int i = 0; i < 4; i++) {
                float w = p + (((i + (side == 0 ? 1 : 0)) % 2) != 0 ? Mth.PI : 0F) + 0.38F * i;
                float up = Math.max(0F, Mth.cos(w)) * step;
                leg[i].yRot += s * 0.3F * Mth.sin(w) * step;
                femur[i].zRot -= s * 0.32F * up;
                shin[i].zRot += s * 0.1F * up;
            }
        }

        // threat: rears with the first two pairs raised and the fangs out
        body.xRot += a + 0.2F * bite;
        body.y += REAR_Y * k + 0.15F * Mth.sin(t * 0.1F) * still;
        body.z -= 3F * bite;
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart[] leg = side == 0 ? lLeg : rLeg;
            ModelPart[] femur = side == 0 ? lFemur : rFemur;
            ModelPart[] knee = side == 0 ? lKnee : rKnee;
            ModelPart[] shin = side == 0 ? lShin : rShin;
            ModelPart jaw = side == 0 ? lJaw : rJaw;
            ModelPart fang = side == 0 ? lFang : rFang;
            ModelPart palp = side == 0 ? lPalp : rPalp;
            ModelPart palpKnee = side == 0 ? lPalpKnee : rPalpKnee;
            ModelPart spinneret = side == 0 ? lSpinneret : rSpinneret;
            for (int i = 0; i < 2; i++) {
                float u = i == 0 ? 0.95F : 0.6F;
                float v = i == 0 ? 0.2F : 0.1F;
                femur[i].zRot -= s * (u * 0.62F * k + shiver);
                knee[i].zRot -= s * 0.3F * k;
                shin[i].zRot -= s * (0.35F * k + 1.6F * shiver);
                leg[i].yRot += s * v * k;
            }
            for (int i = 2; i < 4; i++) {
                leg[i].xRot -= a * 0.9F;
            }
            femur[2].zRot += s * REAR_HOLD2 * k;
            femur[3].zRot += s * REAR_HOLD3 * k;
            jaw.xRot -= 0.45F * Math.max(k, bite);
            fang.xRot -= (1F + 0.15F * Mth.sin(t * 0.8F)) * Math.max(k, bite * (1F - AnimMath.clamp01(attack)));
            // the palps feel the ground, and the mouth works on them from time to time
            float feel = 0.18F * Mth.sin(2F * p + s) * step + 0.12F * Mth.sin(t * 0.17F + s) * still;
            palp.yRot += s * (feel + 0.35F * groom);
            palp.zRot -= s * (0.7F * k + 0.1F * Mth.sin(t * 0.23F + s) * still);
            palpKnee.zRot += s * (0.25F + 0.15F * Mth.sin(t * 0.5F + s)) * groom;
            jaw.xRot += 0.12F * Mth.sin(t * 0.5F + s) * groom;
            spinneret.yRot += 0.15F * Mth.sin(t * 0.2F + s);
        }
        lFemur[0].zRot -= 0.45F * AnimMath.pulse(t, 300F, 70F, 24F) * still; // a front leg tests the air
        lShin[0].zRot += 0.2F * Mth.sin(t * 0.5F) * AnimMath.pulse(t, 300F, 70F, 24F) * still;
        head.yRot += rad(Mth.clamp(yaw, -40F, 40F)) * 0.4F;
        head.xRot += rad(Mth.clamp(pitch, -30F, 30F)) * 0.3F;
        abdomen.xRot -= a * 0.75F - 0.03F * Mth.sin(t * 0.09F);
        abdomen.yRot += 0.06F * Mth.sin(p) * step;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float threat = 0F;
        float climb = 0F;
        if (entity instanceof EntityTarantula tarantula) {
            threat = tarantula.getThreatPose().get(partial);
            climb = tarantula.isClimbing() ? 1F : 0F;
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, threat, this.attackTime, climb, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
