/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelBaskingShark extends ModelSharkBase {

    public ModelBaskingShark(ModelPart root) {
        super(root, 0.5F, 0.62F, false);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-8.0F, -17.7122F, -30.65F, 16.0F, 36.0F, 14.0F, new CubeDeformation(0.125F, 0.1366F, -0.33F))
                .texOffs(314, 0).addBox(-13.0F, -14.7122F, -30.65F, 26.0F, 30.0F, 14.0F, new CubeDeformation(0.0001F, 0.2348F, -0.25F))
                .texOffs(220, 84).addBox(-16.5F, -9.7122F, -30.65F, 33.0F, 20.0F, 14.0F, new CubeDeformation(-0.2499F, 0.1565F, -0.29F))
                .texOffs(120, 0).addBox(-8.0F, -18.3966F, -16.95F, 16.0F, 37.0F, 13.0F, new CubeDeformation(0.2051F, 0.1899F, 0.17F))
                .texOffs(394, 0).addBox(-13.0F, -15.3966F, -16.95F, 26.0F, 31.0F, 13.0F, new CubeDeformation(0.1282F, 0.1995F, 0.25F))
                .texOffs(418, 86).addBox(-16.5F, -10.3966F, -16.95F, 33.0F, 21.0F, 13.0F, new CubeDeformation(-0.0898F, -0.0337F, 0.21F))
                .texOffs(0, 0).addBox(-8.0F, -18.543F, -4.25F, 16.0F, 37.0F, 14.0F, new CubeDeformation(-0.0491F, -0.1457F, -0.33F))
                .texOffs(236, 0).addBox(-12.5F, -15.543F, -4.25F, 25.0F, 31.0F, 14.0F, new CubeDeformation(0.2215F, -0.0824F, -0.25F))
                .texOffs(128, 84).addBox(-16.0F, -10.543F, -4.25F, 32.0F, 21.0F, 14.0F, new CubeDeformation(-0.0981F, -0.2216F, -0.29F))
                .texOffs(178, 0).addBox(-7.5F, -17.141F, 8.95F, 15.0F, 34.0F, 14.0F, new CubeDeformation(-0.2297F, -0.1152F, -0.33F))
                .texOffs(418, 44).addBox(-11.5F, -14.141F, 8.95F, 23.0F, 28.0F, 14.0F, new CubeDeformation(0.1325F, 0.1832F, -0.25F))
                .texOffs(314, 87).addBox(-14.5F, -9.641F, 8.95F, 29.0F, 19.0F, 14.0F, new CubeDeformation(0.0406F, -0.0445F, -0.29F))
                .texOffs(274, 146).addBox(-16.5F, -9.6704F, -27.9F, 33.0F, 20.0F, 1.0F, new CubeDeformation(-0.0009F, 0.0283F, 0.1F))
                .texOffs(342, 206).addBox(-13.5F, -0.1269F, -27.9F, 27.0F, 16.0F, 1.0F, new CubeDeformation(-0.2407F, -0.1269F, 0.06F))
                .texOffs(178, 187).addBox(-8.5F, 0.1503F, -27.9F, 17.0F, 18.0F, 1.0F, new CubeDeformation(-0.1004F, 0.1103F, 0.02F))
                .texOffs(342, 146).addBox(-16.5F, -9.6887F, -23.9F, 33.0F, 20.0F, 1.0F, new CubeDeformation(0.0476F, 0.1005F, 0.1F))
                .texOffs(0, 207).addBox(-13.5F, -0.0549F, -23.9F, 27.0F, 16.0F, 1.0F, new CubeDeformation(-0.2019F, -0.0549F, 0.06F))
                .texOffs(468, 187).addBox(-8.5F, 0.2141F, -23.9F, 17.0F, 18.0F, 1.0F, new CubeDeformation(-0.0762F, 0.1741F, 0.02F))
                .texOffs(410, 166).addBox(-16.5F, -9.627F, -19.9F, 33.0F, 20.0F, 1.0F, new CubeDeformation(0.0962F, 0.1727F, 0.1F))
                .texOffs(56, 207).addBox(-13.5F, 0.0172F, -19.9F, 27.0F, 16.0F, 1.0F, new CubeDeformation(-0.1631F, 0.0172F, 0.06F))
                .texOffs(74, 168).addBox(-8.5F, -0.1821F, -19.9F, 17.0F, 19.0F, 1.0F, new CubeDeformation(-0.0519F, -0.2221F, 0.02F)),
                PartPose.offset(0.0F, 8.0F, -17.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(232, 144).addBox(-5.0F, -9.5825F, -31.15F, 10.0F, 12.0F, 11.0F, new CubeDeformation(-0.0912F, -0.1775F, -0.03F))
                .texOffs(348, 167).addBox(-8.0F, -8.5625F, -31.15F, 16.0F, 10.0F, 11.0F, new CubeDeformation(-0.146F, -0.0923F, 0.05F))
                .texOffs(274, 188).addBox(-10.0F, -7.0625F, -31.15F, 20.0F, 7.0F, 11.0F, new CubeDeformation(-0.1825F, -0.2282F, 0.01F))
                .texOffs(80, 117).addBox(-6.5F, -13.5447F, -20.35F, 13.0F, 16.0F, 11.0F, new CubeDeformation(0.0381F, -0.1753F, -0.03F))
                .texOffs(430, 120).addBox(-10.5F, -12.0447F, -20.35F, 21.0F, 13.0F, 11.0F, new CubeDeformation(-0.039F, 0.0728F, 0.05F))
                .texOffs(0, 168).addBox(-13.0F, -10.0447F, -20.35F, 26.0F, 9.0F, 11.0F, new CubeDeformation(0.0762F, -0.1182F, 0.01F))
                .texOffs(368, 44).addBox(-7.5F, -16.2077F, -9.65F, 15.0F, 33.0F, 10.0F, new CubeDeformation(0.09F, -0.0431F, -0.13F))
                .texOffs(236, 45).addBox(-12.0F, -13.7077F, -9.65F, 24.0F, 28.0F, 10.0F, new CubeDeformation(0.144F, -0.1762F, -0.05F))
                .texOffs(0, 118).addBox(-15.0F, -8.7077F, -9.65F, 30.0F, 18.0F, 10.0F, new CubeDeformation(0.18F, 0.2159F, -0.09F))
                .texOffs(340, 240).addBox(-8.5F, 1.93F, -31.06F, 17.0F, 1.0F, 11.0F, new CubeDeformation(-0.062F, -0.2F, -0.16F))
                .texOffs(274, 240).addBox(-11.0F, 1.93F, -20.26F, 22.0F, 1.0F, 11.0F, new CubeDeformation(0.1894F, -0.2F, -0.16F))
                .texOffs(468, 206).addBox(-10.0F, -5.0F, -10.2F, 20.0F, 16.0F, 1.0F, new CubeDeformation(-0.1825F, 0.0F, 0.2F))
                .texOffs(502, 223).addBox(-8.7357F, -4.0F, -11.1F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.1F, 0.0F, -0.1F))
                .texOffs(506, 223).addBox(-5.4632F, -4.0F, -11.1F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.1F, 0.0F, -0.1F))
                .texOffs(268, 224).addBox(-2.1907F, -4.0F, -11.1F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.1F, 0.0F, -0.1F))
                .texOffs(456, 224).addBox(1.0817F, -4.0F, -11.1F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.1F, 0.0F, -0.1F))
                .texOffs(460, 224).addBox(4.3543F, -4.0F, -11.1F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.1F, 0.0F, -0.1F))
                .texOffs(502, 238).addBox(7.6267F, -4.0F, -11.1F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.1F, 0.0F, -0.1F))
                .texOffs(70, 188).addBox(-15.5F, -8.6878F, -5.5F, 31.0F, 18.0F, 1.0F, new CubeDeformation(-0.185F, 0.0727F, 0.1F))
                .texOffs(136, 224).addBox(-12.5F, 0.1259F, -5.5F, 25.0F, 14.0F, 1.0F, new CubeDeformation(-0.188F, 0.1259F, 0.06F))
                .texOffs(336, 188).addBox(-8.0F, -0.2185F, -5.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(-0.1925F, -0.2585F, 0.02F))
                .texOffs(402, 187).addBox(-16.0F, -9.1761F, -1.5F, 32.0F, 19.0F, 1.0F, new CubeDeformation(0.14F, 0.2158F, 0.1F))
                .texOffs(58, 224).addBox(-13.0F, 0.1287F, -1.5F, 26.0F, 15.0F, 1.0F, new CubeDeformation(-0.028F, 0.1287F, 0.06F))
                .texOffs(214, 188).addBox(-8.0F, -0.1338F, -1.5F, 16.0F, 18.0F, 1.0F, new CubeDeformation(0.22F, -0.1738F, 0.02F))
                .texOffs(262, 259).addBox(8.435F, -3.5F, -29.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.325F, -0.2F, -0.2F))
                .texOffs(466, 263).addBox(-9.435F, -3.5F, -29.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.325F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, -30.4F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(370, 188).addBox(-3.0F, -4.6425F, -8.75F, 6.0F, 9.0F, 9.0F, new CubeDeformation(-0.1641F, -0.13F, -0.03F))
                .texOffs(466, 223).addBox(-4.5F, -3.6425F, -8.75F, 9.0F, 7.0F, 9.0F, new CubeDeformation(0.0375F, 0.1708F, 0.05F))
                .texOffs(210, 239).addBox(-5.5F, -2.7025F, -8.75F, 11.0F, 5.0F, 9.0F, new CubeDeformation(0.1719F, -0.1128F, 0.01F)),
                PartPose.offset(0.0F, 0.0F, -31.2F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(196, 207).addBox(-4.5F, 0.2641F, -21.55F, 9.0F, 6.0F, 11.0F, new CubeDeformation(0.0161F, 0.0641F, -0.03F))
                .texOffs(112, 207).addBox(-7.0F, -0.0291F, -21.55F, 14.0F, 6.0F, 11.0F, new CubeDeformation(0.2257F, -0.1491F, 0.01F))
                .texOffs(0, 224).addBox(-9.0F, 0.008F, -21.55F, 18.0F, 5.0F, 11.0F, new CubeDeformation(0.0321F, -0.072F, 0.05F))
                .texOffs(430, 144).addBox(-6.0F, -0.0193F, -10.75F, 12.0F, 11.0F, 11.0F, new CubeDeformation(0.0151F, -0.1793F, -0.03F))
                .texOffs(118, 167).addBox(-9.5F, -0.0114F, -10.75F, 19.0F, 10.0F, 11.0F, new CubeDeformation(0.1241F, -0.0514F, 0.01F))
                .texOffs(0, 188).addBox(-12.0F, 0.2125F, -10.75F, 24.0F, 8.0F, 11.0F, new CubeDeformation(0.0302F, 0.2125F, 0.05F))
                .texOffs(340, 252).addBox(-8.0F, -0.55F, -21.2F, 16.0F, 1.0F, 11.0F, new CubeDeformation(0.238F, -0.25F, -0.1F))
                .texOffs(274, 252).addBox(-11.0F, -0.55F, -10.4F, 22.0F, 1.0F, 11.0F, new CubeDeformation(-0.0106F, -0.25F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 2.78F, -9.6F, 0.1F, 0.0F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(314, 44).addBox(-6.5F, -14.7477F, -0.05F, 13.0F, 29.0F, 14.0F, new CubeDeformation(-0.2212F, -0.0227F, -0.13F))
                .texOffs(60, 50).addBox(-10.0F, -12.2477F, -0.05F, 20.0F, 24.0F, 14.0F, new CubeDeformation(0.0461F, 0.1609F, -0.05F))
                .texOffs(0, 88).addBox(-12.5F, -8.2477F, -0.05F, 25.0F, 16.0F, 14.0F, new CubeDeformation(0.0577F, 0.1073F, -0.09F))
                .texOffs(178, 48).addBox(-5.0F, -11.363F, 13.55F, 10.0F, 22.0F, 14.0F, new CubeDeformation(-0.0235F, 0.132F, -0.13F))
                .texOffs(0, 51).addBox(-8.0F, -9.863F, 13.55F, 16.0F, 19.0F, 14.0F, new CubeDeformation(-0.0376F, -0.1492F, -0.05F))
                .texOffs(220, 118).addBox(-10.0F, -6.363F, 13.55F, 20.0F, 12.0F, 14.0F, new CubeDeformation(-0.047F, 0.2339F, -0.09F)),
                PartPose.offset(0.0F, 0.0F, 22.4F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(78, 88).addBox(-4.0F, -8.7884F, 0.15F, 8.0F, 17.0F, 12.0F, new CubeDeformation(0.1486F, -0.1502F, 0.07F))
                .texOffs(288, 120).addBox(-6.5F, -7.2884F, 0.15F, 13.0F, 14.0F, 12.0F, new CubeDeformation(0.1377F, 0.0138F, 0.15F))
                .texOffs(232, 167).addBox(-8.5F, -4.7884F, 0.15F, 17.0F, 9.0F, 12.0F, new CubeDeformation(-0.2029F, 0.1759F, 0.11F))
                .texOffs(80, 144).addBox(-3.5F, -6.1866F, 12.15F, 7.0F, 12.0F, 12.0F, new CubeDeformation(-0.0438F, -0.1405F, 0.07F))
                .texOffs(118, 145).addBox(-5.5F, -5.1866F, 12.15F, 11.0F, 10.0F, 12.0F, new CubeDeformation(0.0299F, -0.0781F, 0.15F))
                .texOffs(178, 168).addBox(-7.0F, -3.6866F, 12.15F, 14.0F, 7.0F, 12.0F, new CubeDeformation(-0.0877F, -0.2187F, 0.11F)),
                PartPose.offset(0.0F, 0.0F, 27.2F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(386, 120).addBox(-3.0F, -5.0879F, 0.0F, 6.0F, 10.0F, 16.0F, new CubeDeformation(0.1468F, -0.2293F, -0.08F))
                .texOffs(180, 144).addBox(-5.0F, -4.0679F, 0.0F, 10.0F, 8.0F, 16.0F, new CubeDeformation(0.0349F, 0.0242F, 0.0F))
                .texOffs(290, 167).addBox(-6.5F, -2.5679F, 0.0F, 13.0F, 5.0F, 16.0F, new CubeDeformation(-0.2064F, 0.1828F, -0.04F))
                .texOffs(274, 206).addBox(-9.0F, -0.5F, 0.5F, 18.0F, 1.0F, 16.0F),
                PartPose.offset(0.0F, 0.0F, 24.0F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 15.2F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(176, 239).addBox(-1.5F, 0.0F, -5.88F, 3.0F, 1.0F, 14.0F, new CubeDeformation(-0.2F, 0.0F, 0.0F))
                .texOffs(478, 144).addBox(-1.5F, -7.1667F, -5.6053F, 3.0F, 7.0F, 13.0F, new CubeDeformation(-0.2F, 0.1667F, -0.0753F))
                .texOffs(168, 206).addBox(-1.5F, -14.5F, -4.7155F, 3.0F, 7.0F, 11.0F, new CubeDeformation(-0.2F, 0.1667F, 0.1145F))
                .texOffs(350, 223).addBox(-1.5F, -21.8333F, -4.2149F, 3.0F, 7.0F, 10.0F, new CubeDeformation(-0.2F, 0.1667F, -0.0849F))
                .texOffs(112, 224).addBox(-1.5F, -29.1667F, -3.6589F, 3.0F, 7.0F, 9.0F, new CubeDeformation(-0.2F, 0.1667F, -0.2289F))
                .texOffs(398, 239).addBox(-1.5F, -36.5F, -2.5666F, 3.0F, 7.0F, 7.0F, new CubeDeformation(-0.2F, 0.1667F, 0.1634F))
                .texOffs(100, 240).addBox(-1.5F, -43.8333F, -1.9476F, 3.0F, 7.0F, 6.0F, new CubeDeformation(-0.2F, 0.1667F, 0.0824F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.62F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(72, 240).addBox(-1.0F, -1.0F, -5.048F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.2F, 0.0F, -0.05F))
                .texOffs(248, 188).addBox(-1.0F, -0.25F, -4.7781F, 2.0F, 8.0F, 11.0F, new CubeDeformation(0.2F, -0.25F, -0.2264F))
                .texOffs(376, 223).addBox(-1.0F, 7.25F, -3.8381F, 2.0F, 8.0F, 9.0F, new CubeDeformation(0.2F, -0.25F, -0.1789F))
                .texOffs(438, 224).addBox(-1.0F, 14.75F, -2.7679F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.2F, -0.25F, -0.0012F))
                .texOffs(118, 240).addBox(-1.0F, 22.25F, -1.6325F, 2.0F, 8.0F, 5.0F, new CubeDeformation(0.2F, -0.25F, 0.2417F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(482, 252).addBox(-1.0F, -0.25F, -3.36F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.25F, 0.0F))
                .texOffs(160, 263).addBox(-1.0F, -2.0F, -3.1963F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F, 0.0F, -0.1296F))
                .texOffs(194, 263).addBox(-1.0F, -4.0F, -2.4963F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F, 0.0F, -0.0163F))
                .texOffs(318, 264).addBox(-1.0F, -6.0F, -1.675F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, 0.2183F)),
                PartPose.offsetAndRotation(0.0F, -8.1971F, 8.0F, -0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(192, 254).addBox(-1.0F, -1.75F, -2.94F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F, -0.25F, 0.0F))
                .texOffs(178, 263).addBox(-1.0F, -0.1667F, -2.7343F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F, -0.1667F, -0.0509F))
                .texOffs(262, 253).addBox(-1.0F, 1.5F, -1.9967F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.1667F, 0.1733F))
                .texOffs(224, 264).addBox(-1.0F, 3.1667F, -1.6532F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F, -0.1667F, 0.0035F)),
                PartPose.offsetAndRotation(0.0F, 6.3514F, 14.4F, 0.6F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(64, 253).addBox(-2.0F, -0.95F, -4.2F, 2.0F, 1.0F, 10.0F, new CubeDeformation(0.0F, 0.05F, 0.0F))
                .texOffs(88, 253).addBox(-2.0F, 0.0F, -4.2F, 2.0F, 1.0F, 10.0F, new CubeDeformation(-0.04F, -0.05F, -0.15F))
                .texOffs(394, 253).addBox(-0.1667F, -0.95F, -3.6204F, 4.0F, 1.0F, 8.0F, new CubeDeformation(-0.1667F, 0.05F, 0.213F))
                .texOffs(394, 262).addBox(-0.1667F, 0.0F, -3.6204F, 4.0F, 1.0F, 8.0F, new CubeDeformation(-0.2067F, -0.05F, 0.063F))
                .texOffs(48, 264).addBox(3.5F, -0.95F, -2.9954F, 4.0F, 1.0F, 6.0F, new CubeDeformation(-0.1667F, 0.05F, 0.1046F))
                .texOffs(68, 264).addBox(3.5F, 0.0F, -2.9954F, 4.0F, 1.0F, 6.0F, new CubeDeformation(-0.2067F, -0.05F, -0.0454F))
                .texOffs(208, 264).addBox(7.1667F, -0.95F, -2.2188F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.1667F, 0.05F, 0.1479F))
                .texOffs(270, 264).addBox(7.1667F, 0.0F, -2.2188F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.2067F, -0.05F, -0.0021F)),
                PartPose.offsetAndRotation(9.1269F, 5.7163F, 12.8F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(112, 253).addBox(0.0F, -0.95F, -4.2F, 2.0F, 1.0F, 10.0F, new CubeDeformation(0.0F, 0.05F, 0.0F))
                .texOffs(210, 253).addBox(0.0F, 0.0F, -4.2F, 2.0F, 1.0F, 10.0F, new CubeDeformation(-0.04F, -0.05F, -0.15F))
                .texOffs(482, 262).addBox(-3.8333F, -0.95F, -3.6204F, 4.0F, 1.0F, 8.0F, new CubeDeformation(-0.1667F, 0.05F, 0.213F))
                .texOffs(136, 263).addBox(-3.8333F, 0.0F, -3.6204F, 4.0F, 1.0F, 8.0F, new CubeDeformation(-0.2067F, -0.05F, 0.063F))
                .texOffs(88, 264).addBox(-7.5F, -0.95F, -2.9954F, 4.0F, 1.0F, 6.0F, new CubeDeformation(-0.1667F, 0.05F, 0.1046F))
                .texOffs(108, 264).addBox(-7.5F, 0.0F, -2.9954F, 4.0F, 1.0F, 6.0F, new CubeDeformation(-0.2067F, -0.05F, -0.0454F))
                .texOffs(286, 264).addBox(-11.1667F, -0.95F, -2.2188F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.1667F, 0.05F, 0.1479F))
                .texOffs(302, 264).addBox(-11.1667F, 0.0F, -2.2188F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.2067F, -0.05F, -0.0021F)),
                PartPose.offsetAndRotation(-9.1269F, 5.7163F, 12.8F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(128, 119).addBox(-1.5F, 0.0F, -9.66F, 3.0F, 3.0F, 23.0F)
                .texOffs(338, 120).addBox(-1.5F, -5.1F, -9.3569F, 3.0F, 5.0F, 21.0F, new CubeDeformation(0.0F, 0.1F, -0.2029F))
                .texOffs(0, 146).addBox(-1.5F, -10.3F, -8.0389F, 3.0F, 5.0F, 17.0F, new CubeDeformation(0.0F, 0.1F, 0.1031F))
                .texOffs(134, 188).addBox(-1.5F, -15.5F, -6.9893F, 3.0F, 5.0F, 14.0F, new CubeDeformation(0.0F, 0.1F, 0.1407F))
                .texOffs(436, 207).addBox(-1.5F, -20.7F, -6.3238F, 3.0F, 5.0F, 12.0F, new CubeDeformation(0.0F, 0.1F, -0.2058F))
                .texOffs(250, 239).addBox(-1.5F, -25.9F, -5.0825F, 3.0F, 5.0F, 9.0F, new CubeDeformation(0.0F, 0.1F, 0.0235F)),
                PartPose.offsetAndRotation(0.0F, -18.5012F, 1.6F, -0.42F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(236, 207).addBox(-3.0F, -1.085F, -6.72F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F, 0.215F, 0.0F))
                .texOffs(398, 207).addBox(-3.0F, 0.165F, -6.72F, 3.0F, 1.0F, 16.0F, new CubeDeformation(-0.04F, 0.085F, -0.15F))
                .texOffs(188, 224).addBox(0.0F, -1.085F, -6.2048F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F, 0.215F, 0.1632F))
                .texOffs(228, 224).addBox(0.0F, 0.165F, -6.2048F, 6.0F, 1.0F, 14.0F, new CubeDeformation(-0.04F, 0.085F, 0.0132F))
                .texOffs(418, 239).addBox(6.0F, -1.085F, -5.6793F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F, 0.215F, -0.0153F))
                .texOffs(454, 239).addBox(6.0F, 0.165F, -5.6793F, 6.0F, 1.0F, 12.0F, new CubeDeformation(-0.04F, 0.085F, -0.1653F))
                .texOffs(418, 252).addBox(12.0F, -1.085F, -4.9926F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F, 0.215F, -0.0326F))
                .texOffs(450, 252).addBox(12.0F, 0.165F, -4.9926F, 6.0F, 1.0F, 10.0F, new CubeDeformation(-0.04F, 0.085F, -0.1826F))
                .texOffs(234, 253).addBox(18.0F, -1.085F, -4.2253F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F, 0.215F, 0.0307F))
                .texOffs(136, 254).addBox(18.0F, 0.165F, -4.2253F, 6.0F, 1.0F, 8.0F, new CubeDeformation(-0.04F, 0.085F, -0.1193F))
                .texOffs(418, 263).addBox(24.0F, -1.085F, -3.4052F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.215F, 0.1468F))
                .texOffs(442, 263).addBox(24.0F, 0.165F, -3.4052F, 6.0F, 1.0F, 6.0F, new CubeDeformation(-0.04F, 0.085F, -0.0032F)),
                PartPose.offsetAndRotation(13.0447F, 8.3488F, -19.2F, 0.0F, -0.5F, 0.45F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(274, 223).addBox(0.0F, -1.085F, -6.72F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F, 0.215F, 0.0F))
                .texOffs(312, 223).addBox(0.0F, 0.165F, -6.72F, 3.0F, 1.0F, 16.0F, new CubeDeformation(-0.04F, 0.085F, -0.15F))
                .texOffs(398, 224).addBox(-6.0F, -1.085F, -6.2048F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F, 0.215F, 0.1632F))
                .texOffs(136, 239).addBox(-6.0F, 0.165F, -6.2048F, 6.0F, 1.0F, 14.0F, new CubeDeformation(-0.04F, 0.085F, 0.0132F))
                .texOffs(0, 240).addBox(-12.0F, -1.085F, -5.6793F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F, 0.215F, -0.0153F))
                .texOffs(36, 240).addBox(-12.0F, 0.165F, -5.6793F, 6.0F, 1.0F, 12.0F, new CubeDeformation(-0.04F, 0.085F, -0.1653F))
                .texOffs(0, 253).addBox(-18.0F, -1.085F, -4.9926F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F, 0.215F, -0.0326F))
                .texOffs(32, 253).addBox(-18.0F, 0.165F, -4.9926F, 6.0F, 1.0F, 10.0F, new CubeDeformation(-0.04F, 0.085F, -0.1826F))
                .texOffs(164, 254).addBox(-24.0F, -1.085F, -4.2253F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F, 0.215F, 0.0307F))
                .texOffs(234, 262).addBox(-24.0F, 0.165F, -4.2253F, 6.0F, 1.0F, 8.0F, new CubeDeformation(-0.04F, 0.085F, -0.1193F))
                .texOffs(0, 264).addBox(-30.0F, -1.085F, -3.4052F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.215F, 0.1468F))
                .texOffs(24, 264).addBox(-30.0F, 0.165F, -3.4052F, 6.0F, 1.0F, 6.0F, new CubeDeformation(-0.04F, 0.085F, -0.0032F)),
                PartPose.offsetAndRotation(-13.0447F, 8.3488F, -19.2F, 0.0F, 0.5F, -0.45F));
        return LayerDefinition.create(mesh, 512, 512);
    }
}
