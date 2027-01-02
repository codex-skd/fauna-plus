/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelGreatWhiteShark extends ModelSharkBase {

    public ModelGreatWhiteShark(ModelPart root) {
        super(root, 0.85F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-5.0F, -7.9253F, -13.8575F, 10.0F, 16.0F, 6.0F, new CubeDeformation(0.044F, 0.1773F, 0.1625F))
                .texOffs(156, 18).addBox(-8.0F, -5.4253F, -13.8575F, 16.0F, 11.0F, 6.0F, new CubeDeformation(0.16F, 0.0605F, 0.2025F))
                .texOffs(0, 0).addBox(-5.0F, -8.4732F, -7.7525F, 10.0F, 17.0F, 6.0F, new CubeDeformation(0.084F, 0.0122F, 0.1625F))
                .texOffs(156, 0).addBox(-8.0F, -5.9732F, -7.7525F, 16.0F, 12.0F, 6.0F, new CubeDeformation(0.2F, -0.2117F, 0.2025F))
                .texOffs(32, 0).addBox(-5.0F, -8.5197F, -1.6475F, 10.0F, 17.0F, 6.0F, new CubeDeformation(-0.0376F, -0.0957F, 0.1625F))
                .texOffs(200, 18).addBox(-8.0F, -5.4997F, -1.6475F, 16.0F, 11.0F, 6.0F, new CubeDeformation(0.0038F, 0.1949F, 0.2025F))
                .texOffs(96, 0).addBox(-4.5F, -7.5646F, 4.4575F, 9.0F, 15.0F, 6.0F, new CubeDeformation(0.1855F, 0.2314F, 0.1625F))
                .texOffs(96, 21).addBox(-7.5F, -5.5646F, 4.4575F, 15.0F, 11.0F, 6.0F, new CubeDeformation(0.0573F, -0.2426F, 0.2025F))
                .texOffs(244, 0).addBox(7.5691F, -4.5524F, -13.84F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.465F, 0.1232F, -0.15F))
                .texOffs(248, 0).addBox(-8.5691F, -4.5524F, -13.84F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.465F, 0.1232F, -0.15F))
                .texOffs(252, 0).addBox(7.775F, -4.8342F, -12.04F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.425F, 0.0431F, -0.15F))
                .texOffs(244, 11).addBox(-8.775F, -4.8342F, -12.04F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.425F, 0.0431F, -0.15F))
                .texOffs(248, 11).addBox(7.775F, -5.158F, -10.24F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.425F, -0.2214F, -0.15F))
                .texOffs(252, 11).addBox(-8.775F, -5.158F, -10.24F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.425F, -0.2214F, -0.15F))
                .texOffs(24, 50).addBox(7.775F, -4.9896F, -8.44F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.425F, 0.0062F, -0.15F))
                .texOffs(28, 59).addBox(-8.775F, -4.9896F, -8.44F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.425F, 0.0062F, -0.15F))
                .texOffs(118, 68).addBox(7.775F, -4.829F, -6.64F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.425F, 0.226F, -0.15F))
                .texOffs(122, 68).addBox(-8.775F, -4.829F, -6.64F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.425F, 0.226F, -0.15F)),
                PartPose.offset(0.0F, 17.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(64, 39).addBox(-3.5F, -4.465F, -13.3575F, 7.0F, 6.0F, 5.0F, new CubeDeformation(0.0161F, -0.183F, -0.0775F))
                .texOffs(154, 59).addBox(-5.5F, -3.445F, -13.3575F, 11.0F, 4.0F, 5.0F, new CubeDeformation(0.1711F, -0.0708F, -0.0375F))
                .texOffs(92, 38).addBox(-4.5F, -5.7496F, -8.7325F, 9.0F, 7.0F, 5.0F, new CubeDeformation(-0.1445F, 0.1416F, -0.0775F))
                .texOffs(120, 49).addBox(-7.0F, -4.7496F, -8.7325F, 14.0F, 5.0F, 5.0F, new CubeDeformation(0.0251F, -0.0237F, -0.0375F))
                .texOffs(200, 0).addBox(-5.0F, -6.913F, -3.885F, 10.0F, 14.0F, 4.0F, new CubeDeformation(-0.2417F, 0.1464F, 0.145F))
                .texOffs(138, 35).addBox(-7.5F, -4.913F, -3.885F, 15.0F, 10.0F, 4.0F, new CubeDeformation(0.1747F, -0.1404F, 0.185F))
                .texOffs(66, 77).addBox(-5.0F, 1.042F, -13.2475F, 10.0F, 1.0F, 5.0F, new CubeDeformation(-0.1435F, -0.2F, -0.2275F))
                .texOffs(240, 83).addBox(4.5565F, 1.142F, -12.2763F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(240, 86).addBox(4.5565F, 1.142F, -9.9638F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(212, 88).addBox(-5.5565F, 1.142F, -12.2763F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(216, 88).addBox(-5.5565F, 1.142F, -9.9638F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(0, 77).addBox(-6.0F, 1.042F, -8.6225F, 12.0F, 1.0F, 5.0F, new CubeDeformation(-0.1522F, -0.2F, -0.2275F))
                .texOffs(220, 88).addBox(5.5478F, 1.142F, -7.6513F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(224, 88).addBox(5.5478F, 1.142F, -5.3388F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(228, 88).addBox(-6.5478F, 1.142F, -7.6513F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(232, 88).addBox(-6.5478F, 1.142F, -5.3388F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.05F))
                .texOffs(236, 88).addBox(-4.2286F, 1.312F, -13.47F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(244, 88).addBox(-2.3643F, 1.312F, -13.47F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(248, 88).addBox(-0.5F, 1.312F, -13.47F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(252, 88).addBox(1.3643F, 1.312F, -13.47F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(0, 89).addBox(3.2286F, 1.312F, -13.47F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.02F, -0.25F))
                .texOffs(156, 88).addBox(6.0063F, -2.6F, -10.25F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.325F, 0.0F, 0.0F))
                .texOffs(162, 88).addBox(-7.0063F, -2.6F, -10.25F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.325F, 0.0F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -14.06F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(72, 60).addBox(-2.0F, -2.0F, -4.94F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0198F, 0.088F, 0.2F))
                .texOffs(158, 68).addBox(-3.5F, -1.5F, -4.94F, 7.0F, 3.0F, 5.0F, new CubeDeformation(-0.2423F, -0.0802F, 0.24F)),
                PartPose.offset(0.0F, 0.0F, -13.32F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(182, 68).addBox(-3.0F, -0.1893F, -9.2875F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.2348F, -0.3093F, -0.0775F))
                .texOffs(126, 76).addBox(-5.0F, 0.0706F, -9.2875F, 10.0F, 2.0F, 5.0F, new CubeDeformation(0.2174F, 0.0306F, -0.0375F))
                .texOffs(186, 59).addBox(-4.0F, 0.1266F, -4.6625F, 8.0F, 4.0F, 5.0F, new CubeDeformation(0.0071F, 0.0466F, -0.0775F))
                .texOffs(118, 59).addBox(-6.5F, -0.2473F, -4.6625F, 13.0F, 4.0F, 5.0F, new CubeDeformation(-0.0369F, -0.2473F, -0.0375F))
                .texOffs(0, 83).addBox(-4.5F, -0.55F, -8.9375F, 9.0F, 1.0F, 5.0F, new CubeDeformation(0.1565F, -0.25F, -0.1875F))
                .texOffs(4, 89).addBox(4.0865F, -1.77F, -7.6562F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(8, 89).addBox(4.0865F, -1.77F, -5.3438F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(12, 89).addBox(-5.0865F, -1.77F, -7.6562F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(16, 89).addBox(-5.0865F, -1.77F, -5.3438F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(34, 77).addBox(-5.5F, -0.55F, -4.3125F, 11.0F, 1.0F, 5.0F, new CubeDeformation(0.1478F, -0.25F, -0.1875F))
                .texOffs(20, 89).addBox(5.0778F, -1.77F, -3.0312F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(24, 89).addBox(5.0778F, -1.77F, -0.7187F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(28, 89).addBox(-6.0778F, -1.77F, -3.0312F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(32, 89).addBox(-6.0778F, -1.77F, -0.7187F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.27F, -0.07F, -0.1F))
                .texOffs(36, 89).addBox(-4.2286F, -1.77F, -9.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(40, 89).addBox(-2.3643F, -1.77F, -9.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(44, 89).addBox(-0.5F, -1.77F, -9.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(48, 89).addBox(1.3643F, -1.77F, -9.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F))
                .texOffs(52, 89).addBox(3.2286F, -1.77F, -9.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.07F, -0.29F)),
                PartPose.offset(0.0F, 1.892F, -4.07F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(126, 0).addBox(-4.0F, -6.587F, -0.205F, 8.0F, 13.0F, 7.0F, new CubeDeformation(0.1298F, 0.1027F, -0.245F))
                .texOffs(0, 23).addBox(-6.5F, -4.587F, -0.205F, 13.0F, 9.0F, 7.0F, new CubeDeformation(0.161F, -0.0102F, -0.205F))
                .texOffs(64, 22).addBox(-3.5F, -5.087F, 6.085F, 7.0F, 10.0F, 7.0F, new CubeDeformation(-0.2048F, 0.018F, -0.245F))
                .texOffs(176, 35).addBox(-5.5F, -3.587F, 6.085F, 11.0F, 7.0F, 7.0F, new CubeDeformation(-0.1852F, -0.0877F, -0.205F)),
                PartPose.offset(0.0F, 0.0F, 10.36F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(40, 23).addBox(-3.0F, -3.5451F, -0.075F, 6.0F, 7.0F, 6.0F, new CubeDeformation(-0.2355F, 0.1524F, -0.115F))
                .texOffs(0, 39).addBox(-4.5F, -2.5451F, -0.075F, 9.0F, 5.0F, 6.0F, new CubeDeformation(-0.0411F, -0.0163F, -0.075F))
                .texOffs(30, 48).addBox(-2.5F, -2.52F, 5.475F, 5.0F, 5.0F, 6.0F, new CubeDeformation(-0.1773F, -0.0964F, -0.115F))
                .texOffs(0, 60).addBox(-3.5F, -1.5F, 5.475F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.2462F, 0.148F, -0.075F)),
                PartPose.offset(0.0F, 0.0F, 12.58F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(212, 48).addBox(-2.0F, -2.0F, 0.2F, 4.0F, 4.0F, 7.0F, new CubeDeformation(0.1905F, -0.0114F, 0.16F))
                .texOffs(158, 49).addBox(-3.5F, -1.5F, 0.2F, 7.0F, 3.0F, 7.0F, new CubeDeformation(0.033F, -0.1478F, 0.2F))
                .texOffs(126, 68).addBox(-4.5F, -0.5F, 0.7F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.1F, 0.0F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 11.1F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 6.6F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(40, 69).addBox(-1.0F, 0.0F, -2.972F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F))
                .texOffs(90, 60).addBox(-1.0F, -2.9667F, -2.5782F, 2.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F, -0.0333F, 0.0288F))
                .texOffs(74, 69).addBox(-1.0F, -5.9F, -2.1302F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F, -0.0333F, 0.1468F))
                .texOffs(88, 69).addBox(-1.0F, -8.8333F, -2.1299F, 2.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F, -0.0333F, -0.1829F))
                .texOffs(102, 76).addBox(-1.0F, -11.7667F, -1.6035F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F, -0.0333F, 0.0135F))
                .texOffs(114, 77).addBox(-1.0F, -14.7F, -1.0599F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, -0.0333F, 0.2271F))
                .texOffs(244, 82).addBox(-1.0F, -17.6333F, -1.0039F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, -0.0333F, -0.0469F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, 0.0F, -0.56F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(102, 69).addBox(-0.5F, -1.0F, -2.5512F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.2F, 0.0F, -0.195F))
                .texOffs(106, 60).addBox(-0.5F, -0.25F, -2.1597F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.2F, -0.25F, -0.0139F))
                .texOffs(244, 68).addBox(-0.5F, 3.25F, -1.688F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.2F, -0.25F, 0.0371F))
                .texOffs(228, 76).addBox(-0.5F, 6.75F, -1.1549F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, -0.25F, 0.1495F))
                .texOffs(236, 76).addBox(-0.5F, 10.25F, -1.0911F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, -0.25F, -0.2075F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 0.6F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(232, 83).addBox(-0.5F, -0.25F, -1.26F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, -0.25F, 0.0F))
                .texOffs(206, 88).addBox(-0.5F, -0.95F, -0.9216F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.05F, 0.1734F))
                .texOffs(60, 89).addBox(-0.5F, -1.85F, -0.5515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.05F, -0.05F, 0.2135F)),
                PartPose.offsetAndRotation(0.0F, -2.784F, 6.66F, -0.7F, 0.0F, 0.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(224, 83).addBox(-0.5F, -1.75F, -1.26F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, -0.25F, 0.0F))
                .texOffs(200, 88).addBox(-0.5F, -0.05F, -0.9216F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.05F, 0.1734F))
                .texOffs(56, 89).addBox(-0.5F, 0.85F, -0.5515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.05F, -0.05F, 0.2135F)),
                PartPose.offsetAndRotation(0.0F, 2.436F, 8.14F, 0.7F, 0.0F, 0.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(176, 83).addBox(-1.75F, -0.7475F, -1.664F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.1975F, 0.1F))
                .texOffs(188, 83).addBox(-1.75F, -0.2475F, -1.664F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.2525F, -0.05F))
                .texOffs(116, 88).addBox(-0.05F, -0.7475F, -1.3902F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.05F, -0.1975F, 0.1428F))
                .texOffs(126, 88).addBox(-0.05F, -0.2475F, -1.3902F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F, -0.2525F, -0.0072F))
                .texOffs(168, 88).addBox(1.85F, -0.7475F, -1.0721F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F, -0.1975F, -0.0011F))
                .texOffs(176, 88).addBox(1.85F, -0.2475F, -1.0721F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F, -0.2525F, -0.1511F)),
                PartPose.offsetAndRotation(5.1071F, 2.7852F, 4.44F, 0.0F, -0.5F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(200, 83).addBox(-0.25F, -0.7475F, -1.664F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F, -0.1975F, 0.1F))
                .texOffs(212, 83).addBox(-0.25F, -0.2475F, -1.664F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.29F, -0.2525F, -0.05F))
                .texOffs(136, 88).addBox(-1.95F, -0.7475F, -1.3902F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.05F, -0.1975F, 0.1428F))
                .texOffs(146, 88).addBox(-1.95F, -0.2475F, -1.3902F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F, -0.2525F, -0.0072F))
                .texOffs(184, 88).addBox(-3.85F, -0.7475F, -1.0721F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F, -0.1975F, -0.0011F))
                .texOffs(192, 88).addBox(-3.85F, -0.2475F, -1.0721F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F, -0.2525F, -0.1511F)),
                PartPose.offsetAndRotation(-5.1071F, 2.7852F, 4.44F, 0.0F, 0.5F, -0.7F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(212, 35).addBox(-1.0F, -0.25F, -4.62F, 2.0F, 2.0F, 11.0F, new CubeDeformation(-0.1F, -0.25F, 0.0F))
                .texOffs(40, 36).addBox(-1.0F, -2.2F, -4.4533F, 2.0F, 2.0F, 10.0F, new CubeDeformation(-0.1F, 0.2F, -0.0753F))
                .texOffs(234, 58).addBox(-1.0F, -4.6F, -3.7795F, 2.0F, 2.0F, 8.0F, new CubeDeformation(-0.1F, 0.2F, 0.1145F))
                .texOffs(54, 60).addBox(-1.0F, -7.0F, -3.4949F, 2.0F, 2.0F, 7.0F, new CubeDeformation(-0.1F, 0.2F, -0.0849F))
                .texOffs(58, 69).addBox(-1.0F, -9.4F, -3.1549F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.1F, 0.2F, -0.2289F))
                .texOffs(244, 76).addBox(-1.0F, -11.8F, -2.2786F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1F, 0.2F, 0.1634F)),
                PartPose.offsetAndRotation(0.0F, -8.5477F, 0.0F, -0.42F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(234, 48).addBox(-1.75F, -0.86F, -3.748F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.25F, -0.06F, 0.2F))
                .texOffs(52, 50).addBox(-1.75F, -0.11F, -3.748F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.29F, -0.14F, 0.05F))
                .texOffs(186, 49).addBox(-0.1167F, -0.86F, -4.0006F, 3.0F, 1.0F, 9.0F, new CubeDeformation(-0.1167F, -0.06F, -0.2249F))
                .texOffs(212, 59).addBox(-0.1167F, -0.11F, -3.5006F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.1567F, -0.14F, 0.1251F))
                .texOffs(204, 68).addBox(2.65F, -0.86F, -3.2543F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.1167F, -0.06F, 0.1767F))
                .texOffs(224, 68).addBox(2.65F, -0.11F, -3.2543F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.1567F, -0.14F, 0.0267F))
                .texOffs(156, 76).addBox(5.4167F, -0.86F, -2.9262F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1167F, -0.06F, 0.1602F))
                .texOffs(174, 76).addBox(5.4167F, -0.11F, -2.9262F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1567F, -0.14F, 0.0102F))
                .texOffs(28, 83).addBox(8.1833F, -0.86F, -2.5571F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1167F, -0.06F, 0.1845F))
                .texOffs(44, 83).addBox(8.1833F, -0.11F, -2.5571F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1567F, -0.14F, 0.0345F))
                .texOffs(92, 83).addBox(10.95F, -0.86F, -2.1613F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1167F, -0.06F, 0.2357F))
                .texOffs(106, 83).addBox(10.95F, -0.11F, -2.1613F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1567F, -0.14F, 0.0857F))
                .texOffs(120, 83).addBox(13.7167F, -0.86F, -2.2457F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1167F, -0.06F, -0.1934F))
                .texOffs(92, 88).addBox(13.7167F, -0.11F, -1.7457F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1567F, -0.14F, 0.1566F)),
                PartPose.offsetAndRotation(6.56F, 3.7271F, -10.36F, 0.0F, -0.5F, 0.42F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(74, 50).addBox(-0.25F, -0.86F, -3.748F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.25F, -0.06F, 0.2F))
                .texOffs(96, 50).addBox(-0.25F, -0.11F, -3.748F, 2.0F, 1.0F, 9.0F, new CubeDeformation(-0.29F, -0.14F, 0.05F))
                .texOffs(0, 50).addBox(-2.8833F, -0.86F, -4.0006F, 3.0F, 1.0F, 9.0F, new CubeDeformation(-0.1167F, -0.06F, -0.2249F))
                .texOffs(32, 60).addBox(-2.8833F, -0.11F, -3.5006F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.1567F, -0.14F, 0.1251F))
                .texOffs(0, 69).addBox(-5.65F, -0.86F, -3.2543F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.1167F, -0.06F, 0.1767F))
                .texOffs(20, 69).addBox(-5.65F, -0.11F, -3.2543F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.1567F, -0.14F, 0.0267F))
                .texOffs(192, 76).addBox(-8.4167F, -0.86F, -2.9262F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1167F, -0.06F, 0.1602F))
                .texOffs(210, 76).addBox(-8.4167F, -0.11F, -2.9262F, 3.0F, 1.0F, 6.0F, new CubeDeformation(-0.1567F, -0.14F, 0.0102F))
                .texOffs(60, 83).addBox(-11.1833F, -0.86F, -2.5571F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1167F, -0.06F, 0.1845F))
                .texOffs(76, 83).addBox(-11.1833F, -0.11F, -2.5571F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1567F, -0.14F, 0.0345F))
                .texOffs(134, 83).addBox(-13.95F, -0.86F, -2.1613F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1167F, -0.06F, 0.2357F))
                .texOffs(148, 83).addBox(-13.95F, -0.11F, -2.1613F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1567F, -0.14F, 0.0857F))
                .texOffs(162, 83).addBox(-16.7167F, -0.86F, -2.2457F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1167F, -0.06F, -0.1934F))
                .texOffs(104, 88).addBox(-16.7167F, -0.11F, -1.7457F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1567F, -0.14F, 0.1566F)),
                PartPose.offsetAndRotation(-6.56F, 3.7271F, -10.36F, 0.0F, 0.5F, -0.42F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
