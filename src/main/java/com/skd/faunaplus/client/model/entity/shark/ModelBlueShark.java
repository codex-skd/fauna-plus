/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelBlueShark extends ModelSharkBase {

    public ModelBlueShark(ModelPart root) {
        super(root, 1F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.0F, -4.9562F, -12.37F, 6.0F, 10.0F, 6.0F, new CubeDeformation(-0.0751F, -0.2064F, -0.25F))
                .texOffs(0, 16).addBox(-4.5F, -3.4562F, -12.37F, 9.0F, 7.0F, 6.0F, new CubeDeformation(0.2176F, -0.2404F, -0.21F))
                .texOffs(24, 0).addBox(-3.0F, -4.9843F, -7.09F, 6.0F, 10.0F, 6.0F, new CubeDeformation(-0.0424F, -0.0101F, -0.25F))
                .texOffs(94, 14).addBox(-5.0F, -3.4843F, -7.09F, 10.0F, 7.0F, 6.0F, new CubeDeformation(-0.2296F, -0.1069F, -0.21F))
                .texOffs(48, 0).addBox(-3.0F, -5.0F, -1.81F, 6.0F, 10.0F, 6.0F, new CubeDeformation(-0.1319F, -0.0849F, -0.25F))
                .texOffs(30, 16).addBox(-4.5F, -3.5F, -1.81F, 9.0F, 7.0F, 6.0F, new CubeDeformation(0.126F, -0.1577F, -0.21F))
                .texOffs(72, 0).addBox(-2.5F, -4.5F, 3.47F, 5.0F, 9.0F, 6.0F, new CubeDeformation(0.1226F, -0.0056F, -0.25F))
                .texOffs(60, 16).addBox(-4.0F, -3.0F, 3.47F, 8.0F, 6.0F, 6.0F, new CubeDeformation(0.23F, 0.0562F, -0.21F))
                .texOffs(68, 72).addBox(4.207F, -2.9084F, -11.99F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.161F, -0.15F))
                .texOffs(72, 72).addBox(-5.207F, -2.9084F, -11.99F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.161F, -0.15F))
                .texOffs(76, 72).addBox(4.2844F, -3.0819F, -10.49F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.2241F, -0.15F))
                .texOffs(80, 72).addBox(-5.2844F, -3.0819F, -10.49F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.2241F, -0.15F))
                .texOffs(54, 73).addBox(4.2994F, -2.7621F, -8.99F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.1292F, -0.15F))
                .texOffs(120, 78).addBox(-5.2994F, -2.7621F, -8.99F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.1292F, -0.15F))
                .texOffs(124, 78).addBox(4.3144F, -2.9465F, -7.49F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, -0.0217F, -0.15F))
                .texOffs(0, 79).addBox(-5.3144F, -2.9465F, -7.49F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, -0.0217F, -0.15F))
                .texOffs(4, 79).addBox(4.3294F, -3.135F, -5.99F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, -0.1768F, -0.15F))
                .texOffs(8, 79).addBox(-5.3294F, -3.135F, -5.99F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, -0.1768F, -0.15F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 29).addBox(-2.5F, -3.3843F, -9.75F, 5.0F, 4.0F, 7.0F, new CubeDeformation(0.0594F, -0.0037F, -0.19F))
                .texOffs(46, 39).addBox(-4.0F, -2.8843F, -9.75F, 8.0F, 3.0F, 7.0F, new CubeDeformation(0.128F, -0.1425F, -0.15F))
                .texOffs(108, 27).addBox(-3.0F, -4.449F, -2.95F, 6.0F, 9.0F, 3.0F, new CubeDeformation(-0.2174F, -0.2488F, 0.21F))
                .texOffs(26, 49).addBox(-4.5F, -2.949F, -2.95F, 9.0F, 6.0F, 3.0F, new CubeDeformation(-0.012F, -0.1092F, 0.25F))
                .texOffs(0, 89).addBox(-3.5F, 0.262F, -9.2F, 7.0F, 1.0F, 3.0F, new CubeDeformation(-0.1377F, -0.2F, 0.1F))
                .texOffs(112, 97).addBox(3.0223F, 0.362F, -8.77F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F, -0.15F, -0.05F))
                .texOffs(92, 99).addBox(3.0223F, 0.362F, -7.17F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F, -0.15F, -0.05F))
                .texOffs(96, 99).addBox(-4.0223F, 0.362F, -8.77F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F, -0.15F, -0.05F))
                .texOffs(100, 99).addBox(-4.0223F, 0.362F, -7.17F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F, -0.15F, -0.05F))
                .texOffs(20, 89).addBox(-3.5F, 0.262F, -6.04F, 7.0F, 1.0F, 3.0F, new CubeDeformation(0.0538F, -0.2F, 0.06F))
                .texOffs(104, 99).addBox(3.2538F, 0.362F, -5.57F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(108, 99).addBox(3.2538F, 0.362F, -3.97F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(112, 99).addBox(-4.2538F, 0.362F, -5.57F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(116, 99).addBox(-4.2538F, 0.362F, -3.97F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(120, 99).addBox(-3.175F, 0.432F, -9.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(124, 99).addBox(-1.3917F, 0.432F, -9.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(0, 100).addBox(0.3917F, 0.432F, -9.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(4, 100).addBox(2.175F, 0.432F, -9.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(100, 93).addBox(3.581F, -1.6F, -8.36F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.325F, 0.0F, 0.0F))
                .texOffs(106, 93).addBox(-4.581F, -1.6F, -8.36F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.325F, 0.0F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -12.16F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(24, 29).addBox(-2.0F, -2.0F, -6.55F, 4.0F, 4.0F, 7.0F, new CubeDeformation(-0.0358F, -0.164F, -0.19F))
                .texOffs(0, 49).addBox(-3.0F, -1.0F, -6.55F, 6.0F, 2.0F, 7.0F, new CubeDeformation(0.168F, 0.2485F, -0.15F)),
                PartPose.offset(0.0F, 0.0F, -9.6F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(50, 49).addBox(-2.5F, 0.2053F, -6.55F, 5.0F, 2.0F, 7.0F, new CubeDeformation(-0.1454F, 0.1653F, -0.19F))
                .texOffs(0, 40).addBox(-4.0F, -0.0044F, -6.55F, 8.0F, 2.0F, 7.0F, new CubeDeformation(-0.2022F, -0.0044F, -0.15F))
                .texOffs(60, 89).addBox(-3.0F, -0.55F, -5.8F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.1623F, -0.25F, 0.1F))
                .texOffs(8, 100).addBox(2.5923F, -0.77F, -5.02F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(12, 100).addBox(2.5923F, -0.77F, -3.42F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(16, 100).addBox(-3.5923F, -0.77F, -5.02F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(20, 100).addBox(-3.5923F, -0.77F, -3.42F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(40, 89).addBox(-3.5F, -0.55F, -2.6F, 7.0F, 1.0F, 3.0F, new CubeDeformation(-0.1462F, -0.25F, 0.1F))
                .texOffs(24, 100).addBox(2.7838F, -0.77F, -1.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(28, 100).addBox(2.7838F, -0.77F, -0.22F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(32, 100).addBox(-3.7838F, -0.77F, -1.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(36, 100).addBox(-3.7838F, -0.77F, -0.22F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(40, 100).addBox(-3.175F, -0.81F, -6.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.11F, -0.29F))
                .texOffs(44, 100).addBox(-1.3917F, -0.81F, -6.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.11F, -0.29F))
                .texOffs(48, 100).addBox(0.3917F, -0.81F, -6.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.11F, -0.29F))
                .texOffs(52, 100).addBox(2.175F, -0.81F, -6.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.11F, -0.29F)),
                PartPose.offset(0.0F, 1.112F, -3.2F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-2.5F, -4.0155F, -0.13F, 5.0F, 8.0F, 6.0F, new CubeDeformation(-0.2351F, -0.134F, -0.17F))
                .texOffs(60, 28).addBox(-3.5F, -2.5155F, -0.13F, 7.0F, 5.0F, 6.0F, new CubeDeformation(0.1531F, 0.1289F, -0.13F))
                .texOffs(88, 27).addBox(-2.0F, -3.0464F, 5.31F, 4.0F, 6.0F, 6.0F, new CubeDeformation(-0.2048F, 0.0299F, -0.17F))
                .texOffs(76, 39).addBox(-3.0F, -2.0464F, 5.31F, 6.0F, 4.0F, 6.0F, new CubeDeformation(-0.1046F, 0.0604F, -0.13F)),
                PartPose.offset(0.0F, 0.0F, 8.96F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(100, 39).addBox(-1.5F, -2.551F, 0.05F, 3.0F, 5.0F, 5.0F, new CubeDeformation(-0.0896F, -0.134F, 0.01F))
                .texOffs(0, 58).addBox(-2.5F, -1.551F, 0.05F, 5.0F, 3.0F, 5.0F, new CubeDeformation(-0.2251F, 0.1089F, 0.05F))
                .texOffs(106, 49).addBox(-1.0F, -2.0501F, 4.85F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0666F, -0.2223F, 0.01F))
                .texOffs(32, 66).addBox(-1.5F, -1.0501F, 4.85F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.2203F, 0.2088F, 0.05F)),
                PartPose.offset(0.0F, 0.0F, 10.88F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(90, 49).addBox(-1.0F, -1.5182F, 0.2F, 2.0F, 3.0F, 6.0F, new CubeDeformation(-0.1008F, 0.0227F, 0.16F))
                .texOffs(20, 58).addBox(-1.5F, -1.0182F, 0.2F, 3.0F, 2.0F, 6.0F, new CubeDeformation(-0.0497F, 0.0354F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 9.6F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(32, 73).addBox(-0.5F, 0.0F, -2.068F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.15F, 0.0F, 0.2F))
                .texOffs(52, 58).addBox(-0.5F, -3.0833F, -2.1549F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.15F, 0.0833F, -0.0219F))
                .texOffs(48, 66).addBox(-0.5F, -6.25F, -1.6974F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, 0.0833F, 0.1656F))
                .texOffs(58, 72).addBox(-0.5F, -9.4167F, -1.6972F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, 0.0833F, -0.1042F))
                .texOffs(104, 78).addBox(-0.5F, -12.5833F, -1.1756F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.15F, 0.0833F, 0.1474F))
                .texOffs(112, 78).addBox(-0.5F, -15.75F, -1.14F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.15F, 0.0833F, -0.087F))
                .texOffs(118, 84).addBox(-0.5F, -18.9167F, -0.5941F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.15F, 0.0833F, 0.1889F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.74F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(116, 72).addBox(-0.5F, -1.0F, -2.1328F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, 0.0F, -0.205F))
                .texOffs(94, 78).addBox(-0.5F, 0.0F, -1.7216F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.05F, 0.0F, 0.0341F))
                .texOffs(102, 84).addBox(-0.5F, 2.0F, -1.2447F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, 0.0F, 0.1667F))
                .texOffs(110, 84).addBox(-0.5F, 4.0F, -1.2176F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, 0.0F, -0.1504F))
                .texOffs(112, 93).addBox(-0.5F, 6.0F, -0.6654F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.05F, 0.0F, 0.0575F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(94, 84).addBox(-0.5F, -0.25F, -1.26F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F, -0.25F, 0.0F))
                .texOffs(92, 93).addBox(-0.5F, -0.68F, -1.3509F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.32F, -0.1569F))
                .texOffs(74, 97).addBox(-0.5F, -1.04F, -0.9399F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.32F, 0.1221F))
                .texOffs(80, 97).addBox(-0.5F, -1.4F, -0.9986F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.32F, -0.0686F))
                .texOffs(86, 97).addBox(-0.5F, -1.76F, -1.0422F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.32F, -0.2442F))
                .texOffs(108, 97).addBox(-0.5F, -2.12F, -0.576F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.32F, 0.09F)),
                PartPose.offsetAndRotation(0.0F, -2.1566F, 4.48F, -0.7F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(78, 84).addBox(-0.5F, -1.75F, -1.26F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.04F, -0.25F, 0.0F))
                .texOffs(84, 93).addBox(-0.5F, -0.32F, -1.3509F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.32F, -0.1569F))
                .texOffs(56, 97).addBox(-0.5F, 0.04F, -0.9399F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.32F, 0.1221F))
                .texOffs(62, 97).addBox(-0.5F, 0.4F, -0.9986F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.32F, -0.0686F))
                .texOffs(68, 97).addBox(-0.5F, 0.76F, -1.0422F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.32F, -0.2442F))
                .texOffs(104, 97).addBox(-0.5F, 1.12F, -0.576F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.32F, 0.09F)),
                PartPose.offsetAndRotation(0.0F, 2.0546F, 4.48F, 0.7F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(54, 84).addBox(-1.75F, -0.725F, -1.712F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, -0.2F))
                .texOffs(24, 93).addBox(-1.75F, -0.275F, -1.212F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.29F, -0.275F, 0.15F))
                .texOffs(34, 93).addBox(-0.15F, -0.725F, -1.4059F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.225F, -0.0919F))
                .texOffs(44, 93).addBox(-0.15F, -0.275F, -1.4059F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.19F, -0.275F, -0.2419F))
                .texOffs(40, 97).addBox(1.55F, -0.725F, -1.0618F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.225F, -0.1438F))
                .texOffs(92, 97).addBox(1.55F, -0.275F, -0.5618F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.19F, -0.275F, 0.2062F)),
                PartPose.offsetAndRotation(2.9403F, 1.7442F, 2.56F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(66, 84).addBox(-0.25F, -0.725F, -1.712F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, -0.2F))
                .texOffs(54, 93).addBox(-0.25F, -0.275F, -1.212F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.29F, -0.275F, 0.15F))
                .texOffs(64, 93).addBox(-1.85F, -0.725F, -1.4059F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.225F, -0.0919F))
                .texOffs(74, 93).addBox(-1.85F, -0.275F, -1.4059F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.19F, -0.275F, -0.2419F))
                .texOffs(48, 97).addBox(-3.55F, -0.725F, -1.0618F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.225F, -0.1438F))
                .texOffs(98, 97).addBox(-3.55F, -0.275F, -0.5618F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.19F, -0.275F, 0.2062F)),
                PartPose.offsetAndRotation(-2.9403F, 1.7442F, 2.56F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(74, 49).addBox(-0.5F, -0.25F, -2.94F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.2F, -0.25F, 0.0F))
                .texOffs(38, 58).addBox(-0.5F, -1.8F, -2.6521F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, -0.2F, 0.1339F))
                .texOffs(114, 65).addBox(-0.5F, -3.4F, -2.3597F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.2F, -0.2F, 0.1183F))
                .texOffs(44, 73).addBox(-0.5F, -5.0F, -1.9967F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.2F, -0.2F, 0.1733F))
                .texOffs(84, 78).addBox(-0.5F, -6.6F, -2.0986F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.2F, -0.2F, -0.2366F))
                .texOffs(86, 84).addBox(-0.5F, -8.2F, -1.6773F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, -0.2F, -0.1233F)),
                PartPose.offsetAndRotation(0.0F, -4.845F, 1.92F, -0.42F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(82, 65).addBox(-1.75F, -0.7925F, -2.488F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.25F, -0.1425F, 0.2F))
                .texOffs(98, 65).addBox(-1.75F, -0.1925F, -2.488F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.29F, -0.2075F, 0.05F))
                .texOffs(64, 58).addBox(-0.1429F, -0.7925F, -2.6587F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1429F, -0.1425F, -0.0712F))
                .texOffs(82, 58).addBox(-0.1429F, -0.1925F, -2.6587F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.2212F))
                .texOffs(84, 72).addBox(2.5714F, -0.7925F, -2.3395F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1429F, -0.1425F, 0.0468F))
                .texOffs(100, 72).addBox(2.5714F, -0.1925F, -2.3395F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.1032F))
                .texOffs(12, 79).addBox(5.2857F, -0.7925F, -1.9681F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1429F, -0.1425F, 0.2171F))
                .texOffs(26, 79).addBox(5.2857F, -0.1925F, -1.9681F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1829F, -0.2075F, 0.0671F))
                .texOffs(40, 79).addBox(8.0F, -0.7925F, -2.0705F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1429F, -0.1425F, -0.0865F))
                .texOffs(54, 79).addBox(8.0F, -0.1925F, -2.0705F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.2365F))
                .texOffs(78, 89).addBox(10.7143F, -0.7925F, -1.6559F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1429F, -0.1425F, 0.127F))
                .texOffs(90, 89).addBox(10.7143F, -0.1925F, -1.6559F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.023F))
                .texOffs(102, 89).addBox(13.4286F, -0.7925F, -1.7287F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1429F, -0.1425F, -0.147F))
                .texOffs(118, 93).addBox(13.4286F, -0.1925F, -1.2287F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.1829F, -0.2075F, 0.203F))
                .texOffs(118, 96).addBox(16.1429F, -0.7925F, -1.2916F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.1429F, -0.1425F, 0.0889F))
                .texOffs(0, 97).addBox(16.1429F, -0.1925F, -1.2916F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.0611F)),
                PartPose.offsetAndRotation(3.7837F, 2.194F, -8.32F, 0.0F, -0.55F, 0.36F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(0, 66).addBox(-0.25F, -0.7925F, -2.488F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.25F, -0.1425F, 0.2F))
                .texOffs(16, 66).addBox(-0.25F, -0.1925F, -2.488F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.29F, -0.2075F, 0.05F))
                .texOffs(100, 58).addBox(-2.8571F, -0.7925F, -2.6587F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1429F, -0.1425F, -0.0712F))
                .texOffs(64, 65).addBox(-2.8571F, -0.1925F, -2.6587F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.2212F))
                .texOffs(0, 73).addBox(-5.5714F, -0.7925F, -2.3395F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1429F, -0.1425F, 0.0468F))
                .texOffs(16, 73).addBox(-5.5714F, -0.1925F, -2.3395F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.1032F))
                .texOffs(68, 79).addBox(-8.2857F, -0.7925F, -1.9681F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1429F, -0.1425F, 0.2171F))
                .texOffs(12, 84).addBox(-8.2857F, -0.1925F, -1.9681F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1829F, -0.2075F, 0.0671F))
                .texOffs(26, 84).addBox(-11.0F, -0.7925F, -2.0705F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1429F, -0.1425F, -0.0865F))
                .texOffs(40, 84).addBox(-11.0F, -0.1925F, -2.0705F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.2365F))
                .texOffs(114, 89).addBox(-13.7143F, -0.7925F, -1.6559F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1429F, -0.1425F, 0.127F))
                .texOffs(0, 93).addBox(-13.7143F, -0.1925F, -1.6559F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.023F))
                .texOffs(12, 93).addBox(-16.4286F, -0.7925F, -1.7287F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1429F, -0.1425F, -0.147F))
                .texOffs(10, 97).addBox(-16.4286F, -0.1925F, -1.2287F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.1829F, -0.2075F, 0.203F))
                .texOffs(20, 97).addBox(-19.1429F, -0.7925F, -1.2916F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.1429F, -0.1425F, 0.0889F))
                .texOffs(30, 97).addBox(-19.1429F, -0.1925F, -1.2916F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.1829F, -0.2075F, -0.0611F)),
                PartPose.offsetAndRotation(-3.7837F, 2.194F, -8.32F, 0.0F, 0.55F, -0.36F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
