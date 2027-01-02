/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.whale;

import com.skd.faunaplus.entity.EntityWhale;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelWhaleNorthernBottlenose<T extends EntityWhale> extends ModelWhaleBase<T> {

    private static final Style STYLE = new Style(0.8F, 5F, Idle.DIVE, Hit.RAM, 0.04F);

    public ModelWhaleNorthernBottlenose(ModelPart root) {
        super(root, STYLE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(328, 33).addBox(-6.5F, -12.4419F, -35.584F, 13.0F, 26.0F, 7.0F, new CubeDeformation(-0.1708F, 0.0153F, -0.164F))
                .texOffs(0, 38).addBox(-10.0F, -10.4419F, -35.584F, 20.0F, 22.0F, 7.0F, new CubeDeformation(0.1266F, -0.0671F, -0.084F))
                .texOffs(24, 115).addBox(-12.5F, -6.4419F, -35.584F, 25.0F, 14.0F, 7.0F, new CubeDeformation(0.1583F, 0.0283F, -0.124F))
                .texOffs(250, 0).addBox(-6.5F, -13.3276F, -29.052F, 13.0F, 28.0F, 7.0F, new CubeDeformation(0.1875F, -0.0301F, -0.164F))
                .texOffs(140, 37).addBox(-10.5F, -10.8276F, -29.052F, 21.0F, 23.0F, 7.0F, new CubeDeformation(0.2F, 0.2348F, -0.084F))
                .texOffs(294, 95).addBox(-13.5F, -6.8276F, -29.052F, 27.0F, 15.0F, 7.0F, new CubeDeformation(-0.125F, 0.0438F, -0.124F))
                .texOffs(84, 0).addBox(-7.0F, -14.4989F, -22.52F, 14.0F, 30.0F, 7.0F, new CubeDeformation(-0.0231F, -0.147F, -0.164F))
                .texOffs(250, 35).addBox(-11.0F, -11.9789F, -22.52F, 22.0F, 25.0F, 7.0F, new CubeDeformation(0.163F, -0.0099F, -0.084F))
                .texOffs(184, 91).addBox(-14.0F, -7.4589F, -22.52F, 28.0F, 16.0F, 7.0F, new CubeDeformation(-0.0462F, 0.0422F, -0.124F))
                .texOffs(126, 0).addBox(-7.0F, -14.7451F, -15.988F, 14.0F, 30.0F, 7.0F, new CubeDeformation(0.1171F, 0.1649F, -0.164F))
                .texOffs(328, 0).addBox(-11.5F, -12.7051F, -15.988F, 23.0F, 26.0F, 7.0F, new CubeDeformation(-0.1126F, -0.2279F, -0.084F))
                .texOffs(48, 92).addBox(-14.0F, -7.7051F, -15.988F, 28.0F, 16.0F, 7.0F, new CubeDeformation(0.2342F, 0.2107F, -0.124F))
                .texOffs(0, 0).addBox(-7.0F, -15.4391F, -9.456F, 14.0F, 31.0F, 7.0F, new CubeDeformation(0.2144F, -0.1021F, -0.164F))
                .texOffs(388, 0).addBox(-11.5F, -12.9591F, -9.456F, 23.0F, 26.0F, 7.0F, new CubeDeformation(0.043F, -0.089F, -0.084F))
                .texOffs(184, 67).addBox(-14.5F, -8.4191F, -9.456F, 29.0F, 17.0F, 7.0F, new CubeDeformation(-0.0712F, -0.1743F, -0.124F)),
                PartPose.offset(0.0F, 8.5F, -7.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(150, 166).addBox(-2.5F, 4.8992F, -29.12F, 5.0F, 1.0F, 7.0F, new CubeDeformation(-0.0018F, -0.3F, 0.16F))
                .texOffs(286, 165).addBox(-2.0F, 2.5471F, -29.62F, 4.0F, 3.0F, 7.0F, new CubeDeformation(-0.2244F, -0.2279F, 0.12F))
                .texOffs(0, 166).addBox(-3.0F, 3.172F, -29.62F, 6.0F, 2.0F, 7.0F, new CubeDeformation(-0.159F, 0.1871F, 0.16F))
                .texOffs(450, 165).addBox(-3.5F, 3.3888F, -29.62F, 7.0F, 2.0F, 7.0F, new CubeDeformation(0.0513F, 0.0103F, 0.2F))
                .texOffs(106, 166).addBox(-7.5F, 4.7312F, -22.02F, 15.0F, 1.0F, 7.0F, new CubeDeformation(-0.1086F, -0.3F, 0.16F))
                .texOffs(374, 116).addBox(-4.5F, -7.8766F, -22.52F, 9.0F, 13.0F, 7.0F, new CubeDeformation(-0.1216F, 0.0278F, 0.12F))
                .texOffs(464, 117).addBox(-7.0F, -6.8312F, -22.52F, 14.0F, 12.0F, 7.0F, new CubeDeformation(0.0055F, 0.0224F, 0.16F))
                .texOffs(84, 136).addBox(-9.0F, -4.826F, -22.52F, 18.0F, 10.0F, 7.0F, new CubeDeformation(-0.2432F, 0.0572F, 0.2F))
                .texOffs(408, 33).addBox(-5.5F, -12.9278F, -15.565F, 11.0F, 25.0F, 8.0F, new CubeDeformation(0.0507F, -0.2178F, -0.025F))
                .texOffs(362, 66).addBox(-9.0F, -10.9278F, -15.565F, 18.0F, 21.0F, 8.0F, new CubeDeformation(-0.1189F, -0.183F, 0.055F))
                .texOffs(314, 117).addBox(-11.0F, -6.9278F, -15.565F, 22.0F, 13.0F, 8.0F, new CubeDeformation(0.1013F, 0.1324F, 0.015F))
                .texOffs(368, 33).addBox(-6.0F, -12.4285F, -7.755F, 12.0F, 25.0F, 8.0F, new CubeDeformation(-0.0294F, 0.1834F, -0.025F))
                .texOffs(446, 65).addBox(-9.5F, -10.4285F, -7.755F, 19.0F, 21.0F, 8.0F, new CubeDeformation(0.0529F, 0.154F, 0.055F))
                .texOffs(186, 114).addBox(-12.0F, -6.9285F, -7.755F, 24.0F, 14.0F, 8.0F, new CubeDeformation(-0.0588F, -0.151F, 0.015F))
                .texOffs(506, 165).addBox(10.8761F, 2.72F, -11.65F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F, -0.05F, -0.05F))
                .texOffs(506, 169).addBox(-11.8761F, 2.72F, -11.65F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F, -0.05F, -0.05F))
                .texOffs(504, 174).addBox(-1.5F, -13.0739F, -6.19F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.25F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, -35.5F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(328, 165).addBox(-1.5F, 0.4169F, -14.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.1691F, -0.1123F, 0.12F))
                .texOffs(60, 165).addBox(-2.5F, 0.2826F, -14.0F, 5.0F, 3.0F, 7.0F, new CubeDeformation(0.1706F, -0.2065F, 0.16F))
                .texOffs(478, 165).addBox(-3.5F, 0.5485F, -14.0F, 7.0F, 2.0F, 7.0F, new CubeDeformation(-0.1618F, 0.0993F, 0.2F))
                .texOffs(212, 166).addBox(-2.5F, -0.0008F, -13.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0382F, -0.25F, 0.2F))
                .texOffs(188, 153).addBox(-4.0F, 0.1058F, -6.9F, 8.0F, 5.0F, 7.0F, new CubeDeformation(0.1157F, -0.2554F, 0.12F))
                .texOffs(246, 165).addBox(-6.5F, 0.4031F, -6.9F, 13.0F, 4.0F, 7.0F, new CubeDeformation(0.0851F, 0.0818F, 0.16F))
                .texOffs(246, 154).addBox(-8.0F, 0.0404F, -6.9F, 16.0F, 4.0F, 7.0F, new CubeDeformation(0.2314F, -0.2409F, 0.2F))
                .texOffs(348, 166).addBox(-7.5F, -0.1688F, -6.4F, 15.0F, 1.0F, 7.0F, new CubeDeformation(-0.0686F, -0.25F, 0.2F)),
                PartPose.offset(0.0F, 5.15F, -15.62F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-7.0F, -15.5045F, 0.0225F, 14.0F, 31.0F, 7.0F, new CubeDeformation(0.2488F, -0.0025F, -0.0575F))
                .texOffs(448, 0).addBox(-11.5F, -13.0045F, 0.0225F, 23.0F, 26.0F, 7.0F, new CubeDeformation(0.098F, 0.0179F, 0.0225F))
                .texOffs(48, 68).addBox(-14.5F, -8.5045F, 0.0225F, 29.0F, 17.0F, 7.0F, new CubeDeformation(-0.0024F, -0.1314F, -0.0175F))
                .texOffs(168, 0).addBox(-7.0F, -15.2179F, 6.7675F, 14.0F, 30.0F, 7.0F, new CubeDeformation(0.0538F, 0.1073F, -0.0575F))
                .texOffs(446, 33).addBox(-11.5F, -12.7179F, 6.7675F, 23.0F, 25.0F, 7.0F, new CubeDeformation(-0.2139F, 0.1902F, 0.0225F))
                .texOffs(414, 94).addBox(-14.0F, -8.1979F, 6.7675F, 28.0F, 16.0F, 7.0F, new CubeDeformation(0.1076F, 0.138F, -0.0175F))
                .texOffs(210, 0).addBox(-6.5F, -15.1468F, 13.5125F, 13.0F, 29.0F, 7.0F, new CubeDeformation(0.1412F, -0.2134F, -0.0575F))
                .texOffs(84, 37).addBox(-10.5F, -12.6468F, 13.5125F, 21.0F, 24.0F, 7.0F, new CubeDeformation(0.1259F, 0.0007F, 0.0225F))
                .texOffs(118, 114).addBox(-13.5F, -8.1068F, 13.5125F, 27.0F, 15.0F, 7.0F, new CubeDeformation(-0.2176F, 0.1747F, -0.0175F))
                .texOffs(290, 0).addBox(-6.0F, -14.5827F, 20.2575F, 12.0F, 27.0F, 7.0F, new CubeDeformation(0.1741F, -0.1351F, -0.0575F))
                .texOffs(308, 66).addBox(-10.0F, -12.0827F, 20.2575F, 20.0F, 22.0F, 7.0F, new CubeDeformation(-0.1214F, 0.2265F, 0.0225F))
                .texOffs(250, 117).addBox(-12.5F, -8.0427F, 20.2575F, 25.0F, 14.0F, 7.0F, new CubeDeformation(-0.1517F, 0.177F, -0.0175F)),
                PartPose.offset(0.0F, 0.0F, -2.84F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(210, 36).addBox(-5.5F, -13.9521F, -0.01F, 11.0F, 25.0F, 6.0F, new CubeDeformation(0.16F, -0.1773F, -0.09F))
                .texOffs(0, 67).addBox(-9.0F, -11.9521F, -0.01F, 18.0F, 21.0F, 6.0F, new CubeDeformation(0.056F, -0.1489F, -0.01F))
                .texOffs(406, 117).addBox(-11.5F, -7.9521F, -0.01F, 23.0F, 13.0F, 6.0F, new CubeDeformation(-0.18F, 0.1543F, -0.05F))
                .texOffs(414, 66).addBox(-5.0F, -12.7842F, 5.67F, 10.0F, 22.0F, 6.0F, new CubeDeformation(0.0968F, 0.1786F, -0.09F))
                .texOffs(140, 67).addBox(-8.0F, -11.2842F, 5.67F, 16.0F, 19.0F, 6.0F, new CubeDeformation(0.1549F, -0.11F, -0.01F))
                .texOffs(32, 136).addBox(-10.0F, -7.7842F, 5.67F, 20.0F, 12.0F, 6.0F, new CubeDeformation(0.1936F, 0.0364F, -0.05F))
                .texOffs(54, 38).addBox(-4.5F, -12.0896F, 11.35F, 9.0F, 20.0F, 6.0F, new CubeDeformation(-0.0004F, 0.0056F, -0.09F))
                .texOffs(254, 91).addBox(-7.0F, -10.5896F, 11.35F, 14.0F, 17.0F, 6.0F, new CubeDeformation(0.1994F, -0.0953F, -0.01F))
                .texOffs(134, 136).addBox(-9.0F, -7.5896F, 11.35F, 18.0F, 11.0F, 6.0F, new CubeDeformation(-0.0007F, -0.097F, -0.05F))
                .texOffs(256, 67).addBox(-4.0F, -11.352F, 17.03F, 8.0F, 18.0F, 6.0F, new CubeDeformation(-0.1062F, -0.0834F, -0.09F))
                .texOffs(374, 95).addBox(-6.0F, -9.852F, 17.03F, 12.0F, 15.0F, 6.0F, new CubeDeformation(0.2301F, -0.01F, -0.01F))
                .texOffs(374, 136).addBox(-8.0F, -7.352F, 17.03F, 16.0F, 10.0F, 6.0F, new CubeDeformation(-0.2124F, -0.185F, -0.05F)),
                PartPose.offset(0.0F, 0.0F, 26.98F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 94).addBox(-3.0F, -10.5809F, -0.01F, 6.0F, 16.0F, 6.0F, new CubeDeformation(0.2023F, -0.1825F, -0.09F))
                .texOffs(0, 136).addBox(-5.0F, -9.0809F, -0.01F, 10.0F, 13.0F, 6.0F, new CubeDeformation(0.1237F, 0.0667F, -0.01F))
                .texOffs(348, 152).addBox(-6.5F, -6.5809F, -0.01F, 13.0F, 8.0F, 6.0F, new CubeDeformation(-0.0954F, 0.2215F, -0.05F))
                .texOffs(484, 94).addBox(-2.5F, -9.7891F, 5.67F, 5.0F, 14.0F, 6.0F, new CubeDeformation(0.048F, -0.2602F, -0.09F))
                .texOffs(182, 136).addBox(-4.0F, -8.2691F, 5.67F, 8.0F, 11.0F, 6.0F, new CubeDeformation(0.0768F, 0.1782F, -0.01F))
                .texOffs(450, 152).addBox(-5.0F, -6.2691F, 5.67F, 10.0F, 7.0F, 6.0F, new CubeDeformation(0.056F, 0.1503F, -0.05F))
                .texOffs(88, 115).addBox(-2.0F, -8.9453F, 11.35F, 4.0F, 12.0F, 6.0F, new CubeDeformation(0.0802F, -0.2128F, -0.09F))
                .texOffs(296, 138).addBox(-3.5F, -7.9053F, 11.35F, 7.0F, 10.0F, 6.0F, new CubeDeformation(-0.1717F, -0.1052F, -0.01F))
                .texOffs(32, 154).addBox(-4.0F, -5.9053F, 11.35F, 8.0F, 6.0F, 6.0F, new CubeDeformation(0.1604F, 0.1467F, -0.05F)),
                PartPose.offset(0.0F, 0.0F, 22.72F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(210, 136).addBox(-2.0F, -8.0141F, -0.155F, 4.0F, 10.0F, 7.0F, new CubeDeformation(-0.2497F, -0.0397F, -0.235F))
                .texOffs(322, 138).addBox(-3.0F, -6.9941F, -0.155F, 6.0F, 8.0F, 7.0F, new CubeDeformation(-0.1995F, 0.1834F, -0.155F))
                .texOffs(218, 154).addBox(-3.5F, -5.4941F, -0.155F, 7.0F, 5.0F, 7.0F, new CubeDeformation(0.0006F, 0.1893F, -0.195F))
                .texOffs(490, 136).addBox(-1.5F, -7.0622F, 6.585F, 3.0F, 8.0F, 6.0F, new CubeDeformation(-0.041F, 0.1461F, 0.115F))
                .texOffs(166, 153).addBox(-2.5F, -6.5622F, 6.585F, 5.0F, 7.0F, 6.0F, new CubeDeformation(-0.1655F, -0.0173F, 0.195F))
                .texOffs(188, 165).addBox(-3.0F, -5.0622F, 6.585F, 6.0F, 4.0F, 6.0F, new CubeDeformation(-0.0819F, 0.2389F, 0.155F)),
                PartPose.offset(0.0F, 0.0F, 17.04F));
        PartDefinition flukes = tail3.addOrReplaceChild("flukes", CubeListBuilder.create()
                .texOffs(322, 153).addBox(-2.0F, -2.0F, -0.8F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.088F, -0.02F, 0.2F)),
                PartPose.offset(0.0F, -3.1F, 12.18F));
        flukes.addOrReplaceChild("lFluke", CubeListBuilder.create()
                .texOffs(232, 138).addBox(-2.05F, -1.0F, -5.88F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.05F, 0.02F, 0.0F))
                .texOffs(418, 136).addBox(-0.0833F, -1.0F, -5.7404F, 4.0F, 2.0F, 14.0F, new CubeDeformation(-0.0833F, 0.1F, -0.2104F))
                .texOffs(386, 152).addBox(3.75F, -1.0F, -4.7075F, 4.0F, 2.0F, 12.0F, new CubeDeformation(-0.0833F, 0.02F, 0.1225F))
                .texOffs(482, 152).addBox(7.5833F, -1.0F, -4.3347F, 4.0F, 2.0F, 11.0F, new CubeDeformation(-0.0833F, 0.1F, -0.2047F))
                .texOffs(292, 154).addBox(11.4167F, -1.0F, -3.57F, 4.0F, 2.0F, 9.0F, new CubeDeformation(-0.0833F, 0.1F, -0.14F))
                .texOffs(26, 166).addBox(15.25F, -1.0F, -2.8901F, 4.0F, 2.0F, 7.0F, new CubeDeformation(-0.0833F, 0.1F, -0.1601F))
                .texOffs(488, 174).addBox(19.0833F, -1.0F, -1.781F, 4.0F, 2.0F, 4.0F, new CubeDeformation(-0.0833F, 0.1F, 0.249F)),
                PartPose.offsetAndRotation(0.6F, 0.0F, 2.8F, 0.0F, -0.5F, 0.0F));
        flukes.addOrReplaceChild("rFluke", CubeListBuilder.create()
                .texOffs(264, 138).addBox(0.05F, -1.0F, -5.88F, 2.0F, 2.0F, 14.0F, new CubeDeformation(0.05F, -0.02F, 0.0F))
                .texOffs(454, 136).addBox(-3.9167F, -1.0F, -5.7404F, 4.0F, 2.0F, 14.0F, new CubeDeformation(-0.0833F, 0.06F, -0.2104F))
                .texOffs(418, 152).addBox(-7.75F, -1.0F, -4.7075F, 4.0F, 2.0F, 12.0F, new CubeDeformation(-0.0833F, 0.06F, 0.1225F))
                .texOffs(84, 153).addBox(-11.5833F, -1.0F, -4.3347F, 4.0F, 2.0F, 11.0F, new CubeDeformation(-0.0833F, 0.06F, -0.2047F))
                .texOffs(0, 155).addBox(-15.4167F, -1.0F, -3.57F, 4.0F, 2.0F, 9.0F, new CubeDeformation(-0.0833F, 0.1F, -0.14F))
                .texOffs(84, 166).addBox(-19.25F, -1.0F, -2.8901F, 4.0F, 2.0F, 7.0F, new CubeDeformation(-0.0833F, 0.1F, -0.1601F))
                .texOffs(32, 175).addBox(-23.0833F, -1.0F, -1.781F, 4.0F, 2.0F, 4.0F, new CubeDeformation(-0.0833F, 0.1F, 0.249F)),
                PartPose.offsetAndRotation(-0.6F, 0.0F, 2.8F, 0.0F, 0.5F, 0.0F));
        tail1.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(114, 153).addBox(-1.0F, -0.25F, -4.62F, 2.0F, 2.0F, 11.0F, new CubeDeformation(0.0F, -0.25F, 0.0F))
                .texOffs(140, 153).addBox(-1.0F, -1.9F, -4.571F, 2.0F, 2.0F, 11.0F, new CubeDeformation(0.0F, -0.1F, -0.193F))
                .texOffs(60, 154).addBox(-1.0F, -3.7F, -3.6989F, 2.0F, 2.0F, 9.0F, new CubeDeformation(0.0F, -0.1F, 0.1951F))
                .texOffs(308, 165).addBox(-1.0F, -5.5F, -3.4736F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.1F, -0.0636F))
                .texOffs(230, 174).addBox(-1.0F, -7.3F, -2.8475F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F, -0.1F, 0.0785F))
                .texOffs(48, 166).addBox(-1.0F, -9.1F, -2.2992F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.1F, 0.1428F)),
                PartPose.offsetAndRotation(0.0F, -13.3838F, 5.68F, -0.55F, 0.0F, 0.0F));
        PartDefinition lFlipper = body.addOrReplaceChild("lFlipper", CubeListBuilder.create()
                .texOffs(432, 166).addBox(-1.725F, -0.95F, -2.98F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.225F, 0.01F, -0.04F))
                .texOffs(146, 174).addBox(-1.725F, 0.0F, -2.94F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.265F, -0.09F, -0.19F))
                .texOffs(392, 166).addBox(0.025F, -0.95F, -2.8737F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.025F, 0.05F, -0.0877F))
                .texOffs(412, 166).addBox(0.025F, 0.0F, -2.8737F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.015F, -0.05F, -0.2377F))
                .texOffs(348, 174).addBox(3.025F, -0.95F, -2.3438F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.025F, 0.01F, 0.1342F))
                .texOffs(366, 174).addBox(3.025F, 0.0F, -2.3438F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.015F, -0.09F, -0.0158F))
                .texOffs(384, 174).addBox(6.025F, -0.95F, -2.3807F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.025F, -0.03F, -0.2107F))
                .texOffs(456, 174).addBox(6.025F, 0.0F, -1.8807F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.015F, -0.09F, 0.1393F)),
                PartPose.offsetAndRotation(10.8541F, 8.9468F, -26.98F, 0.0F, -0.75F, 0.6F));
        lFlipper.addOrReplaceChild("lFlipperTip", CubeListBuilder.create()
                .texOffs(472, 174).addBox(1.525F, -0.95F, -1.9627F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.025F, -0.07F, -0.1007F))
                .texOffs(48, 175).addBox(1.525F, 0.0F, -1.4627F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.015F, -0.13F, 0.2493F))
                .texOffs(62, 175).addBox(4.525F, -0.95F, -1.58F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.025F, -0.11F, -0.026F))
                .texOffs(76, 175).addBox(4.525F, 0.0F, -1.58F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.015F, -0.09F, -0.176F)),
                PartPose.offsetAndRotation(7.5F, 0.0F, 0.0F, 0.0F, -0.15F, 0.0F));
        PartDefinition rFlipper = body.addOrReplaceChild("rFlipper", CubeListBuilder.create()
                .texOffs(164, 174).addBox(-0.225F, -0.95F, -2.98F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.225F, 0.01F, -0.04F))
                .texOffs(212, 174).addBox(-0.225F, 0.0F, -2.94F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.265F, -0.09F, -0.19F))
                .texOffs(106, 174).addBox(-2.975F, -0.95F, -2.8737F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.025F, 0.05F, -0.0877F))
                .texOffs(126, 174).addBox(-2.975F, 0.0F, -2.8737F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.015F, -0.05F, -0.2377F))
                .texOffs(402, 174).addBox(-5.975F, -0.95F, -2.3438F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.025F, 0.01F, 0.1342F))
                .texOffs(420, 174).addBox(-5.975F, 0.0F, -2.3438F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.015F, -0.09F, -0.0158F))
                .texOffs(438, 174).addBox(-8.975F, -0.95F, -2.3807F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.025F, -0.03F, -0.2107F))
                .texOffs(0, 175).addBox(-8.975F, 0.0F, -1.8807F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.015F, -0.09F, 0.1393F)),
                PartPose.offsetAndRotation(-10.8541F, 8.9468F, -26.98F, 0.0F, 0.75F, -0.6F));
        rFlipper.addOrReplaceChild("rFlipperTip", CubeListBuilder.create()
                .texOffs(16, 175).addBox(-4.475F, -0.95F, -1.9627F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.025F, -0.07F, -0.1007F))
                .texOffs(90, 175).addBox(-4.475F, 0.0F, -1.4627F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.015F, -0.13F, 0.2493F))
                .texOffs(182, 175).addBox(-7.475F, -0.95F, -1.58F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.025F, -0.11F, -0.026F))
                .texOffs(196, 175).addBox(-7.475F, 0.0F, -1.58F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.015F, -0.09F, -0.176F)),
                PartPose.offsetAndRotation(-7.5F, 0.0F, 0.0F, 0.0F, 0.15F, 0.0F));
        return LayerDefinition.create(mesh, 512, 256);
    }
}
