/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelBlackBearHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelBlackBearHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(110, 20).addBox(-5.0F, -2.9F, -6.8F, 10.0F, 7.0F, 11.0F, new CubeDeformation(0.35F, 2.0F, -4.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(110, 20).addBox(-5.0F, -5.3411F, -5.5F, 10.0F, 7.0F, 11.0F, new CubeDeformation(0.2F, -0.7411F, 0.0F))
                .texOffs(202, 0).addBox(-4.5F, -4.7309F, -6.5F, 9.0F, 6.0F, 13.0F, new CubeDeformation(-0.1F, -0.5309F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 1.35F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(94, 38).addBox(-4.5F, -3.2F, -4.5F, 9.0F, 4.0F, 9.0F, new CubeDeformation(0.0F, 0.0F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(162, 38).addBox(-3.5F, -3.6F, -4.4F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.2F, 0.0F, 0.0F))
                .texOffs(96, 62).addBox(-3.0F, -4.1F, -3.2F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, 0.2F, 0.2F))
                .texOffs(182, 51).addBox(-4.0F, -1.2F, -2.6F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.2F, 0.2F, 0.0F))
                .texOffs(64, 62).addBox(-2.5F, -2.4F, -6.6F, 5.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, -0.2F, -0.2F))
                .texOffs(80, 62).addBox(-2.0F, -1.75F, -9.8F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F))
                .texOffs(26, 63).addBox(-1.0F, -2.05F, -10.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.25F, 0.0F))
                .texOffs(132, 66).addBox(0.83F, 1.8F, -9.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.17F, 0.2F, -0.15F))
                .texOffs(136, 66).addBox(-1.83F, 1.8F, -9.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.17F, 0.2F, -0.15F))
                .texOffs(140, 66).addBox(3.25F, -1.5F, -4.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.05F))
                .texOffs(144, 66).addBox(-4.25F, -1.5F, -4.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.05F))
                .texOffs(202, 66).addBox(1.8F, -1.5F, -4.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.35F))
                .texOffs(206, 66).addBox(-2.8F, -1.5F, -4.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, -2.4F, -0.4F, -0.91F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 61).addBox(-1.5F, -0.55F, -5.8F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, -0.25F, 0.2F))
                .texOffs(210, 66).addBox(0.6F, -0.8F, -5.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F))
                .texOffs(214, 66).addBox(-1.6F, -0.8F, -5.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F)),
                PartPose.offset(0.0F, 2.3F, -3.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(246, 62).addBox(-1.5F, -1.44F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(32, 63).addBox(-1.0F, -2.1F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.04F))
                .texOffs(46, 66).addBox(-1.0F, -1.204F, -1.05F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.16F, -0.4F)),
                PartPose.offsetAndRotation(3.0F, -3.5F, -0.6F, 0.0F, -0.2F, 0.45F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(18, 63).addBox(-1.5F, -1.44F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(38, 63).addBox(-1.0F, -2.1F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.04F))
                .texOffs(58, 66).addBox(-1.0F, -1.204F, -1.05F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.16F, -0.4F)),
                PartPose.offsetAndRotation(-3.0F, -3.5F, -0.6F, 0.0F, 0.2F, -0.45F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(52, 66).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, 0.025F)),
                PartPose.offset(2.7F, -1.0F, -3.725F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(126, 66).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, 0.025F)),
                PartPose.offset(-2.7F, -1.0F, -3.725F));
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
        return 7.7F;
    }

    @Override
    public float wallOffsetY() {
        return -7.7F;
    }
}
