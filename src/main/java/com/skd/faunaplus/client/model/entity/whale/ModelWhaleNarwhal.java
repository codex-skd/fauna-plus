/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.whale;

import com.skd.faunaplus.entity.EntityWhale;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelWhaleNarwhal<T extends EntityWhale> extends ModelWhaleBase<T> {

    private static final Style STYLE = new Style(1.05F, 4F, Idle.JOUST, Hit.JOUST, 0F);

    public ModelWhaleNarwhal(ModelPart root) {
        super(root, STYLE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(174, 0).addBox(-5.0F, -7.8896F, -19.994F, 10.0F, 16.0F, 4.0F, new CubeDeformation(-0.1856F, -0.2258F, 0.126F))
                .texOffs(22, 38).addBox(-8.0F, -5.3896F, -19.994F, 16.0F, 11.0F, 4.0F, new CubeDeformation(-0.2348F, -0.2135F, 0.166F))
                .texOffs(90, 0).addBox(-5.0F, -8.4175F, -15.962F, 10.0F, 17.0F, 4.0F, new CubeDeformation(0.0961F, -0.1807F, 0.126F))
                .texOffs(202, 38).addBox(-8.0F, -5.4175F, -15.962F, 16.0F, 11.0F, 4.0F, new CubeDeformation(0.2196F, 0.1571F, 0.166F))
                .texOffs(118, 0).addBox(-5.0F, -8.4609F, -11.93F, 10.0F, 17.0F, 4.0F, new CubeDeformation(0.2391F, 0.1078F, 0.126F))
                .texOffs(84, 21).addBox(-8.5F, -5.9609F, -11.93F, 17.0F, 12.0F, 4.0F, new CubeDeformation(-0.0498F, -0.1467F, 0.166F))
                .texOffs(60, 0).addBox(-5.5F, -8.4838F, -7.898F, 11.0F, 17.0F, 4.0F, new CubeDeformation(-0.2049F, 0.2227F, 0.126F))
                .texOffs(126, 21).addBox(-8.5F, -5.9838F, -7.898F, 17.0F, 12.0F, 4.0F, new CubeDeformation(0.0405F, -0.0686F, 0.166F))
                .texOffs(0, 0).addBox(-5.5F, -8.9994F, -3.866F, 11.0F, 18.0F, 4.0F, new CubeDeformation(-0.1725F, -0.2095F, 0.126F))
                .texOffs(0, 22).addBox(-8.5F, -5.9994F, -3.866F, 17.0F, 12.0F, 4.0F, new CubeDeformation(0.0928F, -0.0225F, 0.166F)),
                PartPose.offset(0.0F, 15.2F, -8.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 89).addBox(-4.5F, 0.82F, -17.89F, 9.0F, 1.0F, 6.0F, new CubeDeformation(-0.1441F, -0.3F, 0.05F))
                .texOffs(226, 53).addBox(-3.5F, -5.5555F, -18.39F, 7.0F, 7.0F, 6.0F, new CubeDeformation(-0.0729F, -0.1645F, 0.05F))
                .texOffs(176, 67).addBox(-5.5F, -4.4986F, -18.39F, 11.0F, 6.0F, 6.0F, new CubeDeformation(0.0275F, -0.1814F, 0.09F))
                .texOffs(60, 21).addBox(-4.0F, -6.9724F, -12.35F, 8.0F, 13.0F, 4.0F, new CubeDeformation(0.2197F, 0.215F, 0.21F))
                .texOffs(102, 67).addBox(-7.0F, -4.9924F, -12.35F, 14.0F, 9.0F, 4.0F, new CubeDeformation(-0.1941F, 0.0462F, 0.25F))
                .texOffs(202, 20).addBox(-4.5F, -7.2475F, -8.15F, 9.0F, 14.0F, 4.0F, new CubeDeformation(-0.0762F, 0.1045F, 0.21F))
                .texOffs(190, 53).addBox(-7.0F, -5.2675F, -8.15F, 14.0F, 10.0F, 4.0F, new CubeDeformation(0.1352F, -0.1553F, 0.25F))
                .texOffs(202, 0).addBox(-4.5F, -7.5242F, -4.45F, 9.0F, 15.0F, 5.0F, new CubeDeformation(0.0675F, -0.1322F, -0.29F))
                .texOffs(22, 53).addBox(-7.5F, -5.0242F, -4.45F, 15.0F, 10.0F, 5.0F, new CubeDeformation(-0.1331F, 0.0101F, -0.25F))
                .texOffs(252, 102).addBox(6.4974F, 0.204F, -10.58F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, 0.15F))
                .texOffs(252, 104).addBox(-7.4974F, 0.204F, -10.58F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, 0.15F))
                .texOffs(240, 105).addBox(-1.0F, -7.762F, -6.72F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -20.16F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 80).addBox(-3.0F, 0.2088F, -5.79F, 6.0F, 3.0F, 6.0F, new CubeDeformation(0.2214F, 0.0288F, 0.05F))
                .texOffs(192, 79).addBox(-5.0F, -0.059F, -5.79F, 10.0F, 3.0F, 6.0F, new CubeDeformation(0.1959F, -0.199F, 0.09F))
                .texOffs(78, 89).addBox(-4.5F, -0.31F, -5.29F, 9.0F, 1.0F, 6.0F, new CubeDeformation(-0.1041F, -0.25F, 0.09F)),
                PartPose.offset(0.0F, 1.38F, -12.6F));
        head.addOrReplaceChild("tusk", CubeListBuilder.create()
                .texOffs(240, 95).addBox(-1.0F, -1.0F, -4.7F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.05F, -0.05F, -0.1F))
                .texOffs(198, 102).addBox(-0.5F, -1.0F, -3.53F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.108F, 0.13F, -0.08F))
                .texOffs(228, 102).addBox(-1.0F, -0.5F, -1.73F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.13F, 0.108F, -0.12F))
                .texOffs(0, 96).addBox(-1.0F, -1.0F, -9.3F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.1391F, -0.1391F, -0.1F))
                .texOffs(204, 102).addBox(-0.5F, -1.0F, -8.13F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.051F, 0.0409F, -0.08F))
                .texOffs(236, 102).addBox(-1.0F, -0.5F, -6.29F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0409F, 0.051F, -0.08F))
                .texOffs(14, 96).addBox(-1.0F, -1.0F, -13.9F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.2281F, -0.2281F, -0.1F))
                .texOffs(210, 102).addBox(-0.5F, -1.0F, -12.73F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F, -0.0481F, -0.08F))
                .texOffs(244, 102).addBox(-1.0F, -0.5F, -10.89F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.0481F, -0.006F, -0.08F))
                .texOffs(42, 97).addBox(-0.5F, -0.5F, -18.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.1828F, 0.1828F, -0.1F))
                .texOffs(216, 102).addBox(-0.5F, -1.0F, -17.33F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.063F, -0.1372F, -0.08F))
                .texOffs(0, 103).addBox(-1.0F, -0.5F, -15.49F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1372F, -0.063F, -0.08F))
                .texOffs(28, 102).addBox(-0.5F, -0.5F, -23.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0938F, 0.0938F, -0.1F))
                .texOffs(222, 102).addBox(-0.5F, -1.0F, -21.93F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.12F, -0.2263F, -0.08F))
                .texOffs(8, 103).addBox(-1.0F, -0.5F, -20.09F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2263F, -0.12F, -0.08F))
                .texOffs(54, 102).addBox(-0.5F, -0.5F, -27.7F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0047F, 0.0047F, -0.1F))
                .texOffs(16, 103).addBox(-0.5F, -0.5F, -26.53F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.177F, 0.1847F, -0.08F))
                .texOffs(22, 103).addBox(-0.5F, -0.5F, -24.69F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1847F, -0.177F, -0.08F))
                .texOffs(66, 102).addBox(-0.5F, -0.5F, -32.3F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.0844F, -0.0844F, -0.1F))
                .texOffs(40, 103).addBox(-0.5F, -0.5F, -31.13F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.234F, 0.0956F, -0.08F))
                .texOffs(46, 103).addBox(-0.5F, -0.5F, -29.29F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0956F, -0.234F, -0.08F))
                .texOffs(78, 102).addBox(-0.5F, -0.5F, -36.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1734F, -0.1734F, -0.1F))
                .texOffs(228, 105).addBox(-0.5F, -0.5F, -35.73F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.291F, 0.0066F, -0.08F))
                .texOffs(234, 105).addBox(-0.5F, -0.5F, -33.93F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0066F, -0.291F, -0.12F)),
                PartPose.offsetAndRotation(1.3F, 0.6F, -17.472F, -0.05F, 0.02F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-5.5F, -9.0031F, 0.04F, 11.0F, 18.0F, 4.0F, new CubeDeformation(-0.2328F, -0.262F, 0.0F))
                .texOffs(84, 37).addBox(-8.5F, -6.0031F, 0.04F, 17.0F, 12.0F, 4.0F, new CubeDeformation(0.0599F, -0.0645F, 0.04F))
                .texOffs(146, 0).addBox(-5.0F, -8.6646F, 3.82F, 10.0F, 17.0F, 4.0F, new CubeDeformation(0.137F, -0.0271F, 0.0F))
                .texOffs(126, 37).addBox(-8.5F, -6.1446F, 3.82F, 17.0F, 12.0F, 4.0F, new CubeDeformation(-0.2144F, -0.2584F, 0.04F))
                .texOffs(174, 20).addBox(-5.0F, -8.372F, 7.6F, 10.0F, 16.0F, 4.0F, new CubeDeformation(-0.1299F, 0.0321F, 0.0F))
                .texOffs(62, 53).addBox(-8.0F, -5.872F, 7.6F, 16.0F, 11.0F, 4.0F, new CubeDeformation(-0.1449F, -0.0381F, 0.04F))
                .texOffs(230, 0).addBox(-4.5F, -8.0731F, 11.38F, 9.0F, 15.0F, 4.0F, new CubeDeformation(0.0638F, 0.0395F, 0.0F))
                .texOffs(102, 53).addBox(-7.5F, -5.5731F, 11.38F, 15.0F, 10.0F, 4.0F, new CubeDeformation(-0.1391F, 0.1269F, 0.04F))
                .texOffs(162, 102).addBox(-0.5F, -9.5192F, 5.16F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, 0.12F))
                .texOffs(168, 102).addBox(-0.5F, -9.2897F, 8.52F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, -0.185F, 0.12F))
                .texOffs(174, 102).addBox(-0.5F, -9.0213F, 11.88F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, -0.22F, 0.12F)),
                PartPose.ZERO);
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(230, 19).addBox(-4.0F, -7.7883F, -0.25F, 8.0F, 14.0F, 5.0F, new CubeDeformation(0.088F, -0.2075F, -0.29F))
                .texOffs(140, 55).addBox(-6.5F, -5.2883F, -0.25F, 13.0F, 9.0F, 5.0F, new CubeDeformation(0.0936F, 0.1189F, -0.25F))
                .texOffs(0, 38).addBox(-3.5F, -7.0192F, 4.45F, 7.0F, 12.0F, 4.0F, new CubeDeformation(-0.0075F, -0.1229F, 0.21F))
                .texOffs(226, 66).addBox(-5.5F, -5.0192F, 4.45F, 11.0F, 8.0F, 4.0F, new CubeDeformation(0.1331F, -0.0036F, 0.25F))
                .texOffs(168, 40).addBox(-3.0F, -6.2447F, 8.15F, 6.0F, 10.0F, 5.0F, new CubeDeformation(-0.0728F, 0.0419F, -0.29F))
                .texOffs(0, 68).addBox(-4.5F, -4.7447F, 8.15F, 9.0F, 7.0F, 5.0F, new CubeDeformation(0.2212F, -0.0715F, -0.25F))
                .texOffs(180, 102).addBox(-0.5F, -8.1324F, 0.16F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, 0.245F, 0.08F))
                .texOffs(186, 102).addBox(-0.5F, -7.5893F, 3.48F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, 0.21F, 0.12F))
                .texOffs(192, 102).addBox(-0.5F, -7.004F, 6.84F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, 0.175F, 0.12F)),
                PartPose.offset(0.0F, 0.0F, 15.12F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 54).addBox(-2.5F, -5.5197F, 0.17F, 5.0F, 8.0F, 5.0F, new CubeDeformation(-0.2158F, 0.1572F, 0.13F))
                .texOffs(28, 68).addBox(-3.5F, -4.5197F, 0.17F, 7.0F, 6.0F, 5.0F, new CubeDeformation(0.1843F, -0.1731F, 0.17F))
                .texOffs(210, 67).addBox(-1.5F, -5.2212F, 5.21F, 3.0F, 7.0F, 5.0F, new CubeDeformation(0.2062F, -0.156F, 0.13F))
                .texOffs(52, 68).addBox(-3.0F, -4.2212F, 5.21F, 6.0F, 5.0F, 5.0F, new CubeDeformation(-0.248F, -0.2261F, 0.17F)),
                PartPose.offset(0.0F, 0.0F, 12.6F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(178, 79).addBox(-1.5F, -4.7568F, 0.04F, 3.0F, 6.0F, 4.0F, new CubeDeformation(-0.1032F, -0.1529F, 0.0F))
                .texOffs(60, 88).addBox(-2.5F, -3.7568F, 0.04F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.2471F, -0.064F, 0.04F))
                .texOffs(48, 88).addBox(-1.0F, -4.2566F, 3.67F, 2.0F, 5.0F, 4.0F, new CubeDeformation(0.1803F, -0.0212F, -0.15F))
                .texOffs(172, 89).addBox(-2.0F, -3.2566F, 3.67F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-0.0963F, 0.1856F, -0.11F)),
                PartPose.offset(0.0F, 0.0F, 10.08F));
        PartDefinition flukes = tail3.addOrReplaceChild("flukes", CubeListBuilder.create()
                .texOffs(192, 88).addBox(-1.5F, -1.5F, -1.22F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.124F, -0.15F, -0.22F)),
                PartPose.offset(0.0F, -1.76F, 6.96F));
        flukes.addOrReplaceChild("lFluke", CubeListBuilder.create()
                .texOffs(74, 68).addBox(-2.05F, -1.0F, -3.392F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.05F, -0.33F, -0.2F))
                .texOffs(138, 69).addBox(0.0F, -1.0F, -3.1328F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.25F, -0.0041F))
                .texOffs(52, 78).addBox(2.0F, -1.0F, -2.8096F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.25F, 0.1924F))
                .texOffs(72, 78).addBox(4.0F, -1.0F, -2.7778F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.25F, 0.0975F))
                .texOffs(92, 80).addBox(6.0F, -1.0F, -2.5921F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F, -0.25F, 0.1566F))
                .texOffs(208, 88).addBox(8.0F, -1.0F, -2.7414F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F, -0.25F, -0.1194F))
                .texOffs(214, 96).addBox(10.0F, -1.0F, -2.64F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.25F, -0.1447F)),
                PartPose.offsetAndRotation(0.6F, 0.0F, 1.52F, 0.0F, -0.22F, 0.0F));
        flukes.addOrReplaceChild("rFluke", CubeListBuilder.create()
                .texOffs(226, 78).addBox(0.05F, -1.0F, -3.392F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.05F, -0.37F, -0.2F))
                .texOffs(28, 79).addBox(-2.0F, -1.0F, -3.1328F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.29F, -0.0041F))
                .texOffs(138, 79).addBox(-4.0F, -1.0F, -2.8096F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.25F, 0.1924F))
                .texOffs(158, 79).addBox(-6.0F, -1.0F, -2.7778F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.25F, 0.0975F))
                .texOffs(110, 80).addBox(-8.0F, -1.0F, -2.5921F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F, -0.25F, 0.1566F))
                .texOffs(224, 88).addBox(-10.0F, -1.0F, -2.7414F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F, -0.25F, -0.1194F))
                .texOffs(226, 96).addBox(-12.0F, -1.0F, -2.64F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, -0.25F, -0.1447F)),
                PartPose.offsetAndRotation(-0.6F, 0.0F, 1.52F, 0.0F, 0.22F, 0.0F));
        PartDefinition lFlipper = body.addOrReplaceChild("lFlipper", CubeListBuilder.create()
                .texOffs(240, 88).addBox(-1.725F, -0.8375F, -2.552F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.225F, -0.1275F, -0.2F))
                .texOffs(28, 96).addBox(-1.725F, -0.1375F, -2.032F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.265F, -0.2025F, 0.13F))
                .texOffs(30, 89).addBox(-0.115F, -0.8375F, -2.3811F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.115F, -0.0875F, -0.1523F))
                .texOffs(60, 96).addBox(-0.115F, -0.1375F, -1.8811F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.155F, -0.1625F, 0.1977F))
                .texOffs(108, 89).addBox(1.605F, -0.8375F, -2.1447F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.115F, -0.1275F, -0.1623F))
                .texOffs(74, 96).addBox(1.605F, -0.1375F, -1.6447F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.155F, -0.2025F, 0.1877F))
                .texOffs(88, 96).addBox(3.325F, -0.8375F, -1.5549F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.115F, -0.1675F, 0.1811F))
                .texOffs(102, 96).addBox(3.325F, -0.1375F, -1.5549F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.155F, -0.2025F, 0.0311F)),
                PartPose.offsetAndRotation(6.7267F, 4.695F, -14.28F, 0.0F, -0.5F, 0.4F));
        lFlipper.addOrReplaceChild("lFlipperTip", CubeListBuilder.create()
                .texOffs(116, 96).addBox(0.745F, -0.8375F, -1.6222F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.115F, -0.0875F, -0.1326F))
                .texOffs(90, 102).addBox(0.745F, -0.1375F, -1.1222F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.155F, -0.1625F, 0.2174F))
                .texOffs(102, 102).addBox(2.465F, -0.8375F, -1.316F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.115F, -0.1275F, -0.0728F))
                .texOffs(114, 102).addBox(2.465F, -0.1375F, -1.316F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.155F, -0.2025F, -0.2228F)),
                PartPose.offsetAndRotation(4.3F, 0.0F, 0.0F, 0.0F, -0.1F, -0.4F));
        PartDefinition rFlipper = body.addOrReplaceChild("rFlipper", CubeListBuilder.create()
                .texOffs(124, 89).addBox(-0.225F, -0.8375F, -2.552F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.225F, -0.1275F, -0.2F))
                .texOffs(130, 96).addBox(-0.225F, -0.1375F, -2.032F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.265F, -0.2025F, 0.13F))
                .texOffs(140, 89).addBox(-1.835F, -0.8375F, -2.3811F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.115F, -0.0875F, -0.1523F))
                .texOffs(144, 96).addBox(-1.835F, -0.1375F, -1.8811F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.155F, -0.1625F, 0.1977F))
                .texOffs(156, 89).addBox(-3.555F, -0.8375F, -2.1447F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.115F, -0.1275F, -0.1623F))
                .texOffs(158, 96).addBox(-3.555F, -0.1375F, -1.6447F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.155F, -0.2025F, 0.1877F))
                .texOffs(172, 96).addBox(-5.275F, -0.8375F, -1.5549F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.115F, -0.1675F, 0.1811F))
                .texOffs(186, 96).addBox(-5.275F, -0.1375F, -1.5549F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.155F, -0.2025F, 0.0311F)),
                PartPose.offsetAndRotation(-6.7267F, 4.695F, -14.28F, 0.0F, 0.5F, -0.4F));
        rFlipper.addOrReplaceChild("rFlipperTip", CubeListBuilder.create()
                .texOffs(200, 96).addBox(-2.695F, -0.8375F, -1.6222F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.115F, -0.0875F, -0.1326F))
                .texOffs(126, 102).addBox(-2.695F, -0.1375F, -1.1222F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.155F, -0.1625F, 0.2174F))
                .texOffs(138, 102).addBox(-4.415F, -0.8375F, -1.316F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.115F, -0.1275F, -0.0728F))
                .texOffs(150, 102).addBox(-4.415F, -0.1375F, -1.316F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.155F, -0.2025F, -0.2228F)),
                PartPose.offsetAndRotation(-4.3F, 0.0F, 0.0F, 0.0F, 0.1F, 0.4F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
