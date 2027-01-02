/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelBrownBearHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelBrownBearHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(174, 0).addBox(-6.5F, -3.6F, -8.3F, 13.0F, 8.0F, 14.0F, new CubeDeformation(-0.05F, 2.7F, -5.7F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(174, 0).addBox(-6.5F, -6.0541F, -7.0F, 13.0F, 8.0F, 14.0F, new CubeDeformation(-0.2F, -1.0541F, -0.2F))
                .texOffs(174, 22).addBox(-5.5F, -5.4272F, -7.5F, 11.0F, 7.0F, 15.0F, new CubeDeformation(0.0F, -0.8272F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 1.39F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(94, 47).addBox(-5.5F, -3.3F, -5.5F, 11.0F, 4.0F, 11.0F, new CubeDeformation(-0.1F, 0.1F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -4.4F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(138, 47).addBox(-4.0F, -4.114F, -5.096F, 8.0F, 8.0F, 7.0F, new CubeDeformation(0.218F, -0.01F, -0.08F))
                .texOffs(172, 85).addBox(-3.5F, -5.104F, -3.868F, 7.0F, 2.0F, 5.0F, new CubeDeformation(-0.08F, -0.202F, 0.008F))
                .texOffs(226, 74).addBox(-5.0F, -1.588F, -3.184F, 10.0F, 5.0F, 5.0F, new CubeDeformation(-0.212F, 0.008F, -0.22F))
                .texOffs(64, 85).addBox(-3.0F, -1.816F, -7.2F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.15F, -0.22F, -0.132F))
                .texOffs(82, 85).addBox(-2.5F, -1.031F, -10.322F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.22F, -0.233F, -0.062F))
                .texOffs(162, 87).addBox(-1.5F, -1.228F, -10.646F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.018F, -0.088F, 0.07F))
                .texOffs(196, 87).addBox(-4.0F, -4.591F, -5.516F, 8.0F, 2.0F, 1.0F, new CubeDeformation(-0.238F, -0.145F, 0.07F))
                .texOffs(60, 92).addBox(1.039F, 2.138F, -9.954F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.2F, -0.15F))
                .texOffs(192, 92).addBox(-2.039F, 2.138F, -9.954F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.2F, -0.15F))
                .texOffs(250, 92).addBox(3.768F, -1.71F, -4.838F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.05F))
                .texOffs(64, 93).addBox(-4.768F, -1.71F, -4.838F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.05F))
                .texOffs(68, 93).addBox(2.122F, -1.71F, -5.516F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.35F))
                .texOffs(72, 93).addBox(-3.122F, -1.71F, -5.516F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, -2.6F, -0.4F, -1.01F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(64, 76).addBox(-2.0F, -0.487F, -6.672F, 4.0F, 2.0F, 7.0F, new CubeDeformation(-0.062F, -0.145F, 0.128F))
                .texOffs(76, 93).addBox(0.754F, -0.926F, -6.648F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F))
                .texOffs(80, 93).addBox(-1.754F, -0.926F, -6.648F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F)),
                PartPose.offset(0.0F, 2.622F, -3.42F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(126, 87).addBox(-2.0F, -2.0016F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.062F, -0.246F, 0.0F))
                .texOffs(146, 87).addBox(-1.5F, -2.754F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.162F, -0.246F, -0.04F))
                .texOffs(214, 87).addBox(-1.0F, -1.8026F, -1.05F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.238F, -0.2476F, -0.4F)),
                PartPose.offsetAndRotation(3.42F, -3.99F, -0.684F, 0.0F, -0.2F, 0.45F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(136, 87).addBox(-2.0F, -2.0016F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.062F, -0.246F, 0.0F))
                .texOffs(154, 87).addBox(-1.5F, -2.754F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.162F, -0.246F, -0.04F))
                .texOffs(18, 92).addBox(-1.0F, -1.8026F, -1.05F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.238F, -0.2476F, -0.4F)),
                PartPose.offsetAndRotation(-3.42F, -3.99F, -0.684F, 0.0F, 0.2F, -0.45F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(238, 92).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F, 0.1F, 0.039F)),
                PartPose.offset(3.12F, -1.21F, -4.327F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(244, 92).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F, 0.1F, 0.039F)),
                PartPose.offset(-3.12F, -1.21F, -4.327F));
        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public ModelPart basePart() {
        return chest;
    }

    @Override
    public float wallOffsetX() {
        return 4F;
    }

    @Override
    public float globalOffsetY() {
        // Lift the head out of the floor; the wall offset cancels it so its height on the wall does not move.
        return 9F;
    }

    @Override
    public float wallOffsetY() {
        return -9F;
    }
}
