/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelMakoShark extends ModelSharkBase {

    public ModelMakoShark(ModelPart root) {
        super(root, 1.35F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-3.5F, -5.4485F, -11.7212F, 7.0F, 11.0F, 5.0F, new CubeDeformation(-0.0876F, 0.1395F, 0.2088F))
                .texOffs(48, 16).addBox(-5.5F, -3.9485F, -11.7212F, 11.0F, 8.0F, 5.0F, new CubeDeformation(0.0039F, -0.1651F, 0.2488F))
                .texOffs(0, 0).addBox(-3.5F, -5.9815F, -6.5237F, 7.0F, 12.0F, 5.0F, new CubeDeformation(-0.0494F, -0.1295F, 0.2087F))
                .texOffs(0, 17).addBox(-5.5F, -3.9815F, -6.5237F, 11.0F, 8.0F, 5.0F, new CubeDeformation(0.0655F, -0.0081F, 0.2487F))
                .texOffs(24, 0).addBox(-3.5F, -6.0136F, -1.3263F, 7.0F, 12.0F, 5.0F, new CubeDeformation(-0.1381F, -0.2039F, 0.2087F))
                .texOffs(32, 29).addBox(-5.5F, -3.9936F, -1.3263F, 11.0F, 8.0F, 5.0F, new CubeDeformation(-0.0776F, -0.0787F, 0.2487F))
                .texOffs(72, 0).addBox(-3.0F, -5.5445F, 3.8712F, 6.0F, 11.0F, 5.0F, new CubeDeformation(0.1112F, -0.168F, 0.2088F))
                .texOffs(84, 29).addBox(-5.0F, -3.5445F, 3.8712F, 10.0F, 7.0F, 5.0F, new CubeDeformation(0.0181F, 0.1258F, 0.2488F))
                .texOffs(102, 53).addBox(4.883F, -3.2572F, -12.1F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.445F, -0.0738F, -0.17F))
                .texOffs(106, 53).addBox(-5.883F, -3.2572F, -12.1F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.445F, -0.0738F, -0.17F))
                .texOffs(66, 61).addBox(5.0658F, -3.4655F, -10.62F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.425F, -0.1111F, -0.15F))
                .texOffs(70, 61).addBox(-6.0658F, -3.4655F, -10.62F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.425F, -0.1111F, -0.15F))
                .texOffs(118, 61).addBox(5.0836F, -3.2103F, -9.12F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, 0.1841F, -0.15F))
                .texOffs(122, 61).addBox(-6.0836F, -3.2103F, -9.12F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, 0.1841F, -0.15F))
                .texOffs(118, 69).addBox(5.1014F, -3.4611F, -7.62F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.0267F, -0.15F))
                .texOffs(122, 69).addBox(-6.1014F, -3.4611F, -7.62F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.0267F, -0.15F))
                .texOffs(36, 70).addBox(5.1192F, -3.7177F, -6.12F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.2433F, -0.15F))
                .texOffs(40, 70).addBox(-6.1192F, -3.7177F, -6.12F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.2433F, -0.15F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(84, 41).addBox(-3.0F, -3.9486F, -10.28F, 6.0F, 5.0F, 7.0F, new CubeDeformation(-0.2422F, -0.2114F, 0.075F))
                .texOffs(0, 53).addBox(-4.5F, -2.9486F, -10.28F, 9.0F, 3.0F, 7.0F, new CubeDeformation(-0.052F, 0.0562F, 0.115F))
                .texOffs(94, 15).addBox(-3.0F, -4.94F, -3.5825F, 6.0F, 10.0F, 4.0F, new CubeDeformation(0.167F, -0.0714F, -0.1575F))
                .texOffs(0, 42).addBox(-5.0F, -3.44F, -3.5825F, 10.0F, 7.0F, 4.0F, new CubeDeformation(0.108F, -0.1486F, -0.1175F))
                .texOffs(88, 94).addBox(-3.5F, 0.49F, -9.8625F, 7.0F, 1.0F, 3.0F, new CubeDeformation(-0.1412F, -0.2F, 0.2325F))
                .texOffs(118, 102).addBox(3.0588F, 0.89F, -9.5252F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(122, 102).addBox(3.0588F, 0.89F, -7.7927F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(0, 103).addBox(-4.0588F, 0.89F, -9.5252F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(4, 103).addBox(-4.0588F, 0.89F, -7.7927F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(88, 90).addBox(-4.0F, 0.49F, -6.4375F, 8.0F, 1.0F, 3.0F, new CubeDeformation(-0.1603F, -0.2F, 0.1925F))
                .texOffs(8, 103).addBox(3.5397F, 0.89F, -6.0602F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(12, 103).addBox(3.5397F, 0.89F, -4.3277F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(16, 103).addBox(-4.5397F, 0.89F, -6.0602F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(20, 103).addBox(-4.5397F, 0.89F, -4.3277F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(46, 102).addBox(-3.0637F, 0.52F, -10.545F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.22F, -0.25F))
                .texOffs(50, 102).addBox(-1.3546F, 0.52F, -10.545F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.22F, -0.25F))
                .texOffs(54, 102).addBox(0.3546F, 0.52F, -10.545F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.22F, -0.25F))
                .texOffs(58, 102).addBox(2.0637F, 0.52F, -10.545F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.22F, -0.25F))
                .texOffs(16, 99).addBox(3.761F, -1.7F, -8.875F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.345F, 0.15F, 0.15F))
                .texOffs(22, 99).addBox(-4.761F, -1.7F, -8.875F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.345F, 0.15F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, -11.97F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(32, 53).addBox(-1.5F, -1.5F, -5.5275F, 3.0F, 3.0F, 6.0F, new CubeDeformation(-0.0383F, 0.12F, -0.2125F))
                .texOffs(74, 62).addBox(-2.5F, -1.0F, -5.5275F, 5.0F, 2.0F, 6.0F, new CubeDeformation(-0.1424F, 0.1016F, -0.1725F)),
                PartPose.offset(0.0F, 0.0F, -10.395F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(54, 42).addBox(-2.5F, -0.2214F, -6.815F, 5.0F, 3.0F, 7.0F, new CubeDeformation(0.0371F, -0.2614F, 0.075F))
                .texOffs(54, 52).addBox(-4.0F, 0.0572F, -6.815F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.0922F, 0.0572F, 0.115F))
                .texOffs(0, 95).addBox(-3.0F, -0.55F, -6.1975F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.1588F, -0.25F, 0.2325F))
                .texOffs(62, 102).addBox(2.5888F, -1.57F, -5.5102F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(66, 102).addBox(2.5888F, -1.57F, -3.7777F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(70, 102).addBox(-3.5888F, -1.57F, -5.5102F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(74, 102).addBox(-3.5888F, -1.57F, -3.7777F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(108, 94).addBox(-3.5F, -0.55F, -2.7325F, 7.0F, 1.0F, 3.0F, new CubeDeformation(0.1397F, -0.25F, 0.2325F))
                .texOffs(78, 102).addBox(3.0697F, -1.57F, -2.0452F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(82, 102).addBox(3.0697F, -1.57F, -0.3127F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(86, 102).addBox(-4.0697F, -1.57F, -2.0452F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(90, 102).addBox(-4.0697F, -1.57F, -0.3127F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(94, 102).addBox(-3.0637F, -1.57F, -7.08F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.27F, -0.29F))
                .texOffs(98, 102).addBox(-1.3546F, -1.57F, -7.08F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.27F, -0.29F))
                .texOffs(102, 102).addBox(0.3546F, -1.57F, -7.08F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.27F, -0.29F))
                .texOffs(106, 102).addBox(2.0637F, -1.57F, -7.08F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.27F, -0.29F)),
                PartPose.offset(0.0F, 1.34F, -3.465F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-2.5F, -4.56F, -0.1725F, 5.0F, 9.0F, 6.0F, new CubeDeformation(0.2119F, 0.0536F, -0.2125F))
                .texOffs(0, 30).addBox(-4.5F, -3.06F, -0.1725F, 9.0F, 6.0F, 6.0F, new CubeDeformation(-0.126F, 0.0964F, -0.1725F))
                .texOffs(64, 29).addBox(-2.0F, -3.56F, 5.1825F, 4.0F, 7.0F, 6.0F, new CubeDeformation(0.1638F, -0.0393F, -0.2125F))
                .texOffs(28, 42).addBox(-3.5F, -2.56F, 5.1825F, 7.0F, 5.0F, 6.0F, new CubeDeformation(-0.01F, -0.1467F, -0.1725F)),
                PartPose.offset(0.0F, 0.0F, 8.82F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(110, 51).addBox(-2.0F, -2.5311F, 0.0125F, 4.0F, 5.0F, 5.0F, new CubeDeformation(-0.1846F, 0.0189F, -0.0275F))
                .texOffs(96, 62).addBox(-3.0F, -1.5311F, 0.0125F, 6.0F, 3.0F, 5.0F, new CubeDeformation(-0.072F, 0.2129F, 0.0125F))
                .texOffs(32, 62).addBox(-1.5F, -1.52F, 4.7375F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0252F, 0.1514F, -0.0275F))
                .texOffs(70, 70).addBox(-2.5F, -1.0F, 4.7375F, 5.0F, 2.0F, 5.0F, new CubeDeformation(-0.04F, 0.1366F, 0.0125F)),
                PartPose.offset(0.0F, 0.0F, 10.71F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(84, 53).addBox(-1.5F, -1.5F, 0.15F, 3.0F, 3.0F, 6.0F, new CubeDeformation(-0.0616F, -0.1286F, 0.11F))
                .texOffs(0, 63).addBox(-2.5F, -1.0F, 0.15F, 5.0F, 2.0F, 6.0F, new CubeDeformation(-0.18F, -0.0674F, 0.15F))
                .texOffs(44, 70).addBox(-3.5F, -0.5F, 0.65F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, 0.0F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 9.45F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 5.5F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(70, 84).addBox(-0.5F, 0.0F, -2.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.15F, 0.0F, 0.0F))
                .texOffs(0, 78).addBox(-0.5F, -2.1167F, -2.1805F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.15F, 0.1167F, -0.2055F))
                .texOffs(92, 84).addBox(-0.5F, -4.35F, -1.7198F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.15F, 0.1167F, 0.0052F))
                .texOffs(102, 84).addBox(-0.5F, -6.5833F, -1.7196F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.15F, 0.1167F, -0.2446F))
                .texOffs(60, 90).addBox(-0.5F, -8.8167F, -1.1996F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.15F, 0.1167F, 0.0254F))
                .texOffs(68, 90).addBox(-0.5F, -11.05F, -1.1666F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.15F, 0.1167F, -0.1916F))
                .texOffs(28, 99).addBox(-0.5F, -13.2833F, -0.6241F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.15F, 0.1167F, 0.1009F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.56F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(42, 90).addBox(-0.5F, -1.0F, -1.66F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, 0.0F, 0.125F))
                .texOffs(12, 78).addBox(-0.5F, -0.1F, -1.7422F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.05F, -0.1F, -0.1166F))
                .texOffs(120, 77).addBox(-0.5F, 2.7F, -1.2636F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.05F, -0.1F, 0.0433F))
                .texOffs(76, 90).addBox(-0.5F, 5.5F, -0.7385F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.05F, -0.1F, 0.2496F))
                .texOffs(82, 90).addBox(-0.5F, 8.3F, -0.6902F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.05F, -0.1F, -0.0208F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(10, 99).addBox(-0.5F, -0.25F, -0.808F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.25F, 0.2F))
                .texOffs(60, 99).addBox(-0.5F, -0.85F, -0.9373F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.15F, -0.0613F))
                .texOffs(114, 102).addBox(-0.5F, -1.55F, -0.5412F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.15F, 0.0708F)),
                PartPose.offsetAndRotation(0.0F, -1.92F, 5.67F, -0.7F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(120, 98).addBox(-0.5F, -1.75F, -0.808F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.04F, -0.25F, 0.2F))
                .texOffs(54, 99).addBox(-0.5F, -0.15F, -0.9373F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.15F, -0.0613F))
                .texOffs(110, 102).addBox(-0.5F, 0.55F, -0.5412F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.15F, 0.0708F)),
                PartPose.offsetAndRotation(0.0F, 1.7914F, 6.3F, 0.7F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(90, 98).addBox(-1.75F, -0.725F, -1.26F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(100, 98).addBox(-1.75F, -0.275F, -1.26F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(66, 99).addBox(0.2F, -0.725F, -0.9216F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, -0.225F, 0.1734F))
                .texOffs(72, 99).addBox(0.2F, -0.275F, -0.9216F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.16F, -0.275F, 0.0234F))
                .texOffs(24, 103).addBox(1.6F, -0.725F, -0.5515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.225F, 0.2135F))
                .texOffs(28, 103).addBox(1.6F, -0.275F, -0.5515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.16F, -0.275F, 0.0635F)),
                PartPose.offsetAndRotation(3.3536F, 1.9209F, 3.78F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(110, 98).addBox(-0.25F, -0.725F, -1.26F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(0, 99).addBox(-0.25F, -0.275F, -1.26F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(34, 102).addBox(-1.2F, -0.725F, -0.9216F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, -0.225F, 0.1734F))
                .texOffs(40, 102).addBox(-1.2F, -0.275F, -0.9216F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.16F, -0.275F, 0.0234F))
                .texOffs(110, 104).addBox(-2.6F, -0.725F, -0.5515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.225F, 0.2135F))
                .texOffs(114, 104).addBox(-2.6F, -0.275F, -0.5515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.16F, -0.275F, 0.0635F)),
                PartPose.offsetAndRotation(-3.3536F, 1.9209F, 3.78F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(110, 41).addBox(-0.5F, -0.25F, -3.36F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.2F, -0.25F, 0.0F))
                .texOffs(50, 61).addBox(-0.5F, -1.94F, -3.1024F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.2F, -0.06F, 0.0816F))
                .texOffs(22, 70).addBox(-0.5F, -3.82F, -2.8396F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, -0.06F, -0.0076F))
                .texOffs(108, 77).addBox(-0.5F, -5.7F, -2.4963F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.2F, -0.06F, -0.0163F))
                .texOffs(82, 84).addBox(-0.5F, -7.58F, -2.1126F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.2F, -0.06F, 0.0154F))
                .texOffs(52, 90).addBox(-0.5F, -9.46F, -1.7026F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, -0.06F, 0.0734F)),
                PartPose.offsetAndRotation(0.0F, -5.8425F, 0.63F, -0.36F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(44, 77).addBox(-1.75F, -0.7925F, -2.488F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.25F, -0.1425F, 0.2F))
                .texOffs(60, 77).addBox(-1.75F, -0.1925F, -2.488F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.29F, -0.2075F, 0.05F))
                .texOffs(90, 70).addBox(-0.24F, -0.7925F, -2.6819F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.24F, -0.1425F, -0.1347F))
                .texOffs(22, 78).addBox(-0.24F, -0.1925F, -2.1819F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.28F, -0.2075F, 0.2153F))
                .texOffs(22, 84).addBox(2.28F, -0.7925F, -2.3717F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.24F, -0.1425F, -0.1061F))
                .texOffs(112, 84).addBox(2.28F, -0.1925F, -1.8717F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.28F, -0.2075F, 0.2439F))
                .texOffs(0, 85).addBox(4.8F, -0.7925F, -1.997F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.24F, -0.1425F, -0.013F))
                .texOffs(112, 89).addBox(4.8F, -0.1925F, -1.997F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.28F, -0.2075F, -0.163F))
                .texOffs(18, 95).addBox(7.32F, -0.7925F, -1.5901F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.24F, -0.1425F, 0.1123F))
                .texOffs(30, 95).addBox(7.32F, -0.1925F, -1.5901F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.28F, -0.2075F, -0.0377F))
                .texOffs(42, 95).addBox(9.84F, -0.7925F, -1.6621F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.24F, -0.1425F, -0.2413F))
                .texOffs(34, 99).addBox(9.84F, -0.1925F, -1.1621F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.28F, -0.2075F, 0.1087F)),
                PartPose.offsetAndRotation(4.4083F, 2.5704F, -8.82F, 0.0F, -0.5F, 0.4F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(76, 77).addBox(-0.25F, -0.7925F, -2.488F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.25F, -0.1425F, 0.2F))
                .texOffs(92, 77).addBox(-0.25F, -0.1925F, -2.488F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.29F, -0.2075F, 0.05F))
                .texOffs(0, 71).addBox(-2.76F, -0.7925F, -2.6819F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.24F, -0.1425F, -0.1347F))
                .texOffs(38, 84).addBox(-2.76F, -0.1925F, -2.1819F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.28F, -0.2075F, 0.2153F))
                .texOffs(54, 84).addBox(-5.28F, -0.7925F, -2.3717F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.24F, -0.1425F, -0.1061F))
                .texOffs(0, 90).addBox(-5.28F, -0.1925F, -1.8717F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.28F, -0.2075F, 0.2439F))
                .texOffs(14, 90).addBox(-7.8F, -0.7925F, -1.997F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.24F, -0.1425F, -0.013F))
                .texOffs(28, 90).addBox(-7.8F, -0.1925F, -1.997F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.28F, -0.2075F, -0.163F))
                .texOffs(54, 95).addBox(-10.32F, -0.7925F, -1.5901F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.24F, -0.1425F, 0.1123F))
                .texOffs(66, 95).addBox(-10.32F, -0.1925F, -1.5901F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.28F, -0.2075F, -0.0377F))
                .texOffs(78, 98).addBox(-12.84F, -0.7925F, -1.6621F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.24F, -0.1425F, -0.2413F))
                .texOffs(44, 99).addBox(-12.84F, -0.1925F, -1.1621F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.28F, -0.2075F, 0.1087F)),
                PartPose.offsetAndRotation(-4.4083F, 2.5704F, -8.82F, 0.0F, 0.5F, -0.4F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
