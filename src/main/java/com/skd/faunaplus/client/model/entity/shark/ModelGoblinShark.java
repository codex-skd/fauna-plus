/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelGoblinShark extends ModelSharkBase {

    public ModelGoblinShark(ModelPart root) {
        super(root, 0.7F, 0F, true);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.0F, -4.9554F, -11.275F, 6.0F, 10.0F, 5.0F, new CubeDeformation(-0.0142F, -0.1124F, 0.085F))
                .texOffs(86, 13).addBox(-5.0F, -3.4554F, -11.275F, 10.0F, 7.0F, 5.0F, new CubeDeformation(-0.1841F, -0.1765F, 0.125F))
                .texOffs(22, 0).addBox(-3.0F, -4.984F, -6.325F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.0193F, 0.0878F, 0.085F))
                .texOffs(0, 15).addBox(-5.0F, -3.484F, -6.325F, 10.0F, 7.0F, 5.0F, new CubeDeformation(-0.1302F, -0.0403F, 0.125F))
                .texOffs(44, 0).addBox(-3.0F, -5.0F, -1.375F, 6.0F, 10.0F, 5.0F, new CubeDeformation(-0.0721F, 0.0115F, 0.085F))
                .texOffs(30, 15).addBox(-4.5F, -3.5F, -1.375F, 9.0F, 7.0F, 5.0F, new CubeDeformation(0.2224F, -0.0922F, 0.125F))
                .texOffs(66, 0).addBox(-2.5F, -4.5F, 3.575F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.1772F, 0.0825F, 0.085F))
                .texOffs(58, 15).addBox(-4.5F, -3.0F, 3.575F, 9.0F, 6.0F, 5.0F, new CubeDeformation(-0.1819F, 0.1161F, 0.125F))
                .texOffs(78, 54).addBox(4.3035F, -2.9063F, -11.25F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.0944F, -0.15F))
                .texOffs(82, 54).addBox(-5.3035F, -2.9063F, -11.25F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.0944F, -0.15F))
                .texOffs(86, 54).addBox(4.3824F, -3.0835F, -9.85F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.1698F, -0.15F))
                .texOffs(90, 54).addBox(-5.3824F, -3.0835F, -9.85F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.1698F, -0.15F))
                .texOffs(116, 78).addBox(4.3977F, -2.7673F, -8.45F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.1804F, -0.15F))
                .texOffs(120, 78).addBox(-5.3977F, -2.7673F, -8.45F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.1804F, -0.15F))
                .texOffs(124, 78).addBox(4.4129F, -2.9552F, -7.05F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.0265F, -0.15F))
                .texOffs(0, 79).addBox(-5.4129F, -2.9552F, -7.05F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.0265F, -0.15F))
                .texOffs(4, 79).addBox(4.4282F, -3.1474F, -5.65F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, -0.1317F, -0.15F))
                .texOffs(8, 79).addBox(-5.4282F, -3.1474F, -5.65F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, -0.1317F, -0.15F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(44, 37).addBox(-2.0F, -2.3197F, -13.9F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.0241F, 0.0477F, -0.14F))
                .texOffs(14, 46).addBox(-3.0F, -1.7997F, -13.9F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.1869F, -0.094F, -0.1F))
                .texOffs(84, 36).addBox(-2.5F, -3.3211F, -9.4F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0595F, 0.0891F, -0.14F))
                .texOffs(18, 37).addBox(-4.0F, -2.8211F, -9.4F, 8.0F, 4.0F, 5.0F, new CubeDeformation(0.1283F, -0.2394F, -0.1F))
                .texOffs(86, 0).addBox(-3.0F, -3.9469F, -4.75F, 6.0F, 8.0F, 5.0F, new CubeDeformation(-0.205F, 0.2376F, 0.01F))
                .texOffs(86, 25).addBox(-4.5F, -2.9469F, -4.75F, 9.0F, 6.0F, 5.0F, new CubeDeformation(0.008F, -0.1184F, 0.05F))
                .texOffs(40, 61).addBox(-2.0F, 1.418F, -13.79F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0382F, -0.2F, -0.29F))
                .texOffs(98, 89).addBox(1.7382F, 1.818F, -12.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(102, 89).addBox(1.7382F, 1.818F, -10.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(106, 89).addBox(-2.7382F, 1.818F, -12.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(122, 90).addBox(-2.7382F, 1.818F, -10.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.05F))
                .texOffs(94, 60).addBox(-2.5F, 1.418F, -9.29F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.01F, -0.2F, -0.29F))
                .texOffs(98, 91).addBox(2.19F, 1.818F, -8.275F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.15F, -0.05F))
                .texOffs(102, 91).addBox(2.19F, 1.818F, -6.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.15F, -0.05F))
                .texOffs(106, 91).addBox(-3.19F, 1.818F, -8.275F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.15F, -0.05F))
                .texOffs(46, 92).addBox(-3.19F, 1.818F, -6.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.15F, -0.05F))
                .texOffs(122, 84).addBox(-1.5512F, 1.448F, -13.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.22F, -0.25F))
                .texOffs(122, 87).addBox(0.5512F, 1.448F, -13.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.22F, -0.25F))
                .texOffs(50, 92).addBox(3.1284F, -1.1F, -10.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.325F, 0.1F, 0.1F))
                .texOffs(54, 92).addBox(-4.1284F, -1.1F, -10.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.325F, 0.1F, 0.1F)),
                PartPose.offset(0.0F, 0.0F, -11.4F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(38, 89).addBox(-1.5F, -1.4958F, -0.95F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0985F, 0.1646F, 0.21F))
                .texOffs(46, 89).addBox(-2.5F, -0.9958F, -0.95F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0782F, 0.1591F, 0.25F))
                .texOffs(10, 54).addBox(-3.0F, -1.9F, -5.05F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.2F, 0.0F, 0.15F))
                .texOffs(94, 66).addBox(-2.5F, -1.45F, -9.05F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, 0.25F, 0.15F))
                .texOffs(0, 67).addBox(-2.0F, -1.5F, -13.05F, 4.0F, 2.0F, 4.0F, new CubeDeformation(-0.2F, 0.0F, 0.15F))
                .texOffs(104, 78).addBox(-1.0F, -1.55F, -17.05F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.25F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, -13.8F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(112, 66).addBox(-1.5F, 0.06F, -9.1F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.0774F, -0.06F, -0.14F))
                .texOffs(0, 61).addBox(-2.5F, -0.06F, -9.1F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.2054F, -0.1F, -0.1F))
                .texOffs(58, 61).addBox(-2.0F, 0.1656F, -4.6F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1571F, 0.0856F, -0.14F))
                .texOffs(94, 54).addBox(-3.0F, 0.0255F, -4.6F, 6.0F, 1.0F, 5.0F, new CubeDeformation(-0.0277F, 0.0255F, -0.1F))
                .texOffs(76, 61).addBox(-2.0F, -0.55F, -8.75F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.2018F, -0.25F, -0.25F))
                .texOffs(58, 89).addBox(1.2282F, -1.57F, -7.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.31F, -0.27F, -0.1F))
                .texOffs(62, 89).addBox(1.2282F, -1.57F, -5.195F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.31F, -0.27F, -0.12F))
                .texOffs(66, 89).addBox(-2.2282F, -1.57F, -7.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.31F, -0.27F, -0.1F))
                .texOffs(70, 89).addBox(-2.2282F, -1.57F, -5.195F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.31F, -0.27F, -0.12F))
                .texOffs(20, 61).addBox(-2.5F, -0.55F, -4.25F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.19F, -0.25F, -0.25F))
                .texOffs(74, 89).addBox(1.74F, -1.57F, -2.925F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(78, 89).addBox(1.74F, -1.57F, -0.695F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.12F))
                .texOffs(82, 89).addBox(-2.74F, -1.57F, -2.925F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.1F))
                .texOffs(86, 89).addBox(-2.74F, -1.57F, -0.695F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.27F, -0.12F))
                .texOffs(90, 89).addBox(-1.5112F, -1.57F, -9.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.14F, -0.27F, -0.29F))
                .texOffs(94, 89).addBox(0.5112F, -1.57F, -9.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.14F, -0.27F, -0.29F))
                .texOffs(58, 26).addBox(-2.0F, 0.1F, -1.2F, 4.0F, 2.0F, 9.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 2.268F, -4.8F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2.5F, -4.0158F, 0.2F, 5.0F, 8.0F, 5.0F, new CubeDeformation(-0.1879F, -0.0582F, 0.16F))
                .texOffs(18, 27).addBox(-3.5F, -2.5158F, 0.2F, 7.0F, 5.0F, 5.0F, new CubeDeformation(0.2292F, 0.1804F, 0.2F))
                .texOffs(0, 27).addBox(-2.0F, -3.0474F, 5.3F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.1674F, 0.0894F, 0.16F))
                .texOffs(104, 36).addBox(-3.0F, -2.0474F, 5.3F, 6.0F, 4.0F, 5.0F, new CubeDeformation(-0.0443F, 0.1008F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 8.4F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(42, 27).addBox(-1.5F, -2.552F, -0.1F, 3.0F, 5.0F, 5.0F, new CubeDeformation(-0.0602F, -0.0876F, -0.14F))
                .texOffs(36, 46).addBox(-2.5F, -1.552F, -0.1F, 5.0F, 3.0F, 5.0F, new CubeDeformation(-0.1778F, 0.1405F, -0.1F))
                .texOffs(0, 38).addBox(-1.0F, -2.0511F, 4.4F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0888F, -0.1874F, -0.14F))
                .texOffs(30, 54).addBox(-2.0F, -1.0511F, 4.4F, 4.0F, 2.0F, 5.0F, new CubeDeformation(-0.2439F, 0.2325F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, 10.2F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(62, 37).addBox(-1.0F, -1.5186F, 0.0F, 2.0F, 3.0F, 6.0F, new CubeDeformation(-0.0821F, 0.0526F, -0.04F))
                .texOffs(56, 46).addBox(-1.5F, -1.0186F, 0.0F, 3.0F, 2.0F, 6.0F, new CubeDeformation(-0.0195F, 0.0557F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, 9.0F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(48, 54).addBox(-0.5F, 0.0F, -2.488F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.15F, 0.0F, 0.2F))
                .texOffs(114, 25).addBox(-0.5F, -4.0833F, -2.591F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.15F, 0.0833F, -0.063F))
                .texOffs(104, 45).addBox(-0.5F, -8.25F, -2.1414F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.15F, 0.0833F, 0.0666F))
                .texOffs(116, 45).addBox(-0.5F, -12.4167F, -1.6411F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.15F, 0.0833F, 0.2469F))
                .texOffs(0, 47).addBox(-0.5F, -16.5833F, -1.6155F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.15F, 0.0833F, -0.0475F))
                .texOffs(62, 54).addBox(-0.5F, -20.75F, -1.0733F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.15F, 0.0833F, 0.1747F))
                .texOffs(70, 54).addBox(-0.5F, -24.9167F, -1.0189F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.15F, 0.0833F, -0.0909F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -1.12F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(74, 46).addBox(-0.5F, -1.75F, -2.52F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.05F, -0.25F, 0.0F))
                .texOffs(56, 73).addBox(-0.5F, 0.1F, -2.0862F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, 0.1F, 0.2138F))
                .texOffs(68, 73).addBox(-0.5F, 1.3F, -2.0492F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, 0.1F, -0.1892F))
                .texOffs(72, 84).addBox(-0.5F, 2.5F, -1.4571F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, 0.1F, -0.0371F)),
                PartPose.offsetAndRotation(0.0F, 2.5851F, 0.6F, 0.6F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(116, 53).addBox(-0.5F, -0.25F, -2.1F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.05F, -0.25F, 0.0F))
                .texOffs(92, 78).addBox(-0.5F, -1.1333F, -2.1552F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, 0.1333F, -0.2385F))
                .texOffs(102, 84).addBox(-0.5F, -2.4F, -1.6243F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, 0.1333F, -0.0743F))
                .texOffs(30, 89).addBox(-0.5F, -3.6667F, -1.0476F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.05F, 0.1333F, 0.1357F)),
                PartPose.offsetAndRotation(0.0F, -3.2091F, 7.2F, -0.5F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(72, 67).addBox(-1.75F, -0.725F, -2.1F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(86, 72).addBox(-1.75F, -0.275F, -2.1F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(48, 79).addBox(0.15F, -0.725F, -1.6549F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.15F, -0.225F, 0.1701F))
                .texOffs(60, 79).addBox(0.15F, -0.275F, -1.6549F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.11F, -0.275F, 0.0201F))
                .texOffs(0, 85).addBox(2.45F, -0.725F, -1.0694F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.15F, -0.225F, 0.2056F))
                .texOffs(112, 88).addBox(2.45F, -0.275F, -1.0694F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.11F, -0.275F, 0.0556F)),
                PartPose.offsetAndRotation(3.1472F, 1.872F, 1.2F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(28, 73).addBox(-0.25F, -0.725F, -2.1F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(42, 73).addBox(-0.25F, -0.275F, -2.1F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(48, 84).addBox(-2.15F, -0.725F, -1.6549F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.15F, -0.225F, 0.1701F))
                .texOffs(60, 84).addBox(-2.15F, -0.275F, -1.6549F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.11F, -0.275F, 0.0201F))
                .texOffs(10, 89).addBox(-4.45F, -0.725F, -1.0694F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.15F, -0.225F, 0.2056F))
                .texOffs(20, 89).addBox(-4.45F, -0.275F, -1.0694F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.11F, -0.275F, 0.0556F)),
                PartPose.offsetAndRotation(-3.1472F, 1.872F, 1.2F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(88, 46).addBox(-0.5F, -0.25F, -2.552F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, -0.25F, -0.2F))
                .texOffs(80, 78).addBox(-0.5F, -1.2333F, -2.1138F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, 0.2333F, 0.0329F))
                .texOffs(82, 84).addBox(-0.5F, -2.7F, -1.5793F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.2F, 0.2333F, 0.1567F))
                .texOffs(92, 84).addBox(-0.5F, -4.1667F, -1.4933F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.2F, 0.2333F, -0.168F)),
                PartPose.offsetAndRotation(0.0F, -5.044F, 0.6F, -0.5F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(16, 67).addBox(-1.75F, -0.7925F, -2.068F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.25F, -0.1425F, 0.2F))
                .texOffs(30, 67).addBox(-1.75F, -0.1925F, -2.068F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.29F, -0.2075F, 0.05F))
                .texOffs(44, 67).addBox(0.2333F, -0.7925F, -2.1276F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.2333F, -0.1425F, -0.0576F))
                .texOffs(58, 67).addBox(0.2333F, -0.1925F, -2.1276F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.1933F, -0.2075F, -0.2076F))
                .texOffs(12, 79).addBox(2.7F, -0.7925F, -1.5943F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.2333F, -0.1425F, 0.0797F))
                .texOffs(24, 79).addBox(2.7F, -0.1925F, -1.5943F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.1933F, -0.2075F, -0.0703F))
                .texOffs(36, 79).addBox(5.1667F, -0.7925F, -1.5114F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.2333F, -0.1425F, -0.2334F))
                .texOffs(112, 84).addBox(5.1667F, -0.1925F, -1.0114F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1933F, -0.2075F, 0.1166F)),
                PartPose.offsetAndRotation(3.8625F, 2.237F, -7.8F, 0.0F, -0.5F, 0.5F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(100, 72).addBox(-0.25F, -0.7925F, -2.068F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.25F, -0.1425F, 0.2F))
                .texOffs(114, 72).addBox(-0.25F, -0.1925F, -2.068F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.29F, -0.2075F, 0.05F))
                .texOffs(0, 73).addBox(-2.2333F, -0.7925F, -2.1276F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.2333F, -0.1425F, -0.0576F))
                .texOffs(14, 73).addBox(-2.2333F, -0.1925F, -2.1276F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.1933F, -0.2075F, -0.2076F))
                .texOffs(12, 84).addBox(-4.7F, -0.7925F, -1.5943F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.2333F, -0.1425F, 0.0797F))
                .texOffs(24, 84).addBox(-4.7F, -0.1925F, -1.5943F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.1933F, -0.2075F, -0.0703F))
                .texOffs(36, 84).addBox(-7.1667F, -0.7925F, -1.5114F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.2333F, -0.1425F, -0.2334F))
                .texOffs(0, 89).addBox(-7.1667F, -0.1925F, -1.0114F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1933F, -0.2075F, 0.1166F)),
                PartPose.offsetAndRotation(-3.8625F, 2.237F, -7.8F, 0.0F, 0.5F, -0.5F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
