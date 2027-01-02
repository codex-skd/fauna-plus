/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.whale;

import com.skd.faunaplus.entity.EntityWhale;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelWhaleBeluga<T extends EntityWhale> extends ModelWhaleBase<T> {

    private static final Style STYLE = new Style(1.1F, 3F, Idle.LOOK, Hit.RAM, 0F);

    public ModelWhaleBeluga(ModelPart root) {
        super(root, STYLE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(166, 0).addBox(-4.0F, -6.3554F, -11.8238F, 8.0F, 13.0F, 3.0F, new CubeDeformation(-0.0424F, 0.043F, 0.1062F))
                .texOffs(190, 30).addBox(-6.5F, -4.3554F, -11.8238F, 13.0F, 9.0F, 3.0F, new CubeDeformation(-0.1167F, -0.0508F, 0.1462F))
                .texOffs(48, 0).addBox(-4.5F, -7.3786F, -8.8313F, 9.0F, 15.0F, 3.0F, new CubeDeformation(-0.0928F, -0.2056F, 0.1062F))
                .texOffs(0, 19).addBox(-7.0F, -4.8786F, -8.8313F, 14.0F, 10.0F, 3.0F, new CubeDeformation(0.1085F, -0.0398F, 0.1462F))
                .texOffs(72, 0).addBox(-4.5F, -7.4456F, -5.8388F, 9.0F, 15.0F, 3.0F, new CubeDeformation(0.0847F, 0.1324F, 0.1063F))
                .texOffs(84, 18).addBox(-7.5F, -4.9456F, -5.8388F, 15.0F, 10.0F, 3.0F, new CubeDeformation(-0.1053F, 0.19F, 0.1463F))
                .texOffs(0, 0).addBox(-4.5F, -7.9953F, -2.8462F, 9.0F, 16.0F, 3.0F, new CubeDeformation(0.1344F, -0.2417F, 0.1062F))
                .texOffs(166, 16).addBox(-7.5F, -5.4953F, -2.8462F, 15.0F, 11.0F, 3.0F, new CubeDeformation(-0.0251F, -0.2244F, 0.1462F)),
                PartPose.offset(0.0F, 16.2F, -4.3F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(38, 75).addBox(-2.5F, 1.341F, -13.675F, 5.0F, 1.0F, 3.0F, new CubeDeformation(-0.1933F, -0.36F, 0.035F))
                .texOffs(102, 75).addBox(-2.0F, 0.5288F, -14.175F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0755F, 0.2122F, 0.035F))
                .texOffs(0, 75).addBox(-3.5F, 0.6659F, -14.175F, 7.0F, 1.0F, 3.0F, new CubeDeformation(-0.1525F, 0.1151F, 0.075F))
                .texOffs(160, 74).addBox(-4.0F, 0.904F, -10.825F, 8.0F, 1.0F, 3.0F, new CubeDeformation(-0.1854F, -0.3F, 0.035F))
                .texOffs(120, 52).addBox(-3.0F, -4.5636F, -11.325F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0701F, -0.0724F, 0.035F))
                .texOffs(54, 61).addBox(-5.0F, -3.572F, -11.325F, 10.0F, 5.0F, 3.0F, new CubeDeformation(-0.0483F, -0.024F, 0.075F))
                .texOffs(230, 0).addBox(-3.5F, -7.0621F, -8.475F, 7.0F, 12.0F, 3.0F, new CubeDeformation(0.0797F, 0.1354F, 0.035F))
                .texOffs(16, 32).addBox(-6.0F, -5.0621F, -8.475F, 12.0F, 8.0F, 3.0F, new CubeDeformation(-0.2263F, 0.1721F, 0.075F))
                .texOffs(210, 0).addBox(-3.5F, -7.1108F, -5.625F, 7.0F, 13.0F, 3.0F, new CubeDeformation(0.1848F, -0.0842F, 0.035F))
                .texOffs(84, 31).addBox(-6.0F, -5.1108F, -5.625F, 12.0F, 9.0F, 3.0F, new CubeDeformation(-0.0568F, -0.1373F, 0.075F))
                .texOffs(188, 0).addBox(-4.0F, -6.545F, -2.775F, 8.0F, 13.0F, 3.0F, new CubeDeformation(-0.2412F, -0.2126F, 0.035F))
                .texOffs(114, 31).addBox(-6.0F, -4.585F, -2.775F, 12.0F, 9.0F, 3.0F, new CubeDeformation(0.0626F, -0.1974F, 0.075F))
                .texOffs(182, 70).addBox(5.5334F, -0.344F, -6.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, 0.15F))
                .texOffs(182, 72).addBox(-6.5334F, -0.344F, -6.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, 0.15F))
                .texOffs(116, 75).addBox(-1.0F, -7.078F, -2.81F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, -0.04F)),
                PartPose.offset(0.0F, 0.0F, -11.97F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(224, 69).addBox(-2.0F, 0.7265F, -5.625F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.0491F, -0.1705F, 0.035F))
                .texOffs(20, 75).addBox(-3.0F, 1.0705F, -5.625F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.1467F, 0.2135F, 0.075F))
                .texOffs(86, 75).addBox(-2.5F, 0.407F, -5.125F, 5.0F, 1.0F, 3.0F, new CubeDeformation(-0.1533F, -0.25F, 0.075F))
                .texOffs(252, 72).addBox(1.8767F, -0.158F, -4.995F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.045F, -0.15F))
                .texOffs(182, 74).addBox(-2.8767F, -0.158F, -4.995F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.045F, -0.15F))
                .texOffs(86, 69).addBox(-3.0F, 0.3739F, -2.775F, 6.0F, 3.0F, 3.0F, new CubeDeformation(-0.1141F, -0.1461F, 0.035F))
                .texOffs(0, 70).addBox(-4.5F, 0.6341F, -2.775F, 9.0F, 2.0F, 3.0F, new CubeDeformation(0.1546F, 0.1541F, 0.075F))
                .texOffs(224, 74).addBox(-4.0F, 0.03F, -2.275F, 8.0F, 1.0F, 3.0F, new CubeDeformation(-0.1454F, -0.25F, 0.075F))
                .texOffs(252, 74).addBox(3.3846F, -0.535F, -2.145F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.045F, -0.15F))
                .texOffs(122, 75).addBox(-4.3846F, -0.535F, -2.145F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.045F, -0.15F)),
                PartPose.offset(0.0F, 1.124F, -8.55F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-4.5F, -8.0538F, -0.0675F, 9.0F, 16.0F, 3.0F, new CubeDeformation(0.0697F, -0.2405F, -0.1075F))
                .texOffs(48, 18).addBox(-7.5F, -5.5338F, -0.0675F, 15.0F, 11.0F, 3.0F, new CubeDeformation(-0.0806F, -0.2164F, -0.0675F))
                .texOffs(96, 0).addBox(-4.5F, -7.6168F, 2.4975F, 9.0F, 15.0F, 3.0F, new CubeDeformation(0.0021F, 0.1319F, -0.1075F))
                .texOffs(120, 18).addBox(-7.5F, -5.0968F, 2.4975F, 15.0F, 10.0F, 3.0F, new CubeDeformation(-0.1741F, 0.1697F, -0.0675F))
                .texOffs(120, 0).addBox(-4.5F, -7.8369F, 5.0625F, 9.0F, 15.0F, 3.0F, new CubeDeformation(-0.1985F, -0.2426F, -0.1075F))
                .texOffs(156, 30).addBox(-7.0F, -5.3169F, 5.0625F, 14.0F, 10.0F, 3.0F, new CubeDeformation(-0.062F, -0.085F, -0.0675F))
                .texOffs(144, 0).addBox(-4.0F, -7.577F, 7.6275F, 8.0F, 14.0F, 3.0F, new CubeDeformation(0.0146F, -0.1897F, -0.1075F))
                .texOffs(222, 30).addBox(-6.5F, -5.057F, 7.6275F, 13.0F, 9.0F, 3.0F, new CubeDeformation(-0.0249F, 0.111F, -0.0675F))
                .texOffs(238, 69).addBox(-0.5F, -8.7012F, 2.1008F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, -0.1792F))
                .texOffs(34, 70).addBox(-0.5F, -8.5492F, 4.6658F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, -0.148F, -0.1792F))
                .texOffs(40, 70).addBox(-0.5F, -8.3219F, 7.2308F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, -0.196F, -0.1792F))
                .texOffs(46, 70).addBox(-0.5F, -8.0364F, 9.7958F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, -0.244F, -0.1792F)),
                PartPose.ZERO);
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(230, 15).addBox(-3.5F, -6.7923F, 0.075F, 7.0F, 12.0F, 3.0F, new CubeDeformation(0.1484F, 0.1967F, 0.035F))
                .texOffs(46, 32).addBox(-6.0F, -4.7923F, 0.075F, 12.0F, 8.0F, 3.0F, new CubeDeformation(-0.1155F, 0.2138F, 0.075F))
                .texOffs(202, 16).addBox(-3.0F, -6.4964F, 2.925F, 6.0F, 11.0F, 3.0F, new CubeDeformation(0.1536F, -0.1594F, 0.035F))
                .texOffs(206, 42).addBox(-5.0F, -4.4964F, 2.925F, 10.0F, 7.0F, 3.0F, new CubeDeformation(0.0865F, 0.1316F, 0.075F))
                .texOffs(0, 32).addBox(-2.5F, -5.6798F, 5.775F, 5.0F, 9.0F, 3.0F, new CubeDeformation(0.1477F, 0.0288F, 0.035F))
                .texOffs(16, 43).addBox(-4.5F, -4.1798F, 5.775F, 9.0F, 6.0F, 3.0F, new CubeDeformation(-0.2295F, 0.0796F, 0.075F))
                .texOffs(246, 72).addBox(-0.5F, -7.0148F, 2.1008F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, 0.208F, -0.1792F)),
                PartPose.offset(0.0F, 0.0F, 10.26F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(190, 42).addBox(-2.0F, -4.8808F, -0.14F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0429F, 0.2124F, -0.18F))
                .texOffs(40, 43).addBox(-3.5F, -3.8808F, -0.14F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.2051F, 0.0244F, -0.14F))
                .texOffs(232, 42).addBox(-1.5F, -4.5256F, 3.28F, 3.0F, 6.0F, 4.0F, new CubeDeformation(-0.012F, -0.036F, -0.18F))
                .texOffs(210, 61).addBox(-2.5F, -3.5256F, 3.28F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F, 0.0155F, -0.14F)),
                PartPose.offset(0.0F, 0.0F, 8.55F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(246, 42).addBox(-1.0F, -4.0533F, -0.0675F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.2154F, 0.0205F, -0.1075F))
                .texOffs(186, 69).addBox(-2.0F, -3.0533F, -0.0675F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.0396F, 0.2139F, -0.0675F))
                .texOffs(244, 59).addBox(-1.0F, -3.5562F, 2.3475F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0288F, 0.1965F, -0.2575F))
                .texOffs(212, 69).addBox(-1.5F, -3.0562F, 2.3475F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.1593F, -0.0064F, -0.2175F)),
                PartPose.offset(0.0F, 0.0F, 6.84F));
        PartDefinition flukes = tail3.addOrReplaceChild("flukes", CubeListBuilder.create()
                .texOffs(244, 52).addBox(-1.0F, -1.5F, -0.9F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.2F, -0.15F, 0.1F)),
                PartPose.offset(0.0F, -1.56F, 4.53F));
        flukes.addOrReplaceChild("lFluke", CubeListBuilder.create()
                .texOffs(138, 52).addBox(-2.05F, -1.0F, -2.94F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.05F, -0.25F, 0.0F))
                .texOffs(156, 52).addBox(-0.1167F, -1.0F, -2.7169F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.1167F, -0.33F, 0.0481F))
                .texOffs(206, 52).addBox(1.65F, -1.0F, -2.4231F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.1167F, -0.41F, -0.0081F))
                .texOffs(224, 52).addBox(3.4167F, -1.0F, -2.3091F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.1167F, -0.25F, -0.2441F))
                .texOffs(228, 61).addBox(5.1833F, -1.0F, -1.8899F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.1167F, -0.25F, -0.1749F))
                .texOffs(244, 66).addBox(6.95F, -1.0F, -1.1546F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1167F, -0.25F, 0.2104F))
                .texOffs(160, 69).addBox(8.7167F, -1.0F, -1.058F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.1167F, -0.25F, -0.043F)),
                PartPose.offsetAndRotation(0.6F, 0.0F, 1.4F, 0.0F, -0.42F, 0.0F));
        flukes.addOrReplaceChild("rFluke", CubeListBuilder.create()
                .texOffs(174, 53).addBox(0.05F, -1.0F, -2.94F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.05F, -0.29F, 0.0F))
                .texOffs(0, 61).addBox(-1.8833F, -1.0F, -2.7169F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.1167F, -0.37F, 0.0481F))
                .texOffs(18, 61).addBox(-3.65F, -1.0F, -2.4231F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.1167F, -0.37F, -0.0081F))
                .texOffs(36, 61).addBox(-5.4167F, -1.0F, -2.3091F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.1167F, -0.29F, -0.2441F))
                .texOffs(170, 62).addBox(-7.1833F, -1.0F, -1.8899F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.1167F, -0.29F, -0.1749F))
                .texOffs(200, 69).addBox(-8.95F, -1.0F, -1.1546F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1167F, -0.25F, 0.2104F))
                .texOffs(24, 70).addBox(-10.7167F, -1.0F, -1.058F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.1167F, -0.25F, -0.043F)),
                PartPose.offsetAndRotation(-0.6F, 0.0F, 1.4F, 0.0F, 0.42F, 0.0F));
        PartDefinition lFlipper = body.addOrReplaceChild("lFlipper", CubeListBuilder.create()
                .texOffs(62, 43).addBox(-1.725F, -0.8375F, -3.392F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.225F, -0.1675F, -0.2F))
                .texOffs(80, 61).addBox(-1.725F, -0.1375F, -2.872F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.265F, -0.2025F, 0.13F))
                .texOffs(82, 43).addBox(0.075F, -0.8375F, -3.1093F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.075F, -0.1275F, -0.0845F))
                .texOffs(102, 43).addBox(0.075F, -0.1375F, -3.1093F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.035F, -0.2025F, -0.2345F))
                .texOffs(122, 43).addBox(2.175F, -0.8375F, -2.7004F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.075F, -0.0875F, -0.01F))
                .texOffs(142, 43).addBox(2.175F, -0.1375F, -2.7004F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.035F, -0.1625F, -0.16F))
                .texOffs(162, 43).addBox(4.275F, -0.8375F, -2.5544F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.075F, -0.1275F, -0.1984F))
                .texOffs(98, 61).addBox(4.275F, -0.1375F, -2.0544F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.035F, -0.2025F, 0.1516F)),
                PartPose.offsetAndRotation(5.8411F, 3.715F, -7.41F, 0.0F, -0.5F, 0.35F));
        lFlipper.addOrReplaceChild("lFlipperTip", CubeListBuilder.create()
                .texOffs(116, 61).addBox(1.125F, -0.8375F, -2.1379F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.075F, -0.0875F, -0.1163F))
                .texOffs(54, 69).addBox(1.125F, -0.1375F, -1.6379F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.035F, -0.1625F, 0.2337F))
                .texOffs(104, 69).addBox(3.225F, -0.8375F, -1.4585F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.075F, -0.1275F, 0.2287F))
                .texOffs(118, 69).addBox(3.225F, -0.1375F, -1.4585F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.035F, -0.2025F, 0.0787F)),
                PartPose.offsetAndRotation(5.25F, 0.0F, 0.0F, 0.0F, -0.1F, -0.5F));
        PartDefinition rFlipper = body.addOrReplaceChild("rFlipper", CubeListBuilder.create()
                .texOffs(0, 52).addBox(-0.225F, -0.8375F, -3.392F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.225F, -0.1675F, -0.2F))
                .texOffs(134, 61).addBox(-0.225F, -0.1375F, -2.872F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.265F, -0.2025F, 0.13F))
                .texOffs(20, 52).addBox(-2.025F, -0.8375F, -3.1093F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.075F, -0.1275F, -0.0845F))
                .texOffs(40, 52).addBox(-2.025F, -0.1375F, -3.1093F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.035F, -0.2025F, -0.2345F))
                .texOffs(60, 52).addBox(-4.125F, -0.8375F, -2.7004F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.075F, -0.0875F, -0.01F))
                .texOffs(80, 52).addBox(-4.125F, -0.1375F, -2.7004F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.035F, -0.1625F, -0.16F))
                .texOffs(100, 52).addBox(-6.225F, -0.8375F, -2.5544F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.075F, -0.1275F, -0.1984F))
                .texOffs(152, 61).addBox(-6.225F, -0.1375F, -2.0544F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.035F, -0.2025F, 0.1516F)),
                PartPose.offsetAndRotation(-5.8411F, 3.715F, -7.41F, 0.0F, 0.5F, -0.35F));
        rFlipper.addOrReplaceChild("rFlipperTip", CubeListBuilder.create()
                .texOffs(192, 61).addBox(-3.075F, -0.8375F, -2.1379F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.075F, -0.0875F, -0.1163F))
                .texOffs(70, 69).addBox(-3.075F, -0.1375F, -1.6379F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.035F, -0.1625F, 0.2337F))
                .texOffs(132, 69).addBox(-5.175F, -0.8375F, -1.4585F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.075F, -0.1275F, 0.2287F))
                .texOffs(146, 69).addBox(-5.175F, -0.1375F, -1.4585F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.035F, -0.2025F, 0.0787F)),
                PartPose.offsetAndRotation(-5.25F, 0.0F, 0.0F, 0.0F, 0.1F, 0.5F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
