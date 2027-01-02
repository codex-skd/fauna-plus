/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityBear;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ModelBrownBear<T extends EntityBear> extends ModelFurredBase<T> {

    private static final Gait BROWN_BEAR = new Gait(Family.BEAR, 0.6F, 1.3F, 0.42F, 0.6F, 0.3F, 1.4F, true, 0.46F, 0.22F, 0.14F, 1F);

    public ModelBrownBear(ModelPart root) {
        super(root, BROWN_BEAR);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition animal = root.addOrReplaceChild("animal", CubeListBuilder.create(),
                PartPose.ZERO);
        PartDefinition body = animal.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(170, 44).addBox(-7.0F, -4.8F, -12.2F, 14.0F, 14.0F, 4.0F, new CubeDeformation(-0.2F, -0.2F, 0.2F))
                .texOffs(228, 0).addBox(-5.0F, -6.8F, -12.2F, 10.0F, 18.0F, 4.0F, new CubeDeformation(-0.2F, -0.2F, 0.16F))
                .texOffs(44, 0).addBox(-8.5F, -6.2F, -9.0F, 17.0F, 17.0F, 9.0F, new CubeDeformation(0.2F, -0.2F, 0.0F))
                .texOffs(0, 0).addBox(-6.5F, -8.2F, -9.0F, 13.0F, 21.0F, 9.0F, new CubeDeformation(0.2F, -0.2F, -0.04F))
                .texOffs(24, 76).addBox(-5.5F, -9.4F, -8.4F, 11.0F, 2.0F, 9.0F, new CubeDeformation(-0.1F, 0.2F, 0.0F))
                .texOffs(226, 84).addBox(-4.0F, -10.7F, -7.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(-0.2F, 0.0F, 0.2F))
                .texOffs(28, 87).addBox(-4.5F, 12.05F, -7.2F, 9.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, -0.2F))
                .texOffs(0, 87).addBox(-5.0F, 12.05F, -2.2F, 10.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, -0.2F))
                .texOffs(100, 87).addBox(-4.5F, 12.05F, 3.8F, 9.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, -0.2F)),
                PartPose.offset(0.0F, 6.0F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(44, 26).addBox(-8.5F, -3.85F, -0.2F, 17.0F, 14.0F, 8.0F, new CubeDeformation(0.0F, 0.25F, 0.2F))
                .texOffs(96, 0).addBox(-6.5F, -5.85F, -0.2F, 13.0F, 18.0F, 8.0F, new CubeDeformation(0.0F, 0.25F, 0.16F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-8.0F, -3.6F, -0.4F, 16.0F, 13.0F, 6.0F, new CubeDeformation(0.2F, 0.2F, 0.2F))
                .texOffs(138, 0).addBox(-6.0F, -5.6F, -0.4F, 12.0F, 17.0F, 6.0F, new CubeDeformation(0.2F, 0.2F, 0.16F))
                .texOffs(172, 75).addBox(-6.0F, -1.2F, 5.4F, 12.0F, 8.0F, 2.0F, new CubeDeformation(0.16F, 0.2F, 0.2F))
                .texOffs(236, 60).addBox(-4.0F, -3.2F, 5.4F, 8.0F, 12.0F, 2.0F, new CubeDeformation(0.2F, 0.2F, 0.16F)),
                PartPose.offset(0.0F, 0.0F, 8.0F));
        rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(54, 87).addBox(-1.5F, 0.0F, -1.3F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, 0.0F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 8.0F, 0.25F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(174, 0).addBox(-6.5F, -5.2F, -7.0F, 13.0F, 8.0F, 14.0F, new CubeDeformation(-0.2F, -0.2F, -0.2F))
                .texOffs(174, 22).addBox(-5.5F, -4.8F, -7.5F, 11.0F, 7.0F, 15.0F, new CubeDeformation(0.0F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -1.0F, -11.0F, 1.34F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(94, 47).addBox(-5.5F, -3.3F, -5.5F, 11.0F, 4.0F, 11.0F, new CubeDeformation(-0.1F, 0.1F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -4.4F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(138, 47).addBox(-4.0F, -4.114F, -5.096F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.218F, -0.01F, -0.08F))
                .texOffs(172, 85).addBox(-3.5F, -5.104F, -3.868F, 7.0F, 2.0F, 5.0F, new CubeDeformation(-0.08F, -0.202F, 0.008F))
                .texOffs(226, 74).addBox(-5.0F, -1.588F, -3.184F, 10.0F, 5.0F, 5.0F, new CubeDeformation(-0.212F, 0.008F, -0.22F))
                .texOffs(64, 85).addBox(-3.0F, -1.816F, -7.2F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.15F, -0.22F, -0.132F))
                .texOffs(82, 85).addBox(-2.5F, -1.031F, -10.322F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.22F, -0.233F, -0.062F))
                .texOffs(162, 87).addBox(-1.5F, -1.228F, -10.646F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.018F, -0.088F, 0.07F))
                .texOffs(196, 87).addBox(-4.0F, -4.591F, -5.516F, 8.0F, 2.0F, 1.0F, new CubeDeformation(-0.238F, -0.145F, 0.07F))
                .texOffs(60, 92).addBox(1.039F, 2.138F, -9.954F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.2F, -0.15F))
                .texOffs(192, 92).addBox(-2.039F, 2.138F, -9.954F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.2F, -0.15F))
                .texOffs(250, 92).addBox(3.768F, -1.71F, -4.838F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.05F))
                .texOffs(64, 93).addBox(-4.768F, -1.71F, -4.838F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.05F))
                .texOffs(68, 93).addBox(2.122F, -1.71F, -5.516F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.35F))
                .texOffs(72, 93).addBox(-3.122F, -1.71F, -5.516F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, -2.6F, -0.4F, -1.04F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(64, 76).addBox(-2.0F, -0.487F, -6.672F, 4.0F, 2.0F, 7.0F, new CubeDeformation(-0.062F, -0.145F, 0.128F))
                .texOffs(76, 93).addBox(0.754F, -0.926F, -6.648F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F))
                .texOffs(80, 93).addBox(-1.754F, -0.926F, -6.648F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F)),
                PartPose.offset(0.0F, 2.622F, -3.42F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(126, 87).addBox(-2.0F, -2.0016F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.062F, -0.246F, 0.0F))
                .texOffs(146, 87).addBox(-1.5F, -2.754F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.162F, -0.246F, -0.04F))
                .texOffs(214, 87).addBox(-1.0F, -1.8026F, -1.05F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.238F, -0.2476F, -0.4F)),
                PartPose.offsetAndRotation(3.42F, -3.99F, -0.684F, 0.0F, -0.2F, 0.45F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(136, 87).addBox(-2.0F, -2.0016F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.062F, -0.246F, 0.0F))
                .texOffs(154, 87).addBox(-1.5F, -2.754F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.162F, -0.246F, -0.04F))
                .texOffs(18, 92).addBox(-1.0F, -1.8026F, -1.05F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.238F, -0.2476F, -0.4F)),
                PartPose.offsetAndRotation(-3.42F, -3.99F, -0.684F, 0.0F, 0.2F, -0.45F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(238, 92).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F, 0.1F, 0.039F)),
                PartPose.offset(3.12F, -1.21F, -4.327F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(244, 92).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F, 0.1F, 0.039F)),
                PartPose.offset(-3.12F, -1.21F, -4.327F));
        PartDefinition lArm = animal.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(226, 22).addBox(-3.5F, -3.894F, -4.0F, 7.0F, 11.0F, 8.0F, new CubeDeformation(-0.1F, -0.098F, 0.216F))
                .texOffs(206, 60).addBox(-4.0F, -2.186F, -3.364F, 8.0F, 7.0F, 7.0F, new CubeDeformation(-0.056F, 0.15F, -0.236F)),
                PartPose.offsetAndRotation(5.9F, 9.4413F, -6.6F, 0.1F, 0.08F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(0, 64).addBox(-3.0F, -0.25F, -3.0F, 6.0F, 7.0F, 6.0F, new CubeDeformation(-0.076F, 0.15F, 0.196F)),
                PartPose.offsetAndRotation(0.0F, 6.132F, 0.0F, -0.16F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(108, 75).addBox(-3.5F, -0.24F, -5.956F, 7.0F, 3.0F, 9.0F, new CubeDeformation(0.0F, -0.24F, 0.05F))
                .texOffs(132, 91).addBox(-3.625F, 0.555F, -6.256F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(138, 91).addBox(-3.125F, 1.2892F, -8.206F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(144, 91).addBox(-1.875F, 0.555F, -6.606F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(150, 91).addBox(-1.375F, 1.2892F, -8.556F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(156, 91).addBox(-0.125F, 0.555F, -6.606F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(0, 92).addBox(0.375F, 1.2892F, -8.556F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(6, 92).addBox(1.625F, 0.555F, -6.256F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(12, 92).addBox(2.125F, 1.2892F, -8.206F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 5.948F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition lThigh = animal.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(94, 26).addBox(-4.0F, -4.136F, -5.3531F, 8.0F, 10.0F, 11.0F, new CubeDeformation(-0.1811F, 0.184F, -0.2123F))
                .texOffs(44, 48).addBox(-4.5F, -2.492F, -3.7797F, 9.0F, 7.0F, 8.0F, new CubeDeformation(-0.0936F, 0.1F, 0.0392F)),
                PartPose.offsetAndRotation(5.6F, 10.744F, 9.6F, -0.14F, -0.08F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(176, 62).addBox(-3.0F, -0.476F, -3.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0845F, 0.024F, -0.1218F)),
                PartPose.offsetAndRotation(0.0F, 5.184F, 0.2F, 0.42F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(86, 76).addBox(-2.5F, -0.272F, -3.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.1438F, 0.228F, -0.0624F)),
                PartPose.offsetAndRotation(0.0F, 5.184F, 0.2F, -0.28F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(108, 62).addBox(-3.5F, -0.24F, -6.68F, 7.0F, 3.0F, 10.0F, new CubeDeformation(0.0F, -0.24F, 0.25F))
                .texOffs(220, 87).addBox(-3.625F, 0.555F, -7.18F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(162, 90).addBox(-3.125F, 1.2892F, -9.13F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(196, 90).addBox(-1.875F, 0.555F, -7.53F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(202, 90).addBox(-1.375F, 1.2892F, -9.48F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(208, 90).addBox(-0.125F, 0.555F, -7.53F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(214, 90).addBox(0.375F, 1.2892F, -9.48F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(220, 90).addBox(1.625F, 0.555F, -7.18F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(126, 91).addBox(2.125F, 1.2892F, -9.13F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F)),
                PartPose.offset(0.0F, 0.648F, 0.0F));
        PartDefinition rArm = animal.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(226, 41).addBox(-3.5F, -3.894F, -4.0F, 7.0F, 11.0F, 8.0F, new CubeDeformation(-0.1F, -0.098F, 0.216F))
                .texOffs(78, 62).addBox(-4.0F, -2.186F, -3.364F, 8.0F, 7.0F, 7.0F, new CubeDeformation(-0.056F, 0.15F, -0.236F)),
                PartPose.offsetAndRotation(-5.9F, 9.4413F, -6.6F, 0.1F, -0.08F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(202, 74).addBox(-3.0F, -0.25F, -3.0F, 6.0F, 7.0F, 6.0F, new CubeDeformation(-0.076F, 0.15F, 0.196F)),
                PartPose.offsetAndRotation(0.0F, 6.132F, 0.0F, -0.16F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(140, 75).addBox(-3.5F, -0.24F, -5.956F, 7.0F, 3.0F, 9.0F, new CubeDeformation(0.0F, -0.24F, 0.05F))
                .texOffs(112, 92).addBox(-3.625F, 0.555F, -6.256F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(118, 92).addBox(-3.125F, 1.2892F, -8.206F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(168, 92).addBox(-1.875F, 0.555F, -6.606F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(174, 92).addBox(-1.375F, 1.2892F, -8.556F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(180, 92).addBox(-0.125F, 0.555F, -6.606F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(186, 92).addBox(0.375F, 1.2892F, -8.556F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(226, 92).addBox(1.625F, 0.555F, -6.256F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(232, 92).addBox(2.125F, 1.2892F, -8.206F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 5.948F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rThigh = animal.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(132, 26).addBox(-4.0F, -4.136F, -5.3531F, 8.0F, 10.0F, 11.0F, new CubeDeformation(-0.1811F, 0.184F, -0.2123F))
                .texOffs(0, 49).addBox(-4.5F, -2.492F, -3.7797F, 9.0F, 7.0F, 8.0F, new CubeDeformation(-0.0936F, 0.1F, 0.0392F)),
                PartPose.offsetAndRotation(-5.6F, 10.744F, 9.6F, -0.14F, 0.08F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(34, 63).addBox(-3.0F, -0.476F, -3.5F, 6.0F, 6.0F, 7.0F, new CubeDeformation(0.0845F, 0.024F, -0.1218F)),
                PartPose.offsetAndRotation(0.0F, 5.184F, 0.2F, 0.42F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(0, 77).addBox(-2.5F, -0.272F, -3.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.1438F, 0.228F, -0.0624F)),
                PartPose.offsetAndRotation(0.0F, 5.184F, 0.2F, -0.28F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(142, 62).addBox(-3.5F, -0.24F, -6.68F, 7.0F, 3.0F, 10.0F, new CubeDeformation(0.0F, -0.24F, 0.25F))
                .texOffs(24, 92).addBox(-3.625F, 0.555F, -7.18F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(30, 92).addBox(-3.125F, 1.2892F, -9.13F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(36, 92).addBox(-1.875F, 0.555F, -7.53F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(42, 92).addBox(-1.375F, 1.2892F, -9.48F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(48, 92).addBox(-0.125F, 0.555F, -7.53F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(54, 92).addBox(0.375F, 1.2892F, -9.48F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F))
                .texOffs(100, 92).addBox(1.625F, 0.555F, -7.18F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.185F, -0.075F, 0.1F))
                .texOffs(106, 92).addBox(2.125F, 1.2892F, -9.13F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.0968F, 0.15F)),
                PartPose.offset(0.0F, 0.648F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float rear = AnimMath.smooth(entity.getStandingAnimationScale(partial));
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, 0F, rear,
                0F, 0F, 0F, 0F, 0F, 0F, 0F, AnimMath.seed(entity));
    }
}
