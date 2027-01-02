/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelBoarHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelBoarHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-4.0F, -2.4F, -5.8F, 8.0F, 6.0F, 9.0F, new CubeDeformation(-0.2F, 1.0F, -3.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-4.0F, -4.3118F, -4.5F, 8.0F, 6.0F, 9.0F, new CubeDeformation(0.0F, -1.3118F, -0.2F))
                .texOffs(84, 15).addBox(-3.0F, -3.7908F, -5.0F, 6.0F, 5.0F, 10.0F, new CubeDeformation(0.2F, -1.1908F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 1.15F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(78, 30).addBox(-3.5F, -2.1F, -4.0F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.0F, -0.1F, -0.1F)),
                PartPose.offset(0.0F, -2.4F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(56, 30).addBox(-3.0F, -3.6F, -4.2F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.16F, 0.0F, 0.2F))
                .texOffs(0, 33).addBox(-2.5F, -2.5F, -7.2F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.1F, 0.2F, 0.0F))
                .texOffs(32, 42).addBox(-2.0F, -1.9F, -9.9F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F, -0.2F, 0.1F))
                .texOffs(110, 50).addBox(-2.0F, -2.0F, -10.85F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.05F))
                .texOffs(0, 60).addBox(-1.3F, -0.5F, -11.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.35F))
                .texOffs(4, 60).addBox(0.3F, -0.5F, -11.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.35F))
                .texOffs(98, 50).addBox(-1.0F, -4.4F, -3.4F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F, 0.2F, 0.0F))
                .texOffs(82, 49).addBox(2.98F, 0.38F, -3.8F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.02F, -0.02F, 0.2F))
                .texOffs(90, 49).addBox(-3.98F, 0.38F, -3.8F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.02F, -0.02F, 0.2F))
                .texOffs(8, 60).addBox(2.75F, -1.8F, -3.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.05F))
                .texOffs(12, 60).addBox(-3.75F, -1.8F, -3.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, -1.2F, -0.4F, -0.77F, 0.0F, 0.0F));
        head.addOrReplaceChild("headRod0", CubeListBuilder.create()
                .texOffs(52, 59).addBox(-0.5F, -2.0894F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0894F, -0.1F)),
                PartPose.offsetAndRotation(1.7F, 1.0F, -7.6F, 0.2145F, 0.0F, 0.5124F));
        head.addOrReplaceChild("headRod1", CubeListBuilder.create()
                .texOffs(56, 59).addBox(-0.5F, -2.0894F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0894F, -0.1F)),
                PartPose.offsetAndRotation(-1.7F, 1.0F, -7.6F, 0.2145F, 0.0F, -0.5124F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(78, 41).addBox(-1.5F, -0.55F, -6.2F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F, -0.15F, 0.2F)),
                PartPose.offset(0.0F, 2.0F, -3.0F));
        jaw.addOrReplaceChild("jawRod0", CubeListBuilder.create()
                .texOffs(60, 59).addBox(-0.5F, -2.1512F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.1512F, 0.0F)),
                PartPose.offsetAndRotation(1.5F, 0.0F, -4.6F, 0.3043F, 0.0F, 0.7484F));
        jaw.addOrReplaceChild("jawRod1", CubeListBuilder.create()
                .texOffs(64, 59).addBox(-0.5F, -2.0774F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0774F, -0.1F)),
                PartPose.offsetAndRotation(2.8F, -1.4F, -5.2F, -0.2174F, 0.0F, 0.1107F));
        jaw.addOrReplaceChild("jawRod2", CubeListBuilder.create()
                .texOffs(104, 59).addBox(-0.5F, -2.1512F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.1512F, 0.0F)),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -4.6F, 0.3043F, 0.0F, -0.7484F));
        jaw.addOrReplaceChild("jawRod3", CubeListBuilder.create()
                .texOffs(108, 59).addBox(-0.5F, -2.0774F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0774F, -0.1F)),
                PartPose.offsetAndRotation(-2.8F, -1.4F, -5.2F, -0.2174F, 0.0F, -0.1107F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(16, 60).addBox(0.01F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F, 0.22F, -0.14F))
                .texOffs(40, 59).addBox(0.7F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F, 0.2F, -0.1F))
                .texOffs(20, 60).addBox(2.475F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.075F, 0.172F, -0.1F))
                .texOffs(24, 60).addBox(1.2F, -0.5F, -0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.248F, 0.172F, -0.4F)),
                PartPose.offsetAndRotation(2.1F, -3.2F, -0.6F, 0.0F, -0.5F, -1.05F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(32, 60).addBox(-1.01F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F, 0.22F, -0.14F))
                .texOffs(46, 59).addBox(-2.7F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F, 0.2F, -0.1F))
                .texOffs(36, 60).addBox(-3.475F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.075F, 0.172F, -0.1F))
                .texOffs(68, 60).addBox(-2.2F, -0.5F, -0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.248F, 0.172F, -0.4F)),
                PartPose.offsetAndRotation(-2.1F, -3.2F, -0.6F, 0.0F, 0.5F, 1.05F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(28, 60).addBox(-0.52F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.1F, 0.15F)),
                PartPose.offset(3.0F, -1.3F, -3.45F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(72, 60).addBox(-0.48F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.1F, 0.15F)),
                PartPose.offset(-3.0F, -1.3F, -3.45F));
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
        return 6.8F;
    }

    @Override
    public float wallOffsetY() {
        return -6.8F;
    }
}
