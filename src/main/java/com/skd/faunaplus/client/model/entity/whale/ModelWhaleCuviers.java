/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.whale;

import com.skd.faunaplus.entity.EntityWhale;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelWhaleCuviers<T extends EntityWhale> extends ModelWhaleBase<T> {

    private static final Style STYLE = new Style(0.9F, 4F, Idle.DIVE, Hit.RAM, 0F);

    public ModelWhaleCuviers(ModelPart root) {
        super(root, STYLE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(168, 29).addBox(-5.0F, -10.3839F, -25.05F, 10.0F, 22.0F, 5.0F, new CubeDeformation(0.0232F, -0.1463F, -0.13F))
                .texOffs(178, 81).addBox(-8.0F, -8.3839F, -25.05F, 16.0F, 18.0F, 5.0F, new CubeDeformation(0.0371F, 0.1171F, -0.05F))
                .texOffs(164, 142).addBox(-10.0F, -5.3839F, -25.05F, 20.0F, 12.0F, 5.0F, new CubeDeformation(0.0464F, -0.139F, -0.09F))
                .texOffs(200, 0).addBox(-5.5F, -10.9476F, -20.45F, 11.0F, 23.0F, 5.0F, new CubeDeformation(-0.0989F, 0.19F, -0.13F))
                .texOffs(0, 57).addBox(-8.5F, -9.4476F, -20.45F, 17.0F, 20.0F, 5.0F, new CubeDeformation(0.1418F, -0.1804F, -0.05F))
                .texOffs(56, 142).addBox(-11.0F, -5.9476F, -20.45F, 22.0F, 13.0F, 5.0F, new CubeDeformation(-0.1978F, -0.1874F, -0.09F))
                .texOffs(136, 0).addBox(-5.5F, -12.0948F, -15.85F, 11.0F, 25.0F, 5.0F, new CubeDeformation(0.2008F, -0.2265F, -0.13F))
                .texOffs(64, 56).addBox(-9.0F, -10.1548F, -15.85F, 18.0F, 21.0F, 5.0F, new CubeDeformation(0.1213F, -0.2566F, -0.05F))
                .texOffs(80, 124).addBox(-11.5F, -6.0548F, -15.85F, 23.0F, 13.0F, 5.0F, new CubeDeformation(-0.0984F, 0.1493F, -0.09F))
                .texOffs(34, 0).addBox(-6.0F, -12.2995F, -11.25F, 12.0F, 25.0F, 5.0F, new CubeDeformation(-0.1472F, 0.0193F, -0.13F))
                .texOffs(64, 30).addBox(-9.5F, -10.3395F, -11.25F, 19.0F, 21.0F, 5.0F, new CubeDeformation(-0.1355F, -0.0302F, -0.05F))
                .texOffs(158, 123).addBox(-11.5F, -6.7595F, -11.25F, 23.0F, 14.0F, 5.0F, new CubeDeformation(0.2057F, -0.218F, -0.09F))
                .texOffs(68, 0).addBox(-6.0F, -12.4549F, -6.65F, 12.0F, 25.0F, 5.0F, new CubeDeformation(-0.0396F, 0.2139F, -0.13F))
                .texOffs(112, 30).addBox(-9.5F, -10.4749F, -6.65F, 19.0F, 21.0F, 5.0F, new CubeDeformation(0.0366F, 0.1565F, -0.05F))
                .texOffs(178, 104).addBox(-12.0F, -6.9349F, -6.65F, 24.0F, 14.0F, 5.0F, new CubeDeformation(-0.0792F, -0.1237F, -0.09F)),
                PartPose.offset(0.0F, 11.2F, -7.7F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 225).addBox(-3.0F, 2.444F, -20.6F, 6.0F, 1.0F, 4.0F, new CubeDeformation(-0.1176F, -0.3F, -0.14F))
                .texOffs(82, 212).addBox(-2.0F, -0.1102F, -21.1F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-0.02F, -0.0258F, -0.18F))
                .texOffs(122, 211).addBox(-3.0F, 0.0309F, -21.1F, 6.0F, 3.0F, 4.0F, new CubeDeformation(0.168F, -0.1269F, -0.14F))
                .texOffs(198, 218).addBox(-4.0F, 0.778F, -21.1F, 8.0F, 2.0F, 4.0F, new CubeDeformation(-0.04F, 0.166F, -0.1F))
                .texOffs(198, 224).addBox(-4.5F, 2.188F, -17.1F, 9.0F, 1.0F, 4.0F, new CubeDeformation(-0.0112F, -0.3F, -0.14F))
                .texOffs(0, 202).addBox(-3.0F, -2.4267F, -17.6F, 6.0F, 5.0F, 4.0F, new CubeDeformation(-0.1655F, 0.0347F, -0.18F))
                .texOffs(164, 201).addBox(-4.5F, -2.2007F, -17.6F, 9.0F, 5.0F, 4.0F, new CubeDeformation(0.0351F, -0.1513F, -0.14F))
                .texOffs(182, 210).addBox(-5.5F, -1.2945F, -17.6F, 11.0F, 4.0F, 4.0F, new CubeDeformation(0.1689F, -0.0175F, -0.1F))
                .texOffs(0, 104).addBox(-3.5F, -6.0837F, -14.0167F, 7.0F, 15.0F, 5.0F, new CubeDeformation(0.119F, -0.1104F, -0.0967F))
                .texOffs(214, 159).addBox(-6.0F, -4.5837F, -14.0167F, 12.0F, 12.0F, 5.0F, new CubeDeformation(-0.2095F, 0.2073F, -0.0167F))
                .texOffs(42, 176).addBox(-7.0F, -2.5837F, -14.0167F, 14.0F, 8.0F, 5.0F, new CubeDeformation(0.2381F, -0.0096F, -0.0567F))
                .texOffs(220, 81).addBox(-4.0F, -8.1748F, -9.35F, 8.0F, 18.0F, 5.0F, new CubeDeformation(0.2166F, -0.0349F, -0.0967F))
                .texOffs(64, 103).addBox(-6.5F, -6.6748F, -9.35F, 13.0F, 15.0F, 5.0F, new CubeDeformation(0.2466F, 0.0307F, -0.0167F))
                .texOffs(94, 175).addBox(-8.5F, -4.1748F, -9.35F, 17.0F, 10.0F, 5.0F, new CubeDeformation(-0.0667F, -0.1588F, -0.0567F))
                .texOffs(156, 56).addBox(-4.5F, -9.3201F, -4.6833F, 9.0F, 20.0F, 5.0F, new CubeDeformation(0.1541F, 0.0127F, -0.0967F))
                .texOffs(0, 82).addBox(-7.5F, -7.8201F, -4.6833F, 15.0F, 17.0F, 5.0F, new CubeDeformation(-0.0535F, -0.0893F, -0.0167F))
                .texOffs(0, 160).addBox(-9.5F, -4.8201F, -4.6833F, 19.0F, 11.0F, 5.0F, new CubeDeformation(-0.1919F, -0.0931F, -0.0567F))
                .texOffs(250, 210).addBox(7.9745F, 0.792F, -8.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(250, 214).addBox(-8.9745F, 0.792F, -8.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.2F))
                .texOffs(190, 225).addBox(-1.5F, -8.818F, -5.9F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, 0.1F)),
                PartPose.offset(0.0F, 0.0F, -25.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(122, 218).addBox(-2.0F, 0.7218F, -7.1F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-0.1388F, 0.0458F, -0.18F))
                .texOffs(142, 211).addBox(-3.0F, 0.5749F, -7.1F, 6.0F, 3.0F, 4.0F, new CubeDeformation(-0.0221F, -0.0611F, -0.14F))
                .texOffs(222, 218).addBox(-3.5F, 0.817F, -7.1F, 7.0F, 2.0F, 4.0F, new CubeDeformation(0.2224F, 0.221F, -0.1F))
                .texOffs(20, 225).addBox(-3.0F, 0.166F, -6.6F, 6.0F, 1.0F, 4.0F, new CubeDeformation(-0.0776F, -0.27F, -0.1F))
                .texOffs(164, 210).addBox(-2.5F, 0.3311F, -3.6F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.1644F, -0.1689F, -0.18F))
                .texOffs(40, 211).addBox(-4.5F, 0.5782F, -3.6F, 9.0F, 4.0F, 4.0F, new CubeDeformation(-0.237F, 0.1982F, -0.14F))
                .texOffs(212, 210).addBox(-5.5F, 0.1965F, -3.6F, 11.0F, 4.0F, 4.0F, new CubeDeformation(-0.1712F, -0.1435F, -0.1F))
                .texOffs(224, 224).addBox(-4.5F, -0.11F, -3.1F, 9.0F, 1.0F, 4.0F, new CubeDeformation(0.0288F, -0.25F, -0.1F))
                .texOffs(250, 218).addBox(0.9F, 0.02F, -6.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.22F, 0.0F))
                .texOffs(250, 221).addBox(-1.9F, 0.02F, -6.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.22F, 0.0F)),
                PartPose.offset(0.0F, 2.548F, -14.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.0F, -13.0037F, 0.025F, 12.0F, 26.0F, 5.0F, new CubeDeformation(-0.001F, -0.2021F, -0.055F))
                .texOffs(200, 28).addBox(-9.5F, -11.0037F, 0.025F, 19.0F, 22.0F, 5.0F, new CubeDeformation(0.0984F, -0.2498F, 0.025F))
                .texOffs(100, 105).addBox(-12.0F, -7.0037F, 0.025F, 24.0F, 14.0F, 5.0F, new CubeDeformation(-0.002F, -0.0891F, -0.015F))
                .texOffs(102, 0).addBox(-6.0F, -12.6813F, 4.775F, 12.0F, 25.0F, 5.0F, new CubeDeformation(-0.1601F, -0.0229F, -0.055F))
                .texOffs(198, 55).addBox(-9.5F, -10.6813F, 4.775F, 19.0F, 21.0F, 5.0F, new CubeDeformation(-0.1562F, -0.0192F, 0.025F))
                .texOffs(0, 142).addBox(-11.5F, -6.6613F, 4.775F, 23.0F, 13.0F, 5.0F, new CubeDeformation(0.1797F, 0.2177F, -0.015F))
                .texOffs(168, 0).addBox(-5.5F, -12.5365F, 9.525F, 11.0F, 24.0F, 5.0F, new CubeDeformation(0.0F, -0.1997F, -0.055F))
                .texOffs(110, 56).addBox(-9.0F, -10.5365F, 9.525F, 18.0F, 20.0F, 5.0F, new CubeDeformation(-0.2F, -0.0877F, 0.025F))
                .texOffs(110, 142).addBox(-11.0F, -6.9965F, 9.525F, 22.0F, 13.0F, 5.0F, new CubeDeformation(0.0F, -0.1678F, -0.015F))
                .texOffs(34, 30).addBox(-5.0F, -11.8928F, 14.275F, 10.0F, 22.0F, 5.0F, new CubeDeformation(0.108F, 0.0357F, -0.055F))
                .texOffs(110, 81).addBox(-8.0F, -10.3928F, 14.275F, 16.0F, 19.0F, 5.0F, new CubeDeformation(0.1727F, -0.23F, 0.025F))
                .texOffs(164, 159).addBox(-10.0F, -6.8528F, 14.275F, 20.0F, 12.0F, 5.0F, new CubeDeformation(0.2159F, -0.0807F, -0.015F)),
                PartPose.offset(0.0F, 0.0F, -2.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(152, 81).addBox(-4.5F, -11.1626F, 0.15F, 9.0F, 20.0F, 4.0F, new CubeDeformation(0.1489F, 0.1513F, 0.07F))
                .texOffs(64, 82).addBox(-7.5F, -9.6626F, 0.15F, 15.0F, 17.0F, 4.0F, new CubeDeformation(-0.0618F, 0.0271F, 0.15F))
                .texOffs(94, 160).addBox(-9.5F, -6.6626F, 0.15F, 19.0F, 11.0F, 4.0F, new CubeDeformation(-0.2022F, -0.0183F, 0.11F))
                .texOffs(40, 82).addBox(-4.0F, -10.3872F, 4.15F, 8.0F, 18.0F, 4.0F, new CubeDeformation(0.1376F, 0.1679F, 0.07F))
                .texOffs(46, 123).addBox(-6.5F, -8.8872F, 4.15F, 13.0F, 15.0F, 4.0F, new CubeDeformation(0.1202F, 0.2011F, 0.15F))
                .texOffs(0, 176).addBox(-8.5F, -6.3872F, 4.15F, 17.0F, 10.0F, 4.0F, new CubeDeformation(-0.2248F, -0.0493F, 0.11F))
                .texOffs(24, 104).addBox(-3.5F, -9.6024F, 8.15F, 7.0F, 16.0F, 4.0F, new CubeDeformation(0.1092F, 0.1554F, 0.07F))
                .texOffs(214, 123).addBox(-6.0F, -8.6024F, 8.15F, 12.0F, 14.0F, 4.0F, new CubeDeformation(-0.2252F, -0.1495F, 0.15F))
                .texOffs(162, 176).addBox(-7.0F, -6.1024F, 8.15F, 14.0F, 9.0F, 4.0F, new CubeDeformation(0.2185F, -0.0961F, 0.11F))
                .texOffs(214, 141).addBox(-3.0F, -8.8231F, 12.15F, 6.0F, 14.0F, 4.0F, new CubeDeformation(0.1096F, 0.21F, 0.07F))
                .texOffs(48, 160).addBox(-5.0F, -7.8231F, 12.15F, 10.0F, 12.0F, 4.0F, new CubeDeformation(-0.0247F, 0.0564F, 0.15F))
                .texOffs(138, 189).addBox(-6.0F, -5.8231F, 12.15F, 12.0F, 8.0F, 4.0F, new CubeDeformation(0.2192F, -0.1066F, 0.11F)),
                PartPose.offset(0.0F, 0.0F, 19.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(76, 160).addBox(-2.5F, -8.059F, 0.15F, 5.0F, 12.0F, 4.0F, new CubeDeformation(0.0804F, 0.2359F, 0.07F))
                .texOffs(138, 175).addBox(-4.0F, -7.059F, 0.15F, 8.0F, 10.0F, 4.0F, new CubeDeformation(0.1286F, 0.2381F, 0.15F))
                .texOffs(80, 190).addBox(-5.0F, -5.559F, 0.15F, 10.0F, 7.0F, 4.0F, new CubeDeformation(0.1607F, -0.1326F, 0.11F))
                .texOffs(140, 160).addBox(-2.0F, -7.7671F, 4.15F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.089F, -0.1833F, 0.07F))
                .texOffs(42, 189).addBox(-3.5F, -6.7671F, 4.15F, 7.0F, 9.0F, 4.0F, new CubeDeformation(-0.1576F, -0.034F, 0.15F))
                .texOffs(104, 201).addBox(-4.0F, -5.2671F, 4.15F, 8.0F, 6.0F, 4.0F, new CubeDeformation(0.178F, -0.129F, 0.11F))
                .texOffs(80, 176).addBox(-1.5F, -6.9205F, 8.15F, 3.0F, 9.0F, 4.0F, new CubeDeformation(0.2232F, 0.0498F, 0.07F))
                .texOffs(222, 189).addBox(-3.0F, -6.4005F, 8.15F, 6.0F, 8.0F, 4.0F, new CubeDeformation(-0.2429F, -0.1614F, 0.15F))
                .texOffs(190, 201).addBox(-3.5F, -4.9005F, 8.15F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.0536F, -0.0323F, 0.11F)),
                PartPose.offset(0.0F, 0.0F, 16.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(64, 189).addBox(-1.5F, -6.4751F, -0.1F, 3.0F, 8.0F, 5.0F, new CubeDeformation(-0.0482F, -0.0465F, -0.18F))
                .texOffs(0, 190).addBox(-2.5F, -5.9751F, -0.1F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.1772F, -0.179F, -0.1F))
                .texOffs(212, 201).addBox(-3.0F, -4.4751F, -0.1F, 6.0F, 4.0F, 5.0F, new CubeDeformation(-0.0964F, 0.1349F, -0.14F))
                .texOffs(242, 189).addBox(-1.0F, -6.0493F, 4.75F, 2.0F, 7.0F, 4.0F, new CubeDeformation(0.2081F, -0.1472F, 0.17F))
                .texOffs(148, 201).addBox(-2.0F, -5.5293F, 4.75F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.067F, -0.1669F, 0.25F))
                .texOffs(104, 211).addBox(-2.5F, -4.5293F, 4.75F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.0837F, -0.1787F, 0.21F)),
                PartPose.offset(0.0F, 0.0F, 12.0F));
        PartDefinition flukes = tail3.addOrReplaceChild("flukes", CubeListBuilder.create()
                .texOffs(62, 202).addBox(-1.5F, -1.5F, -0.82F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.228F, 0.12F, 0.18F)),
                PartPose.offset(0.0F, -2.56F, 8.4F));
        flukes.addOrReplaceChild("lFluke", CubeListBuilder.create()
                .texOffs(198, 176).addBox(-2.05F, -1.0F, -4.652F, 2.0F, 2.0F, 11.0F, new CubeDeformation(0.05F, -0.18F, -0.2F))
                .texOffs(170, 189).addBox(-0.0833F, -1.0F, -4.0463F, 3.0F, 2.0F, 10.0F, new CubeDeformation(-0.0833F, -0.1F, 0.1407F))
                .texOffs(108, 190).addBox(2.75F, -1.0F, -3.5214F, 3.0F, 2.0F, 9.0F, new CubeDeformation(-0.0833F, -0.18F, 0.1356F))
                .texOffs(20, 190).addBox(5.5833F, -1.0F, -3.1177F, 3.0F, 2.0F, 8.0F, new CubeDeformation(-0.0833F, -0.1F, 0.0093F))
                .texOffs(42, 202).addBox(8.4167F, -1.0F, -2.7959F, 3.0F, 2.0F, 7.0F, new CubeDeformation(-0.0833F, -0.1F, -0.1989F))
                .texOffs(138, 218).addBox(11.25F, -1.0F, -2.0382F, 3.0F, 2.0F, 5.0F, new CubeDeformation(-0.0833F, -0.1F, 0.0288F))
                .texOffs(64, 225).addBox(14.0833F, -1.0F, -1.3342F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.0833F, -0.1F, 0.2028F)),
                PartPose.offsetAndRotation(0.6F, 0.0F, 2.12F, 0.0F, -0.5F, 0.0F));
        flukes.addOrReplaceChild("rFluke", CubeListBuilder.create()
                .texOffs(224, 176).addBox(0.05F, -1.0F, -4.652F, 2.0F, 2.0F, 11.0F, new CubeDeformation(0.05F, -0.22F, -0.2F))
                .texOffs(196, 189).addBox(-2.9167F, -1.0F, -4.0463F, 3.0F, 2.0F, 10.0F, new CubeDeformation(-0.0833F, -0.14F, 0.1407F))
                .texOffs(80, 201).addBox(-5.75F, -1.0F, -3.5214F, 3.0F, 2.0F, 9.0F, new CubeDeformation(-0.0833F, -0.14F, 0.1356F))
                .texOffs(20, 200).addBox(-8.5833F, -1.0F, -3.1177F, 3.0F, 2.0F, 8.0F, new CubeDeformation(-0.0833F, -0.1F, 0.0093F))
                .texOffs(20, 210).addBox(-11.4167F, -1.0F, -2.7959F, 3.0F, 2.0F, 7.0F, new CubeDeformation(-0.0833F, -0.1F, -0.1989F))
                .texOffs(182, 218).addBox(-14.25F, -1.0F, -2.0382F, 3.0F, 2.0F, 5.0F, new CubeDeformation(-0.0833F, -0.1F, 0.0288F))
                .texOffs(124, 225).addBox(-17.0833F, -1.0F, -1.3342F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.0833F, -0.1F, 0.2028F)),
                PartPose.offsetAndRotation(-0.6F, 0.0F, 2.12F, 0.0F, 0.5F, 0.0F));
        tail1.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(128, 201).addBox(-1.0F, -0.25F, -3.328F, 2.0F, 2.0F, 8.0F, new CubeDeformation(-0.2F, -0.25F, 0.2F))
                .texOffs(234, 201).addBox(-1.0F, -1.2F, -3.2905F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.2F, 0.2F, 0.0527F))
                .texOffs(0, 211).addBox(-1.0F, -2.6F, -2.8882F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, 0.2F, 0.0854F))
                .texOffs(66, 212).addBox(-1.0F, -4.0F, -2.598F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F, 0.2F, 0.006F))
                .texOffs(0, 219).addBox(-1.0F, -5.4F, -2.3836F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, 0.2F, -0.1492F))
                .texOffs(136, 225).addBox(-1.0F, -6.8F, -1.7285F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, 0.2F, 0.1363F)),
                PartPose.offsetAndRotation(0.0F, -11.3139F, 2.0F, -0.6F, 0.0F, 0.0F));
        PartDefinition lFlipper = body.addOrReplaceChild("lFlipper", CubeListBuilder.create()
                .texOffs(14, 219).addBox(-1.725F, -0.86F, -2.14F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.225F, -0.1F, -0.04F))
                .texOffs(28, 219).addBox(-1.725F, -0.11F, -2.12F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.265F, -0.18F, -0.17F))
                .texOffs(42, 219).addBox(0.075F, -0.86F, -2.0526F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.075F, -0.06F, -0.0626F))
                .texOffs(56, 219).addBox(0.075F, -0.11F, -2.0726F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.035F, -0.14F, -0.2326F))
                .texOffs(168, 219).addBox(2.175F, -0.86F, -1.5313F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.075F, -0.1F, 0.2387F))
                .texOffs(168, 224).addBox(2.175F, -0.11F, -1.5313F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.035F, -0.18F, 0.0887F))
                .texOffs(40, 225).addBox(4.275F, -0.86F, -1.5577F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.075F, -0.14F, -0.0077F))
                .texOffs(52, 225).addBox(4.275F, -0.11F, -1.5577F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.035F, -0.18F, -0.1577F)),
                PartPose.offsetAndRotation(8.74F, 7.5008F, -19.0F, 0.0F, -0.8F, 0.6F));
        lFlipper.addOrReplaceChild("lFlipperTip", CubeListBuilder.create()
                .texOffs(146, 225).addBox(1.125F, -0.86F, -1.1162F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.075F, -0.18F, 0.2138F))
                .texOffs(156, 225).addBox(1.125F, -0.11F, -1.1162F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.035F, -0.22F, 0.0638F))
                .texOffs(180, 225).addBox(3.225F, -0.86F, -1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.075F, -0.22F, -0.09F))
                .texOffs(136, 229).addBox(3.225F, -0.11F, -1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.035F, -0.18F, -0.24F)),
                PartPose.offsetAndRotation(5.25F, 0.0F, 0.0F, 0.0F, -0.15F, 0.0F));
        PartDefinition rFlipper = body.addOrReplaceChild("rFlipper", CubeListBuilder.create()
                .texOffs(70, 219).addBox(-0.225F, -0.86F, -2.14F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.225F, -0.1F, -0.04F))
                .texOffs(84, 219).addBox(-0.225F, -0.11F, -2.12F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.265F, -0.18F, -0.17F))
                .texOffs(98, 219).addBox(-2.025F, -0.86F, -2.0526F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.075F, -0.06F, -0.0626F))
                .texOffs(154, 219).addBox(-2.025F, -0.11F, -2.0726F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.035F, -0.14F, -0.2326F))
                .texOffs(76, 225).addBox(-4.125F, -0.86F, -1.5313F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.075F, -0.1F, 0.2387F))
                .texOffs(88, 225).addBox(-4.125F, -0.11F, -1.5313F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.035F, -0.18F, 0.0887F))
                .texOffs(100, 225).addBox(-6.225F, -0.86F, -1.5577F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.075F, -0.14F, -0.0077F))
                .texOffs(112, 225).addBox(-6.225F, -0.11F, -1.5577F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.035F, -0.18F, -0.1577F)),
                PartPose.offsetAndRotation(-8.74F, 7.5008F, -19.0F, 0.0F, 0.8F, -0.6F));
        rFlipper.addOrReplaceChild("rFlipperTip", CubeListBuilder.create()
                .texOffs(146, 229).addBox(-3.075F, -0.86F, -1.1162F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.075F, -0.18F, 0.2138F))
                .texOffs(156, 229).addBox(-3.075F, -0.11F, -1.1162F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.035F, -0.22F, 0.0638F))
                .texOffs(166, 229).addBox(-5.175F, -0.86F, -1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.075F, -0.22F, -0.09F))
                .texOffs(176, 229).addBox(-5.175F, -0.11F, -1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.035F, -0.18F, -0.24F)),
                PartPose.offsetAndRotation(-5.25F, 0.0F, 0.0F, 0.0F, 0.15F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
