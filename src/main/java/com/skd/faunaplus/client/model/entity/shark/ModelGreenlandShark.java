/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelGreenlandShark extends ModelSharkBase {

    public ModelGreenlandShark(ModelPart root) {
        super(root, 0.5F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.0F, -6.4442F, -11.4238F, 8.0F, 13.0F, 5.0F, new CubeDeformation(-0.01F, -0.2232F, 0.1263F))
                .texOffs(0, 18).addBox(-6.5F, -4.4442F, -11.4237F, 13.0F, 9.0F, 5.0F, new CubeDeformation(-0.04F, -0.2318F, 0.1663F))
                .texOffs(26, 0).addBox(-4.0F, -6.48F, -6.3912F, 8.0F, 13.0F, 5.0F, new CubeDeformation(0.03F, -0.0802F, 0.1262F))
                .texOffs(36, 18).addBox(-6.5F, -4.48F, -6.3912F, 13.0F, 9.0F, 5.0F, new CubeDeformation(0.0F, -0.1345F, 0.1662F))
                .texOffs(52, 0).addBox(-4.0F, -6.5147F, -1.3588F, 8.0F, 13.0F, 5.0F, new CubeDeformation(-0.0613F, -0.162F, 0.1262F))
                .texOffs(0, 32).addBox(-6.5F, -4.4947F, -1.3588F, 13.0F, 9.0F, 5.0F, new CubeDeformation(-0.1473F, -0.2102F, 0.1662F))
                .texOffs(78, 0).addBox(-3.5F, -6.0482F, 3.6737F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.2309F, -0.0307F, 0.1262F))
                .texOffs(94, 32).addBox(-6.0F, -4.0482F, 3.6737F, 12.0F, 8.0F, 5.0F, new CubeDeformation(0.0176F, 0.0591F, 0.1662F))
                .texOffs(124, 95).addBox(6.0332F, -3.8344F, -11.435F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, -0.1656F, -0.15F))
                .texOffs(118, 100).addBox(-7.0332F, -3.8344F, -11.435F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, -0.1656F, -0.15F))
                .texOffs(122, 100).addBox(6.075F, -3.9878F, -10.135F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, -0.2372F, -0.15F))
                .texOffs(0, 101).addBox(-7.075F, -3.9878F, -10.135F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, -0.2372F, -0.15F))
                .texOffs(106, 105).addBox(6.075F, -3.6127F, -8.835F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.425F, 0.16F, -0.15F))
                .texOffs(110, 105).addBox(-7.075F, -3.6127F, -8.835F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.425F, 0.16F, -0.15F))
                .texOffs(114, 105).addBox(6.075F, -3.739F, -7.535F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.425F, 0.0559F, -0.15F))
                .texOffs(118, 105).addBox(-7.075F, -3.739F, -7.535F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.425F, 0.0559F, -0.15F))
                .texOffs(122, 105).addBox(6.075F, -3.8666F, -6.235F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.425F, -0.0495F, -0.15F))
                .texOffs(0, 106).addBox(-7.075F, -3.8666F, -6.235F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.425F, -0.0495F, -0.15F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(72, 18).addBox(-3.5F, -4.9503F, -11.585F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.1975F, -0.0997F, -0.035F))
                .texOffs(58, 45).addBox(-6.0F, -3.9503F, -11.585F, 12.0F, 5.0F, 7.0F, new CubeDeformation(-0.0362F, -0.1878F, 0.005F))
                .texOffs(102, 0).addBox(-4.0F, -5.4629F, -4.79F, 8.0F, 11.0F, 5.0F, new CubeDeformation(-0.0736F, 0.2386F, 0.05F))
                .texOffs(58, 32).addBox(-6.5F, -3.9629F, -4.79F, 13.0F, 8.0F, 5.0F, new CubeDeformation(-0.1671F, -0.0978F, 0.09F))
                .texOffs(4, 101).addBox(-5.0F, 1.6F, -11.1125F, 10.0F, 1.0F, 3.0F, new CubeDeformation(-0.0243F, -0.2F, 0.1775F))
                .texOffs(40, 109).addBox(4.6757F, 1.6F, -10.7367F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(44, 109).addBox(4.6757F, 1.6F, -9.0593F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(48, 109).addBox(-5.6757F, 1.6F, -10.7367F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(52, 109).addBox(-5.6757F, 1.6F, -9.0593F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(30, 101).addBox(-5.0F, 1.6F, -7.7975F, 10.0F, 1.0F, 3.0F, new CubeDeformation(0.2464F, -0.2F, 0.1375F))
                .texOffs(56, 109).addBox(4.9464F, 1.6F, -7.3817F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(60, 109).addBox(4.9464F, 1.6F, -5.7042F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(64, 109).addBox(-5.9464F, 1.6F, -7.3817F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(68, 109).addBox(-5.9464F, 1.6F, -5.7042F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(72, 109).addBox(-4.7836F, 1.65F, -11.74F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.2F, -0.29F))
                .texOffs(76, 109).addBox(-3.0702F, 1.65F, -11.74F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.2F, -0.29F))
                .texOffs(80, 109).addBox(-1.3567F, 1.65F, -11.74F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.2F, -0.29F))
                .texOffs(84, 109).addBox(0.3567F, 1.65F, -11.74F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.2F, -0.29F))
                .texOffs(88, 109).addBox(2.0702F, 1.65F, -11.74F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.2F, -0.29F))
                .texOffs(92, 109).addBox(3.7836F, 1.65F, -11.74F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.2F, -0.29F))
                .texOffs(94, 105).addBox(5.5375F, -2.0F, -8.93F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.325F, -0.25F, -0.25F))
                .texOffs(100, 105).addBox(-6.5375F, -2.0F, -8.93F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.325F, -0.25F, -0.25F))
                .texOffs(36, 109).addBox(5.7625F, -0.6F, -8.43F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.2F))
                .texOffs(96, 109).addBox(5.7925F, 1.4F, -8.03F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F, 0.2F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -11.59F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(80, 57).addBox(-3.0F, -3.195F, -3.68F, 6.0F, 6.0F, 4.0F, new CubeDeformation(-0.0178F, 0.185F, -0.06F))
                .texOffs(22, 68).addBox(-5.0F, -2.235F, -3.68F, 10.0F, 4.0F, 4.0F, new CubeDeformation(-0.19F, 0.1258F, -0.02F)),
                PartPose.offset(0.0F, 0.0F, -11.59F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(100, 57).addBox(-3.5F, 0.1838F, -6.705F, 7.0F, 2.0F, 7.0F, new CubeDeformation(-0.0983F, 0.1438F, -0.035F))
                .texOffs(56, 67).addBox(-5.5F, -0.0224F, -6.705F, 11.0F, 2.0F, 7.0F, new CubeDeformation(-0.0133F, -0.0224F, 0.005F))
                .texOffs(56, 101).addBox(-5.0F, -0.55F, -6.0325F, 10.0F, 1.0F, 3.0F, new CubeDeformation(-0.2243F, -0.25F, 0.1775F))
                .texOffs(100, 109).addBox(4.2057F, -0.67F, -5.3068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.17F, -0.1F))
                .texOffs(104, 109).addBox(4.2057F, -0.67F, -3.6293F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.17F, -0.1F))
                .texOffs(108, 109).addBox(-5.2057F, -0.67F, -5.3068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.17F, -0.1F))
                .texOffs(112, 109).addBox(-5.2057F, -0.67F, -3.6293F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.17F, -0.1F))
                .texOffs(4, 105).addBox(-5.0F, -0.55F, -2.6775F, 10.0F, 1.0F, 3.0F, new CubeDeformation(0.0464F, -0.25F, 0.1775F))
                .texOffs(116, 109).addBox(4.4764F, -0.67F, -1.9518F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.17F, -0.1F))
                .texOffs(120, 109).addBox(4.4764F, -0.67F, -0.2743F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.17F, -0.1F))
                .texOffs(124, 109).addBox(-5.4764F, -0.67F, -1.9518F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.17F, -0.1F))
                .texOffs(0, 110).addBox(-5.4764F, -0.67F, -0.2743F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.17F, -0.1F))
                .texOffs(40, 111).addBox(-4.7836F, -0.67F, -6.86F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.17F, -0.25F))
                .texOffs(44, 111).addBox(-3.0502F, -0.67F, -6.86F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, -0.17F, -0.25F))
                .texOffs(48, 111).addBox(-1.3567F, -0.67F, -6.86F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.17F, -0.25F))
                .texOffs(52, 111).addBox(0.3567F, -0.67F, -6.86F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.17F, -0.25F))
                .texOffs(56, 111).addBox(2.0502F, -0.67F, -6.86F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, -0.17F, -0.25F))
                .texOffs(60, 111).addBox(3.7836F, -0.67F, -6.86F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.17F, -0.25F)),
                PartPose.offset(0.0F, 2.45F, -4.88F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(102, 16).addBox(-3.5F, -5.5847F, 0.2425F, 7.0F, 11.0F, 5.0F, new CubeDeformation(-0.1421F, -0.1688F, 0.2025F))
                .texOffs(96, 45).addBox(-5.5F, -3.5847F, 0.2425F, 11.0F, 7.0F, 5.0F, new CubeDeformation(-0.0841F, 0.1252F, 0.2425F))
                .texOffs(36, 32).addBox(-3.0F, -4.6242F, 5.4275F, 6.0F, 9.0F, 5.0F, new CubeDeformation(-0.1804F, -0.0765F, 0.2025F))
                .texOffs(20, 46).addBox(-4.5F, -3.1242F, 5.4275F, 9.0F, 6.0F, 5.0F, new CubeDeformation(0.0477F, 0.008F, 0.2425F)),
                PartPose.offset(0.0F, 0.0F, 8.54F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 46).addBox(-2.5F, -3.5987F, -0.0625F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.2259F, 0.0692F, -0.1025F))
                .texOffs(56, 57).addBox(-3.5F, -2.5987F, -0.0625F, 7.0F, 5.0F, 5.0F, new CubeDeformation(0.1679F, -0.0729F, -0.0625F))
                .texOffs(20, 57).addBox(-2.0F, -3.0638F, 4.5125F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.2369F, -0.2178F, -0.1025F))
                .texOffs(100, 66).addBox(-3.0F, -2.0638F, 4.5125F, 6.0F, 4.0F, 5.0F, new CubeDeformation(-0.1562F, -0.1081F, -0.0625F)),
                PartPose.offset(0.0F, 0.0F, 10.37F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(38, 57).addBox(-1.5F, -2.5232F, 0.05F, 3.0F, 5.0F, 6.0F, new CubeDeformation(-0.0895F, -0.1646F, 0.01F))
                .texOffs(0, 68).addBox(-2.5F, -1.5232F, 0.05F, 5.0F, 3.0F, 6.0F, new CubeDeformation(-0.225F, 0.088F, 0.05F)),
                PartPose.offset(0.0F, 0.0F, 9.15F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 5.3F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(92, 75).addBox(-0.5F, 0.0F, -2.94F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.15F, 0.0F, 0.0F))
                .texOffs(108, 75).addBox(-0.5F, -2.1333F, -2.5527F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.15F, 0.1333F, 0.2123F))
                .texOffs(22, 76).addBox(-0.5F, -4.4F, -2.6077F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.15F, 0.1333F, -0.1927F))
                .texOffs(106, 83).addBox(-0.5F, -6.6667F, -2.1074F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.15F, 0.1333F, -0.0424F))
                .texOffs(68, 90).addBox(-0.5F, -8.9333F, -1.5794F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.15F, 0.1333F, 0.1356F))
                .texOffs(78, 90).addBox(-0.5F, -11.2F, -1.5333F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.15F, 0.1333F, -0.1683F))
                .texOffs(110, 100).addBox(-0.5F, -13.4667F, -0.9738F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.15F, 0.1333F, 0.0412F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.7F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(68, 83).addBox(-0.5F, -1.0F, -2.524F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.05F, 0.0F, -0.025F))
                .texOffs(94, 83).addBox(-0.5F, 0.0F, -2.1391F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.05F, 0.0F, 0.1368F))
                .texOffs(118, 89).addBox(-0.5F, 2.0F, -1.6691F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.05F, 0.0F, 0.1606F))
                .texOffs(94, 100).addBox(-0.5F, 4.0F, -1.134F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, 0.0F, 0.2494F))
                .texOffs(102, 100).addBox(-0.5F, 6.0F, -1.0663F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, 0.0F, -0.1291F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(118, 83).addBox(-0.5F, -0.25F, -1.68F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.05F, -0.25F, 0.0F))
                .texOffs(78, 105).addBox(-0.5F, -1.1F, -1.2569F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.05F, 0.1F, 0.2031F))
                .texOffs(86, 105).addBox(-0.5F, -2.3F, -1.235F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.05F, 0.1F, -0.215F)),
                PartPose.offsetAndRotation(0.0F, -3.8629F, 1.22F, -0.5F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(112, 95).addBox(-1.75F, -0.725F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(0, 96).addBox(-1.75F, -0.275F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(30, 105).addBox(-0.15F, -0.725F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.225F, 0.0646F))
                .texOffs(40, 105).addBox(-0.15F, -0.275F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.19F, -0.275F, -0.0854F))
                .texOffs(4, 109).addBox(1.55F, -0.725F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.225F, -0.0486F))
                .texOffs(12, 109).addBox(1.55F, -0.275F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.19F, -0.275F, -0.1986F)),
                PartPose.offsetAndRotation(3.6994F, 1.9723F, 7.32F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(60, 96).addBox(-0.25F, -0.725F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, 0.0F))
                .texOffs(72, 96).addBox(-0.25F, -0.275F, -1.68F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.275F, -0.15F))
                .texOffs(50, 105).addBox(-1.85F, -0.725F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.225F, 0.0646F))
                .texOffs(60, 105).addBox(-1.85F, -0.275F, -1.3954F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.19F, -0.275F, -0.0854F))
                .texOffs(20, 109).addBox(-3.55F, -0.725F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.225F, -0.0486F))
                .texOffs(28, 109).addBox(-3.55F, -0.275F, -1.0686F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.19F, -0.275F, -0.1986F)),
                PartPose.offsetAndRotation(-3.6994F, 1.9723F, 7.32F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(82, 83).addBox(-0.5F, -0.25F, -2.068F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.2F, -0.25F, 0.2F))
                .texOffs(56, 90).addBox(-0.5F, -1.0667F, -2.1598F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, 0.0667F, -0.0898F))
                .texOffs(84, 100).addBox(-0.5F, -2.2F, -1.6718F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.2F, 0.0667F, 0.0022F))
                .texOffs(70, 105).addBox(-0.5F, -3.3333F, -1.1281F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.2F, 0.0667F, 0.1499F)),
                PartPose.offsetAndRotation(0.0F, -6.175F, 3.66F, -0.5F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(36, 76).addBox(-1.75F, -0.7925F, -2.52F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.25F, -0.1425F, 0.0F))
                .texOffs(52, 76).addBox(-1.75F, -0.1925F, -2.52F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.29F, -0.2075F, -0.15F))
                .texOffs(68, 76).addBox(0.05F, -0.7925F, -2.5824F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.05F, -0.1425F, -0.2274F))
                .texOffs(0, 84).addBox(0.05F, -0.1925F, -2.0824F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.01F, -0.2075F, 0.1226F))
                .texOffs(14, 84).addBox(2.15F, -0.7925F, -2.0725F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, -0.1425F, -0.0475F))
                .texOffs(0, 90).addBox(2.15F, -0.1925F, -2.0725F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.01F, -0.2075F, -0.1975F))
                .texOffs(88, 90).addBox(4.25F, -0.7925F, -1.5189F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.1425F, 0.1761F))
                .texOffs(100, 90).addBox(4.25F, -0.1925F, -1.5189F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.01F, -0.2075F, 0.0261F))
                .texOffs(88, 95).addBox(6.35F, -0.7925F, -1.4434F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.1425F, -0.0784F))
                .texOffs(100, 95).addBox(6.35F, -0.1925F, -1.4434F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.01F, -0.2075F, -0.2284F)),
                PartPose.offsetAndRotation(5.2F, 2.8548F, -8.54F, 0.0F, -0.5F, 0.5F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(0, 77).addBox(-0.25F, -0.7925F, -2.52F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.25F, -0.1425F, 0.0F))
                .texOffs(36, 83).addBox(-0.25F, -0.1925F, -2.52F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.29F, -0.2075F, -0.15F))
                .texOffs(52, 83).addBox(-2.05F, -0.7925F, -2.5824F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.05F, -0.1425F, -0.2274F))
                .texOffs(14, 90).addBox(-2.05F, -0.1925F, -2.0824F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.01F, -0.2075F, 0.1226F))
                .texOffs(28, 90).addBox(-4.15F, -0.7925F, -2.0725F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, -0.1425F, -0.0475F))
                .texOffs(42, 90).addBox(-4.15F, -0.1925F, -2.0725F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.01F, -0.2075F, -0.1975F))
                .texOffs(12, 96).addBox(-6.25F, -0.7925F, -1.5189F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.1425F, 0.1761F))
                .texOffs(24, 96).addBox(-6.25F, -0.1925F, -1.5189F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.01F, -0.2075F, 0.0261F))
                .texOffs(36, 96).addBox(-8.35F, -0.7925F, -1.4434F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.1425F, -0.0784F))
                .texOffs(48, 96).addBox(-8.35F, -0.1925F, -1.4434F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.01F, -0.2075F, -0.2284F)),
                PartPose.offsetAndRotation(-5.2F, 2.8548F, -8.54F, 0.0F, 0.5F, -0.5F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
