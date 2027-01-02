/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class ModelAlligator<T extends LivingEntity> extends ModelCrocodilian<T> {

    public ModelAlligator(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(192, 0).addBox(-4.0F, -2.8F, -13.0F, 8.0F, 7.0F, 5.0F, new CubeDeformation(-0.05F, -0.1F, 0.0F))
                .texOffs(192, 33).addBox(-6.0F, -0.8F, -13.0F, 12.0F, 3.0F, 5.0F, new CubeDeformation(-0.25F, 0.1F, -0.04F))
                .texOffs(212, 49).addBox(-3.0F, 3.5F, -13.0F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.15F, -0.25F, -0.04F))
                .texOffs(80, 0).addBox(-5.0F, -3.9F, -8.0F, 10.0F, 8.0F, 5.0F, new CubeDeformation(0.1F, 0.0F, 0.0F))
                .texOffs(90, 24).addBox(-7.0F, -1.9F, -8.0F, 14.0F, 4.0F, 5.0F, new CubeDeformation(-0.1F, 0.2F, -0.04F))
                .texOffs(132, 49).addBox(-4.5F, 3.5F, -8.0F, 9.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, -0.25F, -0.04F))
                .texOffs(0, 0).addBox(-5.5F, -5.0F, -3.0F, 11.0F, 9.0F, 7.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(36, 0).addBox(-7.5F, -3.5F, -3.0F, 15.0F, 6.0F, 7.0F, new CubeDeformation(0.0F, -0.2F, -0.04F))
                .texOffs(50, 34).addBox(-5.0F, 3.5F, -3.0F, 10.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F, -0.25F, -0.04F))
                .texOffs(110, 0).addBox(-5.0F, -4.1F, 4.0F, 10.0F, 8.0F, 5.0F, new CubeDeformation(0.1F, 0.2F, 0.0F))
                .texOffs(144, 13).addBox(-7.0F, -2.6F, 4.0F, 14.0F, 5.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.04F))
                .texOffs(160, 49).addBox(-4.5F, 3.5F, 4.0F, 9.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, -0.25F, -0.04F))
                .texOffs(84, 13).addBox(-4.0F, -3.0F, 9.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F, 0.1F, 0.0F))
                .texOffs(0, 35).addBox(-6.0F, -1.5F, 9.0F, 12.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, -0.2F, -0.04F))
                .texOffs(0, 50).addBox(-3.0F, 3.5F, 9.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.2F, -0.25F, -0.04F))
                .texOffs(36, 59).addBox(1.0F, -3.75F, -11.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(42, 59).addBox(-2.0F, -3.75F, -11.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(48, 59).addBox(3.6F, -3.55F, -11.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(54, 59).addBox(-4.6F, -3.55F, -11.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(60, 59).addBox(1.0F, -4.95F, -8.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(66, 59).addBox(-2.0F, -4.95F, -8.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(72, 59).addBox(3.6F, -4.75F, -8.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(78, 59).addBox(-4.6F, -4.75F, -8.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(84, 59).addBox(1.0F, -4.95F, -6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(90, 59).addBox(-2.0F, -4.95F, -6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(96, 59).addBox(3.6F, -4.75F, -6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(102, 59).addBox(-4.6F, -4.75F, -6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(132, 59).addBox(1.0F, -6.15F, -3.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(138, 59).addBox(-2.0F, -6.15F, -3.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(144, 59).addBox(3.6F, -5.95F, -3.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(150, 59).addBox(-4.6F, -5.95F, -3.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(156, 59).addBox(1.0F, -6.15F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(162, 59).addBox(-2.0F, -6.15F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(168, 59).addBox(3.6F, -5.95F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(174, 59).addBox(-4.6F, -5.95F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(180, 59).addBox(1.0F, -6.15F, 2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(186, 59).addBox(-2.0F, -6.15F, 2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(192, 59).addBox(3.6F, -5.95F, 2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(198, 59).addBox(-4.6F, -5.95F, 2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(204, 59).addBox(1.0F, -4.95F, 4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(210, 59).addBox(-2.0F, -4.95F, 4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(216, 59).addBox(3.6F, -4.75F, 4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(222, 59).addBox(-4.6F, -4.75F, 4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(228, 59).addBox(1.0F, -4.95F, 7.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(234, 59).addBox(-2.0F, -4.95F, 7.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(240, 59).addBox(3.6F, -4.75F, 7.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(246, 59).addBox(-4.6F, -4.75F, 7.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(0, 60).addBox(1.0F, -3.75F, 10.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(6, 60).addBox(-2.0F, -3.75F, 10.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(12, 60).addBox(3.6F, -3.55F, 10.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(18, 60).addBox(-4.6F, -3.55F, 10.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F)),
                PartPose.offset(0.0F, 17.1666F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(218, 0).addBox(-3.5F, -2.8F, -5.4F, 7.0F, 6.0F, 6.0F, new CubeDeformation(-0.2F, 0.1F, 0.2F))
                .texOffs(190, 24).addBox(-5.0F, -1.3F, -5.4F, 10.0F, 3.0F, 6.0F, new CubeDeformation(-0.1F, 0.0F, 0.16F))
                .texOffs(24, 60).addBox(0.8F, -4.25F, -4.75F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(30, 60).addBox(-1.8F, -4.25F, -4.75F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(108, 60).addBox(2.5F, -4.25F, -2.95F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(114, 60).addBox(-3.5F, -4.25F, -2.95F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(120, 60).addBox(0.7F, -4.25F, -2.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(126, 60).addBox(-1.7F, -4.25F, -2.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F)),
                PartPose.offset(0.0F, -0.4F, -12.4F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(52, 13).addBox(-4.5F, -3.2F, -6.4F, 9.0F, 4.0F, 7.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(226, 33).addBox(-4.0F, 0.2F, -6.4F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.2F, -0.1F, -0.1F))
                .texOffs(0, 26).addBox(-4.0F, -2.07F, -12.1F, 8.0F, 3.0F, 6.0F, new CubeDeformation(0.1F, -0.07F, -0.1F))
                .texOffs(110, 42).addBox(-3.5F, 0.2F, -12.1F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, -0.1F, -0.2F))
                .texOffs(136, 42).addBox(-4.0F, -1.39F, -16.9F, 8.0F, 2.0F, 5.0F, new CubeDeformation(-0.2F, 0.21F, 0.1F))
                .texOffs(188, 49).addBox(-3.5F, 0.2F, -16.9F, 7.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, -0.1F, 0.0F))
                .texOffs(36, 55).addBox(-3.0F, -1.26F, -18.7F, 6.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F, 0.04F, -0.1F))
                .texOffs(132, 63).addBox(-2.5F, 0.2F, -18.7F, 5.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.1F, -0.2F))
                .texOffs(162, 42).addBox(-2.5F, -4.05F, -5.6F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, -0.05F, -0.2F))
                .texOffs(146, 63).addBox(-1.5F, -2.1F, -18.3F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, 0.1F, -0.1F))
                .texOffs(252, 59).addBox(0.4F, -2.8F, -17.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.35F, -0.15F))
                .texOffs(30, 50).addBox(1.5F, -4.75F, -6.6F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, -0.05F, 0.0F))
                .texOffs(164, 63).addBox(3.275F, -4.2F, -6.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.425F, 0.1F, -0.05F))
                .texOffs(252, 61).addBox(3.4F, -4.2F, -5.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, 0.1F, -0.25F))
                .texOffs(188, 63).addBox(-1.4F, -2.8F, -17.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.35F, -0.15F))
                .texOffs(40, 50).addBox(-3.5F, -4.75F, -6.6F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, -0.05F, 0.0F))
                .texOffs(170, 63).addBox(-4.275F, -4.2F, -6.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.425F, 0.1F, -0.05F))
                .texOffs(192, 63).addBox(-4.4F, -4.2F, -5.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, 0.1F, -0.25F))
                .texOffs(196, 63).addBox(4.05F, 0.95F, -6.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(200, 63).addBox(-5.05F, 0.95F, -6.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(204, 63).addBox(3.45F, 0.95F, -11.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(208, 63).addBox(-4.45F, 0.95F, -11.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(212, 63).addBox(3.45F, 0.95F, -9.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(216, 63).addBox(-4.45F, 0.95F, -9.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(220, 63).addBox(3.45F, 0.95F, -8.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(224, 63).addBox(-4.45F, 0.95F, -8.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(228, 63).addBox(3.15F, 0.95F, -16.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(232, 63).addBox(-4.15F, 0.95F, -16.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(236, 63).addBox(3.15F, 0.95F, -14.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(240, 63).addBox(-4.15F, 0.95F, -14.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F)),
                PartPose.offset(0.0F, 0.7F, -5.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(222, 24).addBox(-4.0F, 0.15F, -5.95F, 8.0F, 2.0F, 7.0F, new CubeDeformation(-0.2F, 0.15F, -0.05F))
                .texOffs(192, 41).addBox(-3.0F, -0.47F, -5.87F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.1F, -0.35F, -0.17F))
                .texOffs(218, 41).addBox(-3.0F, -0.13F, -11.6F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, -0.17F, -0.1F))
                .texOffs(0, 43).addBox(-2.5F, -0.47F, -11.55F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, -0.35F, -0.25F))
                .texOffs(110, 49).addBox(-3.0F, -0.13F, -16.4F, 6.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F, -0.21F, 0.1F))
                .texOffs(234, 49).addBox(-2.0F, -0.47F, -16.35F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, -0.35F, -0.05F))
                .texOffs(52, 55).addBox(-2.0F, -0.13F, -18.2F, 4.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.25F, -0.1F))
                .texOffs(156, 63).addBox(-1.0F, -0.47F, -18.15F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, -0.35F, -0.25F))
                .texOffs(28, 26).addBox(-1.5F, -0.65F, -12.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F, -0.25F, 0.0F)),
                PartPose.offset(0.0F, 1.2F, -0.4F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(176, 63).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F, 0.15F, 0.0F)),
                PartPose.offset(3.4F, -3.7F, -5.05F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(182, 63).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F, 0.15F, 0.0F)),
                PartPose.offset(-3.4F, -3.7F, -5.05F));
        PartDefinition lFront = body.addOrReplaceChild("lFront", CubeListBuilder.create(),
                PartPose.offset(5.4F, 1.6F, -8.6F));
        lFront.addOrReplaceChild("lFrontRod0", CubeListBuilder.create()
                .texOffs(66, 24).addBox(-1.5F, -6.9952F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.0048F, 0.2F)),
                PartPose.offsetAndRotation(-1.4F, 0.0F, 0.0F, -0.2281F, 0.0F, 1.6705F));
        PartDefinition lFrontShin = lFront.addOrReplaceChild("lFrontShin", CubeListBuilder.create(),
                PartPose.offset(4.6F, 0.6F, 1.4F));
        lFrontShin.addOrReplaceChild("lFrontShinRod0", CubeListBuilder.create()
                .texOffs(22, 43).addBox(-1.0F, -4.1518F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.224F, 0.1518F, 0.224F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, 0.4541F, 0.0F, 2.9229F));
        PartDefinition lFrontFoot = lFrontShin.addOrReplaceChild("lFrontFoot", CubeListBuilder.create()
                .texOffs(64, 55).addBox(-1.5F, -0.45F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.05F, 0.2F)),
                PartPose.offsetAndRotation(0.8F, 3.0F, -1.8F, 0.0F, -0.45F, 0.0F));
        lFrontFoot.addOrReplaceChild("lFrontToe0", CubeListBuilder.create()
                .texOffs(100, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.07F, -0.1F))
                .texOffs(244, 63).addBox(-0.5F, -0.29F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -1.8F, 0.0F, 0.64F, 0.0F));
        lFrontFoot.addOrReplaceChild("lFrontToe1", CubeListBuilder.create()
                .texOffs(144, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.11F, -0.1F))
                .texOffs(248, 63).addBox(-0.5F, -0.31F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.21F, 0.0F)),
                PartPose.offsetAndRotation(-0.75F, 0.0F, -1.8F, 0.0F, 0.32F, 0.0F));
        lFrontFoot.addOrReplaceChild("lFrontToe2", CubeListBuilder.create()
                .texOffs(152, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F))
                .texOffs(252, 63).addBox(-0.5F, -0.35F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -1.8F));
        lFrontFoot.addOrReplaceChild("lFrontToe3", CubeListBuilder.create()
                .texOffs(160, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.19F, -0.1F))
                .texOffs(0, 64).addBox(-0.5F, -0.37F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.0F)),
                PartPose.offsetAndRotation(0.75F, 0.0F, -1.8F, 0.0F, -0.32F, 0.0F));
        lFrontFoot.addOrReplaceChild("lFrontToe4", CubeListBuilder.create()
                .texOffs(168, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.23F, -0.1F))
                .texOffs(4, 64).addBox(-0.5F, -0.37F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.0F)),
                PartPose.offsetAndRotation(1.5F, 0.0F, -1.8F, 0.0F, -0.64F, 0.0F));
        PartDefinition lHind = body.addOrReplaceChild("lHind", CubeListBuilder.create(),
                PartPose.offset(5.4F, 1.6F, 7.4F));
        lHind.addOrReplaceChild("lHindRod0", CubeListBuilder.create()
                .texOffs(234, 12).addBox(-2.0F, -7.867F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.15F, -0.133F, 0.15F)),
                PartPose.offsetAndRotation(-1.4F, 0.0F, 0.0F, 0.3844F, 0.0F, 1.6643F));
        PartDefinition lHindShin = lHind.addOrReplaceChild("lHindShin", CubeListBuilder.create(),
                PartPose.offset(5.0F, 0.6F, -2.6F));
        lHindShin.addOrReplaceChild("lHindShinRod0", CubeListBuilder.create()
                .texOffs(242, 41).addBox(-1.5F, -4.8561F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.048F, -0.1439F, 0.048F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, -0.6141F, 0.0F, 2.9229F));
        PartDefinition lHindFoot = lHindShin.addOrReplaceChild("lHindFoot", CubeListBuilder.create()
                .texOffs(76, 55).addBox(-1.5F, -0.45F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.05F, 0.2F)),
                PartPose.offsetAndRotation(0.8F, 3.0F, 2.6F, 0.0F, -0.45F, 0.0F));
        lHindFoot.addOrReplaceChild("lHindToe0", CubeListBuilder.create()
                .texOffs(176, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.07F, 0.15F))
                .texOffs(8, 64).addBox(-0.5F, -0.29F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(-1.125F, 0.0F, -1.8F, 0.0F, 0.48F, 0.0F));
        lHindFoot.addOrReplaceChild("lHindToe1", CubeListBuilder.create()
                .texOffs(184, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.11F, 0.15F))
                .texOffs(12, 64).addBox(-0.5F, -0.31F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.21F, 0.0F)),
                PartPose.offsetAndRotation(-0.375F, 0.0F, -1.8F, 0.0F, 0.16F, 0.0F));
        lHindFoot.addOrReplaceChild("lHindToe2", CubeListBuilder.create()
                .texOffs(192, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, 0.15F))
                .texOffs(16, 64).addBox(-0.5F, -0.35F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(0.375F, 0.0F, -1.8F, 0.0F, -0.16F, 0.0F));
        lHindFoot.addOrReplaceChild("lHindToe3", CubeListBuilder.create()
                .texOffs(200, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.19F, 0.15F))
                .texOffs(20, 64).addBox(-0.5F, -0.35F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(1.125F, 0.0F, -1.8F, 0.0F, -0.48F, 0.0F));
        PartDefinition rFront = body.addOrReplaceChild("rFront", CubeListBuilder.create(),
                PartPose.offset(-5.4F, 1.6F, -8.6F));
        rFront.addOrReplaceChild("rFrontRod0", CubeListBuilder.create()
                .texOffs(78, 24).addBox(-1.5F, -6.9952F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.0048F, 0.2F)),
                PartPose.offsetAndRotation(1.4F, 0.0F, 0.0F, -0.2281F, 0.0F, -1.6705F));
        PartDefinition rFrontShin = rFront.addOrReplaceChild("rFrontShin", CubeListBuilder.create(),
                PartPose.offset(-4.6F, 0.6F, 1.4F));
        rFrontShin.addOrReplaceChild("rFrontShinRod0", CubeListBuilder.create()
                .texOffs(22, 49).addBox(-1.0F, -4.1518F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.224F, 0.1518F, 0.224F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, 0.4541F, 0.0F, -2.9229F));
        PartDefinition rFrontFoot = rFrontShin.addOrReplaceChild("rFrontFoot", CubeListBuilder.create()
                .texOffs(88, 55).addBox(-1.5F, -0.45F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.05F, 0.2F)),
                PartPose.offsetAndRotation(-0.8F, 3.0F, -1.8F, 0.0F, 0.45F, 0.0F));
        rFrontFoot.addOrReplaceChild("rFrontToe0", CubeListBuilder.create()
                .texOffs(208, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.07F, -0.1F))
                .texOffs(24, 64).addBox(-0.5F, -0.29F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -1.8F, 0.0F, 0.64F, 0.0F));
        rFrontFoot.addOrReplaceChild("rFrontToe1", CubeListBuilder.create()
                .texOffs(216, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.11F, -0.1F))
                .texOffs(28, 64).addBox(-0.5F, -0.31F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.21F, 0.0F)),
                PartPose.offsetAndRotation(-0.75F, 0.0F, -1.8F, 0.0F, 0.32F, 0.0F));
        rFrontFoot.addOrReplaceChild("rFrontToe2", CubeListBuilder.create()
                .texOffs(224, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F))
                .texOffs(32, 64).addBox(-0.5F, -0.35F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -1.8F));
        rFrontFoot.addOrReplaceChild("rFrontToe3", CubeListBuilder.create()
                .texOffs(232, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.19F, -0.1F))
                .texOffs(108, 64).addBox(-0.5F, -0.37F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.0F)),
                PartPose.offsetAndRotation(0.75F, 0.0F, -1.8F, 0.0F, -0.32F, 0.0F));
        rFrontFoot.addOrReplaceChild("rFrontToe4", CubeListBuilder.create()
                .texOffs(240, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.23F, -0.1F))
                .texOffs(112, 64).addBox(-0.5F, -0.37F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.0F)),
                PartPose.offsetAndRotation(1.5F, 0.0F, -1.8F, 0.0F, -0.64F, 0.0F));
        PartDefinition rHind = body.addOrReplaceChild("rHind", CubeListBuilder.create(),
                PartPose.offset(-5.4F, 1.6F, 7.4F));
        rHind.addOrReplaceChild("rHindRod0", CubeListBuilder.create()
                .texOffs(36, 13).addBox(-2.0F, -7.867F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.15F, -0.133F, 0.15F)),
                PartPose.offsetAndRotation(1.4F, 0.0F, 0.0F, 0.3844F, 0.0F, -1.6643F));
        PartDefinition rHindShin = rHind.addOrReplaceChild("rHindShin", CubeListBuilder.create(),
                PartPose.offset(-5.0F, 0.6F, -2.6F));
        rHindShin.addOrReplaceChild("rHindShinRod0", CubeListBuilder.create()
                .texOffs(98, 42).addBox(-1.5F, -4.8561F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.048F, -0.1439F, 0.048F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, -0.6141F, 0.0F, -2.9229F));
        PartDefinition rHindFoot = rHindShin.addOrReplaceChild("rHindFoot", CubeListBuilder.create()
                .texOffs(132, 55).addBox(-1.5F, -0.45F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.05F, 0.2F)),
                PartPose.offsetAndRotation(-0.8F, 3.0F, 2.6F, 0.0F, 0.45F, 0.0F));
        rHindFoot.addOrReplaceChild("rHindToe0", CubeListBuilder.create()
                .texOffs(248, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.07F, 0.15F))
                .texOffs(116, 64).addBox(-0.5F, -0.29F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(-1.125F, 0.0F, -1.8F, 0.0F, 0.48F, 0.0F));
        rHindFoot.addOrReplaceChild("rHindToe1", CubeListBuilder.create()
                .texOffs(108, 56).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.11F, 0.15F))
                .texOffs(120, 64).addBox(-0.5F, -0.31F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.21F, 0.0F)),
                PartPose.offsetAndRotation(-0.375F, 0.0F, -1.8F, 0.0F, 0.16F, 0.0F));
        rHindFoot.addOrReplaceChild("rHindToe2", CubeListBuilder.create()
                .texOffs(116, 56).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, 0.15F))
                .texOffs(124, 64).addBox(-0.5F, -0.35F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(0.375F, 0.0F, -1.8F, 0.0F, -0.16F, 0.0F));
        rHindFoot.addOrReplaceChild("rHindToe3", CubeListBuilder.create()
                .texOffs(124, 56).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.19F, 0.15F))
                .texOffs(128, 64).addBox(-0.5F, -0.35F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(1.125F, 0.0F, -1.8F, 0.0F, -0.48F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(140, 0).addBox(-4.0F, -3.4F, -0.6F, 8.0F, 7.0F, 6.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F))
                .texOffs(0, 16).addBox(-5.5F, -1.9F, -0.6F, 11.0F, 4.0F, 6.0F, new CubeDeformation(-0.2F, 0.0F, -0.24F))
                .texOffs(36, 63).addBox(2.362F, -4.45F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, -0.15F, -0.05F))
                .texOffs(42, 63).addBox(-3.362F, -4.45F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, -0.15F, -0.05F))
                .texOffs(48, 63).addBox(2.362F, -4.552F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, -0.048F, -0.05F))
                .texOffs(54, 63).addBox(-3.362F, -4.552F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, -0.048F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.5F, 12.4F, -0.05F, 0.0F, 0.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(168, 0).addBox(-3.0F, -3.28F, -0.6F, 6.0F, 7.0F, 6.0F, new CubeDeformation(0.2313F, -0.2375F, -0.2F))
                .texOffs(144, 23).addBox(-4.5F, -1.78F, -0.6F, 9.0F, 4.0F, 6.0F, new CubeDeformation(0.2313F, -0.2375F, -0.24F))
                .texOffs(60, 63).addBox(2.0549F, -4.305F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.0625F, -0.05F))
                .texOffs(66, 63).addBox(-3.0549F, -4.305F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.0625F, -0.05F))
                .texOffs(72, 63).addBox(2.0549F, -4.407F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.1645F, -0.05F))
                .texOffs(78, 63).addBox(-3.0549F, -4.407F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.1645F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, -0.05F, 0.03F, 0.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(192, 12).addBox(-2.5F, -2.66F, -0.6F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.1625F, 0.025F, -0.2F))
                .texOffs(90, 33).addBox(-4.0F, -1.16F, -0.6F, 8.0F, 3.0F, 6.0F, new CubeDeformation(0.1625F, 0.025F, -0.24F))
                .texOffs(50, 50).addBox(1.7477F, -4.66F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.225F, -0.05F))
                .texOffs(56, 50).addBox(-2.7477F, -4.66F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.225F, -0.05F))
                .texOffs(62, 50).addBox(1.7477F, -4.762F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.123F, -0.05F))
                .texOffs(68, 50).addBox(-2.7477F, -4.762F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.123F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, -0.02F, 0.05F, 0.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(214, 12).addBox(-2.0F, -2.54F, -0.6F, 4.0F, 6.0F, 6.0F, new CubeDeformation(0.0938F, -0.2125F, -0.2F))
                .texOffs(118, 33).addBox(-3.5F, -1.04F, -0.6F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0938F, -0.2125F, -0.24F))
                .texOffs(74, 50).addBox(1.4406F, -4.515F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.0125F, -0.05F))
                .texOffs(80, 50).addBox(-2.4406F, -4.515F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.0125F, -0.05F))
                .texOffs(86, 50).addBox(1.4406F, -4.617F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.0895F, -0.05F))
                .texOffs(92, 50).addBox(-2.4406F, -4.617F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.0895F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.0F, 0.06F, 0.0F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(108, 13).addBox(-1.5F, -1.92F, -0.6F, 3.0F, 5.0F, 6.0F, new CubeDeformation(0.194F, 0.05F, -0.2F))
                .texOffs(32, 42).addBox(-3.0F, -0.42F, -0.6F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.025F, 0.219F, -0.24F))
                .texOffs(98, 50).addBox(1.1335F, -4.37F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.2F, -0.05F))
                .texOffs(104, 50).addBox(-2.1335F, -4.37F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.2F, -0.05F))
                .texOffs(0, 55).addBox(1.1335F, -4.37F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.2F, -0.05F))
                .texOffs(6, 55).addBox(-2.1335F, -4.37F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.2F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.02F, 0.04F, 0.0F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(126, 13).addBox(-1.5F, -1.8F, -0.6F, 3.0F, 5.0F, 6.0F, new CubeDeformation(-0.1245F, -0.1875F, -0.2F))
                .texOffs(56, 42).addBox(-2.5F, -0.3F, -0.6F, 5.0F, 2.0F, 6.0F, new CubeDeformation(-0.0438F, 0.2318F, -0.24F))
                .texOffs(12, 55).addBox(-0.5F, -3.9F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.0875F, -0.05F))
                .texOffs(18, 55).addBox(-0.5F, -3.9F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.0875F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.03F, -0.02F, 0.0F));
        PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(174, 23).addBox(-1.0F, -1.18F, -0.6F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.057F, 0.075F, -0.24F))
                .texOffs(78, 42).addBox(-2.0F, -0.18F, -0.6F, 4.0F, 2.0F, 6.0F, new CubeDeformation(-0.1125F, 0.2445F, -0.2F))
                .texOffs(24, 55).addBox(-0.5F, -3.355F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.1F, -0.05F))
                .texOffs(30, 55).addBox(-0.5F, -3.355F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.1F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.03F, -0.07F, 0.0F));
        PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create()
                .texOffs(52, 24).addBox(-0.5F, -1.06F, -0.6F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.2385F, -0.1625F, -0.24F))
                .texOffs(144, 33).addBox(-1.5F, -0.56F, -0.6F, 3.0F, 3.0F, 6.0F, new CubeDeformation(-0.1812F, -0.2428F, -0.2F))
                .texOffs(84, 63).addBox(-0.5F, -2.31F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.2125F, -0.05F))
                .texOffs(90, 63).addBox(-0.5F, -2.31F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.2125F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.02F, -0.09F, 0.0F));
        tail7.addOrReplaceChild("tail8", CubeListBuilder.create()
                .texOffs(178, 33).addBox(-0.5F, -0.44F, -0.6F, 1.0F, 3.0F, 6.0F, new CubeDeformation(-0.08F, 0.1F, -0.24F))
                .texOffs(162, 33).addBox(-1.0F, -0.44F, -0.6F, 2.0F, 3.0F, 6.0F, new CubeDeformation(-0.25F, -0.23F, -0.2F))
                .texOffs(96, 63).addBox(-0.5F, -1.765F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.025F, -0.05F))
                .texOffs(102, 63).addBox(-0.5F, -1.765F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.025F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.02F, -0.08F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
