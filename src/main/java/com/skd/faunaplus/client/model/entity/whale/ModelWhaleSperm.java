/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.whale;

import com.skd.faunaplus.entity.EntityWhale;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelWhaleSperm<T extends EntityWhale> extends ModelWhaleBase<T> {

    private static final Style STYLE = new Style(0.6F, 8F, Idle.ROLL, Hit.BITE, 0F);

    public ModelWhaleSperm(ModelPart root) {
        super(root, STYLE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(422, 0).addBox(-11.5F, -31.6432F, -45.89F, 23.0F, 60.0F, 12.0F, new CubeDeformation(-0.0947F, -0.0432F, -0.25F))
                .texOffs(860, 69).addBox(-19.0F, -29.1832F, -45.89F, 38.0F, 55.0F, 12.0F, new CubeDeformation(-0.1813F, -0.2029F, -0.17F))
                .texOffs(0, 192).addBox(-24.5F, -23.6832F, -45.89F, 49.0F, 44.0F, 12.0F, new CubeDeformation(0.0214F, 0.1977F, -0.13F))
                .texOffs(616, 333).addBox(-28.5F, -15.6832F, -45.89F, 57.0F, 28.0F, 12.0F, new CubeDeformation(0.0132F, -0.2015F, -0.21F))
                .texOffs(140, 0).addBox(-11.5F, -31.5195F, -34.45F, 23.0F, 62.0F, 12.0F, new CubeDeformation(0.0399F, 0.1205F, -0.25F))
                .texOffs(658, 0).addBox(-19.0F, -29.0395F, -34.45F, 38.0F, 57.0F, 12.0F, new CubeDeformation(0.0409F, -0.1621F, -0.17F))
                .texOffs(0, 134).addBox(-25.0F, -23.5395F, -34.45F, 50.0F, 46.0F, 12.0F, new CubeDeformation(-0.1892F, 0.044F, -0.13F))
                .texOffs(330, 294).addBox(-29.0F, -15.0395F, -34.45F, 58.0F, 29.0F, 12.0F, new CubeDeformation(-0.1502F, -0.1754F, -0.21F))
                .texOffs(0, 0).addBox(-11.5F, -31.5F, -23.01F, 23.0F, 63.0F, 12.0F, new CubeDeformation(0.1F, 0.18F, -0.25F))
                .texOffs(492, 0).addBox(-19.0F, -29.0F, -23.01F, 38.0F, 58.0F, 12.0F, new CubeDeformation(0.14F, -0.1712F, -0.17F))
                .texOffs(0, 75).addBox(-25.0F, -23.5F, -23.01F, 50.0F, 47.0F, 12.0F, new CubeDeformation(-0.06F, -0.0568F, -0.13F))
                .texOffs(758, 294).addBox(-29.0F, -14.5F, -23.01F, 58.0F, 29.0F, 12.0F, new CubeDeformation(0.0F, 0.0728F, -0.21F))
                .texOffs(70, 0).addBox(-11.5F, -31.527F, -11.57F, 23.0F, 63.0F, 12.0F, new CubeDeformation(0.0326F, 0.0568F, -0.25F))
                .texOffs(758, 0).addBox(-19.0F, -28.527F, -11.57F, 38.0F, 57.0F, 12.0F, new CubeDeformation(0.0289F, 0.2166F, -0.17F))
                .texOffs(346, 133).addBox(-25.0F, -23.527F, -11.57F, 50.0F, 47.0F, 12.0F, new CubeDeformation(-0.2048F, -0.148F, -0.13F))
                .texOffs(0, 295).addBox(-29.0F, -14.507F, -11.57F, 58.0F, 29.0F, 12.0F, new CubeDeformation(-0.1684F, -0.0039F, -0.21F))
                .texOffs(210, 0).addBox(-11.5F, -31.1016F, -0.13F, 23.0F, 62.0F, 12.0F, new CubeDeformation(-0.1383F, 0.2341F, -0.25F))
                .texOffs(858, 0).addBox(-18.5F, -28.6016F, -0.13F, 37.0F, 57.0F, 12.0F, new CubeDeformation(0.2468F, -0.077F, -0.17F))
                .texOffs(206, 134).addBox(-24.5F, -23.1016F, -0.13F, 49.0F, 46.0F, 12.0F, new CubeDeformation(-0.0723F, 0.1132F, -0.13F))
                .texOffs(140, 295).addBox(-28.5F, -14.6016F, -0.13F, 57.0F, 29.0F, 12.0F, new CubeDeformation(-0.0957F, -0.1323F, -0.21F)),
                PartPose.offset(0.0F, -7.7F, -30.7F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(960, 127).addBox(-9.0F, -30.1074F, -85.715F, 18.0F, 45.0F, 13.0F, new CubeDeformation(0.1567F, -0.1879F, -0.035F))
                .texOffs(566, 190).addBox(-15.0F, -28.1074F, -85.715F, 30.0F, 41.0F, 13.0F, new CubeDeformation(0.1086F, -0.196F, 0.045F))
                .texOffs(112, 248).addBox(-19.5F, -24.1074F, -85.715F, 39.0F, 33.0F, 13.0F, new CubeDeformation(0.1869F, 0.0109F, 0.085F))
                .texOffs(902, 373).addBox(-23.0F, -18.1074F, -85.715F, 46.0F, 21.0F, 13.0F, new CubeDeformation(-0.1082F, -0.2364F, 0.005F))
                .texOffs(790, 483).addBox(-4.5F, 15.1678F, -72.417F, 9.0F, 1.0F, 12.0F, new CubeDeformation(-0.2104F, -0.3F, -0.027F))
                .texOffs(206, 74).addBox(-10.5F, -32.2264F, -72.917F, 21.0F, 48.0F, 12.0F, new CubeDeformation(-0.2408F, -0.1058F, -0.107F))
                .texOffs(426, 192).addBox(-17.0F, -29.7264F, -72.917F, 34.0F, 43.0F, 12.0F, new CubeDeformation(-0.0723F, 0.2437F, -0.027F))
                .texOffs(0, 248).addBox(-22.0F, -25.7264F, -72.917F, 44.0F, 35.0F, 12.0F, new CubeDeformation(0.0573F, 0.1817F, 0.013F))
                .texOffs(80, 408).addBox(-25.5F, -19.2464F, -72.917F, 51.0F, 22.0F, 12.0F, new CubeDeformation(0.148F, -0.0287F, -0.067F))
                .texOffs(876, 483).addBox(-4.5F, 15.4215F, -60.691F, 9.0F, 1.0F, 12.0F, new CubeDeformation(-0.0713F, -0.3F, -0.027F))
                .texOffs(280, 73).addBox(-10.5F, -32.9347F, -61.191F, 21.0F, 49.0F, 12.0F, new CubeDeformation(0.0374F, -0.1439F, -0.107F))
                .texOffs(122, 192).addBox(-17.5F, -30.4347F, -61.191F, 35.0F, 44.0F, 12.0F, new CubeDeformation(-0.1134F, 0.1641F, -0.027F))
                .texOffs(216, 247).addBox(-22.5F, -26.4347F, -61.191F, 45.0F, 36.0F, 12.0F, new CubeDeformation(0.1553F, 0.0235F, 0.013F))
                .texOffs(384, 374).addBox(-26.5F, -19.4347F, -61.191F, 53.0F, 22.0F, 12.0F, new CubeDeformation(-0.1566F, 0.2038F, -0.067F))
                .texOffs(918, 483).addBox(-4.5F, 15.6752F, -48.965F, 9.0F, 1.0F, 12.0F, new CubeDeformation(-0.1124F, -0.3F, -0.027F))
                .texOffs(140, 74).addBox(-10.5F, -32.8724F, -49.465F, 21.0F, 49.0F, 12.0F, new CubeDeformation(0.1952F, 0.0476F, -0.107F))
                .texOffs(652, 137).addBox(-17.5F, -30.8724F, -49.465F, 35.0F, 45.0F, 12.0F, new CubeDeformation(0.1471F, -0.1653F, -0.027F))
                .texOffs(518, 244).addBox(-23.0F, -26.4124F, -49.465F, 46.0F, 36.0F, 12.0F, new CubeDeformation(-0.0053F, 0.1948F, 0.013F))
                .texOffs(736, 373).addBox(-26.5F, -19.9124F, -49.465F, 53.0F, 23.0F, 12.0F, new CubeDeformation(0.238F, -0.1897F, -0.067F))
                .texOffs(118, 484).addBox(-4.5F, 15.9288F, -37.239F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0119F, -0.3F, -0.027F))
                .texOffs(584, 70).addBox(-11.0F, -32.7656F, -37.739F, 22.0F, 49.0F, 12.0F, new CubeDeformation(-0.2162F, 0.1944F, -0.107F))
                .texOffs(470, 135).addBox(-18.0F, -30.7856F, -37.739F, 36.0F, 45.0F, 12.0F, new CubeDeformation(-0.2068F, -0.0099F, -0.027F))
                .texOffs(904, 242).addBox(-23.0F, -26.7856F, -37.739F, 46.0F, 37.0F, 12.0F, new CubeDeformation(0.1851F, -0.2113F, 0.013F))
                .texOffs(604, 373).addBox(-27.0F, -19.7856F, -37.739F, 54.0F, 23.0F, 12.0F, new CubeDeformation(-0.0406F, -0.1314F, -0.067F))
                .texOffs(700, 496).addBox(-4.5F, 13.2742F, -25.513F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0956F, -0.3F, -0.027F))
                .texOffs(584, 131).addBox(-11.0F, -33.1129F, -26.013F, 22.0F, 47.0F, 12.0F, new CubeDeformation(-0.1288F, -0.1129F, -0.107F))
                .texOffs(330, 192).addBox(-18.0F, -31.1129F, -26.013F, 36.0F, 43.0F, 12.0F, new CubeDeformation(-0.0625F, -0.2177F, -0.027F))
                .texOffs(330, 247).addBox(-23.5F, -27.1129F, -26.013F, 47.0F, 35.0F, 12.0F, new CubeDeformation(-0.1269F, -0.1935F, 0.013F))
                .texOffs(252, 374).addBox(-27.0F, -20.6129F, -26.013F, 54.0F, 22.0F, 12.0F, new CubeDeformation(0.1781F, -0.2419F, -0.067F))
                .texOffs(348, 0).addBox(-11.0F, -32.3406F, -14.5F, 22.0F, 57.0F, 15.0F, new CubeDeformation(0.1336F, -0.0006F, -0.32F))
                .texOffs(756, 69).addBox(-18.5F, -29.8406F, -14.5F, 37.0F, 52.0F, 15.0F, new CubeDeformation(-0.1296F, -0.0656F, -0.24F))
                .texOffs(756, 136).addBox(-24.0F, -24.8406F, -14.5F, 48.0F, 42.0F, 15.0F, new CubeDeformation(-0.0628F, 0.0895F, -0.2F))
                .texOffs(616, 292).addBox(-28.0F, -16.8406F, -14.5F, 56.0F, 26.0F, 15.0F, new CubeDeformation(-0.166F, 0.1097F, -0.28F))
                .texOffs(1008, 440).addBox(27.3076F, 6.9F, -11.58F, 1.0F, 6.0F, 6.0F, new CubeDeformation(-0.325F, 0.0F, 0.0F))
                .texOffs(1008, 464).addBox(27.4026F, 8.4F, -10.08F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.27F, 0.0F, 0.0F))
                .texOffs(1008, 452).addBox(-28.3076F, 6.9F, -11.58F, 1.0F, 6.0F, 6.0F, new CubeDeformation(-0.325F, 0.0F, 0.0F))
                .texOffs(1016, 464).addBox(-28.4026F, 8.4F, -10.08F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.27F, 0.0F, 0.0F))
                .texOffs(1008, 470).addBox(3.5F, -28.7987F, -82.368F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.25F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -45.76F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(160, 484).addBox(-2.0F, 3.0478F, -58.617F, 4.0F, 1.0F, 12.0F, new CubeDeformation(-0.0282F, -0.06F, -0.107F))
                .texOffs(444, 497).addBox(-3.5F, 3.0053F, -58.617F, 7.0F, 1.0F, 12.0F, new CubeDeformation(-0.1545F, -0.0625F, -0.067F))
                .texOffs(742, 496).addBox(-4.5F, 2.9428F, -58.617F, 9.0F, 1.0F, 12.0F, new CubeDeformation(-0.0885F, -0.085F, 0.013F))
                .texOffs(746, 483).addBox(-5.0F, 2.8528F, -58.617F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.1296F, -0.135F, -0.027F))
                .texOffs(784, 496).addBox(-4.5F, 2.5378F, -58.117F, 9.0F, 1.0F, 12.0F, new CubeDeformation(-0.1704F, -0.25F, 0.013F))
                .texOffs(1008, 474).addBox(2.0396F, 0.9328F, -55.1622F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(1016, 474).addBox(-4.0396F, 0.9328F, -55.1622F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(532, 483).addBox(-2.0F, 3.0798F, -46.891F, 4.0F, 2.0F, 12.0F, new CubeDeformation(0.0275F, -0.2817F, -0.107F))
                .texOffs(482, 497).addBox(-3.5F, 3.5248F, -46.891F, 7.0F, 1.0F, 12.0F, new CubeDeformation(-0.1027F, 0.2033F, -0.067F))
                .texOffs(876, 496).addBox(-4.5F, 3.4386F, -46.891F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0311F, 0.1571F, 0.013F))
                .texOffs(700, 483).addBox(-5.5F, 3.3096F, -46.891F, 11.0F, 1.0F, 12.0F, new CubeDeformation(-0.2313F, 0.0682F, -0.027F))
                .texOffs(918, 496).addBox(-4.5F, 2.7915F, -46.391F, 9.0F, 1.0F, 12.0F, new CubeDeformation(-0.0313F, -0.25F, 0.013F))
                .texOffs(1008, 478).addBox(2.1787F, 1.1865F, -43.4362F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(1016, 478).addBox(-4.1787F, 1.1865F, -43.4362F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(564, 483).addBox(-2.0F, 3.7124F, -35.165F, 4.0F, 2.0F, 12.0F, new CubeDeformation(0.059F, 0.0973F, -0.107F))
                .texOffs(494, 483).addBox(-3.5F, 3.6403F, -35.165F, 7.0F, 2.0F, 12.0F, new CubeDeformation(-0.0506F, 0.0652F, -0.067F))
                .texOffs(452, 483).addBox(-4.5F, 3.522F, -35.165F, 9.0F, 2.0F, 12.0F, new CubeDeformation(0.0989F, -0.0132F, 0.013F))
                .texOffs(360, 483).addBox(-5.5F, 3.34F, -35.165F, 11.0F, 2.0F, 12.0F, new CubeDeformation(-0.1524F, -0.1552F, -0.027F))
                .texOffs(118, 497).addBox(-4.5F, 3.0452F, -34.665F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0476F, -0.25F, 0.013F))
                .texOffs(1004, 482).addBox(2.2576F, 1.4402F, -31.7102F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(1012, 482).addBox(-4.2576F, 1.4402F, -31.7102F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(328, 483).addBox(-2.0F, 3.9164F, -23.439F, 4.0F, 3.0F, 12.0F, new CubeDeformation(0.1168F, 0.0476F, -0.107F))
                .texOffs(80, 483).addBox(-3.5F, 3.8241F, -23.439F, 7.0F, 3.0F, 12.0F, new CubeDeformation(0.0186F, -0.0048F, -0.067F))
                .texOffs(0, 483).addBox(-4.5F, 3.6674F, -23.439F, 9.0F, 3.0F, 12.0F, new CubeDeformation(0.137F, -0.1214F, 0.013F))
                .texOffs(406, 483).addBox(-5.5F, 3.9224F, -23.439F, 11.0F, 2.0F, 12.0F, new CubeDeformation(-0.1081F, 0.1735F, -0.027F))
                .texOffs(360, 497).addBox(-4.5F, 3.2988F, -22.939F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0919F, -0.25F, 0.013F))
                .texOffs(1004, 486).addBox(2.3019F, 1.6938F, -19.9842F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(1012, 486).addBox(-4.3019F, 1.6938F, -19.9842F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(934, 464).addBox(-2.0F, 1.3205F, -11.713F, 4.0F, 7.0F, 12.0F, new CubeDeformation(0.1742F, 0.1063F, -0.107F))
                .texOffs(896, 464).addBox(-3.5F, 1.1355F, -11.713F, 7.0F, 7.0F, 12.0F, new CubeDeformation(0.0875F, -0.0387F, -0.067F))
                .texOffs(966, 464).addBox(-4.5F, 1.3038F, -11.713F, 9.0F, 6.0F, 12.0F, new CubeDeformation(0.1746F, 0.1696F, 0.013F))
                .texOffs(838, 465).addBox(-5.5F, 1.2706F, -11.713F, 11.0F, 5.0F, 12.0F, new CubeDeformation(-0.0644F, 0.1764F, -0.027F))
                .texOffs(402, 497).addBox(-4.5F, 0.6442F, -11.213F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.1356F, -0.25F, 0.013F))
                .texOffs(1004, 490).addBox(2.3456F, -0.9608F, -8.2582F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F))
                .texOffs(1012, 490).addBox(-4.3456F, -0.9608F, -8.2582F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.235F, -0.05F)),
                PartPose.offset(0.0F, 12.88F, -14.3F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(280, 0).addBox(-11.0F, -30.7853F, 0.2275F, 22.0F, 61.0F, 12.0F, new CubeDeformation(0.0653F, 0.098F, 0.1075F))
                .texOffs(658, 69).addBox(-18.5F, -28.2853F, 0.2275F, 37.0F, 56.0F, 12.0F, new CubeDeformation(-0.2422F, -0.1558F, 0.1875F))
                .texOffs(882, 185).addBox(-24.0F, -22.7853F, 0.2275F, 48.0F, 45.0F, 12.0F, new CubeDeformation(-0.2096F, 0.1425F, 0.2275F))
                .texOffs(470, 334).addBox(-27.5F, -14.2853F, 0.2275F, 55.0F, 28.0F, 12.0F, new CubeDeformation(0.1633F, 0.0751F, 0.1475F))
                .texOffs(592, 0).addBox(-10.5F, -29.8634F, 12.3825F, 21.0F, 58.0F, 12.0F, new CubeDeformation(-0.1013F, -0.0656F, 0.1075F))
                .texOffs(492, 70).addBox(-17.0F, -27.3634F, 12.3825F, 34.0F, 53.0F, 12.0F, new CubeDeformation(0.1578F, -0.1697F, 0.1875F))
                .texOffs(216, 192).addBox(-22.5F, -22.3634F, 12.3825F, 45.0F, 43.0F, 12.0F, new CubeDeformation(-0.1429F, -0.0885F, 0.2275F))
                .texOffs(278, 335).addBox(-26.0F, -14.3634F, 12.3825F, 52.0F, 27.0F, 12.0F, new CubeDeformation(-0.0034F, -0.1902F, 0.1475F))
                .texOffs(960, 0).addBox(-9.5F, -28.6067F, 24.5375F, 19.0F, 54.0F, 12.0F, new CubeDeformation(0.0511F, -0.2359F, 0.1075F))
                .texOffs(348, 72).addBox(-16.0F, -26.1067F, 24.5375F, 32.0F, 49.0F, 12.0F, new CubeDeformation(-0.2407F, -0.1447F, 0.1875F))
                .texOffs(798, 242).addBox(-20.5F, -21.6067F, 24.5375F, 41.0F, 40.0F, 12.0F, new CubeDeformation(0.0349F, -0.1946F, 0.2275F))
                .texOffs(0, 336).addBox(-24.0F, -14.1067F, 24.5375F, 48.0F, 25.0F, 12.0F, new CubeDeformation(-0.1222F, -0.1885F, 0.1475F))
                .texOffs(960, 66).addBox(-8.5F, -26.8031F, 36.6925F, 17.0F, 49.0F, 12.0F, new CubeDeformation(0.1775F, -0.0037F, 0.1075F))
                .texOffs(124, 135).addBox(-14.5F, -24.8031F, 36.6925F, 29.0F, 45.0F, 12.0F, new CubeDeformation(-0.1822F, -0.2084F, 0.1875F))
                .texOffs(634, 244).addBox(-18.5F, -20.3031F, 36.6925F, 37.0F, 36.0F, 12.0F, new CubeDeformation(0.1566F, 0.1272F, 0.2275F))
                .texOffs(80, 373).addBox(-21.5F, -13.8031F, 36.6925F, 43.0F, 23.0F, 12.0F, new CubeDeformation(0.1937F, -0.2317F, 0.1475F)),
                PartPose.offset(0.0F, 0.0F, 11.44F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(746, 193).addBox(-8.0F, -24.9851F, 0.155F, 16.0F, 44.0F, 10.0F, new CubeDeformation(-0.2398F, 0.0478F, 0.035F))
                .texOffs(652, 194).addBox(-13.0F, -22.9851F, 0.155F, 26.0F, 40.0F, 10.0F, new CubeDeformation(-0.1957F, 0.0635F, 0.115F))
                .texOffs(904, 291).addBox(-16.5F, -19.4851F, 0.155F, 33.0F, 33.0F, 10.0F, new CubeDeformation(0.1843F, -0.1846F, 0.155F))
                .texOffs(586, 408).addBox(-19.5F, -12.9851F, 0.155F, 39.0F, 20.0F, 10.0F, new CubeDeformation(-0.0996F, 0.142F, 0.075F))
                .texOffs(518, 192).addBox(-7.0F, -23.6089F, 10.165F, 14.0F, 40.0F, 10.0F, new CubeDeformation(-0.0957F, -0.2155F, 0.035F))
                .texOffs(448, 247).addBox(-11.5F, -21.6089F, 10.165F, 23.0F, 36.0F, 10.0F, new CubeDeformation(-0.1079F, 0.0039F, 0.115F))
                .texOffs(898, 334).addBox(-15.0F, -18.1089F, 10.165F, 30.0F, 29.0F, 10.0F, new CubeDeformation(-0.1557F, 0.1405F, 0.155F))
                .texOffs(684, 437).addBox(-17.5F, -12.6089F, 10.165F, 35.0F, 18.0F, 10.0F, new CubeDeformation(-0.2392F, 0.1009F, 0.075F))
                .texOffs(732, 247).addBox(-6.0F, -21.7043F, 20.175F, 12.0F, 35.0F, 10.0F, new CubeDeformation(0.0951F, 0.2341F, 0.035F))
                .texOffs(514, 292).addBox(-10.0F, -20.2043F, 20.175F, 20.0F, 32.0F, 10.0F, new CubeDeformation(0.0569F, 0.1381F, 0.115F))
                .texOffs(200, 336).addBox(-13.0F, -17.2043F, 20.175F, 26.0F, 26.0F, 10.0F, new CubeDeformation(0.1044F, 0.1233F, 0.155F))
                .texOffs(0, 439).addBox(-15.0F, -12.2043F, 20.175F, 30.0F, 16.0F, 10.0F, new CubeDeformation(0.2377F, 0.1577F, 0.075F))
                .texOffs(574, 292).addBox(-5.5F, -20.8175F, 30.185F, 11.0F, 32.0F, 10.0F, new CubeDeformation(-0.2222F, -0.1982F, 0.035F))
                .texOffs(406, 335).addBox(-8.5F, -19.3175F, 30.185F, 17.0F, 29.0F, 10.0F, new CubeDeformation(0.2084F, -0.1203F, 0.115F))
                .texOffs(278, 408).addBox(-11.5F, -16.3175F, 30.185F, 23.0F, 23.0F, 10.0F, new CubeDeformation(-0.1527F, 0.1934F, 0.155F))
                .texOffs(476, 439).addBox(-13.0F, -12.3175F, 30.185F, 26.0F, 15.0F, 10.0F, new CubeDeformation(0.1945F, -0.2312F, 0.075F))
                .texOffs(160, 497).addBox(-2.5F, -26.9687F, 11.3296F, 5.0F, 5.0F, 8.0F, new CubeDeformation(0.0F, 0.0F, -0.1104F))
                .texOffs(520, 497).addBox(-2.5F, -24.9517F, 23.4846F, 5.0F, 5.0F, 8.0F, new CubeDeformation(0.0F, -0.18F, -0.1104F))
                .texOffs(606, 497).addBox(-2.5F, -22.6677F, 35.6396F, 5.0F, 4.0F, 8.0F, new CubeDeformation(0.0F, 0.14F, -0.1104F)),
                PartPose.offset(0.0F, 0.0F, 48.62F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(978, 334).addBox(-4.5F, -19.4315F, -0.1067F, 9.0F, 28.0F, 11.0F, new CubeDeformation(-0.0436F, -0.0881F, -0.2267F))
                .texOffs(200, 372).addBox(-7.5F, -17.9315F, -0.1067F, 15.0F, 25.0F, 11.0F, new CubeDeformation(-0.1469F, 0.1598F, -0.1467F))
                .texOffs(344, 408).addBox(-9.5F, -15.9315F, -0.1067F, 19.0F, 21.0F, 11.0F, new CubeDeformation(0.0813F, -0.2052F, -0.1067F))
                .texOffs(344, 440).addBox(-11.0F, -11.9315F, -0.1067F, 22.0F, 13.0F, 11.0F, new CubeDeformation(0.1411F, -0.1005F, -0.1867F))
                .texOffs(866, 373).addBox(-3.5F, -17.9588F, 10.38F, 7.0F, 24.0F, 11.0F, new CubeDeformation(0.2252F, 0.1767F, -0.2267F))
                .texOffs(974, 407).addBox(-6.0F, -16.9588F, 10.38F, 12.0F, 22.0F, 11.0F, new CubeDeformation(0.1466F, 0.0808F, -0.1467F))
                .texOffs(812, 408).addBox(-8.0F, -14.9588F, 10.38F, 16.0F, 18.0F, 11.0F, new CubeDeformation(0.0091F, 0.0108F, -0.1067F))
                .texOffs(80, 442).addBox(-9.5F, -11.4588F, 10.38F, 19.0F, 11.0F, 11.0F, new CubeDeformation(-0.187F, 0.1013F, -0.1867F))
                .texOffs(404, 408).addBox(-3.0F, -16.7756F, 20.8667F, 6.0F, 21.0F, 11.0F, new CubeDeformation(0.1785F, 0.1949F, -0.2267F))
                .texOffs(510, 408).addBox(-5.0F, -16.3156F, 20.8667F, 10.0F, 20.0F, 11.0F, new CubeDeformation(0.2445F, -0.2313F, -0.1467F))
                .texOffs(586, 438).addBox(-7.0F, -14.3156F, 20.8667F, 14.0F, 16.0F, 11.0F, new CubeDeformation(-0.1662F, -0.0562F, -0.1067F))
                .texOffs(140, 442).addBox(-8.0F, -11.3156F, 20.8667F, 16.0F, 10.0F, 11.0F, new CubeDeformation(-0.0538F, -0.062F, -0.1867F))
                .texOffs(632, 497).addBox(-2.5F, -20.9914F, 7.7546F, 5.0F, 4.0F, 8.0F, new CubeDeformation(0.0F, -0.04F, -0.1104F))
                .texOffs(658, 497).addBox(-2.5F, -19.4546F, 19.9096F, 5.0F, 4.0F, 8.0F, new CubeDeformation(0.0F, -0.22F, -0.1104F)),
                PartPose.offset(0.0F, 0.0F, 40.04F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(552, 408).addBox(-2.5F, -16.0743F, -0.13F, 5.0F, 19.0F, 12.0F, new CubeDeformation(0.2323F, -0.0332F, -0.25F))
                .texOffs(0, 410).addBox(-4.5F, -15.0743F, -0.13F, 9.0F, 17.0F, 12.0F, new CubeDeformation(0.0082F, 0.1147F, -0.17F))
                .texOffs(636, 438).addBox(-6.0F, -13.5743F, -0.13F, 12.0F, 14.0F, 12.0F, new CubeDeformation(-0.1256F, 0.0054F, -0.13F))
                .texOffs(140, 463).addBox(-7.0F, -11.0743F, -0.13F, 14.0F, 9.0F, 12.0F, new CubeDeformation(-0.2093F, -0.1453F, -0.21F))
                .texOffs(42, 410).addBox(-2.5F, -14.8045F, 11.66F, 5.0F, 16.0F, 11.0F, new CubeDeformation(-0.1896F, 0.2309F, 0.1F))
                .texOffs(438, 439).addBox(-4.0F, -14.3045F, 11.66F, 8.0F, 15.0F, 11.0F, new CubeDeformation(-0.1878F, -0.0099F, 0.18F))
                .texOffs(260, 441).addBox(-5.0F, -12.8045F, 11.66F, 10.0F, 12.0F, 11.0F, new CubeDeformation(-0.0326F, 0.0909F, 0.22F))
                .texOffs(260, 464).addBox(-6.0F, -10.8045F, 11.66F, 12.0F, 8.0F, 11.0F, new CubeDeformation(-0.2239F, -0.2138F, 0.14F)),
                PartPose.offset(0.0F, 0.0F, 31.46F));
        PartDefinition flukes = tail3.addOrReplaceChild("flukes", CubeListBuilder.create()
                .texOffs(840, 437).addBox(-4.0F, -4.0F, -0.8F, 8.0F, 8.0F, 20.0F, new CubeDeformation(0.176F, -0.04F, 0.2F)),
                PartPose.offset(0.0F, -6.93F, 22.28F));
        flukes.addOrReplaceChild("lFluke", CubeListBuilder.create()
                .texOffs(754, 335).addBox(-2.05F, -2.0F, -14.28F, 2.0F, 4.0F, 34.0F, new CubeDeformation(0.05F, 0.04F, 0.0F))
                .texOffs(120, 336).addBox(0.0833F, -2.0F, -13.4947F, 7.0F, 4.0F, 33.0F, new CubeDeformation(0.0833F, 0.2F, -0.0647F))
                .texOffs(902, 407).addBox(7.25F, -2.0F, -11.5853F, 7.0F, 4.0F, 29.0F, new CubeDeformation(0.0833F, 0.12F, 0.1447F))
                .texOffs(684, 408).addBox(14.4167F, -2.0F, -10.1057F, 7.0F, 4.0F, 25.0F, new CubeDeformation(0.0833F, 0.2F, -0.0757F))
                .texOffs(954, 440).addBox(21.5833F, -2.0F, -8.4163F, 7.0F, 4.0F, 20.0F, new CubeDeformation(0.0833F, 0.2F, -0.0863F))
                .texOffs(0, 465).addBox(28.75F, -2.0F, -6.4544F, 7.0F, 4.0F, 14.0F, new CubeDeformation(0.0833F, 0.2F, 0.1756F))
                .texOffs(546, 497).addBox(35.9167F, -2.0F, -4.6827F, 7.0F, 4.0F, 8.0F, new CubeDeformation(0.0833F, 0.2F, 0.2473F)),
                PartPose.offsetAndRotation(0.6F, 0.0F, 6.8F, 0.0F, -0.42F, 0.0F));
        flukes.addOrReplaceChild("rFluke", CubeListBuilder.create()
                .texOffs(826, 335).addBox(0.05F, -2.0F, -14.28F, 2.0F, 4.0F, 34.0F, new CubeDeformation(0.05F, 0.0F, 0.0F))
                .texOffs(0, 373).addBox(-7.0833F, -2.0F, -13.4947F, 7.0F, 4.0F, 33.0F, new CubeDeformation(0.0833F, 0.16F, -0.0647F))
                .texOffs(206, 408).addBox(-14.25F, -2.0F, -11.5853F, 7.0F, 4.0F, 29.0F, new CubeDeformation(0.0833F, 0.08F, 0.1447F))
                .texOffs(748, 408).addBox(-21.4167F, -2.0F, -10.1057F, 7.0F, 4.0F, 25.0F, new CubeDeformation(0.0833F, 0.16F, -0.0757F))
                .texOffs(206, 441).addBox(-28.5833F, -2.0F, -8.4163F, 7.0F, 4.0F, 20.0F, new CubeDeformation(0.0833F, 0.2F, -0.0863F))
                .texOffs(192, 465).addBox(-35.75F, -2.0F, -6.4544F, 7.0F, 4.0F, 14.0F, new CubeDeformation(0.0833F, 0.2F, 0.1756F))
                .texOffs(576, 497).addBox(-42.9167F, -2.0F, -4.6827F, 7.0F, 4.0F, 8.0F, new CubeDeformation(0.0833F, 0.2F, 0.2473F)),
                PartPose.offsetAndRotation(-0.6F, 0.0F, 6.8F, 0.0F, 0.42F, 0.0F));
        tail0.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(514, 374).addBox(-3.5F, 0.0F, -12.6F, 7.0F, 4.0F, 30.0F)
                .texOffs(438, 408).addBox(-3.5F, -2.125F, -11.7774F, 7.0F, 2.0F, 29.0F, new CubeDeformation(0.0F, 0.125F, -0.0024F))
                .texOffs(774, 437).addBox(-3.5F, -4.375F, -10.2206F, 7.0F, 2.0F, 26.0F, new CubeDeformation(0.0F, 0.125F, -0.0956F))
                .texOffs(896, 440).addBox(-3.5F, -6.625F, -8.546F, 7.0F, 2.0F, 22.0F, new CubeDeformation(0.0F, 0.125F, -0.071F))
                .texOffs(80, 464).addBox(-3.5F, -8.875F, -6.6298F, 7.0F, 2.0F, 17.0F, new CubeDeformation(0.0F, 0.125F, 0.1952F)),
                PartPose.offsetAndRotation(0.0F, -27.9018F, 34.32F, -0.5F, 0.0F, 0.0F));
        PartDefinition lFlipper = body.addOrReplaceChild("lFlipper", CubeListBuilder.create()
                .texOffs(306, 464).addBox(-3.975F, -1.9F, -7.14F, 4.0F, 2.0F, 17.0F, new CubeDeformation(0.025F, 0.06F, 0.0F))
                .texOffs(348, 464).addBox(-3.975F, 0.05F, -7.14F, 4.0F, 2.0F, 17.0F, new CubeDeformation(-0.015F, -0.14F, -0.15F))
                .texOffs(390, 464).addBox(0.225F, -1.9F, -6.8938F, 4.0F, 2.0F, 17.0F, new CubeDeformation(0.225F, 0.1F, -0.1278F))
                .texOffs(432, 465).addBox(0.225F, 0.05F, -6.3938F, 4.0F, 2.0F, 16.0F, new CubeDeformation(0.185F, -0.1F, 0.2222F))
                .texOffs(560, 465).addBox(4.625F, -1.9F, -6.0511F, 4.0F, 2.0F, 16.0F, new CubeDeformation(0.225F, 0.06F, -0.0331F))
                .texOffs(678, 465).addBox(4.625F, 0.05F, -6.0511F, 4.0F, 2.0F, 16.0F, new CubeDeformation(0.185F, -0.14F, -0.1831F))
                .texOffs(42, 465).addBox(9.025F, -1.9F, -5.3056F, 4.0F, 2.0F, 15.0F, new CubeDeformation(0.225F, 0.02F, -0.0356F))
                .texOffs(42, 482).addBox(9.025F, 0.05F, -5.3056F, 4.0F, 2.0F, 15.0F, new CubeDeformation(0.185F, -0.14F, -0.1856F)),
                PartPose.offsetAndRotation(23.4565F, 15.9065F, -37.18F, 0.0F, -0.5F, 0.5F));
        lFlipper.addOrReplaceChild("lFlipperTip", CubeListBuilder.create()
                .texOffs(600, 465).addBox(2.425F, -1.9F, -4.6259F, 4.0F, 2.0F, 14.0F, new CubeDeformation(0.225F, -0.02F, -0.1039F))
                .texOffs(192, 483).addBox(2.425F, 0.05F, -4.1259F, 4.0F, 2.0F, 13.0F, new CubeDeformation(0.185F, -0.18F, 0.2461F))
                .texOffs(226, 483).addBox(6.825F, -1.9F, -3.9976F, 4.0F, 2.0F, 13.0F, new CubeDeformation(0.225F, -0.06F, -0.2236F))
                .texOffs(636, 483).addBox(6.825F, 0.05F, -3.4976F, 4.0F, 2.0F, 12.0F, new CubeDeformation(0.185F, -0.14F, 0.1264F)),
                PartPose.offsetAndRotation(11.0F, 0.0F, 0.0F, 0.0F, -0.15F, 0.0F));
        PartDefinition rFlipper = body.addOrReplaceChild("rFlipper", CubeListBuilder.create()
                .texOffs(476, 464).addBox(0.025F, -1.9F, -7.14F, 4.0F, 2.0F, 17.0F, new CubeDeformation(0.025F, 0.06F, 0.0F))
                .texOffs(518, 464).addBox(0.025F, 0.05F, -7.14F, 4.0F, 2.0F, 17.0F, new CubeDeformation(-0.015F, -0.14F, -0.15F))
                .texOffs(636, 464).addBox(-4.175F, -1.9F, -6.8938F, 4.0F, 2.0F, 17.0F, new CubeDeformation(0.225F, 0.1F, -0.1278F))
                .texOffs(718, 465).addBox(-4.175F, 0.05F, -6.3938F, 4.0F, 2.0F, 16.0F, new CubeDeformation(0.185F, -0.1F, 0.2222F))
                .texOffs(758, 465).addBox(-8.575F, -1.9F, -6.0511F, 4.0F, 2.0F, 16.0F, new CubeDeformation(0.225F, 0.06F, -0.0331F))
                .texOffs(798, 465).addBox(-8.575F, 0.05F, -6.0511F, 4.0F, 2.0F, 16.0F, new CubeDeformation(0.185F, -0.14F, -0.1831F))
                .texOffs(838, 482).addBox(-12.975F, -1.9F, -5.3056F, 4.0F, 2.0F, 15.0F, new CubeDeformation(0.225F, 0.02F, -0.0356F))
                .texOffs(966, 482).addBox(-12.975F, 0.05F, -5.3056F, 4.0F, 2.0F, 15.0F, new CubeDeformation(0.185F, -0.14F, -0.1856F)),
                PartPose.offsetAndRotation(-23.4565F, 15.9065F, -37.18F, 0.0F, 0.5F, -0.5F));
        rFlipper.addOrReplaceChild("rFlipperTip", CubeListBuilder.create()
                .texOffs(600, 481).addBox(-6.375F, -1.9F, -4.6259F, 4.0F, 2.0F, 14.0F, new CubeDeformation(0.225F, -0.02F, -0.1039F))
                .texOffs(260, 483).addBox(-6.375F, 0.05F, -4.1259F, 4.0F, 2.0F, 13.0F, new CubeDeformation(0.185F, -0.18F, 0.2461F))
                .texOffs(294, 483).addBox(-10.775F, -1.9F, -3.9976F, 4.0F, 2.0F, 13.0F, new CubeDeformation(0.225F, -0.06F, -0.2236F))
                .texOffs(668, 483).addBox(-10.775F, 0.05F, -3.4976F, 4.0F, 2.0F, 12.0F, new CubeDeformation(0.185F, -0.14F, 0.1264F)),
                PartPose.offsetAndRotation(-11.0F, 0.0F, 0.0F, 0.0F, 0.15F, 0.0F));
        return LayerDefinition.create(mesh, 1024, 512);
    }
}
