/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelFeralWolfHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelFeralWolfHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-3.0F, -3.4F, -4.8F, 6.0F, 8.0F, 7.0F, new CubeDeformation(0.3F, -0.3F, -2.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-3.0F, -6.4084F, -3.5F, 6.0F, 8.0F, 7.0F, new CubeDeformation(0.105F, -1.4084F, -0.1F))
                .texOffs(88, 0).addBox(-2.5F, -5.9885F, -4.0F, 5.0F, 7.0F, 8.0F, new CubeDeformation(-0.195F, -1.3885F, 0.2F))
                .texOffs(0, 29).addBox(-2.5F, -5.12F, -4.6F, 5.0F, 7.0F, 2.0F, new CubeDeformation(-0.24F, -1.52F, -0.2F))
                .texOffs(50, 57).addBox(-1.5F, -2.5F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-1.0F, -0.5F, -0.5F))
                .texOffs(114, 0).addBox(2.605F, -4.1884F, -2.6F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.1F, -0.7884F, -0.2F))
                .texOffs(114, 11).addBox(-3.605F, -4.1884F, -2.6F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.1F, -0.7884F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 0.96F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(86, 26).addBox(-3.0F, -3.4F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(-0.24F, 0.2F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -4.4F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(16, 28).addBox(-3.0F, -2.9F, -3.8F, 6.0F, 5.0F, 5.0F, new CubeDeformation(-0.1F, 0.1F, 0.2F))
                .texOffs(24, 52).addBox(-2.5F, -3.4F, -2.8F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F, 0.1F, 0.0F))
                .texOffs(106, 47).addBox(-2.0F, -2.0F, -5.2F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(106, 40).addBox(-1.5F, -0.75F, -9.2F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.1F, 0.15F, 0.2F))
                .texOffs(40, 57).addBox(-1.0F, -1.4F, -6.96F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F, 0.0F, -0.08F))
                .texOffs(72, 60).addBox(-1.0F, -1.0F, -9.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.2F, 0.0F))
                .texOffs(78, 60).addBox(0.55F, 1.35F, -9.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.15F, -0.2F))
                .texOffs(82, 60).addBox(1.87F, -1.55F, -4.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.13F, -0.05F, -0.35F))
                .texOffs(86, 60).addBox(1.6F, -1.55F, -4.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.09F, -0.35F))
                .texOffs(90, 60).addBox(2.4F, -1.55F, -3.98F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.09F, -0.02F))
                .texOffs(0, 61).addBox(-1.55F, 1.35F, -9.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.15F, -0.2F))
                .texOffs(4, 61).addBox(-2.87F, -1.55F, -4.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.13F, -0.05F, -0.35F))
                .texOffs(8, 61).addBox(-2.6F, -1.55F, -4.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.09F, -0.35F))
                .texOffs(12, 61).addBox(-3.4F, -1.55F, -3.98F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.09F, -0.02F)),
                PartPose.offsetAndRotation(0.0F, -2.8F, -0.4F, -0.58F, 0.0F, 0.0F));
        head.addOrReplaceChild("lCheek", CubeListBuilder.create()
                .texOffs(0, 46).addBox(-0.5F, -1.6F, -0.9F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(2.7F, 0.2F, -1.4F, 0.0F, 0.35F, 0.0F));
        head.addOrReplaceChild("rCheek", CubeListBuilder.create()
                .texOffs(16, 46).addBox(-0.5F, -1.6F, -0.9F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(-2.7F, 0.2F, -1.4F, 0.0F, -0.35F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(38, 37).addBox(-1.5F, -0.05F, -6.1F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, 0.15F, -0.1F))
                .texOffs(16, 61).addBox(0.35F, -0.92F, -5.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.02F, -0.25F))
                .texOffs(20, 61).addBox(-1.35F, -0.92F, -5.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.02F, -0.25F)),
                PartPose.offset(0.0F, 1.3F, -3.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(72, 57).addBox(-1.5F, -1.4833F, -0.55F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.2167F, 0.05F))
                .texOffs(96, 58).addBox(-1.0F, -2.75F, -0.53F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.073F, -0.2167F, -0.05F))
                .texOffs(120, 58).addBox(-0.5F, -4.0167F, -0.51F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.08F, -0.2167F, -0.15F))
                .texOffs(102, 58).addBox(-1.0F, -2.14F, -1.15F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.188F, 0.14F, -0.4F)),
                PartPose.offsetAndRotation(2.0F, -3.0F, -0.2F, 0.06F, -0.28F, 0.16F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-1.5F, -1.4833F, -0.55F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.2167F, 0.05F))
                .texOffs(108, 58).addBox(-1.0F, -2.75F, -0.53F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.073F, -0.2167F, -0.05F))
                .texOffs(124, 58).addBox(-0.5F, -4.0167F, -0.51F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.08F, -0.2167F, -0.15F))
                .texOffs(114, 58).addBox(-1.0F, -2.14F, -1.15F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.188F, 0.14F, -0.4F)),
                PartPose.offsetAndRotation(-2.0F, -3.0F, -0.2F, 0.06F, 0.28F, -0.16F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(56, 61).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.025F, 0.05F, 0.025F)),
                PartPose.offset(2.225F, -1.05F, -3.425F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(114, 61).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.025F, 0.05F, 0.025F)),
                PartPose.offset(-2.225F, -1.05F, -3.425F));
        return LayerDefinition.create(mesh, 128, 64);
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
        return 5.2F;
    }

    @Override
    public float wallOffsetY() {
        return -5.2F;
    }
}
