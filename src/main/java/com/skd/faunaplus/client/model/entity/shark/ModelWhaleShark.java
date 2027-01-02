/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelWhaleShark extends ModelSharkBase {

    public ModelWhaleShark(ModelPart root) {
        super(root, 0.35F, 0.34F, false);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(200, 0).addBox(-15.0F, -27.0022F, -47.835F, 30.0F, 55.0F, 21.0F, new CubeDeformation(-0.0425F, 0.0065F, -0.035F))
                .texOffs(762, 0).addBox(-24.0F, -22.5022F, -47.835F, 48.0F, 46.0F, 21.0F, new CubeDeformation(-0.068F, 0.1055F, 0.045F))
                .texOffs(512, 128).addBox(-30.0F, -15.0022F, -47.835F, 60.0F, 31.0F, 21.0F, new CubeDeformation(-0.085F, -0.0964F, 0.005F))
                .texOffs(0, 0).addBox(-15.0F, -28.3212F, -27.045F, 30.0F, 57.0F, 21.0F, new CubeDeformation(-0.2075F, -0.0365F, -0.035F))
                .texOffs(396, 0).addBox(-23.5F, -23.8212F, -27.045F, 47.0F, 48.0F, 21.0F, new CubeDeformation(0.168F, -0.0907F, 0.045F))
                .texOffs(0, 78).addBox(-29.5F, -15.8212F, -27.045F, 59.0F, 32.0F, 21.0F, new CubeDeformation(0.085F, -0.0604F, 0.005F))
                .texOffs(102, 0).addBox(-14.0F, -28.1314F, -6.255F, 28.0F, 56.0F, 21.0F, new CubeDeformation(0.1562F, 0.0802F, -0.035F))
                .texOffs(532, 0).addBox(-22.5F, -23.6114F, -6.255F, 45.0F, 47.0F, 21.0F, new CubeDeformation(0.15F, 0.0673F, 0.045F))
                .texOffs(334, 129).addBox(-28.5F, -15.6314F, -6.255F, 57.0F, 31.0F, 21.0F, new CubeDeformation(-0.1875F, 0.2249F, 0.005F))
                .texOffs(302, 0).addBox(-13.0F, -26.4305F, 14.535F, 26.0F, 52.0F, 21.0F, new CubeDeformation(-0.0813F, -0.0133F, -0.035F))
                .texOffs(762, 67).addBox(-20.5F, -22.4305F, 14.535F, 41.0F, 44.0F, 21.0F, new CubeDeformation(0.17F, -0.1712F, 0.045F))
                .texOffs(160, 130).addBox(-26.0F, -14.9305F, 14.535F, 52.0F, 29.0F, 21.0F, new CubeDeformation(-0.1625F, 0.0526F, 0.005F))
                .texOffs(1012, 58).addBox(29.575F, -15.8485F, -46.68F, 1.0F, 26.0F, 2.0F, new CubeDeformation(-0.425F, 0.0946F, -0.2F))
                .texOffs(1018, 58).addBox(-30.575F, -15.8485F, -46.68F, 1.0F, 26.0F, 2.0F, new CubeDeformation(-0.425F, 0.0946F, -0.2F))
                .texOffs(1012, 86).addBox(29.5217F, -16.36F, -39.68F, 1.0F, 25.0F, 2.0F, new CubeDeformation(-0.425F, 0.0888F, -0.2F))
                .texOffs(1018, 86).addBox(-30.5217F, -16.36F, -39.68F, 1.0F, 25.0F, 2.0F, new CubeDeformation(-0.425F, 0.0888F, -0.2F))
                .texOffs(1012, 113).addBox(29.4106F, -16.8373F, -32.68F, 1.0F, 24.0F, 2.0F, new CubeDeformation(-0.425F, -0.1952F, -0.2F))
                .texOffs(1018, 113).addBox(-30.4106F, -16.8373F, -32.68F, 1.0F, 24.0F, 2.0F, new CubeDeformation(-0.425F, -0.1952F, -0.2F))
                .texOffs(594, 254).addBox(24.0846F, -17.4992F, -35.432F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(0, 255).addBox(-26.0846F, -17.4992F, -35.432F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(54, 255).addBox(23.1152F, -17.7889F, -10.232F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(108, 255).addBox(-25.1152F, -17.7889F, -10.232F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(718, 309).addBox(20.822F, -16.5618F, 15.2F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(762, 309).addBox(-22.822F, -16.5618F, 15.2F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(420, 281).addBox(28.834F, -10.2447F, -35.232F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(474, 281).addBox(-30.834F, -10.2447F, -35.232F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(528, 281).addBox(27.68F, -10.4129F, -10.092F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.212F))
                .texOffs(582, 281).addBox(-29.68F, -10.4129F, -10.092F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.212F))
                .texOffs(806, 309).addBox(24.95F, -9.7004F, 15.4F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(850, 309).addBox(-26.95F, -9.7004F, 15.4F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(0, 282).addBox(28.834F, -2.9902F, -35.032F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(54, 282).addBox(-30.834F, -2.9902F, -35.032F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(108, 282).addBox(27.68F, -3.0369F, -9.832F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(334, 282).addBox(-29.68F, -3.0369F, -9.832F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(894, 309).addBox(24.95F, -2.839F, 15.6F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(938, 309).addBox(-26.95F, -2.839F, 15.6F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F)),
                PartPose.offset(0.0F, 7.0F, -28.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(180, 180).addBox(-14.5F, -14.8725F, -61.746F, 29.0F, 18.0F, 24.0F, new CubeDeformation(0.2075F, -0.2275F, 0.166F))
                .texOffs(832, 180).addBox(-23.5F, -13.3725F, -61.746F, 47.0F, 15.0F, 24.0F, new CubeDeformation(0.032F, -0.1311F, 0.246F))
                .texOffs(832, 219).addBox(-29.5F, -10.8725F, -61.746F, 59.0F, 10.0F, 24.0F, new CubeDeformation(-0.085F, -0.0874F, 0.206F))
                .texOffs(886, 67).addBox(-15.0F, -20.6945F, -37.7F, 30.0F, 42.0F, 19.0F, new CubeDeformation(-0.04F, -0.0527F, 0.02F))
                .texOffs(200, 76).addBox(-24.0F, -17.1945F, -37.7F, 48.0F, 35.0F, 19.0F, new CubeDeformation(-0.04F, 0.0957F, 0.1F))
                .texOffs(674, 178).addBox(-30.0F, -11.1945F, -37.7F, 60.0F, 23.0F, 19.0F, new CubeDeformation(-0.04F, 0.2305F, 0.06F))
                .texOffs(664, 0).addBox(-15.0F, -24.0391F, -18.8F, 30.0F, 49.0F, 19.0F, new CubeDeformation(0.0F, 0.0205F, 0.02F))
                .texOffs(532, 68).addBox(-24.0F, -20.0391F, -18.8F, 48.0F, 41.0F, 19.0F, new CubeDeformation(0.0F, 0.0972F, 0.1F))
                .texOffs(674, 132).addBox(-30.0F, -13.0391F, -18.8F, 60.0F, 27.0F, 19.0F, new CubeDeformation(0.0F, 0.2315F, 0.06F))
                .texOffs(238, 363).addBox(-25.5F, 2.55F, -61.644F, 51.0F, 1.0F, 12.0F, new CubeDeformation(-0.0647F, -0.2F, 0.048F))
                .texOffs(836, 351).addBox(-26.5F, 2.55F, -49.608F, 53.0F, 1.0F, 12.0F, new CubeDeformation(0.0222F, -0.2F, -0.012F))
                .texOffs(1012, 0).addBox(29.575F, -14.457F, -12.8F, 1.0F, 27.0F, 2.0F, new CubeDeformation(-0.425F, -0.102F, -0.2F))
                .texOffs(1018, 0).addBox(-30.575F, -14.457F, -12.8F, 1.0F, 27.0F, 2.0F, new CubeDeformation(-0.425F, -0.102F, -0.2F))
                .texOffs(1012, 29).addBox(29.575F, -15.3583F, -5.8F, 1.0F, 27.0F, 2.0F, new CubeDeformation(-0.425F, -0.2092F, -0.2F))
                .texOffs(1018, 29).addBox(-30.575F, -15.3583F, -5.8F, 1.0F, 27.0F, 2.0F, new CubeDeformation(-0.425F, -0.2092F, -0.2F))
                .texOffs(130, 351).addBox(29.1125F, -2.5F, -45.6F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.325F, 0.2F, 0.2F))
                .texOffs(130, 357).addBox(-30.1125F, -2.5F, -45.6F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.325F, 0.2F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, -47.88F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(836, 331).addBox(-13.5F, -10.3584F, -0.854F, 27.0F, 19.0F, 1.0F, new CubeDeformation(-0.032F, 0.244F, 0.074F))
                .texOffs(596, 332).addBox(-21.5F, -8.8584F, -0.854F, 43.0F, 16.0F, 1.0F, new CubeDeformation(0.0968F, 0.185F, 0.154F))
                .texOffs(364, 364).addBox(-27.0F, -6.3584F, -0.854F, 54.0F, 11.0F, 1.0F, new CubeDeformation(0.096F, -0.0434F, 0.114F)),
                PartPose.offset(0.0F, 0.0F, -61.992F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(362, 218).addBox(-13.5F, 0.1043F, -23.946F, 27.0F, 10.0F, 24.0F, new CubeDeformation(0.0309F, 0.0243F, 0.166F))
                .texOffs(670, 220).addBox(-21.5F, 0.1791F, -23.946F, 43.0F, 9.0F, 24.0F, new CubeDeformation(0.1494F, 0.1391F, 0.206F))
                .texOffs(178, 253).addBox(-27.0F, -0.0499F, -23.946F, 54.0F, 8.0F, 24.0F, new CubeDeformation(0.0618F, -0.0499F, 0.246F))
                .texOffs(656, 363).addBox(-25.0F, -0.55F, -23.644F, 50.0F, 1.0F, 12.0F, new CubeDeformation(0.2353F, -0.25F, 0.048F))
                .texOffs(0, 352).addBox(-26.5F, -0.55F, -11.548F, 53.0F, 1.0F, 12.0F, new CubeDeformation(-0.1778F, -0.25F, 0.048F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, -37.8F, 0.05F, 0.0F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(900, 0).addBox(-11.0F, -23.168F, -0.14F, 22.0F, 45.0F, 22.0F, new CubeDeformation(0.1161F, 0.063F, -0.22F))
                .texOffs(396, 69).addBox(-18.0F, -19.668F, -0.14F, 36.0F, 38.0F, 22.0F, new CubeDeformation(-0.2143F, -0.0471F, -0.14F))
                .texOffs(0, 131).addBox(-22.0F, -13.168F, -0.14F, 44.0F, 25.0F, 22.0F, new CubeDeformation(0.2321F, 0.1353F, -0.18F))
                .texOffs(666, 68).addBox(-8.5F, -18.8441F, 21.28F, 17.0F, 36.0F, 22.0F, new CubeDeformation(0.2482F, -0.1909F, -0.22F))
                .texOffs(886, 128).addBox(-14.0F, -15.8441F, 21.28F, 28.0F, 30.0F, 22.0F, new CubeDeformation(-0.0029F, -0.0404F, -0.14F))
                .texOffs(66, 180).addBox(-17.5F, -10.8441F, 21.28F, 35.0F, 20.0F, 22.0F, new CubeDeformation(-0.0036F, -0.0269F, -0.18F))
                .texOffs(636, 282).addBox(16.5848F, -13.7184F, 4.888F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(690, 282).addBox(-18.5848F, -13.7184F, 4.888F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(462, 349).addBox(13.118F, -11.1678F, 30.04F, 2.0F, 2.0F, 13.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(492, 349).addBox(-15.118F, -11.1678F, 30.04F, 2.0F, 2.0F, 13.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(744, 282).addBox(19.9057F, -8.0494F, 5.088F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(798, 282).addBox(-21.9057F, -8.0494F, 5.088F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(522, 349).addBox(15.7786F, -6.5684F, 30.24F, 2.0F, 2.0F, 13.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(596, 349).addBox(-17.7786F, -6.5684F, 30.24F, 2.0F, 2.0F, 13.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(852, 282).addBox(19.9057F, -2.3804F, 5.288F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(906, 282).addBox(-21.9057F, -2.3804F, 5.288F, 2.0F, 2.0F, 25.0F, new CubeDeformation(-0.25F, -0.2F, -0.152F))
                .texOffs(626, 349).addBox(15.7786F, -1.969F, 30.44F, 2.0F, 2.0F, 13.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(144, 350).addBox(-17.7786F, -1.969F, 30.44F, 2.0F, 2.0F, 13.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 35.28F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 178).addBox(-7.0F, -14.2302F, 0.1F, 14.0F, 27.0F, 19.0F, new CubeDeformation(0.2429F, -0.1652F, 0.02F))
                .texOffs(490, 180).addBox(-11.5F, -11.7302F, 0.1F, 23.0F, 22.0F, 19.0F, new CubeDeformation(0.0886F, 0.2012F, 0.1F))
                .texOffs(574, 220).addBox(-14.5F, -8.2302F, 0.1F, 29.0F, 15.0F, 19.0F, new CubeDeformation(-0.0143F, -0.0325F, 0.06F))
                .texOffs(368, 181).addBox(-6.0F, -9.5696F, 19.0F, 12.0F, 18.0F, 19.0F, new CubeDeformation(-0.0268F, 0.2282F, 0.02F))
                .texOffs(286, 218).addBox(-9.5F, -8.5696F, 19.0F, 19.0F, 16.0F, 19.0F, new CubeDeformation(0.0571F, -0.2483F, 0.1F))
                .texOffs(670, 253).addBox(-12.0F, -5.5696F, 19.0F, 24.0F, 10.0F, 19.0F, new CubeDeformation(-0.0536F, 0.1678F, 0.06F))
                .texOffs(148, 311).addBox(9.806F, -7.0324F, 12.68F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(192, 311).addBox(-11.806F, -7.0324F, 12.68F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(236, 311).addBox(11.8357F, -4.1672F, 12.88F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(280, 311).addBox(-13.8357F, -4.1672F, 12.88F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(718, 331).addBox(11.8357F, -1.302F, 13.08F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F))
                .texOffs(762, 331).addBox(-13.8357F, -1.302F, 13.08F, 2.0F, 2.0F, 20.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F)),
                PartPose.offset(0.0F, 0.0F, 42.84F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(574, 180).addBox(-5.0F, -7.7471F, 0.1F, 10.0F, 15.0F, 25.0F, new CubeDeformation(0.0357F, -0.1243F, 0.02F))
                .texOffs(286, 181).addBox(-8.0F, -6.2071F, 0.1F, 16.0F, 12.0F, 25.0F, new CubeDeformation(0.0571F, 0.2292F, 0.1F))
                .texOffs(464, 221).addBox(-10.0F, -4.2071F, 0.1F, 20.0F, 8.0F, 25.0F, new CubeDeformation(0.0714F, 0.1528F, 0.06F))
                .texOffs(162, 285).addBox(-12.0F, -0.5F, 0.6F, 24.0F, 1.0F, 25.0F, new CubeDeformation(0.0F, 0.0F, 0.1F)),
                PartPose.offset(0.0F, 0.0F, 37.8F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 24.4F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(666, 309).addBox(-2.0F, 0.0F, -9.24F, 4.0F, 1.0F, 22.0F)
                .texOffs(130, 222).addBox(-2.0F, -12.8333F, -8.5941F, 4.0F, 13.0F, 20.0F, new CubeDeformation(0.0F, -0.1667F, 0.0959F))
                .texOffs(0, 224).addBox(-2.0F, -25.5F, -7.7672F, 4.0F, 13.0F, 18.0F, new CubeDeformation(0.0F, -0.1667F, -0.1772F))
                .texOffs(420, 252).addBox(-2.0F, -38.1667F, -6.2662F, 4.0F, 13.0F, 15.0F, new CubeDeformation(0.0F, -0.1667F, 0.2238F))
                .texOffs(504, 308).addBox(-2.0F, -50.8333F, -5.1782F, 4.0F, 13.0F, 13.0F, new CubeDeformation(0.0F, -0.1667F, 0.2118F))
                .texOffs(538, 308).addBox(-2.0F, -63.5F, -4.5332F, 4.0F, 13.0F, 12.0F, new CubeDeformation(0.0F, -0.1667F, -0.2432F))
                .texOffs(120, 309).addBox(-2.0F, -76.1667F, -3.3462F, 4.0F, 13.0F, 10.0F, new CubeDeformation(0.0F, -0.1667F, -0.1562F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.66F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(324, 332).addBox(-2.0F, -1.0F, -8.004F, 4.0F, 1.0F, 19.0F, new CubeDeformation(-0.1F, 0.0F, -0.15F))
                .texOffs(960, 282).addBox(-2.0F, 0.0F, -7.3656F, 4.0F, 10.0F, 17.0F, new CubeDeformation(-0.1F, 0.0F, -0.2129F))
                .texOffs(570, 308).addBox(-2.0F, 10.0F, -5.9599F, 4.0F, 10.0F, 14.0F, new CubeDeformation(-0.1F, 0.0F, -0.2097F))
                .texOffs(806, 331).addBox(-2.0F, 20.0F, -4.3496F, 4.0F, 10.0F, 11.0F, new CubeDeformation(-0.1F, 0.0F, -0.0018F))
                .texOffs(570, 332).addBox(-2.0F, 30.0F, -3.1369F, 4.0F, 10.0F, 9.0F, new CubeDeformation(-0.1F, 0.0F, -0.1916F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(684, 348).addBox(-1.5F, 0.0F, -5.04F, 3.0F, 3.0F, 12.0F)
                .texOffs(966, 351).addBox(-1.5F, -3.0F, -4.5444F, 3.0F, 3.0F, 10.0F, new CubeDeformation(0.0F, 0.0F, 0.0556F))
                .texOffs(622, 364).addBox(-1.5F, -6.0F, -3.4944F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F, 0.0F, 0.2256F))
                .texOffs(930, 364).addBox(-1.5F, -9.0F, -2.7626F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F, 0.0F, 0.0774F)),
                PartPose.offsetAndRotation(0.0F, -15.08F, 5.04F, -0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(656, 349).addBox(-1.5F, -3.0F, -4.62F, 3.0F, 3.0F, 11.0F)
                .texOffs(212, 364).addBox(-1.5F, 0.0F, -4.0824F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F, 0.0F, 0.1343F))
                .texOffs(602, 364).addBox(-1.5F, 3.0F, -3.4949F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F, 0.0F, -0.0849F))
                .texOffs(914, 364).addBox(-1.5F, 6.0F, -2.7407F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F, 0.0F, -0.1373F)),
                PartPose.offsetAndRotation(0.0F, 12.47F, 10.08F, 0.6F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(288, 333).addBox(-3.0F, -1.675F, -5.46F, 3.0F, 2.0F, 13.0F, new CubeDeformation(0.0F, -0.175F, 0.0F))
                .texOffs(174, 350).addBox(-3.0F, 0.275F, -5.46F, 3.0F, 1.0F, 13.0F, new CubeDeformation(-0.04F, 0.175F, -0.15F))
                .texOffs(370, 351).addBox(-0.1667F, -1.675F, -5.0065F, 5.0F, 2.0F, 11.0F, new CubeDeformation(-0.1667F, -0.175F, -0.0231F))
                .texOffs(992, 351).addBox(-0.1667F, 0.275F, -5.0065F, 5.0F, 1.0F, 11.0F, new CubeDeformation(-0.2067F, 0.175F, -0.1731F))
                .texOffs(550, 364).addBox(4.5F, -1.675F, -3.994F, 5.0F, 2.0F, 8.0F, new CubeDeformation(-0.1667F, -0.175F, 0.036F))
                .texOffs(818, 364).addBox(4.5F, 0.275F, -3.994F, 5.0F, 1.0F, 8.0F, new CubeDeformation(-0.2067F, 0.175F, -0.114F))
                .texOffs(870, 364).addBox(9.1667F, -1.675F, -3.2844F, 5.0F, 2.0F, 6.0F, new CubeDeformation(-0.1667F, -0.175F, -0.2078F))
                .texOffs(946, 364).addBox(9.1667F, 0.275F, -2.7844F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.2067F, 0.175F, 0.1422F)),
                PartPose.offsetAndRotation(17.0057F, 9.396F, 15.12F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(288, 348).addBox(0.0F, -1.675F, -5.46F, 3.0F, 2.0F, 13.0F, new CubeDeformation(0.0F, -0.175F, 0.0F))
                .texOffs(206, 350).addBox(0.0F, 0.275F, -5.46F, 3.0F, 1.0F, 13.0F, new CubeDeformation(-0.04F, 0.175F, -0.15F))
                .texOffs(552, 351).addBox(-4.8333F, -1.675F, -5.0065F, 5.0F, 2.0F, 11.0F, new CubeDeformation(-0.1667F, -0.175F, -0.0231F))
                .texOffs(992, 363).addBox(-4.8333F, 0.275F, -5.0065F, 5.0F, 1.0F, 11.0F, new CubeDeformation(-0.2067F, 0.175F, -0.1731F))
                .texOffs(576, 364).addBox(-9.5F, -1.675F, -3.994F, 5.0F, 2.0F, 8.0F, new CubeDeformation(-0.1667F, -0.175F, 0.036F))
                .texOffs(844, 364).addBox(-9.5F, 0.275F, -3.994F, 5.0F, 1.0F, 8.0F, new CubeDeformation(-0.2067F, 0.175F, -0.114F))
                .texOffs(892, 364).addBox(-14.1667F, -1.675F, -3.2844F, 5.0F, 2.0F, 6.0F, new CubeDeformation(-0.1667F, -0.175F, -0.2078F))
                .texOffs(966, 364).addBox(-14.1667F, 0.275F, -2.7844F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.2067F, 0.175F, 0.1422F)),
                PartPose.offsetAndRotation(-17.0057F, 9.396F, 15.12F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(66, 222).addBox(-2.0F, 0.0F, -11.76F, 4.0F, 5.0F, 28.0F)
                .texOffs(362, 252).addBox(-2.0F, -5.2F, -11.1084F, 4.0F, 5.0F, 25.0F, new CubeDeformation(0.0F, 0.2F, 0.0356F))
                .texOffs(454, 308).addBox(-2.0F, -10.6F, -9.9387F, 4.0F, 5.0F, 21.0F, new CubeDeformation(0.0F, 0.2F, -0.0267F))
                .texOffs(982, 309).addBox(-2.0F, -16.0F, -8.487F, 4.0F, 5.0F, 17.0F, new CubeDeformation(0.0F, 0.2F, 0.193F))
                .texOffs(108, 332).addBox(-2.0F, -21.4F, -7.3942F, 4.0F, 5.0F, 14.0F, new CubeDeformation(0.0F, 0.2F, 0.0538F))
                .texOffs(684, 332).addBox(-2.0F, -26.8F, -6.2091F, 4.0F, 5.0F, 11.0F, new CubeDeformation(0.0F, 0.2F, 0.0069F)),
                PartPose.offsetAndRotation(0.0F, -25.955F, 30.24F, -0.5F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(756, 253).addBox(-5.0F, -1.9F, -11.34F, 5.0F, 2.0F, 27.0F, new CubeDeformation(0.0F, 0.1F, 0.0F))
                .texOffs(820, 253).addBox(-5.0F, 0.05F, -11.34F, 5.0F, 2.0F, 27.0F, new CubeDeformation(-0.04F, -0.1F, -0.15F))
                .texOffs(458, 254).addBox(-0.1667F, -1.9F, -11.0655F, 9.0F, 2.0F, 25.0F, new CubeDeformation(-0.1667F, 0.1F, -0.2205F))
                .texOffs(260, 285).addBox(-0.1667F, 0.05F, -10.5655F, 9.0F, 2.0F, 24.0F, new CubeDeformation(-0.2067F, -0.1F, 0.1295F))
                .texOffs(0, 309).addBox(8.5F, -1.9F, -9.7942F, 9.0F, 2.0F, 21.0F, new CubeDeformation(-0.1667F, 0.1F, 0.0608F))
                .texOffs(60, 309).addBox(8.5F, 0.05F, -9.7942F, 9.0F, 2.0F, 21.0F, new CubeDeformation(-0.2067F, -0.1F, -0.0892F))
                .texOffs(892, 331).addBox(17.1667F, -1.9F, -8.7879F, 9.0F, 2.0F, 18.0F, new CubeDeformation(-0.1667F, 0.1F, 0.0771F))
                .texOffs(946, 331).addBox(17.1667F, 0.05F, -8.7879F, 9.0F, 2.0F, 18.0F, new CubeDeformation(-0.2067F, -0.1F, -0.0729F))
                .texOffs(144, 333).addBox(25.8333F, -1.9F, -7.6641F, 9.0F, 2.0F, 15.0F, new CubeDeformation(-0.1667F, 0.1F, 0.2109F))
                .texOffs(192, 333).addBox(25.8333F, 0.05F, -7.6641F, 9.0F, 2.0F, 15.0F, new CubeDeformation(-0.2067F, -0.1F, 0.0609F))
                .texOffs(418, 334).addBox(34.5F, -1.9F, -6.9633F, 9.0F, 2.0F, 13.0F, new CubeDeformation(-0.1667F, 0.1F, -0.0783F))
                .texOffs(462, 334).addBox(34.5F, 0.05F, -6.9633F, 9.0F, 2.0F, 13.0F, new CubeDeformation(-0.2067F, -0.1F, -0.2283F))
                .texOffs(780, 353).addBox(43.1667F, -1.9F, -5.7059F, 9.0F, 2.0F, 10.0F, new CubeDeformation(-0.1667F, 0.1F, 0.1891F))
                .texOffs(174, 364).addBox(43.1667F, 0.05F, -5.7059F, 9.0F, 2.0F, 10.0F, new CubeDeformation(-0.2067F, -0.1F, 0.0391F)),
                PartPose.offsetAndRotation(23.904F, 12.6324F, -35.28F, 0.0F, -0.6F, 0.4F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(884, 253).addBox(0.0F, -1.9F, -11.34F, 5.0F, 2.0F, 27.0F, new CubeDeformation(0.0F, 0.1F, 0.0F))
                .texOffs(948, 253).addBox(0.0F, 0.05F, -11.34F, 5.0F, 2.0F, 27.0F, new CubeDeformation(-0.04F, -0.1F, -0.15F))
                .texOffs(526, 254).addBox(-8.8333F, -1.9F, -11.0655F, 9.0F, 2.0F, 25.0F, new CubeDeformation(-0.1667F, 0.1F, -0.2205F))
                .texOffs(388, 308).addBox(-8.8333F, 0.05F, -10.5655F, 9.0F, 2.0F, 24.0F, new CubeDeformation(-0.2067F, -0.1F, 0.1295F))
                .texOffs(326, 309).addBox(-17.5F, -1.9F, -9.7942F, 9.0F, 2.0F, 21.0F, new CubeDeformation(-0.1667F, 0.1F, 0.0608F))
                .texOffs(606, 309).addBox(-17.5F, 0.05F, -9.7942F, 9.0F, 2.0F, 21.0F, new CubeDeformation(-0.2067F, -0.1F, -0.0892F))
                .texOffs(0, 332).addBox(-26.1667F, -1.9F, -8.7879F, 9.0F, 2.0F, 18.0F, new CubeDeformation(-0.1667F, 0.1F, 0.0771F))
                .texOffs(54, 332).addBox(-26.1667F, 0.05F, -8.7879F, 9.0F, 2.0F, 18.0F, new CubeDeformation(-0.2067F, -0.1F, -0.0729F))
                .texOffs(240, 333).addBox(-34.8333F, -1.9F, -7.6641F, 9.0F, 2.0F, 15.0F, new CubeDeformation(-0.1667F, 0.1F, 0.2109F))
                .texOffs(370, 334).addBox(-34.8333F, 0.05F, -7.6641F, 9.0F, 2.0F, 15.0F, new CubeDeformation(-0.2067F, -0.1F, 0.0609F))
                .texOffs(506, 334).addBox(-43.5F, -1.9F, -6.9633F, 9.0F, 2.0F, 13.0F, new CubeDeformation(-0.1667F, 0.1F, -0.0783F))
                .texOffs(418, 349).addBox(-43.5F, 0.05F, -6.9633F, 9.0F, 2.0F, 13.0F, new CubeDeformation(-0.2067F, -0.1F, -0.2283F))
                .texOffs(474, 364).addBox(-52.1667F, -1.9F, -5.7059F, 9.0F, 2.0F, 10.0F, new CubeDeformation(-0.1667F, 0.1F, 0.1891F))
                .texOffs(512, 364).addBox(-52.1667F, 0.05F, -5.7059F, 9.0F, 2.0F, 10.0F, new CubeDeformation(-0.2067F, -0.1F, 0.0391F)),
                PartPose.offsetAndRotation(-23.904F, 12.6324F, -35.28F, 0.0F, 0.6F, -0.4F));
        return LayerDefinition.create(mesh, 1024, 512);
    }
}
