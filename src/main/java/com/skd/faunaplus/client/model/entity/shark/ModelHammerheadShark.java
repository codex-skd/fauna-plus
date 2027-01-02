/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelHammerheadShark extends ModelSharkBase {

    public ModelHammerheadShark(ModelPart root) {
        super(root, 1F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-3.5F, -5.4494F, -11.275F, 7.0F, 11.0F, 5.0F, new CubeDeformation(-0.0267F, 0.0455F, 0.085F))
                .texOffs(92, 15).addBox(-5.5F, -3.9494F, -11.275F, 11.0F, 8.0F, 5.0F, new CubeDeformation(0.1021F, -0.2291F, 0.125F))
                .texOffs(0, 0).addBox(-3.5F, -5.9818F, -6.325F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.0122F, -0.2273F, 0.085F))
                .texOffs(24, 16).addBox(-5.5F, -3.9818F, -6.325F, 11.0F, 8.0F, 5.0F, new CubeDeformation(0.1649F, -0.0746F, 0.125F))
                .texOffs(48, 0).addBox(-3.5F, -5.5F, -1.375F, 7.0F, 11.0F, 5.0F, new CubeDeformation(-0.0941F, 0.1861F, 0.085F))
                .texOffs(92, 28).addBox(-5.5F, -4.0F, -1.375F, 11.0F, 8.0F, 5.0F, new CubeDeformation(-0.0066F, -0.1334F, 0.125F))
                .texOffs(96, 0).addBox(-3.0F, -5.0F, 3.575F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.1143F, 0.1994F, 0.085F))
                .texOffs(32, 29).addBox(-5.0F, -3.5F, 3.575F, 10.0F, 7.0F, 5.0F, new CubeDeformation(0.0231F, 0.0356F, 0.125F))
                .texOffs(122, 78).addBox(5.0755F, -3.3941F, -11.25F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.2156F, -0.15F))
                .texOffs(24, 79).addBox(-6.0755F, -3.3941F, -11.25F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.2156F, -0.15F))
                .texOffs(124, 86).addBox(5.1673F, -3.0948F, -9.85F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.2112F, -0.15F))
                .texOffs(46, 93).addBox(-6.1673F, -3.0948F, -9.85F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.2112F, -0.15F))
                .texOffs(50, 93).addBox(5.1851F, -3.3032F, -8.45F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.0413F, -0.15F))
                .texOffs(54, 93).addBox(-6.1851F, -3.3032F, -8.45F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.0413F, -0.15F))
                .texOffs(58, 93).addBox(5.2028F, -3.5165F, -7.05F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.1334F, -0.15F))
                .texOffs(62, 93).addBox(-6.2028F, -3.5165F, -7.05F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.1334F, -0.15F))
                .texOffs(122, 93).addBox(5.2205F, -3.2345F, -5.65F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.1871F, -0.15F))
                .texOffs(22, 94).addBox(-6.2205F, -3.2345F, -5.65F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.1871F, -0.15F)),
                PartPose.offset(0.0F, 15.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(62, 29).addBox(-3.0F, -3.7095F, -10.7F, 6.0F, 5.0F, 7.0F, new CubeDeformation(-0.0542F, -0.1105F, -0.24F))
                .texOffs(46, 41).addBox(-5.0F, -2.7095F, -10.7F, 10.0F, 3.0F, 7.0F, new CubeDeformation(-0.2486F, 0.1249F, -0.2F))
                .texOffs(72, 0).addBox(-3.5F, -4.941F, -4.45F, 7.0F, 10.0F, 5.0F, new CubeDeformation(-0.2311F, -0.2084F, -0.29F))
                .texOffs(0, 29).addBox(-5.5F, -3.441F, -4.45F, 11.0F, 7.0F, 5.0F, new CubeDeformation(-0.2275F, -0.2417F, -0.25F))
                .texOffs(80, 105).addBox(-4.0F, 0.83F, -10.125F, 8.0F, 1.0F, 3.0F, new CubeDeformation(-0.239F, -0.2F, 0.075F))
                .texOffs(124, 104).addBox(3.461F, 0.93F, -9.6775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(124, 106).addBox(3.461F, 0.93F, -8.1025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(124, 108).addBox(-4.461F, 0.93F, -9.6775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(124, 110).addBox(-4.461F, 0.93F, -8.1025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(102, 105).addBox(-4.0F, 0.83F, -7.015F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.1068F, -0.2F, 0.035F))
                .texOffs(124, 112).addBox(3.8068F, 0.93F, -6.5275F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(124, 114).addBox(3.8068F, 0.93F, -4.9725F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.07F))
                .texOffs(124, 116).addBox(-4.8068F, 0.93F, -6.5275F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(36, 117).addBox(-4.8068F, 0.93F, -4.9725F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.07F))
                .texOffs(40, 117).addBox(-3.416F, 1.0F, -10.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(44, 117).addBox(-1.472F, 1.0F, -10.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(48, 117).addBox(0.472F, 1.0F, -10.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(52, 117).addBox(2.416F, 1.0F, -10.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F)),
                PartPose.offset(0.0F, 0.0F, -11.4F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(56, 78).addBox(-2.0F, -1.5738F, -4.6F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.1204F, 0.1225F, -0.14F))
                .texOffs(28, 79).addBox(-3.5F, -1.0738F, -4.6F, 7.0F, 2.0F, 5.0F, new CubeDeformation(-0.08F, 0.1033F, -0.1F))
                .texOffs(104, 41).addBox(0.125F, -1.89F, -4.26F, 4.0F, 3.0F, 7.0F, new CubeDeformation(0.125F, 0.01F, 0.16F))
                .texOffs(46, 51).addBox(-4.125F, -1.89F, -4.26F, 4.0F, 3.0F, 7.0F, new CubeDeformation(0.125F, 0.01F, 0.16F))
                .texOffs(68, 51).addBox(4.375F, -1.85F, -4.05F, 4.0F, 3.0F, 7.0F, new CubeDeformation(0.125F, -0.07F, -0.05F))
                .texOffs(90, 51).addBox(-8.375F, -1.85F, -4.05F, 4.0F, 3.0F, 7.0F, new CubeDeformation(0.125F, -0.07F, -0.05F))
                .texOffs(92, 61).addBox(8.625F, -1.85F, -3.4F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.125F, -0.19F, 0.2F))
                .texOffs(16, 62).addBox(-12.625F, -1.85F, -3.4F, 4.0F, 3.0F, 6.0F, new CubeDeformation(0.125F, -0.19F, 0.2F))
                .texOffs(56, 70).addBox(12.875F, -1.35F, -2.75F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.125F, 0.19F, -0.05F))
                .texOffs(76, 70).addBox(-16.875F, -1.35F, -2.75F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.125F, 0.19F, -0.05F))
                .texOffs(0, 72).addBox(16.9F, -1.9F, -3.1F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, -0.2F))
                .texOffs(6, 114).addBox(17.45F, -1.3F, -1.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.1F, -0.1F))
                .texOffs(110, 78).addBox(-17.9F, -1.9F, -3.1F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, -0.2F))
                .texOffs(12, 114).addBox(-18.45F, -1.3F, -1.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.1F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, -10.5F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(68, 61).addBox(-2.5F, 0.0322F, -6.5F, 5.0F, 2.0F, 7.0F, new CubeDeformation(0.2102F, -0.0078F, -0.24F))
                .texOffs(36, 61).addBox(-4.5F, -0.1498F, -6.5F, 9.0F, 2.0F, 7.0F, new CubeDeformation(-0.1288F, -0.1498F, -0.2F))
                .texOffs(102, 109).addBox(-3.5F, -0.55F, -5.725F, 7.0F, 1.0F, 3.0F, new CubeDeformation(0.061F, -0.25F, 0.075F))
                .texOffs(56, 117).addBox(2.991F, -0.77F, -4.9275F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(60, 117).addBox(2.991F, -0.77F, -3.3525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(64, 117).addBox(-3.991F, -0.77F, -4.9275F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(68, 117).addBox(-3.991F, -0.77F, -3.3525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(80, 109).addBox(-4.0F, -0.55F, -2.575F, 8.0F, 1.0F, 3.0F, new CubeDeformation(-0.0932F, -0.25F, 0.075F))
                .texOffs(72, 117).addBox(3.3368F, -0.77F, -1.7775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(76, 117).addBox(3.3368F, -0.77F, -0.2025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(80, 117).addBox(-4.3368F, -0.77F, -1.7775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(84, 117).addBox(-4.3368F, -0.77F, -0.2025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(88, 117).addBox(-3.416F, -0.77F, -6.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(92, 117).addBox(-1.472F, -0.77F, -6.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(96, 117).addBox(0.472F, -0.77F, -6.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(100, 117).addBox(2.416F, -0.77F, -6.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F)),
                PartPose.offset(0.0F, 1.68F, -4.2F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(72, 15).addBox(-2.5F, -4.5179F, 0.2F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.1896F, -0.0276F, 0.16F))
                .texOffs(18, 41).addBox(-4.5F, -3.0179F, 0.2F, 9.0F, 6.0F, 5.0F, new CubeDeformation(-0.1619F, 0.0412F, 0.2F))
                .texOffs(0, 41).addBox(-2.0F, -3.5537F, 5.3F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.1318F, 0.0052F, 0.16F))
                .texOffs(80, 41).addBox(-3.5F, -2.5537F, 5.3F, 7.0F, 5.0F, 5.0F, new CubeDeformation(-0.0617F, -0.1164F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 8.4F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(112, 51).addBox(-1.5F, -2.559F, -0.1F, 3.0F, 5.0F, 5.0F, new CubeDeformation(0.1749F, 0.2372F, -0.14F))
                .texOffs(36, 70).addBox(-2.5F, -2.059F, -0.1F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.2014F, -0.1387F, -0.1F))
                .texOffs(0, 63).addBox(-1.5F, -2.0579F, 4.4F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.2334F, 0.0566F, -0.14F))
                .texOffs(74, 78).addBox(-2.0F, -1.5579F, 4.4F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0428F, -0.1015F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, 10.2F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 53).addBox(-1.0F, -2.0211F, 0.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0678F, -0.2384F, -0.04F))
                .texOffs(92, 78).addBox(-1.5F, -1.0211F, 0.0F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.2222F, 0.1979F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, 9.0F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(0, 87).addBox(-0.5F, 0.0F, -2.552F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.15F, 0.0F, -0.2F))
                .texOffs(12, 79).addBox(-0.5F, -3.0833F, -2.1421F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.15F, 0.0833F, 0.0699F))
                .texOffs(26, 93).addBox(-0.5F, -6.25F, -1.6862F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, 0.0833F, 0.2458F))
                .texOffs(36, 93).addBox(-0.5F, -9.4167F, -1.686F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, 0.0833F, -0.034F))
                .texOffs(106, 99).addBox(-0.5F, -12.5833F, -1.1635F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.15F, 0.0833F, 0.2085F))
                .texOffs(114, 99).addBox(-0.5F, -15.75F, -1.1266F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.15F, 0.0833F, -0.0346F))
                .texOffs(122, 99).addBox(-0.5F, -18.9167F, -0.579F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.15F, 0.0833F, 0.233F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.7F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(0, 94).addBox(-0.5F, -1.0F, -2.1192F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, 0.0F, -0.12F))
                .texOffs(96, 99).addBox(-0.5F, 0.0F, -1.7113F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.05F, 0.0F, 0.1094F))
                .texOffs(64, 105).addBox(-0.5F, 2.0F, -1.2353F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, 0.0F, 0.2284F))
                .texOffs(72, 105).addBox(-0.5F, 4.0F, -1.2072F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, 0.0F, -0.1005F))
                .texOffs(0, 114).addBox(-0.5F, 6.0F, -0.653F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.05F, 0.0F, 0.0967F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(86, 99).addBox(-0.5F, -0.25F, -1.664F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.25F, 0.1F))
                .texOffs(46, 105).addBox(-0.5F, -0.84F, -1.7913F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.16F, -0.1197F))
                .texOffs(108, 113).addBox(-0.5F, -1.52F, -1.4158F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.16F, 0.071F))
                .texOffs(116, 113).addBox(-0.5F, -2.2F, -1.498F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.16F, -0.196F))
                .texOffs(24, 117).addBox(-0.5F, -2.88F, -1.0591F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.16F, 0.0581F))
                .texOffs(30, 117).addBox(-0.5F, -3.56F, -1.1064F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.16F, -0.174F)),
                PartPose.offsetAndRotation(0.0F, -2.6803F, 3.0F, -0.7F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(12, 94).addBox(-0.5F, -1.75F, -1.68F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.04F, -0.25F, 0.0F))
                .texOffs(36, 105).addBox(-0.5F, -0.18F, -1.8012F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.18F, -0.2092F))
                .texOffs(100, 113).addBox(-0.5F, 0.46F, -1.4198F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.18F, -0.0038F))
                .texOffs(66, 114).addBox(-0.5F, 1.1F, -0.9981F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.18F, 0.2419F))
                .texOffs(72, 114).addBox(-0.5F, 1.74F, -1.0563F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.18F, 0.0077F))
                .texOffs(18, 117).addBox(-0.5F, 2.38F, -1.1013F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.18F, -0.2133F)),
                PartPose.offsetAndRotation(0.0F, 2.5623F, 3.0F, 0.7F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(24, 100).addBox(-1.75F, -0.725F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(36, 100).addBox(-1.75F, -0.275F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(30, 110).addBox(0.0F, -0.725F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.225F, 0.0646F))
                .texOffs(40, 110).addBox(0.0F, -0.275F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.04F, -0.275F, -0.0854F))
                .texOffs(26, 114).addBox(2.0F, -0.725F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.225F, -0.0486F))
                .texOffs(34, 114).addBox(2.0F, -0.275F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.04F, -0.275F, -0.1986F)),
                PartPose.offsetAndRotation(3.661F, 2.124F, 1.2F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(12, 105).addBox(-0.25F, -0.725F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(24, 105).addBox(-0.25F, -0.275F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(80, 113).addBox(-2.0F, -0.725F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.225F, 0.0646F))
                .texOffs(90, 113).addBox(-2.0F, -0.275F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.04F, -0.275F, -0.0854F))
                .texOffs(50, 114).addBox(-4.0F, -0.725F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.225F, -0.0486F))
                .texOffs(58, 114).addBox(-4.0F, -0.275F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.04F, -0.275F, -0.1986F)),
                PartPose.offsetAndRotation(-3.661F, 2.124F, 1.2F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(18, 52).addBox(-0.5F, -0.25F, -3.392F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.2F, -0.25F, -0.2F))
                .texOffs(112, 61).addBox(-0.5F, -2.2083F, -3.0962F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.2F, 0.2083F, -0.0435F))
                .texOffs(114, 70).addBox(-0.5F, -4.625F, -2.8013F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, 0.2083F, -0.0273F))
                .texOffs(14, 87).addBox(-0.5F, -7.0417F, -2.4403F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.2F, 0.2083F, 0.055F))
                .texOffs(66, 99).addBox(-0.5F, -9.4583F, -2.0462F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.2F, 0.2083F, 0.1705F))
                .texOffs(76, 99).addBox(-0.5F, -11.875F, -2.1304F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.2F, 0.2083F, -0.1924F))
                .texOffs(56, 105).addBox(-0.5F, -14.2917F, -1.6987F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, 0.2083F, -0.0394F)),
                PartPose.offsetAndRotation(0.0F, -5.8371F, -2.4F, -0.4F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(96, 70).addBox(-1.75F, -0.7925F, -2.972F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.25F, -0.1425F, -0.2F))
                .texOffs(28, 86).addBox(-1.75F, -0.1925F, -2.472F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.29F, -0.2075F, 0.15F))
                .texOffs(44, 86).addBox(0.1F, -0.7925F, -2.672F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, -0.1425F, -0.0452F))
                .texOffs(60, 86).addBox(0.1F, -0.1925F, -2.672F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.06F, -0.2075F, -0.1952F))
                .texOffs(66, 93).addBox(2.3F, -0.7925F, -2.3677F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.1F, -0.1425F, -0.0313F))
                .texOffs(80, 93).addBox(2.3F, -0.1925F, -2.3677F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.06F, -0.2075F, -0.1813F))
                .texOffs(0, 100).addBox(4.5F, -0.7925F, -1.9969F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.1F, -0.1425F, 0.0491F))
                .texOffs(12, 100).addBox(4.5F, -0.1925F, -1.9969F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.06F, -0.2075F, -0.1009F))
                .texOffs(0, 110).addBox(6.7F, -0.7925F, -1.5929F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F, -0.1425F, 0.1627F))
                .texOffs(10, 110).addBox(6.7F, -0.1925F, -1.5929F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.06F, -0.2075F, 0.0127F))
                .texOffs(20, 110).addBox(8.9F, -0.7925F, -1.6671F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F, -0.1425F, -0.2019F))
                .texOffs(18, 114).addBox(8.9F, -0.1925F, -1.1671F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.06F, -0.2075F, 0.1481F)),
                PartPose.offsetAndRotation(4.487F, 2.5276F, -8.4F, 0.0F, -0.5F, 0.42F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(16, 71).addBox(-0.25F, -0.7925F, -2.972F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.25F, -0.1425F, -0.2F))
                .texOffs(76, 86).addBox(-0.25F, -0.1925F, -2.472F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.29F, -0.2075F, 0.15F))
                .texOffs(92, 86).addBox(-2.1F, -0.7925F, -2.672F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, -0.1425F, -0.0452F))
                .texOffs(108, 86).addBox(-2.1F, -0.1925F, -2.672F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.06F, -0.2075F, -0.1952F))
                .texOffs(94, 93).addBox(-4.3F, -0.7925F, -2.3677F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.1F, -0.1425F, -0.0313F))
                .texOffs(108, 93).addBox(-4.3F, -0.1925F, -2.3677F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.06F, -0.2075F, -0.1813F))
                .texOffs(48, 100).addBox(-6.5F, -0.7925F, -1.9969F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.1F, -0.1425F, 0.0491F))
                .texOffs(0, 105).addBox(-6.5F, -0.1925F, -1.9969F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.06F, -0.2075F, -0.1009F))
                .texOffs(50, 110).addBox(-8.7F, -0.7925F, -1.5929F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F, -0.1425F, 0.1627F))
                .texOffs(60, 110).addBox(-8.7F, -0.1925F, -1.5929F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.06F, -0.2075F, 0.0127F))
                .texOffs(70, 110).addBox(-10.9F, -0.7925F, -1.6671F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F, -0.1425F, -0.2019F))
                .texOffs(42, 114).addBox(-10.9F, -0.1925F, -1.1671F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.06F, -0.2075F, 0.1481F)),
                PartPose.offsetAndRotation(-4.487F, 2.5276F, -8.4F, 0.0F, 0.5F, -0.42F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
