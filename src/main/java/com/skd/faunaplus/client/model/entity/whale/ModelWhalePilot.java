/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.whale;

import com.skd.faunaplus.entity.EntityWhale;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelWhalePilot<T extends EntityWhale> extends ModelWhaleBase<T> {

    private static final Style STYLE = new Style(1F, 4F, Idle.ROLL, Hit.BITE, 0.32F);

    public ModelWhalePilot(ModelPart root) {
        super(root, STYLE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(192, 0).addBox(-5.0F, -11.9151F, -26.185F, 10.0F, 24.0F, 5.0F, new CubeDeformation(0.2309F, -0.1801F, -0.015F))
                .texOffs(400, 27).addBox(-8.5F, -9.9151F, -26.185F, 17.0F, 20.0F, 5.0F, new CubeDeformation(-0.1305F, -0.0713F, 0.065F))
                .texOffs(40, 73).addBox(-10.5F, -6.4151F, -26.185F, 21.0F, 13.0F, 5.0F, new CubeDeformation(-0.0382F, -0.1173F, 0.025F))
                .texOffs(128, 0).addBox(-5.5F, -12.3032F, -21.355F, 11.0F, 25.0F, 5.0F, new CubeDeformation(-0.0438F, -0.0821F, -0.015F))
                .texOffs(356, 27).addBox(-8.5F, -10.3032F, -21.355F, 17.0F, 21.0F, 5.0F, new CubeDeformation(0.23F, -0.0689F, 0.065F))
                .texOffs(310, 72).addBox(-11.0F, -6.3032F, -21.355F, 22.0F, 13.0F, 5.0F, new CubeDeformation(-0.0875F, 0.2057F, 0.025F))
                .texOffs(0, 0).addBox(-5.5F, -12.9005F, -16.525F, 11.0F, 26.0F, 5.0F, new CubeDeformation(0.0855F, -0.184F, -0.015F))
                .texOffs(282, 0).addBox(-9.0F, -10.9005F, -16.525F, 18.0F, 22.0F, 5.0F, new CubeDeformation(0.0008F, -0.2409F, 0.065F))
                .texOffs(198, 53).addBox(-11.5F, -6.8605F, -16.525F, 23.0F, 14.0F, 5.0F, new CubeDeformation(-0.249F, -0.0578F, 0.025F))
                .texOffs(32, 0).addBox(-5.5F, -12.9412F, -11.695F, 11.0F, 26.0F, 5.0F, new CubeDeformation(0.118F, -0.0988F, -0.015F))
                .texOffs(328, 0).addBox(-9.0F, -10.9412F, -11.695F, 18.0F, 22.0F, 5.0F, new CubeDeformation(0.1168F, -0.1694F, 0.065F))
                .texOffs(310, 53).addBox(-11.5F, -6.9812F, -11.695F, 23.0F, 14.0F, 5.0F, new CubeDeformation(-0.104F, -0.0517F, 0.025F))
                .texOffs(64, 0).addBox(-5.5F, -12.9525F, -6.865F, 11.0F, 26.0F, 5.0F, new CubeDeformation(0.1634F, -0.0475F, -0.015F))
                .texOffs(374, 0).addBox(-9.0F, -10.9525F, -6.865F, 18.0F, 22.0F, 5.0F, new CubeDeformation(0.1894F, -0.1263F, 0.065F))
                .texOffs(114, 54).addBox(-11.5F, -6.9725F, -6.865F, 23.0F, 14.0F, 5.0F, new CubeDeformation(-0.0132F, -0.004F, 0.025F)),
                PartPose.offset(0.0F, 11.0F, -4.7F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 107).addBox(-3.0F, -7.5664F, -21.875F, 6.0F, 10.0F, 1.0F, new CubeDeformation(0.1194F, -0.2302F, 0.095F))
                .texOffs(250, 115).addBox(-5.0F, -6.5664F, -21.875F, 10.0F, 8.0F, 1.0F, new CubeDeformation(-0.009F, 0.0066F, 0.175F))
                .texOffs(434, 124).addBox(-6.0F, -5.0664F, -21.875F, 12.0F, 5.0F, 1.0F, new CubeDeformation(0.2387F, 0.0757F, 0.135F))
                .texOffs(414, 117).addBox(-7.0F, 2.8112F, -20.5938F, 14.0F, 1.0F, 6.0F, new CubeDeformation(0.1004F, -0.36F, -0.1338F))
                .texOffs(170, 53).addBox(-4.0F, -11.0017F, -21.0938F, 8.0F, 14.0F, 6.0F, new CubeDeformation(0.2449F, 0.013F, -0.1738F))
                .texOffs(0, 55).addBox(-7.0F, -9.8679F, -21.0938F, 14.0F, 13.0F, 6.0F, new CubeDeformation(-0.2082F, -0.0009F, -0.1338F))
                .texOffs(374, 90).addBox(-8.5F, -7.7319F, -21.0938F, 17.0F, 11.0F, 6.0F, new CubeDeformation(-0.0102F, -0.0168F, -0.0938F))
                .texOffs(326, 117).addBox(-8.0F, 2.815F, -15.0813F, 16.0F, 1.0F, 6.0F, new CubeDeformation(0.1577F, -0.3F, -0.1337F))
                .texOffs(78, 31).addBox(-5.0F, -12.6771F, -15.5813F, 10.0F, 16.0F, 6.0F, new CubeDeformation(-0.214F, -0.2479F, -0.1737F))
                .texOffs(40, 53).addBox(-7.5F, -10.9874F, -15.5813F, 15.0F, 14.0F, 6.0F, new CubeDeformation(0.1576F, 0.1824F, -0.1337F))
                .texOffs(92, 73).addBox(-9.5F, -8.7465F, -15.5813F, 19.0F, 12.0F, 6.0F, new CubeDeformation(0.072F, 0.0615F, -0.0937F))
                .texOffs(466, 0).addBox(-5.0F, -12.1356F, -9.8313F, 10.0F, 22.0F, 5.0F, new CubeDeformation(-0.0961F, 0.0251F, 0.0638F))
                .texOffs(192, 29).addBox(-8.0F, -10.6556F, -9.8312F, 16.0F, 19.0F, 5.0F, new CubeDeformation(-0.1538F, -0.2589F, 0.1438F))
                .texOffs(364, 73).addBox(-10.0F, -7.1356F, -9.8313F, 20.0F, 12.0F, 5.0F, new CubeDeformation(-0.1923F, -0.0464F, 0.1038F))
                .texOffs(252, 0).addBox(-5.0F, -11.89F, -4.8437F, 10.0F, 23.0F, 5.0F, new CubeDeformation(0.0339F, -0.0837F, 0.0637F))
                .texOffs(128, 30).addBox(-8.0F, -9.89F, -4.8437F, 16.0F, 19.0F, 5.0F, new CubeDeformation(0.0543F, 0.0897F, 0.1437F))
                .texOffs(276, 90).addBox(-10.0F, -6.39F, -4.8437F, 20.0F, 12.0F, 5.0F, new CubeDeformation(0.0679F, 0.1648F, 0.1037F))
                .texOffs(84, 125).addBox(9.4465F, -1.0F, -8.875F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(134, 125).addBox(-10.4465F, -1.0F, -8.875F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(306, 125).addBox(-1.5F, -12.3886F, -6.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.1F)),
                PartPose.offset(0.0F, 0.0F, -26.25F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(106, 116).addBox(-4.0F, 1.4256F, -11.1188F, 8.0F, 3.0F, 6.0F, new CubeDeformation(-0.0098F, -0.3256F, -0.1738F))
                .texOffs(198, 116).addBox(-6.5F, 1.7605F, -11.1188F, 13.0F, 2.0F, 6.0F, new CubeDeformation(-0.1157F, 0.1292F, -0.1338F))
                .texOffs(154, 116).addBox(-8.0F, 1.5033F, -11.1188F, 16.0F, 2.0F, 6.0F, new CubeDeformation(-0.0196F, -0.0079F, -0.0938F))
                .texOffs(454, 117).addBox(-7.0F, 1.0012F, -10.6188F, 14.0F, 1.0F, 6.0F, new CubeDeformation(0.1404F, -0.31F, -0.0938F))
                .texOffs(90, 125).addBox(6.3254F, 0.2187F, -9.3462F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.025F, 0.1025F, 0.025F))
                .texOffs(314, 125).addBox(-7.3254F, 0.2187F, -9.3462F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.025F, 0.1025F, 0.025F))
                .texOffs(146, 105).addBox(-4.5F, 1.5662F, -5.6063F, 9.0F, 5.0F, 6.0F, new CubeDeformation(-0.0011F, -0.1288F, -0.1737F))
                .texOffs(106, 105).addBox(-7.0F, 1.2669F, -5.6063F, 14.0F, 5.0F, 6.0F, new CubeDeformation(0.1982F, -0.3081F, -0.1337F))
                .texOffs(276, 107).addBox(-9.0F, 1.3732F, -5.6063F, 18.0F, 4.0F, 6.0F, new CubeDeformation(-0.0023F, -0.0818F, -0.0937F))
                .texOffs(370, 117).addBox(-8.0F, 1.005F, -5.1063F, 16.0F, 1.0F, 6.0F, new CubeDeformation(0.1977F, -0.25F, -0.0937F))
                .texOffs(318, 125).addBox(7.3427F, 0.2625F, -3.8338F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.025F, 0.1625F, 0.025F))
                .texOffs(322, 125).addBox(-8.3427F, 0.2625F, -3.8338F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.025F, 0.1625F, 0.025F)),
                PartPose.offset(0.0F, 2.06F, -9.975F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-5.5F, -13.0294F, 0.1438F, 11.0F, 26.0F, 5.0F, new CubeDeformation(0.2135F, -0.0713F, 0.0637F))
                .texOffs(420, 0).addBox(-9.0F, -11.0294F, 0.1438F, 18.0F, 22.0F, 5.0F, new CubeDeformation(0.1415F, -0.1399F, 0.1437F))
                .texOffs(254, 54).addBox(-11.5F, -7.0294F, 0.1438F, 23.0F, 14.0F, 5.0F, new CubeDeformation(-0.0731F, -0.0185F, 0.1037F))
                .texOffs(160, 0).addBox(-5.5F, -12.7227F, 5.1313F, 11.0F, 25.0F, 5.0F, new CubeDeformation(-0.0297F, -0.0448F, 0.0638F))
                .texOffs(310, 27).addBox(-9.0F, -10.7227F, 5.1313F, 18.0F, 21.0F, 5.0F, new CubeDeformation(-0.2476F, -0.0376F, 0.1438F))
                .texOffs(442, 72).addBox(-11.0F, -6.7227F, 5.1313F, 22.0F, 13.0F, 5.0F, new CubeDeformation(-0.0595F, 0.2258F, 0.1038F))
                .texOffs(222, 0).addBox(-5.0F, -12.503F, 10.1188F, 10.0F, 24.0F, 5.0F, new CubeDeformation(0.1097F, -0.2432F, 0.0637F))
                .texOffs(444, 27).addBox(-8.0F, -10.503F, 10.1188F, 16.0F, 20.0F, 5.0F, new CubeDeformation(0.1755F, -0.1243F, 0.1437F))
                .texOffs(142, 73).addBox(-10.0F, -7.003F, 10.1188F, 20.0F, 13.0F, 5.0F, new CubeDeformation(0.2193F, -0.1513F, 0.1037F))
                .texOffs(282, 27).addBox(-4.5F, -11.7907F, 15.1062F, 9.0F, 22.0F, 5.0F, new CubeDeformation(0.222F, 0.0139F, 0.0637F))
                .texOffs(0, 31).addBox(-7.5F, -10.2907F, 15.1062F, 15.0F, 19.0F, 5.0F, new CubeDeformation(0.0552F, -0.2483F, 0.1437F))
                .texOffs(326, 90).addBox(-9.5F, -6.7907F, 15.1062F, 19.0F, 12.0F, 5.0F, new CubeDeformation(-0.056F, -0.0525F, 0.1037F)),
                PartPose.offset(0.0F, 0.0F, -2.1F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(252, 28).addBox(-4.5F, -11.1176F, -0.25F, 9.0F, 20.0F, 5.0F, new CubeDeformation(-0.2379F, 0.1416F, -0.33F))
                .texOffs(40, 31).addBox(-7.0F, -9.6176F, -0.25F, 14.0F, 17.0F, 5.0F, new CubeDeformation(-0.1806F, 0.0189F, -0.25F))
                .texOffs(446, 90).addBox(-8.5F, -6.6176F, -0.25F, 17.0F, 11.0F, 5.0F, new CubeDeformation(0.0242F, -0.0235F, -0.29F))
                .texOffs(486, 27).addBox(-4.0F, -10.9362F, 4.45F, 8.0F, 19.0F, 4.0F, new CubeDeformation(-0.2069F, -0.2415F, 0.17F))
                .texOffs(82, 53).addBox(-6.0F, -9.4362F, 4.45F, 12.0F, 16.0F, 4.0F, new CubeDeformation(0.0689F, -0.2228F, 0.25F))
                .texOffs(58, 91).addBox(-7.5F, -6.4362F, 4.45F, 15.0F, 10.0F, 4.0F, new CubeDeformation(0.0862F, -0.0004F, 0.21F))
                .texOffs(486, 50).addBox(-3.5F, -10.2311F, 8.15F, 7.0F, 17.0F, 5.0F, new CubeDeformation(-0.1707F, -0.1074F, -0.33F))
                .texOffs(366, 53).addBox(-5.5F, -8.7311F, 8.15F, 11.0F, 14.0F, 5.0F, new CubeDeformation(-0.1731F, 0.0498F, -0.25F))
                .texOffs(96, 91).addBox(-6.5F, -6.2311F, 8.15F, 13.0F, 9.0F, 5.0F, new CubeDeformation(0.1586F, 0.032F, -0.29F))
                .texOffs(198, 72).addBox(-3.0F, -9.4875F, 12.85F, 6.0F, 15.0F, 4.0F, new CubeDeformation(-0.1175F, 0.0912F, 0.17F))
                .texOffs(420, 90).addBox(-4.5F, -8.4875F, 12.85F, 9.0F, 13.0F, 4.0F, new CubeDeformation(0.112F, -0.1234F, 0.25F))
                .texOffs(188, 104).addBox(-6.0F, -5.9875F, 12.85F, 12.0F, 8.0F, 4.0F, new CubeDeformation(-0.235F, 0.0992F, 0.21F)),
                PartPose.offset(0.0F, 0.0F, 19.95F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(218, 72).addBox(-2.5F, -9.2328F, -0.25F, 5.0F, 14.0F, 5.0F, new CubeDeformation(-0.0845F, -0.2063F, -0.33F))
                .texOffs(0, 91).addBox(-4.0F, -7.7328F, -0.25F, 8.0F, 11.0F, 5.0F, new CubeDeformation(-0.1351F, 0.2067F, -0.25F))
                .texOffs(220, 104).addBox(-5.0F, -5.7328F, -0.25F, 10.0F, 7.0F, 5.0F, new CubeDeformation(-0.1689F, 0.1686F, -0.29F))
                .texOffs(496, 72).addBox(-2.0F, -8.4368F, 4.45F, 4.0F, 12.0F, 4.0F, new CubeDeformation(-0.0142F, 0.0167F, 0.17F))
                .texOffs(132, 91).addBox(-3.0F, -7.4368F, 4.45F, 6.0F, 10.0F, 4.0F, new CubeDeformation(0.1772F, 0.054F, 0.25F))
                .texOffs(324, 107).addBox(-4.0F, -5.4368F, 4.45F, 8.0F, 6.0F, 4.0F, new CubeDeformation(-0.0285F, 0.249F, 0.21F))
                .texOffs(496, 88).addBox(-1.5F, -8.0659F, 8.15F, 3.0F, 11.0F, 5.0F, new CubeDeformation(0.153F, -0.2195F, -0.33F))
                .texOffs(152, 91).addBox(-2.5F, -7.0659F, 8.15F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.1448F, -0.0644F, -0.25F))
                .texOffs(470, 106).addBox(-3.5F, -5.5659F, 8.15F, 7.0F, 6.0F, 5.0F, new CubeDeformation(-0.194F, -0.1485F, -0.29F)),
                PartPose.offset(0.0F, 0.0F, 16.8F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(172, 91).addBox(-1.5F, -7.1043F, 0.0125F, 3.0F, 9.0F, 5.0F, new CubeDeformation(-0.1055F, 0.0378F, -0.0675F))
                .texOffs(216, 91).addBox(-2.0F, -6.6043F, 0.0125F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.2312F, -0.1883F, 0.0125F))
                .texOffs(414, 107).addBox(-3.0F, -5.1043F, 0.0125F, 6.0F, 5.0F, 5.0F, new CubeDeformation(-0.2111F, -0.0496F, -0.0275F))
                .texOffs(234, 91).addBox(-1.0F, -6.5968F, 4.5875F, 2.0F, 8.0F, 5.0F, new CubeDeformation(0.1585F, -0.2325F, -0.2175F))
                .texOffs(494, 104).addBox(-2.0F, -5.5968F, 4.5875F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.1465F, 0.1647F, -0.1375F))
                .texOffs(134, 116).addBox(-2.5F, -4.5968F, 4.5875F, 5.0F, 4.0F, 5.0F, new CubeDeformation(-0.1831F, 0.0344F, -0.1775F)),
                PartPose.offset(0.0F, 0.0F, 12.6F));
        PartDefinition flukes = tail3.addOrReplaceChild("flukes", CubeListBuilder.create()
                .texOffs(494, 115).addBox(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.156F, 0.12F, 0.0F)),
                PartPose.offset(0.0F, -2.6F, 8.85F));
        flukes.addOrReplaceChild("lFluke", CubeListBuilder.create()
                .texOffs(58, 105).addBox(-2.05F, -1.0F, -4.2F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.05F, -0.18F, 0.0F))
                .texOffs(250, 91).addBox(-0.1167F, -1.0F, -4.1003F, 3.0F, 2.0F, 10.0F, new CubeDeformation(-0.1167F, -0.1F, -0.1503F))
                .texOffs(26, 106).addBox(2.65F, -1.0F, -3.5768F, 3.0F, 2.0F, 9.0F, new CubeDeformation(-0.1167F, -0.18F, -0.1268F))
                .texOffs(370, 107).addBox(5.4167F, -1.0F, -3.1676F, 3.0F, 2.0F, 8.0F, new CubeDeformation(-0.1167F, -0.1F, -0.2176F))
                .texOffs(272, 117).addBox(8.1833F, -1.0F, -2.3357F, 3.0F, 2.0F, 6.0F, new CubeDeformation(-0.1167F, -0.1F, 0.1143F))
                .texOffs(386, 124).addBox(10.95F, -1.0F, -2.0643F, 3.0F, 2.0F, 5.0F, new CubeDeformation(-0.1167F, -0.1F, -0.1143F))
                .texOffs(94, 117).addBox(13.7167F, -1.0F, -1.3436F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.1167F, -0.1F, 0.1064F)),
                PartPose.offsetAndRotation(0.6F, 0.0F, 2.0F, 0.0F, -0.52F, 0.0F));
        flukes.addOrReplaceChild("rFluke", CubeListBuilder.create()
                .texOffs(82, 105).addBox(0.05F, -1.0F, -4.2F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.05F, -0.22F, 0.0F))
                .texOffs(250, 103).addBox(-2.8833F, -1.0F, -4.1003F, 3.0F, 2.0F, 10.0F, new CubeDeformation(-0.1167F, -0.14F, -0.1503F))
                .texOffs(446, 106).addBox(-5.65F, -1.0F, -3.5768F, 3.0F, 2.0F, 9.0F, new CubeDeformation(-0.1167F, -0.14F, -0.1268F))
                .texOffs(392, 107).addBox(-8.4167F, -1.0F, -3.1676F, 3.0F, 2.0F, 8.0F, new CubeDeformation(-0.1167F, -0.22F, -0.2176F))
                .texOffs(308, 117).addBox(-11.1833F, -1.0F, -2.3357F, 3.0F, 2.0F, 6.0F, new CubeDeformation(-0.1167F, -0.1F, 0.1143F))
                .texOffs(418, 124).addBox(-13.95F, -1.0F, -2.0643F, 3.0F, 2.0F, 5.0F, new CubeDeformation(-0.1167F, -0.1F, -0.1143F))
                .texOffs(94, 122).addBox(-16.7167F, -1.0F, -1.3436F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.1167F, -0.1F, 0.1064F)),
                PartPose.offsetAndRotation(-0.6F, 0.0F, 2.0F, 0.0F, 0.52F, 0.0F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(400, 52).addBox(-1.0F, -0.25F, -7.98F, 2.0F, 2.0F, 19.0F, new CubeDeformation(0.0F, -0.25F, 0.0F))
                .texOffs(442, 52).addBox(-1.0F, -1.1143F, -7.1095F, 2.0F, 1.0F, 19.0F, new CubeDeformation(0.0F, 0.1143F, -0.2152F))
                .texOffs(238, 73).addBox(-1.0F, -2.3429F, -4.6205F, 2.0F, 1.0F, 17.0F, new CubeDeformation(0.0F, 0.1143F, 0.1023F))
                .texOffs(0, 74).addBox(-1.0F, -3.5714F, -2.7953F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F, 0.1143F, -0.2439F))
                .texOffs(26, 91).addBox(-1.0F, -4.8F, -0.5807F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F, 0.1143F, -0.2007F))
                .texOffs(188, 91).addBox(-1.0F, -6.0286F, 1.5471F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F, 0.1143F, -0.2443F))
                .texOffs(348, 107).addBox(-1.0F, -7.2571F, 4.1025F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F, 0.1143F, 0.1397F))
                .texOffs(58, 117).addBox(-1.0F, -8.4857F, 6.0951F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F, 0.1143F, -0.0392F)),
                PartPose.offsetAndRotation(0.0F, -12.5987F, -15.75F, -0.04F, 0.0F, 0.0F));
        PartDefinition lFlipper = body.addOrReplaceChild("lFlipper", CubeListBuilder.create()
                .texOffs(76, 117).addBox(-1.725F, -0.8825F, -2.972F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.225F, -0.0725F, -0.2F))
                .texOffs(254, 124).addBox(-1.725F, -0.0825F, -2.452F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.265F, -0.1575F, 0.13F))
                .texOffs(14, 117).addBox(0.025F, -0.8825F, -2.8648F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.025F, -0.0325F, -0.2138F))
                .texOffs(154, 124).addBox(0.025F, -0.0825F, -2.3648F, 4.0F, 1.0F, 6.0F, new CubeDeformation(-0.015F, -0.1175F, 0.1362F))
                .texOffs(174, 124).addBox(4.025F, -0.8825F, -2.2893F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.025F, -0.0725F, 0.1197F))
                .texOffs(194, 124).addBox(4.025F, -0.0825F, -2.2893F, 4.0F, 1.0F, 6.0F, new CubeDeformation(-0.015F, -0.1575F, -0.0303F))
                .texOffs(214, 124).addBox(8.025F, -0.8825F, -2.3519F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.025F, -0.1125F, -0.1849F))
                .texOffs(460, 124).addBox(8.025F, -0.0825F, -1.8519F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.015F, -0.1575F, 0.1651F)),
                PartPose.offsetAndRotation(8.5565F, 7.3511F, -24.15F, 0.0F, -0.42F, 0.6F));
        lFlipper.addOrReplaceChild("lFlipperTip", CubeListBuilder.create()
                .texOffs(478, 124).addBox(0.025F, -0.8825F, -2.0508F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.025F, -0.1525F, -0.1258F))
                .texOffs(496, 124).addBox(0.025F, -0.0825F, -1.5508F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.015F, -0.1975F, 0.2242F))
                .texOffs(36, 125).addBox(4.025F, -0.8825F, -1.8751F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.025F, -0.1925F, -0.1921F))
                .texOffs(106, 125).addBox(4.025F, -0.0825F, -1.3751F, 4.0F, 1.0F, 3.0F, new CubeDeformation(-0.015F, -0.1575F, 0.1579F))
                .texOffs(140, 125).addBox(8.025F, -0.8825F, -1.2954F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.025F, -0.2325F, 0.1456F))
                .texOffs(270, 125).addBox(8.025F, -0.0825F, -1.2954F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.015F, -0.1575F, -0.0044F)),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, -0.6F, 0.0F));
        PartDefinition rFlipper = body.addOrReplaceChild("rFlipper", CubeListBuilder.create()
                .texOffs(290, 117).addBox(-0.225F, -0.8825F, -2.972F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.225F, -0.0725F, -0.2F))
                .texOffs(402, 124).addBox(-0.225F, -0.0825F, -2.452F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.265F, -0.1575F, 0.13F))
                .texOffs(36, 117).addBox(-3.975F, -0.8825F, -2.8648F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.025F, -0.0325F, -0.2138F))
                .texOffs(234, 124).addBox(-3.975F, -0.0825F, -2.3648F, 4.0F, 1.0F, 6.0F, new CubeDeformation(-0.015F, -0.1175F, 0.1362F))
                .texOffs(326, 124).addBox(-7.975F, -0.8825F, -2.2893F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.025F, -0.0725F, 0.1197F))
                .texOffs(346, 124).addBox(-7.975F, -0.0825F, -2.2893F, 4.0F, 1.0F, 6.0F, new CubeDeformation(-0.015F, -0.1575F, -0.0303F))
                .texOffs(366, 124).addBox(-11.975F, -0.8825F, -2.3519F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.025F, -0.1125F, -0.1849F))
                .texOffs(0, 125).addBox(-11.975F, -0.0825F, -1.8519F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.015F, -0.1575F, 0.1651F)),
                PartPose.offsetAndRotation(-8.5565F, 7.3511F, -24.15F, 0.0F, 0.42F, -0.6F));
        rFlipper.addOrReplaceChild("rFlipperTip", CubeListBuilder.create()
                .texOffs(18, 125).addBox(-3.975F, -0.8825F, -2.0508F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.025F, -0.1525F, -0.1258F))
                .texOffs(52, 125).addBox(-3.975F, -0.0825F, -1.5508F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.015F, -0.1975F, 0.2242F))
                .texOffs(68, 125).addBox(-7.975F, -0.8825F, -1.8751F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.025F, -0.1925F, -0.1921F))
                .texOffs(120, 125).addBox(-7.975F, -0.0825F, -1.3751F, 4.0F, 1.0F, 3.0F, new CubeDeformation(-0.015F, -0.1575F, 0.1579F))
                .texOffs(282, 125).addBox(-11.975F, -0.8825F, -1.2954F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.025F, -0.2325F, 0.1456F))
                .texOffs(294, 125).addBox(-11.975F, -0.0825F, -1.2954F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.015F, -0.1575F, -0.0044F)),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.6F, 0.0F));
        return LayerDefinition.create(mesh, 512, 256);
    }
}
