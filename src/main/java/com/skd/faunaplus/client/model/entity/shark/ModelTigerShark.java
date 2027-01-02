/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelTigerShark extends ModelSharkBase {

    public ModelTigerShark(ModelPart root) {
        super(root, 0.85F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -6.4425F, -11.4238F, 8.0F, 13.0F, 5.0F, new CubeDeformation(0.176F, -0.03F, 0.1263F))
                .texOffs(152, 0).addBox(-7.0F, -4.4425F, -11.4237F, 14.0F, 9.0F, 5.0F, new CubeDeformation(-0.24F, -0.1004F, 0.1663F))
                .texOffs(26, 0).addBox(-4.0F, -6.4793F, -6.3912F, 8.0F, 13.0F, 5.0F, new CubeDeformation(0.216F, 0.1174F, 0.1262F))
                .texOffs(190, 0).addBox(-7.0F, -4.4793F, -6.3912F, 14.0F, 9.0F, 5.0F, new CubeDeformation(-0.2F, -0.0002F, 0.1662F))
                .texOffs(52, 0).addBox(-4.0F, -6.5152F, -1.3588F, 8.0F, 13.0F, 5.0F, new CubeDeformation(0.1205F, 0.033F, 0.1262F))
                .texOffs(152, 14).addBox(-6.5F, -4.4952F, -1.3588F, 13.0F, 9.0F, 5.0F, new CubeDeformation(0.1459F, -0.0775F, 0.1662F))
                .texOffs(78, 0).addBox(-4.0F, -6.0497F, 3.6737F, 8.0F, 12.0F, 5.0F, new CubeDeformation(-0.0969F, 0.153F, 0.1262F))
                .texOffs(188, 14).addBox(-6.5F, -4.0497F, 3.6737F, 13.0F, 8.0F, 5.0F, new CubeDeformation(-0.2047F, 0.184F, 0.1662F))
                .texOffs(246, 26).addBox(6.3313F, -3.8739F, -11.435F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.425F, -0.0923F, -0.15F))
                .texOffs(250, 26).addBox(-7.3313F, -3.8739F, -11.435F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.425F, -0.0923F, -0.15F))
                .texOffs(246, 35).addBox(6.375F, -4.1109F, -9.935F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.425F, -0.2414F, -0.15F))
                .texOffs(250, 35).addBox(-7.375F, -4.1109F, -9.935F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.425F, -0.2414F, -0.15F))
                .texOffs(246, 44).addBox(6.375F, -3.8532F, -8.435F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, 0.0426F, -0.15F))
                .texOffs(250, 44).addBox(-7.375F, -3.8532F, -8.435F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, 0.0426F, -0.15F))
                .texOffs(82, 46).addBox(6.375F, -4.0988F, -6.935F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.1766F, -0.15F))
                .texOffs(86, 46).addBox(-7.375F, -4.0988F, -6.935F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.1766F, -0.15F))
                .texOffs(238, 46).addBox(6.375F, -3.8476F, -5.435F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.1009F, -0.15F))
                .texOffs(242, 46).addBox(-7.375F, -3.8476F, -5.435F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.1009F, -0.15F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(124, 28).addBox(-3.5F, -4.3248F, -12.415F, 7.0F, 5.0F, 5.0F, new CubeDeformation(0.1785F, 0.2228F, -0.255F))
                .texOffs(0, 29).addBox(-6.0F, -3.8048F, -12.415F, 12.0F, 4.0F, 5.0F, new CubeDeformation(-0.067F, -0.1349F, -0.215F))
                .texOffs(30, 18).addBox(-4.0F, -5.2457F, -8.145F, 8.0F, 6.0F, 5.0F, new CubeDeformation(0.0082F, 0.1837F, -0.255F))
                .texOffs(148, 28).addBox(-6.5F, -4.2457F, -8.145F, 13.0F, 4.0F, 5.0F, new CubeDeformation(-0.0351F, 0.1649F, -0.215F))
                .texOffs(104, 0).addBox(-4.0F, -5.9569F, -3.68F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.1257F, 0.0013F, -0.06F))
                .texOffs(104, 16).addBox(-6.5F, -3.9569F, -3.68F, 13.0F, 8.0F, 4.0F, new CubeDeformation(0.1543F, 0.0809F, -0.02F))
                .texOffs(34, 54).addBox(-5.0F, 0.588F, -11.805F, 10.0F, 1.0F, 4.0F, new CubeDeformation(0.1622F, -0.2F, 0.095F))
                .texOffs(36, 63).addBox(4.8622F, 0.788F, -11.2095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.05F, -0.05F))
                .texOffs(40, 63).addBox(4.8622F, 0.788F, -9.0745F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.05F, -0.05F))
                .texOffs(44, 63).addBox(-5.8622F, 0.788F, -11.2095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.05F, -0.05F))
                .texOffs(48, 63).addBox(-5.8622F, 0.788F, -9.0745F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.05F, -0.05F))
                .texOffs(186, 53).addBox(-5.5F, 0.588F, -7.535F, 11.0F, 1.0F, 4.0F, new CubeDeformation(0.0191F, -0.2F, 0.095F))
                .texOffs(52, 63).addBox(5.1791F, 0.788F, -6.9395F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F, -0.05F, -0.05F))
                .texOffs(56, 63).addBox(5.1791F, 0.788F, -4.8045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F, -0.05F, -0.05F))
                .texOffs(60, 63).addBox(-6.1791F, 0.788F, -6.9395F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F, -0.05F, -0.05F))
                .texOffs(64, 63).addBox(-6.1791F, 0.788F, -4.8045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F, -0.05F, -0.05F))
                .texOffs(68, 63).addBox(-4.9031F, 0.858F, -12.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(72, 63).addBox(-3.1419F, 0.858F, -12.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(76, 63).addBox(-1.3806F, 0.858F, -12.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(80, 63).addBox(0.3806F, 0.858F, -12.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(84, 63).addBox(2.1419F, 0.858F, -12.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(88, 63).addBox(3.9031F, 0.858F, -12.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(136, 59).addBox(5.775F, -2.8F, -8.93F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.365F, -0.1F, -0.1F))
                .texOffs(142, 59).addBox(-6.775F, -2.8F, -8.93F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.365F, -0.1F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, -11.59F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(80, 29).addBox(-3.0F, -3.201F, -2.875F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0355F, 0.149F, 0.135F))
                .texOffs(122, 46).addBox(-5.0F, -2.201F, -2.875F, 10.0F, 4.0F, 3.0F, new CubeDeformation(-0.104F, 0.1413F, 0.175F)),
                PartPose.offset(0.0F, 0.0F, -12.2F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(74, 38).addBox(-3.5F, 0.0018F, -8.755F, 7.0F, 3.0F, 5.0F, new CubeDeformation(-0.1158F, -0.1182F, -0.255F))
                .texOffs(90, 46).addBox(-5.5F, 0.2311F, -8.755F, 11.0F, 2.0F, 5.0F, new CubeDeformation(-0.0416F, 0.1911F, -0.215F))
                .texOffs(34, 29).addBox(-3.5F, 0.0477F, -4.485F, 7.0F, 4.0F, 5.0F, new CubeDeformation(0.1876F, -0.0323F, -0.255F))
                .texOffs(40, 38).addBox(-6.0F, 0.1864F, -4.485F, 12.0F, 3.0F, 5.0F, new CubeDeformation(-0.0523F, 0.1864F, -0.215F))
                .texOffs(62, 54).addBox(-5.0F, -0.55F, -7.905F, 10.0F, 1.0F, 4.0F, new CubeDeformation(-0.0378F, -0.25F, 0.135F))
                .texOffs(92, 63).addBox(4.3922F, -0.87F, -6.9995F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.03F, -0.1F))
                .texOffs(96, 63).addBox(4.3922F, -0.87F, -4.9245F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.03F, -0.16F))
                .texOffs(100, 63).addBox(-5.3922F, -0.87F, -6.9995F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.03F, -0.1F))
                .texOffs(104, 63).addBox(-5.3922F, -0.87F, -4.9245F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.03F, -0.16F))
                .texOffs(216, 53).addBox(-5.5F, -0.55F, -3.635F, 11.0F, 1.0F, 4.0F, new CubeDeformation(-0.1809F, -0.25F, 0.135F))
                .texOffs(108, 63).addBox(4.7491F, -0.87F, -2.7295F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.03F, -0.1F))
                .texOffs(112, 63).addBox(4.7491F, -0.87F, -0.6545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.03F, -0.16F))
                .texOffs(116, 63).addBox(-5.7491F, -0.87F, -2.7295F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.03F, -0.1F))
                .texOffs(120, 63).addBox(-5.7491F, -0.87F, -0.6545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, 0.03F, -0.16F))
                .texOffs(124, 63).addBox(-4.9031F, -0.87F, -8.69F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.03F, -0.29F))
                .texOffs(128, 63).addBox(-3.1219F, -0.87F, -8.69F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.03F, -0.29F))
                .texOffs(132, 63).addBox(-1.3806F, -0.87F, -8.69F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.03F, -0.29F))
                .texOffs(136, 63).addBox(0.3806F, -0.87F, -8.69F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.03F, -0.29F))
                .texOffs(140, 63).addBox(2.1219F, -0.87F, -8.69F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.03F, -0.29F))
                .texOffs(144, 63).addBox(3.9031F, -0.87F, -8.69F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.03F, -0.29F)),
                PartPose.offset(0.0F, 1.438F, -3.66F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-3.5F, -5.5873F, 0.2425F, 7.0F, 11.0F, 5.0F, new CubeDeformation(0.0128F, -0.0048F, 0.2025F))
                .texOffs(224, 14).addBox(-5.5F, -3.5873F, 0.2425F, 11.0F, 7.0F, 5.0F, new CubeDeformation(0.1659F, 0.2367F, 0.2425F))
                .texOffs(228, 0).addBox(-3.0F, -4.628F, 5.4275F, 6.0F, 9.0F, 5.0F, new CubeDeformation(-0.0503F, 0.0596F, 0.2025F))
                .texOffs(0, 18).addBox(-5.0F, -3.128F, 5.4275F, 10.0F, 6.0F, 5.0F, new CubeDeformation(-0.2424F, 0.1005F, 0.2425F)),
                PartPose.offset(0.0F, 0.0F, 8.54F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(78, 17).addBox(-2.5F, -3.6017F, -0.0625F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.121F, 0.179F, -0.1025F))
                .texOffs(98, 28).addBox(-4.0F, -2.6017F, -0.0625F, 8.0F, 5.0F, 5.0F, new CubeDeformation(-0.1629F, 0.0017F, -0.0625F))
                .texOffs(224, 26).addBox(-2.0F, -3.0658F, 4.5125F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.1555F, -0.1322F, -0.1025F))
                .texOffs(58, 29).addBox(-3.0F, -2.0658F, 4.5125F, 6.0F, 4.0F, 5.0F, new CubeDeformation(-0.025F, -0.0499F, -0.0625F)),
                PartPose.offset(0.0F, 0.0F, 10.37F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(188, 27).addBox(-1.5F, -2.5239F, 0.05F, 3.0F, 5.0F, 6.0F, new CubeDeformation(-0.0244F, -0.0928F, 0.01F))
                .texOffs(148, 37).addBox(-2.5F, -1.5239F, 0.05F, 5.0F, 3.0F, 6.0F, new CubeDeformation(-0.12F, 0.1369F, 0.05F)),
                PartPose.offset(0.0F, 0.0F, 9.15F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 5.3F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(212, 46).addBox(-0.5F, 0.0F, -2.536F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.15F, 0.0F, -0.1F))
                .texOffs(58, 46).addBox(-0.5F, -2.9167F, -2.1293F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.15F, -0.0833F, 0.1617F))
                .texOffs(70, 46).addBox(-0.5F, -5.75F, -2.175F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.15F, -0.0833F, -0.174F))
                .texOffs(0, 47).addBox(-0.5F, -8.5833F, -1.6747F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, -0.0833F, 0.0363F))
                .texOffs(10, 47).addBox(-0.5F, -11.4167F, -1.6515F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, -0.0833F, -0.2305F))
                .texOffs(170, 53).addBox(-0.5F, -14.25F, -1.1133F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.15F, -0.0833F, 0.0177F))
                .texOffs(178, 53).addBox(-0.5F, -17.0833F, -1.064F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.15F, -0.0833F, -0.223F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.74F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(118, 53).addBox(-0.5F, -1.0F, -2.1056F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, 0.0F, -0.035F))
                .texOffs(150, 53).addBox(-0.5F, -0.05F, -1.7009F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.05F, -0.05F, 0.1848F))
                .texOffs(160, 53).addBox(-0.5F, 1.85F, -1.7258F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.05F, -0.05F, -0.2098F))
                .texOffs(24, 59).addBox(-0.5F, 3.75F, -1.1967F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, -0.05F, -0.0505F))
                .texOffs(148, 59).addBox(-0.5F, 5.65F, -0.6406F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.05F, -0.05F, 0.1358F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(140, 53).addBox(-0.5F, -0.25F, -1.68F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.25F, 0.0F))
                .texOffs(246, 58).addBox(-0.5F, -0.76F, -1.8012F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.24F, -0.2092F))
                .texOffs(128, 59).addBox(-0.5F, -1.28F, -1.4198F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.24F, -0.0038F))
                .texOffs(166, 62).addBox(-0.5F, -1.8F, -0.9981F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.24F, 0.2419F))
                .texOffs(172, 62).addBox(-0.5F, -2.32F, -1.0563F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.24F, 0.0077F))
                .texOffs(178, 62).addBox(-0.5F, -2.84F, -1.1013F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.24F, -0.2133F)),
                PartPose.offsetAndRotation(0.0F, -3.4074F, 4.27F, -0.7F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(246, 52).addBox(-0.5F, -1.75F, -1.712F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.25F, -0.2F))
                .texOffs(112, 59).addBox(-0.5F, -0.26F, -1.3211F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.26F, 0.1117F))
                .texOffs(120, 59).addBox(-0.5F, 0.22F, -1.4278F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.26F, -0.1534F))
                .texOffs(154, 62).addBox(-0.5F, 0.7F, -0.9983F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.26F, 0.1177F))
                .texOffs(160, 62).addBox(-0.5F, 1.18F, -1.0507F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.26F, -0.0931F))
                .texOffs(32, 63).addBox(-0.5F, 1.66F, -0.5912F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.26F, 0.208F)),
                PartPose.offsetAndRotation(0.0F, 3.2351F, 4.27F, 0.7F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(198, 58).addBox(-1.75F, -0.725F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(210, 58).addBox(-1.75F, -0.275F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(52, 59).addBox(-0.1F, -0.725F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.225F, 0.0646F))
                .texOffs(62, 59).addBox(-0.1F, -0.275F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.14F, -0.275F, -0.0854F))
                .texOffs(154, 59).addBox(1.7F, -0.725F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F, -0.225F, -0.0486F))
                .texOffs(162, 59).addBox(1.7F, -0.275F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.14F, -0.275F, -0.1986F)),
                PartPose.offsetAndRotation(4.6395F, 2.4981F, 1.83F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(0, 59).addBox(-0.25F, -0.725F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(12, 59).addBox(-0.25F, -0.275F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(92, 59).addBox(-1.9F, -0.725F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.225F, 0.0646F))
                .texOffs(102, 59).addBox(-1.9F, -0.275F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.14F, -0.275F, -0.0854F))
                .texOffs(170, 59).addBox(-3.7F, -0.725F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F, -0.225F, -0.0486F))
                .texOffs(178, 59).addBox(-3.7F, -0.275F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.14F, -0.275F, -0.1986F)),
                PartPose.offsetAndRotation(-4.6395F, 2.4981F, 1.83F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(56, 18).addBox(-0.5F, -0.25F, -3.78F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.2F, -0.25F, 0.0F))
                .texOffs(206, 27).addBox(-0.5F, -1.9F, -3.5527F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.2F, -0.1F, 0.0293F))
                .texOffs(170, 37).addBox(-0.5F, -3.7F, -3.3196F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.2F, -0.1F, -0.1336F))
                .texOffs(134, 38).addBox(-0.5F, -5.5F, -2.9958F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, -0.1F, -0.2058F))
                .texOffs(226, 46).addBox(-0.5F, -7.3F, -2.6267F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.2F, -0.1F, -0.2327F))
                .texOffs(130, 53).addBox(-0.5F, -9.1F, -2.2279F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.2F, -0.1F, -0.2299F)),
                PartPose.offsetAndRotation(0.0F, -6.6581F, -0.61F, -0.42F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(206, 37).addBox(-1.75F, -0.7925F, -3.36F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F, -0.1425F, 0.0F))
                .texOffs(226, 37).addBox(-1.75F, -0.1925F, -3.36F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.29F, -0.2075F, -0.15F))
                .texOffs(98, 38).addBox(0.24F, -0.7925F, -3.1024F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.24F, -0.1425F, 0.0816F))
                .texOffs(116, 38).addBox(0.24F, -0.1925F, -3.1024F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.2F, -0.2075F, -0.0684F))
                .texOffs(148, 46).addBox(2.72F, -0.7925F, -2.8396F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.24F, -0.1425F, -0.0076F))
                .texOffs(164, 46).addBox(2.72F, -0.1925F, -2.8396F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.2F, -0.2075F, -0.1576F))
                .texOffs(20, 47).addBox(5.2F, -0.7925F, -2.4963F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.24F, -0.1425F, -0.0163F))
                .texOffs(20, 53).addBox(5.2F, -0.1925F, -2.4963F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, -0.2075F, -0.1663F))
                .texOffs(0, 54).addBox(7.68F, -0.7925F, -2.1126F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.24F, -0.1425F, 0.0154F))
                .texOffs(186, 58).addBox(7.68F, -0.1925F, -2.1126F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.2F, -0.2075F, -0.1346F))
                .texOffs(32, 59).addBox(10.16F, -0.7925F, -1.7026F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.24F, -0.1425F, 0.0734F))
                .texOffs(42, 59).addBox(10.16F, -0.1925F, -1.7026F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.2F, -0.2075F, -0.0766F)),
                PartPose.offsetAndRotation(5.44F, 2.9366F, -9.15F, 0.0F, -0.5F, 0.42F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-0.25F, -0.7925F, -3.36F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F, -0.1425F, 0.0F))
                .texOffs(20, 38).addBox(-0.25F, -0.1925F, -3.36F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.29F, -0.2075F, -0.15F))
                .texOffs(186, 38).addBox(-2.24F, -0.7925F, -3.1024F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.24F, -0.1425F, 0.0816F))
                .texOffs(40, 46).addBox(-2.24F, -0.1925F, -3.1024F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.2F, -0.2075F, -0.0684F))
                .texOffs(180, 46).addBox(-4.72F, -0.7925F, -2.8396F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.24F, -0.1425F, -0.0076F))
                .texOffs(196, 46).addBox(-4.72F, -0.1925F, -2.8396F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.2F, -0.2075F, -0.1576F))
                .texOffs(90, 53).addBox(-7.2F, -0.7925F, -2.4963F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.24F, -0.1425F, -0.0163F))
                .texOffs(104, 53).addBox(-7.2F, -0.1925F, -2.4963F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, -0.2075F, -0.1663F))
                .texOffs(222, 58).addBox(-9.68F, -0.7925F, -2.1126F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.24F, -0.1425F, 0.0154F))
                .texOffs(234, 58).addBox(-9.68F, -0.1925F, -2.1126F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.2F, -0.2075F, -0.1346F))
                .texOffs(72, 59).addBox(-12.16F, -0.7925F, -1.7026F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.24F, -0.1425F, 0.0734F))
                .texOffs(82, 59).addBox(-12.16F, -0.1925F, -1.7026F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.2F, -0.2075F, -0.0766F)),
                PartPose.offsetAndRotation(-5.44F, 2.9366F, -9.15F, 0.0F, 0.5F, -0.42F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
