/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelWhiteTipShark extends ModelSharkBase {

    public ModelWhiteTipShark(ModelPart root) {
        super(root, 0.9F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3.5F, -5.9468F, -11.4238F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.2171F, -0.1725F, 0.1263F))
                .texOffs(142, 0).addBox(-6.0F, -3.9468F, -11.4237F, 12.0F, 8.0F, 5.0F, new CubeDeformation(-0.0047F, -0.0373F, 0.1663F))
                .texOffs(0, 0).addBox(-4.0F, -5.9809F, -6.3912F, 8.0F, 12.0F, 5.0F, new CubeDeformation(-0.2413F, 0.0662F, 0.1262F))
                .texOffs(176, 0).addBox(-6.0F, -3.9809F, -6.3912F, 12.0F, 8.0F, 5.0F, new CubeDeformation(0.0624F, 0.125F, 0.1662F))
                .texOffs(50, 0).addBox(-3.5F, -6.0F, -1.3588F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.1449F, -0.0248F, 0.1262F))
                .texOffs(210, 0).addBox(-6.0F, -4.0F, -1.3588F, 12.0F, 8.0F, 5.0F, new CubeDeformation(-0.1211F, 0.0632F, 0.1662F))
                .texOffs(74, 0).addBox(-3.5F, -5.5F, 3.6737F, 7.0F, 11.0F, 5.0F, new CubeDeformation(-0.1671F, -0.0362F, 0.1262F))
                .texOffs(142, 13).addBox(-5.5F, -3.5F, 3.6737F, 11.0F, 7.0F, 5.0F, new CubeDeformation(-0.1244F, 0.2154F, 0.1662F))
                .texOffs(252, 33).addBox(5.4615F, -3.3887F, -11.435F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.0486F, -0.15F))
                .texOffs(252, 41).addBox(-6.4615F, -3.3887F, -11.435F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.0486F, -0.15F))
                .texOffs(138, 42).addBox(5.5608F, -3.5997F, -9.935F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.1234F, -0.15F))
                .texOffs(142, 42).addBox(-6.5608F, -3.5997F, -9.935F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.425F, -0.1234F, -0.15F))
                .texOffs(90, 43).addBox(5.5808F, -3.3191F, -8.435F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.1999F, -0.15F))
                .texOffs(246, 49).addBox(-6.5808F, -3.3191F, -8.435F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.1999F, -0.15F))
                .texOffs(250, 49).addBox(5.6008F, -3.5437F, -6.935F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.0179F, -0.15F))
                .texOffs(90, 50).addBox(-6.6008F, -3.5437F, -6.935F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, 0.0179F, -0.15F))
                .texOffs(94, 50).addBox(5.6208F, -3.7737F, -5.435F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.1694F, -0.15F))
                .texOffs(98, 50).addBox(-6.6208F, -3.7737F, -5.435F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.425F, -0.1694F, -0.15F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(118, 34).addBox(-3.0F, -3.2435F, -10.7713F, 6.0F, 4.0F, 4.0F, new CubeDeformation(-0.0465F, 0.0715F, -0.1362F))
                .texOffs(176, 42).addBox(-5.0F, -2.7235F, -10.7713F, 10.0F, 3.0F, 4.0F, new CubeDeformation(-0.2363F, -0.0778F, -0.0962F))
                .texOffs(194, 24).addBox(-3.5F, -4.1956F, -7.2637F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.2049F, 0.0636F, -0.1362F))
                .texOffs(146, 42).addBox(-5.5F, -3.1956F, -7.2637F, 11.0F, 3.0F, 4.0F, new CubeDeformation(-0.1854F, 0.2432F, -0.0962F))
                .texOffs(98, 0).addBox(-3.5F, -4.938F, -3.68F, 7.0F, 10.0F, 4.0F, new CubeDeformation(0.0173F, 0.1017F, -0.06F))
                .texOffs(194, 13).addBox(-5.5F, -3.438F, -3.68F, 11.0F, 7.0F, 4.0F, new CubeDeformation(0.173F, -0.0308F, -0.02F))
                .texOffs(208, 56).addBox(-4.0F, 0.518F, -10.6612F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.1096F, -0.2F, -0.2862F))
                .texOffs(98, 61).addBox(3.8096F, 0.618F, -9.7989F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(252, 61).addBox(3.8096F, 0.618F, -8.0451F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(18, 62).addBox(-4.8096F, 0.618F, -9.7989F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(22, 62).addBox(-4.8096F, 0.618F, -8.0451F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(156, 56).addBox(-4.5F, 0.518F, -7.1538F, 9.0F, 1.0F, 4.0F, new CubeDeformation(-0.0243F, -0.2F, -0.2862F))
                .texOffs(26, 62).addBox(4.1757F, 0.618F, -6.2914F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(30, 62).addBox(4.1757F, 0.618F, -4.5376F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(34, 62).addBox(-5.1757F, 0.618F, -6.2914F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(38, 62).addBox(-5.1757F, 0.618F, -4.5376F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(42, 62).addBox(-3.6699F, 0.688F, -10.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(46, 62).addBox(-1.5566F, 0.688F, -10.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(50, 62).addBox(0.5566F, 0.688F, -10.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(54, 62).addBox(2.6699F, 0.688F, -10.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.08F, -0.25F))
                .texOffs(228, 61).addBox(4.5804F, -2.2F, -8.625F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.325F, -0.15F, -0.15F))
                .texOffs(234, 61).addBox(-5.5804F, -2.2F, -8.625F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.325F, -0.15F, -0.15F)),
                PartPose.offset(0.0F, 0.0F, -11.59F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(180, 33).addBox(-2.5F, -1.969F, -4.6375F, 5.0F, 4.0F, 5.0F, new CubeDeformation(-0.2308F, -0.047F, -0.1025F))
                .texOffs(94, 34).addBox(-3.5F, -1.469F, -4.6375F, 7.0F, 3.0F, 5.0F, new CubeDeformation(0.16F, -0.172F, -0.0625F)),
                PartPose.offset(0.0F, 0.0F, -10.675F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(128, 50).addBox(-2.5F, 0.0752F, -7.1113F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.2172F, -0.0448F, -0.1362F))
                .texOffs(102, 50).addBox(-4.5F, -0.1272F, -7.1113F, 9.0F, 2.0F, 4.0F, new CubeDeformation(-0.1174F, -0.1672F, -0.0962F))
                .texOffs(232, 42).addBox(-3.0F, 0.0476F, -3.6038F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.0315F, -0.0324F, -0.1362F))
                .texOffs(204, 42).addBox(-5.0F, -0.2336F, -3.6038F, 10.0F, 3.0F, 4.0F, new CubeDeformation(-0.1105F, -0.2336F, -0.0962F))
                .texOffs(232, 56).addBox(-4.0F, -0.55F, -6.7613F, 8.0F, 1.0F, 4.0F, new CubeDeformation(-0.0904F, -0.25F, -0.2462F))
                .texOffs(58, 62).addBox(3.3396F, -0.77F, -5.5889F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(62, 62).addBox(3.3396F, -0.77F, -3.8351F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(66, 62).addBox(-4.3396F, -0.77F, -5.5889F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(70, 62).addBox(-4.3396F, -0.77F, -3.8351F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(182, 56).addBox(-4.5F, -0.55F, -3.2538F, 9.0F, 1.0F, 4.0F, new CubeDeformation(-0.2243F, -0.25F, -0.2462F))
                .texOffs(74, 62).addBox(3.7057F, -0.77F, -2.0814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(78, 62).addBox(3.7057F, -0.77F, -0.3276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(82, 62).addBox(-4.7057F, -0.77F, -2.0814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(102, 62).addBox(-4.7057F, -0.77F, -0.3276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(106, 62).addBox(-3.6699F, -0.77F, -7.165F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(110, 62).addBox(-1.5566F, -0.77F, -7.165F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(114, 62).addBox(0.5566F, -0.77F, -7.165F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(118, 62).addBox(2.6699F, -0.77F, -7.165F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F)),
                PartPose.offset(0.0F, 1.368F, -3.66F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-3.0F, -4.5188F, 0.2425F, 6.0F, 9.0F, 5.0F, new CubeDeformation(-0.1216F, 0.1998F, 0.2025F))
                .texOffs(224, 13).addBox(-4.5F, -3.0188F, 0.2425F, 9.0F, 6.0F, 5.0F, new CubeDeformation(0.1425F, 0.1959F, 0.2425F))
                .texOffs(174, 13).addBox(-2.5F, -3.5565F, 5.4275F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.2186F, 0.1835F, 0.2025F))
                .texOffs(0, 17).addBox(-3.5F, -2.5565F, 5.4275F, 7.0F, 5.0F, 5.0F, new CubeDeformation(0.1796F, 0.0048F, 0.2425F)),
                PartPose.offset(0.0F, 0.0F, 8.54F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(74, 16).addBox(-2.0F, -3.062F, -0.0625F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.2076F, -0.1236F, -0.1025F))
                .texOffs(158, 25).addBox(-3.0F, -2.062F, -0.0625F, 6.0F, 4.0F, 5.0F, new CubeDeformation(-0.109F, -0.0441F, -0.0625F))
                .texOffs(236, 33).addBox(-1.5F, -2.0609F, 4.5125F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.1446F, 0.1611F, -0.1025F))
                .texOffs(94, 42).addBox(-2.0F, -1.5609F, 4.5125F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.1862F, -0.0304F, -0.0625F)),
                PartPose.offset(0.0F, 0.0F, 10.37F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(42, 17).addBox(-1.0F, -2.0221F, 0.05F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.1427F, -0.1489F, 0.01F))
                .texOffs(200, 33).addBox(-2.0F, -1.5221F, 0.05F, 4.0F, 3.0F, 6.0F, new CubeDeformation(-0.1569F, -0.2412F, 0.05F)),
                PartPose.offset(0.0F, 0.0F, 9.15F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 5.3F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(200, 49).addBox(-0.5F, 0.0F, -2.52F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.15F, 0.0F, 0.0F))
                .texOffs(80, 34).addBox(-0.5F, -2.9667F, -2.6166F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.15F, -0.0333F, -0.2466F))
                .texOffs(126, 42).addBox(-0.5F, -5.9F, -2.1638F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.15F, -0.0333F, -0.0938F))
                .texOffs(226, 49).addBox(-0.5F, -8.8333F, -1.6635F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, -0.0333F, 0.1065F))
                .texOffs(236, 49).addBox(-0.5F, -11.7667F, -1.6395F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, -0.0333F, -0.1695F))
                .texOffs(140, 56).addBox(-0.5F, -14.7F, -1.1F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.15F, -0.0333F, 0.07F))
                .texOffs(148, 56).addBox(-0.5F, -17.6333F, -1.049F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.15F, -0.0333F, -0.179F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.74F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(118, 56).addBox(-0.5F, -1.0F, -2.092F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.05F, 0.0F, 0.05F))
                .texOffs(214, 49).addBox(-0.5F, 0.075F, -2.1906F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.05F, 0.075F, -0.2399F))
                .texOffs(130, 56).addBox(-0.5F, 2.225F, -1.7163F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.05F, 0.075F, -0.1481F))
                .texOffs(80, 57).addBox(-0.5F, 4.375F, -1.1862F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, 0.075F, -0.0005F))
                .texOffs(240, 61).addBox(-0.5F, 6.525F, -0.6282F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.05F, 0.075F, 0.175F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(80, 51).addBox(-0.5F, -0.25F, -1.712F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.25F, -0.2F))
                .texOffs(212, 61).addBox(-0.5F, -0.74F, -1.3211F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.26F, 0.1117F))
                .texOffs(220, 61).addBox(-0.5F, -1.22F, -1.4278F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.26F, -0.1534F))
                .texOffs(6, 62).addBox(-0.5F, -1.7F, -0.9983F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.26F, 0.1177F))
                .texOffs(12, 62).addBox(-0.5F, -2.18F, -1.0507F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.26F, -0.0931F))
                .texOffs(98, 59).addBox(-0.5F, -2.66F, -0.5912F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.26F, 0.208F)),
                PartPose.offsetAndRotation(0.0F, -2.5243F, 4.88F, -0.7F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(72, 57).addBox(-0.5F, -1.75F, -1.228F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F, -0.25F, 0.2F))
                .texOffs(196, 61).addBox(-0.5F, -0.28F, -1.331F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.28F, 0.0222F))
                .texOffs(204, 61).addBox(-0.5F, 0.16F, -1.4318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.28F, -0.2282F))
                .texOffs(246, 61).addBox(-0.5F, 0.6F, -0.9984F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.28F, 0.0556F))
                .texOffs(0, 62).addBox(-0.5F, 1.04F, -1.0479F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.28F, -0.1435F))
                .texOffs(98, 57).addBox(-0.5F, 1.48F, -0.5861F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.28F, 0.1687F)),
                PartPose.offsetAndRotation(0.0F, 2.4003F, 4.88F, 0.7F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(0, 57).addBox(-1.75F, -0.725F, -1.664F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, 0.1F))
                .texOffs(12, 57).addBox(-1.75F, -0.275F, -1.664F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.275F, -0.05F))
                .texOffs(24, 57).addBox(0.0F, -0.725F, -1.7101F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.225F, -0.1771F))
                .texOffs(88, 57).addBox(0.0F, -0.275F, -1.2101F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.04F, -0.275F, 0.1729F))
                .texOffs(88, 61).addBox(2.0F, -0.725F, -1.1383F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.225F, -0.0673F))
                .texOffs(156, 61).addBox(2.0F, -0.275F, -1.1383F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.04F, -0.275F, -0.2173F)),
                PartPose.offsetAndRotation(3.8273F, 2.1762F, 1.83F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(36, 57).addBox(-0.25F, -0.725F, -1.664F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.225F, 0.1F))
                .texOffs(48, 57).addBox(-0.25F, -0.275F, -1.664F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.275F, -0.05F))
                .texOffs(60, 57).addBox(-2.0F, -0.725F, -1.7101F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.225F, -0.1771F))
                .texOffs(166, 61).addBox(-2.0F, -0.275F, -1.2101F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.04F, -0.275F, 0.1729F))
                .texOffs(176, 61).addBox(-4.0F, -0.725F, -1.1383F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.225F, -0.0673F))
                .texOffs(186, 61).addBox(-4.0F, -0.275F, -1.1383F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.04F, -0.275F, -0.2173F)),
                PartPose.offsetAndRotation(-3.8273F, 2.1762F, 1.83F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(98, 14).addBox(-0.5F, -0.25F, -3.748F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.2F, -0.25F, 0.2F))
                .texOffs(118, 14).addBox(-0.5F, -2.14F, -3.8243F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.2F, 0.14F, -0.0831F))
                .texOffs(24, 17).addBox(-0.5F, -4.42F, -3.3093F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.2F, 0.14F, 0.0183F))
                .texOffs(238, 24).addBox(-0.5F, -6.7F, -2.7398F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.2F, 0.14F, 0.1742F))
                .texOffs(220, 33).addBox(-0.5F, -8.98F, -2.643F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.2F, 0.14F, -0.1426F))
                .texOffs(112, 42).addBox(-0.5F, -11.26F, -2.0284F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, 0.14F, 0.0584F)),
                PartPose.offsetAndRotation(0.0F, -6.2F, -1.22F, -0.36F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-1.75F, -0.7925F, -3.328F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F, -0.1425F, 0.2F))
                .texOffs(20, 27).addBox(-1.75F, -0.1925F, -3.328F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.29F, -0.2075F, 0.05F))
                .texOffs(216, 24).addBox(-0.0833F, -0.7925F, -3.4041F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.0833F, -0.1425F, -0.0301F))
                .texOffs(92, 25).addBox(-0.0833F, -0.1925F, -3.4041F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.1233F, -0.2075F, -0.1801F))
                .texOffs(138, 34).addBox(2.75F, -0.7925F, -2.9202F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.0833F, -0.1425F, 0.1458F))
                .texOffs(158, 34).addBox(2.75F, -0.1925F, -2.9202F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.1233F, -0.2075F, -0.0042F))
                .texOffs(0, 36).addBox(5.5833F, -0.7925F, -2.892F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.0833F, -0.1425F, -0.134F))
                .texOffs(0, 44).addBox(5.5833F, -0.1925F, -2.392F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1233F, -0.2075F, 0.216F))
                .texOffs(18, 44).addBox(8.4167F, -0.7925F, -2.3415F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.0833F, -0.1425F, 0.1085F))
                .texOffs(36, 44).addBox(8.4167F, -0.1925F, -2.3415F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1233F, -0.2075F, -0.0415F))
                .texOffs(54, 44).addBox(11.25F, -0.7925F, -2.2766F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.0833F, -0.1425F, -0.1346F))
                .texOffs(0, 51).addBox(11.25F, -0.1925F, -1.7766F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1233F, -0.2075F, 0.2154F))
                .texOffs(16, 51).addBox(14.0833F, -0.7925F, -1.701F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.0833F, -0.1425F, 0.133F))
                .texOffs(32, 51).addBox(14.0833F, -0.1925F, -1.701F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1233F, -0.2075F, -0.017F)),
                PartPose.offsetAndRotation(4.7954F, 2.6449F, -9.15F, 0.0F, -0.42F, 0.34F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(40, 27).addBox(-0.25F, -0.7925F, -3.328F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F, -0.1425F, 0.2F))
                .texOffs(60, 27).addBox(-0.25F, -0.1925F, -3.328F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.29F, -0.2075F, 0.05F))
                .texOffs(114, 25).addBox(-2.9167F, -0.7925F, -3.4041F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.0833F, -0.1425F, -0.0301F))
                .texOffs(136, 25).addBox(-2.9167F, -0.1925F, -3.4041F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.1233F, -0.2075F, -0.1801F))
                .texOffs(20, 36).addBox(-5.75F, -0.7925F, -2.9202F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.0833F, -0.1425F, 0.1458F))
                .texOffs(40, 36).addBox(-5.75F, -0.1925F, -2.9202F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.1233F, -0.2075F, -0.0042F))
                .texOffs(60, 36).addBox(-8.5833F, -0.7925F, -2.892F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.0833F, -0.1425F, -0.134F))
                .texOffs(72, 44).addBox(-8.5833F, -0.1925F, -2.392F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1233F, -0.2075F, 0.216F))
                .texOffs(146, 49).addBox(-11.4167F, -0.7925F, -2.3415F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.0833F, -0.1425F, 0.1085F))
                .texOffs(164, 49).addBox(-11.4167F, -0.1925F, -2.3415F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1233F, -0.2075F, -0.0415F))
                .texOffs(182, 49).addBox(-14.25F, -0.7925F, -2.2766F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.0833F, -0.1425F, -0.1346F))
                .texOffs(48, 51).addBox(-14.25F, -0.1925F, -1.7766F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1233F, -0.2075F, 0.2154F))
                .texOffs(64, 51).addBox(-17.0833F, -0.7925F, -1.701F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.0833F, -0.1425F, 0.133F))
                .texOffs(102, 56).addBox(-17.0833F, -0.1925F, -1.701F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1233F, -0.2075F, -0.017F)),
                PartPose.offsetAndRotation(-4.7954F, 2.6449F, -9.15F, 0.0F, 0.42F, -0.34F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
