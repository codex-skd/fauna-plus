/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity.shark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ModelBullShark extends ModelSharkBase {

    public ModelBullShark(ModelPart root) {
        super(root, 1F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5.0F, -6.8F, -14.0F, 10.0F, 13.0F, 10.0F, new CubeDeformation(0.09F, 0.178F, 0.0F))
                .texOffs(80, 0).addBox(-7.0F, -5.3F, -14.0F, 14.0F, 10.0F, 10.0F, new CubeDeformation(-0.11F, -0.122F, -0.04F))
                .texOffs(40, 0).addBox(-5.5F, -7.4F, -4.0F, 11.0F, 14.0F, 9.0F, new CubeDeformation(-0.092F, -0.11F, 0.0F))
                .texOffs(80, 20).addBox(-7.0F, -5.4F, -4.0F, 14.0F, 10.0F, 9.0F, new CubeDeformation(0.208F, 0.09F, -0.04F))
                .texOffs(34, 23).addBox(-4.5F, -6.4F, 5.0F, 9.0F, 12.0F, 7.0F, new CubeDeformation(0.06F, 0.042F, 0.0F))
                .texOffs(0, 42).addBox(-6.5F, -4.4F, 5.0F, 13.0F, 8.0F, 7.0F, new CubeDeformation(-0.14F, 0.242F, -0.04F))
                .texOffs(42, 101).addBox(6.465F, -2.4F, -13.6F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.0F, -0.2F))
                .texOffs(46, 101).addBox(6.465F, -2.4F, -12.1F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, -0.15F, -0.2F))
                .texOffs(12, 104).addBox(6.465F, -1.9F, -10.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, 0.2F, -0.2F))
                .texOffs(68, 106).addBox(6.465F, -1.9F, -9.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, 0.05F, -0.2F))
                .texOffs(72, 106).addBox(6.465F, -1.9F, -7.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, -0.1F, -0.2F))
                .texOffs(50, 101).addBox(-7.465F, -2.4F, -13.6F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, 0.0F, -0.2F))
                .texOffs(54, 101).addBox(-7.465F, -2.4F, -12.1F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.425F, -0.15F, -0.2F))
                .texOffs(76, 106).addBox(-7.465F, -1.9F, -10.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, 0.2F, -0.2F))
                .texOffs(80, 106).addBox(-7.465F, -1.9F, -9.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, 0.05F, -0.2F))
                .texOffs(84, 106).addBox(-7.465F, -1.9F, -7.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.425F, -0.1F, -0.2F))
                .texOffs(88, 110).addBox(-1.0F, -6.896F, 4.82F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.24F, 0.1F, -0.22F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-5.0F, -6.4F, -6.9F, 10.0F, 12.0F, 7.0F, new CubeDeformation(-0.228F, -0.17F, 0.1F))
                .texOffs(0, 57).addBox(-6.5F, -4.4F, -6.9F, 13.0F, 8.0F, 7.0F, new CubeDeformation(0.072F, 0.03F, 0.06F))
                .texOffs(96, 53).addBox(-4.5F, -5.8F, -10.9F, 9.0F, 8.0F, 4.0F, new CubeDeformation(0.102F, -0.078F, 0.1F))
                .texOffs(94, 77).addBox(-6.0F, -4.3F, -10.9F, 12.0F, 5.0F, 4.0F, new CubeDeformation(0.042F, -0.018F, 0.06F))
                .texOffs(0, 72).addBox(-4.5F, 1.5F, -10.4F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.164F, -0.1F, 0.0F))
                .texOffs(12, 111).addBox(-4.5F, 2.15F, -10.2F, 9.0F, 1.0F, 1.0F, new CubeDeformation(-0.048F, -0.05F, 0.0F))
                .texOffs(102, 100).addBox(4.376F, 2.1F, -9.6F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, 0.0F))
                .texOffs(122, 106).addBox(5.583F, -2.8F, -9.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.2F, -0.2F))
                .texOffs(114, 100).addBox(-5.376F, 2.1F, -9.6F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, 0.0F))
                .texOffs(50, 107).addBox(-6.583F, -2.8F, -9.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, -14.0F));
        head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(42, 86).addBox(-5.5F, -2.8F, -2.9F, 11.0F, 5.0F, 3.0F, new CubeDeformation(-0.2F, 0.0F, 0.1F))
                .texOffs(90, 94).addBox(-4.0F, -2.3F, -4.6F, 8.0F, 4.0F, 2.0F, new CubeDeformation(0.24F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -1.6F, -11.0F, 0.1F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(60, 77).addBox(-5.0F, -0.3F, -6.4F, 10.0F, 2.0F, 7.0F, new CubeDeformation(-0.124F, 0.1F, 0.0F))
                .texOffs(16, 94).addBox(-4.0F, -1.05F, -6.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.028F, -0.15F, 0.0F))
                .texOffs(32, 111).addBox(-4.0F, -1.25F, -6.3F, 8.0F, 1.0F, 1.0F, new CubeDeformation(0.24F, -0.05F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, -3.0F, 0.06F, 0.0F, 0.0F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(76, 65).addBox(-1.0F, -1.5F, -3.2F, 2.0F, 3.0F, 9.0F, new CubeDeformation(-0.2F, 0.1F, 0.2F))
                .texOffs(40, 71).addBox(-1.0F, -3.8F, -3.4F, 2.0F, 2.0F, 8.0F, new CubeDeformation(-0.2F, 0.2F, -0.2F))
                .texOffs(0, 90).addBox(-1.0F, -6.1F, -2.9F, 2.0F, 2.0F, 6.0F, new CubeDeformation(-0.2F, 0.1F, -0.1F))
                .texOffs(90, 100).addBox(-1.0F, -8.2F, -2.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.2F, 0.0F, 0.1F))
                .texOffs(58, 106).addBox(-1.0F, -10.0F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -6.36F, -1.0F, -0.42F, 0.0F, 0.0F));
        body.addOrReplaceChild("lPectoral", CubeListBuilder.create()
                .texOffs(70, 86).addBox(-1.0F, -0.5F, -1.6F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F, 0.2F, 0.0F))
                .texOffs(44, 94).addBox(3.0F, -0.5F, -1.4F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.2F, 0.0F))
                .texOffs(110, 94).addBox(6.0F, -0.5F, -1.1F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, 0.2F, -0.1F))
                .texOffs(88, 106).addBox(8.8F, -0.5F, -0.2F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, 0.2F, 0.2F))
                .texOffs(96, 110).addBox(11.4F, -0.5F, 0.3F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, 0.2F, 0.0F)),
                PartPose.offsetAndRotation(5.724F, 3.2F, -6.0F, 0.0F, -0.5F, 0.42F));
        body.addOrReplaceChild("rPectoral", CubeListBuilder.create()
                .texOffs(92, 86).addBox(-3.0F, -0.5F, -1.6F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F, 0.2F, 0.0F))
                .texOffs(62, 94).addBox(-6.0F, -0.5F, -1.4F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.2F, 0.0F))
                .texOffs(0, 98).addBox(-9.0F, -0.5F, -1.1F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, 0.2F, -0.1F))
                .texOffs(100, 106).addBox(-11.8F, -0.5F, -0.2F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, 0.2F, 0.2F))
                .texOffs(104, 110).addBox(-13.4F, -0.5F, 0.3F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, 0.2F, 0.0F)),
                PartPose.offsetAndRotation(-5.724F, 3.2F, -6.0F, 0.0F, 0.5F, -0.42F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(66, 39).addBox(-3.5F, -5.0F, 0.0F, 7.0F, 10.0F, 8.0F, new CubeDeformation(-0.212F, -0.23F, 0.0F))
                .texOffs(40, 57).addBox(-5.0F, -3.0F, 0.0F, 10.0F, 6.0F, 8.0F, new CubeDeformation(0.088F, -0.03F, -0.04F))
                .texOffs(16, 101).addBox(-0.5F, -5.4F, 2.2F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.1F, -0.2F, 0.2F))
                .texOffs(26, 107).addBox(-0.5F, -6.4F, 3.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1F, 0.2F, -0.2F)),
                PartPose.offset(0.0F, -0.6F, 11.4F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(76, 101).addBox(0.0F, -0.5F, 0.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, 0.0F))
                .texOffs(112, 106).addBox(1.9F, -0.5F, 1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, 0.05F, -0.2F)),
                PartPose.offsetAndRotation(3.4F, 3.4F, 1.0F, 0.0F, 0.0F, 0.7F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(0, 104).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, 0.0F))
                .texOffs(16, 107).addBox(-3.9F, -0.5F, 1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, 0.05F, -0.2F)),
                PartPose.offsetAndRotation(-3.4F, 3.4F, 1.0F, 0.0F, 0.0F, -0.7F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(96, 39).addBox(-2.0F, -3.5F, 0.2F, 4.0F, 7.0F, 7.0F, new CubeDeformation(0.058F, -0.108F, 0.2F))
                .texOffs(98, 65).addBox(-3.5F, -2.0F, 0.2F, 7.0F, 4.0F, 7.0F, new CubeDeformation(-0.002F, -0.048F, 0.16F))
                .texOffs(34, 107).addBox(-0.5F, -3.5F, 1.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.1F, 0.0F))
                .texOffs(42, 107).addBox(-0.5F, 2.6F, 1.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.2F, 0.0F)),
                PartPose.offset(0.0F, -0.2F, 7.8F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 81).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 5.0F, new CubeDeformation(-0.1F, 0.2F, 0.0F))
                .texOffs(58, 101).addBox(-2.5F, -0.6F, 0.02F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.1F, 0.2F, -0.02F)),
                PartPose.offset(0.0F, -0.2F, 7.2F));
        PartDefinition caudal = tail2.addOrReplaceChild("caudal", CubeListBuilder.create(),
                PartPose.offset(0.0F, -0.4F, 4.4F));
        caudal.addOrReplaceChild("upperLobe", CubeListBuilder.create()
                .texOffs(18, 81).addBox(-0.5F, -4.0F, -1.4F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.2F, 0.0F, 0.2F))
                .texOffs(30, 81).addBox(-0.5F, -8.0F, -1.5F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.2F, 0.0F, -0.2F))
                .texOffs(114, 86).addBox(-0.5F, -11.8F, -1.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.2F, -0.2F, -0.1F))
                .texOffs(34, 101).addBox(-0.5F, -14.4F, -0.2F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.2F, -0.2F, 0.2F))
                .texOffs(6, 109).addBox(-0.5F, -16.0F, 0.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.2F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.2F, 0.4F, -0.74F, 0.0F, 0.0F));
        caudal.addOrReplaceChild("lowerLobe", CubeListBuilder.create()
                .texOffs(80, 94).addBox(-0.5F, 0.2F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.1F, 0.2F, 0.2F))
                .texOffs(26, 101).addBox(-0.5F, 3.2F, -0.7F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.1F, -0.2F, 0.1F))
                .texOffs(0, 109).addBox(-0.5F, 5.9F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, -0.1F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.4F, 0.4F, 0.6F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
