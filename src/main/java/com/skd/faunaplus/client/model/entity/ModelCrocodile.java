/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class ModelCrocodile<T extends LivingEntity> extends ModelCrocodilian<T> {

    public ModelCrocodile(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(192, 0).addBox(-4.0F, -2.8F, -13.0F, 8.0F, 7.0F, 5.0F, new CubeDeformation(-0.05F, -0.1F, 0.0F))
                .texOffs(164, 33).addBox(-6.0F, -0.8F, -13.0F, 12.0F, 3.0F, 5.0F, new CubeDeformation(-0.25F, 0.1F, -0.04F))
                .texOffs(94, 49).addBox(-3.0F, 3.5F, -13.0F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.15F, -0.25F, -0.04F))
                .texOffs(80, 0).addBox(-5.0F, -3.9F, -8.0F, 10.0F, 8.0F, 5.0F, new CubeDeformation(0.1F, 0.0F, 0.0F))
                .texOffs(90, 24).addBox(-7.0F, -1.9F, -8.0F, 14.0F, 4.0F, 5.0F, new CubeDeformation(-0.1F, 0.2F, -0.04F))
                .texOffs(16, 43).addBox(-4.5F, 3.5F, -8.0F, 9.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, -0.25F, -0.04F))
                .texOffs(0, 0).addBox(-5.5F, -5.0F, -3.0F, 11.0F, 9.0F, 7.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(36, 0).addBox(-7.5F, -3.5F, -3.0F, 15.0F, 6.0F, 7.0F, new CubeDeformation(0.0F, -0.2F, -0.04F))
                .texOffs(198, 33).addBox(-5.0F, 3.5F, -3.0F, 10.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F, -0.25F, -0.04F))
                .texOffs(110, 0).addBox(-5.0F, -4.1F, 4.0F, 10.0F, 8.0F, 5.0F, new CubeDeformation(0.1F, 0.2F, 0.0F))
                .texOffs(142, 13).addBox(-7.0F, -2.6F, 4.0F, 14.0F, 5.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.04F))
                .texOffs(16, 49).addBox(-4.5F, 3.5F, 4.0F, 9.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, -0.25F, -0.04F))
                .texOffs(82, 13).addBox(-4.0F, -3.0F, 9.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.0F, 0.1F, 0.0F))
                .texOffs(50, 34).addBox(-6.0F, -1.5F, 9.0F, 12.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, -0.2F, -0.04F))
                .texOffs(162, 49).addBox(-3.0F, 3.5F, 9.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.2F, -0.25F, -0.04F))
                .texOffs(130, 55).addBox(1.0F, -3.75F, -11.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(136, 55).addBox(-2.0F, -3.75F, -11.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(142, 55).addBox(3.6F, -3.55F, -11.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(148, 55).addBox(-4.6F, -3.55F, -11.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(40, 58).addBox(1.0F, -4.95F, -8.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(154, 58).addBox(-2.0F, -4.95F, -8.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(160, 58).addBox(3.6F, -4.75F, -8.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(166, 58).addBox(-4.6F, -4.75F, -8.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(172, 58).addBox(1.0F, -4.95F, -6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(178, 58).addBox(-2.0F, -4.95F, -6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(184, 58).addBox(3.6F, -4.75F, -6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(190, 58).addBox(-4.6F, -4.75F, -6.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(196, 58).addBox(1.0F, -6.15F, -3.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(202, 58).addBox(-2.0F, -6.15F, -3.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(208, 58).addBox(3.6F, -5.95F, -3.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(214, 58).addBox(-4.6F, -5.95F, -3.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(220, 58).addBox(1.0F, -6.15F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(226, 58).addBox(-2.0F, -6.15F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(232, 58).addBox(3.6F, -5.95F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(238, 58).addBox(-4.6F, -5.95F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(244, 58).addBox(1.0F, -6.15F, 2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(250, 58).addBox(-2.0F, -6.15F, 2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(0, 59).addBox(3.6F, -5.95F, 2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(6, 59).addBox(-4.6F, -5.95F, 2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(12, 59).addBox(1.0F, -4.95F, 4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(18, 59).addBox(-2.0F, -4.95F, 4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(24, 59).addBox(3.6F, -4.75F, 4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(30, 59).addBox(-4.6F, -4.75F, 4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(46, 59).addBox(1.0F, -4.95F, 7.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(52, 59).addBox(-2.0F, -4.95F, 7.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(58, 59).addBox(3.6F, -4.75F, 7.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(64, 59).addBox(-4.6F, -4.75F, 7.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(70, 59).addBox(1.0F, -3.75F, 10.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(76, 59).addBox(-2.0F, -3.75F, 10.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(82, 59).addBox(3.6F, -3.55F, 10.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F))
                .texOffs(88, 59).addBox(-4.6F, -3.55F, 10.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.25F, -0.1F)),
                PartPose.offset(0.0F, 17.1666F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(218, 0).addBox(-3.5F, -2.8F, -5.4F, 7.0F, 6.0F, 6.0F, new CubeDeformation(-0.2F, 0.1F, 0.2F))
                .texOffs(188, 24).addBox(-5.0F, -1.3F, -5.4F, 10.0F, 3.0F, 6.0F, new CubeDeformation(-0.1F, 0.0F, 0.16F))
                .texOffs(94, 59).addBox(0.8F, -4.25F, -4.75F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(100, 59).addBox(-1.8F, -4.25F, -4.75F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(106, 59).addBox(2.5F, -4.25F, -2.95F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(112, 59).addBox(-3.5F, -4.25F, -2.95F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(118, 59).addBox(0.7F, -4.25F, -2.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F))
                .texOffs(124, 59).addBox(-1.7F, -4.25F, -2.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, -0.15F)),
                PartPose.offset(0.0F, -0.4F, -12.4F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(52, 13).addBox(-4.0F, -3.2F, -6.4F, 8.0F, 4.0F, 7.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(0, 35).addBox(-3.5F, 0.2F, -6.4F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.2F, -0.1F, -0.1F))
                .texOffs(28, 35).addBox(-3.0F, -2.12F, -11.3F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F, -0.02F, 0.1F))
                .texOffs(116, 49).addBox(-2.5F, 0.2F, -11.3F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, -0.1F, 0.0F))
                .texOffs(212, 41).addBox(-2.0F, -1.29F, -17.3F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.1F, 0.11F, 0.1F))
                .texOffs(136, 42).addBox(-1.5F, 0.2F, -17.3F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(182, 49).addBox(-2.5F, -1.29F, -20.3F, 5.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F, 0.07F, 0.1F))
                .texOffs(154, 54).addBox(-2.0F, 0.2F, -20.3F, 4.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.1F, 0.0F))
                .texOffs(94, 42).addBox(-2.5F, -4.05F, -5.6F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, -0.05F, -0.2F))
                .texOffs(200, 62).addBox(-1.5F, -2.2F, -20.1F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, 0.1F, -0.1F))
                .texOffs(234, 62).addBox(0.4F, -2.8F, -19.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.35F, -0.15F))
                .texOffs(212, 49).addBox(1.5F, -4.75F, -6.6F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, -0.05F, 0.0F))
                .texOffs(210, 62).addBox(3.275F, -4.2F, -6.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.425F, 0.1F, -0.05F))
                .texOffs(238, 62).addBox(3.4F, -4.2F, -5.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, 0.1F, -0.25F))
                .texOffs(242, 62).addBox(-1.4F, -2.8F, -19.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.35F, -0.15F))
                .texOffs(222, 49).addBox(-3.5F, -4.75F, -6.6F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, -0.05F, 0.0F))
                .texOffs(216, 62).addBox(-4.275F, -4.2F, -6.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.425F, 0.1F, -0.05F))
                .texOffs(246, 62).addBox(-4.4F, -4.2F, -5.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, 0.1F, -0.25F))
                .texOffs(250, 62).addBox(3.55F, 0.95F, -6.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(0, 63).addBox(-4.55F, 0.95F, -6.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(4, 63).addBox(2.35F, 0.95F, -11.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(8, 63).addBox(-3.35F, 0.95F, -11.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(12, 63).addBox(2.35F, 0.95F, -9.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(16, 63).addBox(-3.35F, 0.95F, -9.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(20, 63).addBox(1.45F, 0.95F, -17.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(24, 63).addBox(-2.45F, 0.95F, -17.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(28, 63).addBox(1.45F, 0.95F, -15.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(32, 63).addBox(-2.45F, 0.95F, -15.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(46, 63).addBox(1.45F, 0.95F, -13.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(50, 63).addBox(-2.45F, 0.95F, -13.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(54, 63).addBox(1.75F, 0.95F, -20.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F))
                .texOffs(58, 63).addBox(-2.75F, 0.95F, -20.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, -0.1F)),
                PartPose.offset(0.0F, 0.7F, -5.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(220, 24).addBox(-4.0F, 0.15F, -5.95F, 8.0F, 2.0F, 7.0F, new CubeDeformation(-0.15F, 0.15F, -0.05F))
                .texOffs(164, 41).addBox(-3.0F, -0.47F, -5.87F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.15F, -0.35F, -0.17F))
                .texOffs(116, 42).addBox(-2.5F, -0.13F, -10.8F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.15F, -0.17F, 0.1F))
                .texOffs(136, 49).addBox(-2.0F, -0.47F, -10.75F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F, -0.35F, -0.05F))
                .texOffs(232, 41).addBox(-2.0F, -0.13F, -16.8F, 4.0F, 2.0F, 6.0F, new CubeDeformation(-0.25F, -0.21F, 0.1F))
                .texOffs(0, 43).addBox(-1.0F, -0.47F, -16.75F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.05F, -0.35F, -0.05F))
                .texOffs(198, 49).addBox(-2.0F, -0.13F, -19.8F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.05F, -0.25F, 0.1F))
                .texOffs(168, 54).addBox(-1.5F, -0.47F, -19.75F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.35F, -0.05F))
                .texOffs(28, 26).addBox(-1.5F, -0.65F, -12.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F, -0.25F, 0.0F))
                .texOffs(62, 63).addBox(3.65F, -0.95F, -5.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(66, 63).addBox(-4.65F, -0.95F, -5.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(70, 63).addBox(2.45F, -0.95F, -10.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(74, 63).addBox(-3.45F, -0.95F, -10.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(78, 63).addBox(2.45F, -0.95F, -8.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(82, 63).addBox(-3.45F, -0.95F, -8.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(86, 63).addBox(1.55F, -0.95F, -16.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(90, 63).addBox(-2.55F, -0.95F, -16.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(94, 63).addBox(1.55F, -0.95F, -14.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(98, 63).addBox(-2.55F, -0.95F, -14.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(102, 63).addBox(1.55F, -0.95F, -12.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(106, 63).addBox(-2.55F, -0.95F, -12.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(110, 63).addBox(1.85F, -0.95F, -19.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(114, 63).addBox(-2.85F, -0.95F, -19.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.15F, -0.1F))
                .texOffs(42, 62).addBox(1.8F, -2.4F, -17.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, -0.2F, -0.1F))
                .texOffs(196, 62).addBox(-2.8F, -2.4F, -17.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, -0.2F, -0.1F)),
                PartPose.offset(0.0F, 1.2F, -0.4F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(222, 62).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F, 0.15F, 0.0F)),
                PartPose.offset(3.4F, -3.7F, -5.05F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(228, 62).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F, 0.15F, 0.0F)),
                PartPose.offset(-3.4F, -3.7F, -5.05F));
        PartDefinition lFront = body.addOrReplaceChild("lFront", CubeListBuilder.create(),
                PartPose.offset(5.4F, 1.6F, -8.6F));
        lFront.addOrReplaceChild("lFrontRod0", CubeListBuilder.create()
                .texOffs(66, 24).addBox(-1.5F, -6.9952F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.0048F, 0.2F)),
                PartPose.offsetAndRotation(-1.4F, 0.0F, 0.0F, -0.2281F, 0.0F, 1.6705F));
        PartDefinition lFrontShin = lFront.addOrReplaceChild("lFrontShin", CubeListBuilder.create(),
                PartPose.offset(4.6F, 0.6F, 1.4F));
        lFrontShin.addOrReplaceChild("lFrontShinRod0", CubeListBuilder.create()
                .texOffs(154, 42).addBox(-1.0F, -4.1518F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.224F, 0.1518F, 0.224F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, 0.4541F, 0.0F, 2.9229F));
        PartDefinition lFrontFoot = lFrontShin.addOrReplaceChild("lFrontFoot", CubeListBuilder.create()
                .texOffs(180, 54).addBox(-1.5F, -0.45F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.05F, 0.2F)),
                PartPose.offsetAndRotation(0.8F, 3.0F, -1.8F, 0.0F, -0.45F, 0.0F));
        lFrontFoot.addOrReplaceChild("lFrontToe0", CubeListBuilder.create()
                .texOffs(228, 54).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.07F, -0.1F))
                .texOffs(118, 63).addBox(-0.5F, -0.29F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -1.8F, 0.0F, 0.64F, 0.0F));
        lFrontFoot.addOrReplaceChild("lFrontToe1", CubeListBuilder.create()
                .texOffs(236, 54).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.11F, -0.1F))
                .texOffs(122, 63).addBox(-0.5F, -0.31F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.21F, 0.0F)),
                PartPose.offsetAndRotation(-0.75F, 0.0F, -1.8F, 0.0F, 0.32F, 0.0F));
        lFrontFoot.addOrReplaceChild("lFrontToe2", CubeListBuilder.create()
                .texOffs(244, 54).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F))
                .texOffs(126, 63).addBox(-0.5F, -0.35F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -1.8F));
        lFrontFoot.addOrReplaceChild("lFrontToe3", CubeListBuilder.create()
                .texOffs(0, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.19F, -0.1F))
                .texOffs(130, 63).addBox(-0.5F, -0.37F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.0F)),
                PartPose.offsetAndRotation(0.75F, 0.0F, -1.8F, 0.0F, -0.32F, 0.0F));
        lFrontFoot.addOrReplaceChild("lFrontToe4", CubeListBuilder.create()
                .texOffs(8, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.23F, -0.1F))
                .texOffs(134, 63).addBox(-0.5F, -0.37F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.0F)),
                PartPose.offsetAndRotation(1.5F, 0.0F, -1.8F, 0.0F, -0.64F, 0.0F));
        PartDefinition lHind = body.addOrReplaceChild("lHind", CubeListBuilder.create(),
                PartPose.offset(5.4F, 1.6F, 7.4F));
        lHind.addOrReplaceChild("lHindRod0", CubeListBuilder.create()
                .texOffs(234, 12).addBox(-2.0F, -7.867F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.15F, -0.133F, 0.15F)),
                PartPose.offsetAndRotation(-1.4F, 0.0F, 0.0F, 0.3844F, 0.0F, 1.6643F));
        PartDefinition lHindShin = lHind.addOrReplaceChild("lHindShin", CubeListBuilder.create(),
                PartPose.offset(5.0F, 0.6F, -2.6F));
        lHindShin.addOrReplaceChild("lHindShinRod0", CubeListBuilder.create()
                .texOffs(70, 42).addBox(-1.5F, -4.8561F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.048F, -0.1439F, 0.048F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, -0.6141F, 0.0F, 2.9229F));
        PartDefinition lHindFoot = lHindShin.addOrReplaceChild("lHindFoot", CubeListBuilder.create()
                .texOffs(192, 54).addBox(-1.5F, -0.45F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.05F, 0.2F)),
                PartPose.offsetAndRotation(0.8F, 3.0F, 2.6F, 0.0F, -0.45F, 0.0F));
        lHindFoot.addOrReplaceChild("lHindToe0", CubeListBuilder.create()
                .texOffs(16, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.07F, 0.15F))
                .texOffs(138, 63).addBox(-0.5F, -0.29F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(-1.125F, 0.0F, -1.8F, 0.0F, 0.48F, 0.0F));
        lHindFoot.addOrReplaceChild("lHindToe1", CubeListBuilder.create()
                .texOffs(24, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.11F, 0.15F))
                .texOffs(142, 63).addBox(-0.5F, -0.31F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.21F, 0.0F)),
                PartPose.offsetAndRotation(-0.375F, 0.0F, -1.8F, 0.0F, 0.16F, 0.0F));
        lHindFoot.addOrReplaceChild("lHindToe2", CubeListBuilder.create()
                .texOffs(32, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, 0.15F))
                .texOffs(146, 63).addBox(-0.5F, -0.35F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(0.375F, 0.0F, -1.8F, 0.0F, -0.16F, 0.0F));
        lHindFoot.addOrReplaceChild("lHindToe3", CubeListBuilder.create()
                .texOffs(50, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.19F, 0.15F))
                .texOffs(150, 63).addBox(-0.5F, -0.35F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(1.125F, 0.0F, -1.8F, 0.0F, -0.48F, 0.0F));
        PartDefinition rFront = body.addOrReplaceChild("rFront", CubeListBuilder.create(),
                PartPose.offset(-5.4F, 1.6F, -8.6F));
        rFront.addOrReplaceChild("rFrontRod0", CubeListBuilder.create()
                .texOffs(78, 24).addBox(-1.5F, -6.9952F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.0048F, 0.2F)),
                PartPose.offsetAndRotation(1.4F, 0.0F, 0.0F, -0.2281F, 0.0F, -1.6705F));
        PartDefinition rFrontShin = rFront.addOrReplaceChild("rFrontShin", CubeListBuilder.create(),
                PartPose.offset(-4.6F, 0.6F, 1.4F));
        rFrontShin.addOrReplaceChild("rFrontShinRod0", CubeListBuilder.create()
                .texOffs(154, 48).addBox(-1.0F, -4.1518F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.224F, 0.1518F, 0.224F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, 0.4541F, 0.0F, -2.9229F));
        PartDefinition rFrontFoot = rFrontShin.addOrReplaceChild("rFrontFoot", CubeListBuilder.create()
                .texOffs(204, 54).addBox(-1.5F, -0.45F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.05F, 0.2F)),
                PartPose.offsetAndRotation(-0.8F, 3.0F, -1.8F, 0.0F, 0.45F, 0.0F));
        rFrontFoot.addOrReplaceChild("rFrontToe0", CubeListBuilder.create()
                .texOffs(58, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.07F, -0.1F))
                .texOffs(234, 64).addBox(-0.5F, -0.29F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -1.8F, 0.0F, 0.64F, 0.0F));
        rFrontFoot.addOrReplaceChild("rFrontToe1", CubeListBuilder.create()
                .texOffs(66, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.11F, -0.1F))
                .texOffs(238, 64).addBox(-0.5F, -0.31F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.21F, 0.0F)),
                PartPose.offsetAndRotation(-0.75F, 0.0F, -1.8F, 0.0F, 0.32F, 0.0F));
        rFrontFoot.addOrReplaceChild("rFrontToe2", CubeListBuilder.create()
                .texOffs(74, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, -0.1F))
                .texOffs(242, 64).addBox(-0.5F, -0.35F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, -1.8F));
        rFrontFoot.addOrReplaceChild("rFrontToe3", CubeListBuilder.create()
                .texOffs(82, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.19F, -0.1F))
                .texOffs(246, 64).addBox(-0.5F, -0.37F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.0F)),
                PartPose.offsetAndRotation(0.75F, 0.0F, -1.8F, 0.0F, -0.32F, 0.0F));
        rFrontFoot.addOrReplaceChild("rFrontToe4", CubeListBuilder.create()
                .texOffs(90, 55).addBox(-0.5F, -0.37F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.23F, -0.1F))
                .texOffs(250, 64).addBox(-0.5F, -0.37F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.27F, 0.0F)),
                PartPose.offsetAndRotation(1.5F, 0.0F, -1.8F, 0.0F, -0.64F, 0.0F));
        PartDefinition rHind = body.addOrReplaceChild("rHind", CubeListBuilder.create(),
                PartPose.offset(-5.4F, 1.6F, 7.4F));
        rHind.addOrReplaceChild("rHindRod0", CubeListBuilder.create()
                .texOffs(36, 13).addBox(-2.0F, -7.867F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.15F, -0.133F, 0.15F)),
                PartPose.offsetAndRotation(1.4F, 0.0F, 0.0F, 0.3844F, 0.0F, -1.6643F));
        PartDefinition rHindShin = rHind.addOrReplaceChild("rHindShin", CubeListBuilder.create(),
                PartPose.offset(-5.0F, 0.6F, -2.6F));
        rHindShin.addOrReplaceChild("rHindShinRod0", CubeListBuilder.create()
                .texOffs(82, 42).addBox(-1.5F, -4.8561F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.048F, -0.1439F, 0.048F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 0.0F, -0.6141F, 0.0F, -2.9229F));
        PartDefinition rHindFoot = rHindShin.addOrReplaceChild("rHindFoot", CubeListBuilder.create()
                .texOffs(216, 54).addBox(-1.5F, -0.45F, -2.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, 0.05F, 0.2F)),
                PartPose.offsetAndRotation(-0.8F, 3.0F, 2.6F, 0.0F, 0.45F, 0.0F));
        rHindFoot.addOrReplaceChild("rHindToe0", CubeListBuilder.create()
                .texOffs(98, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.07F, 0.15F))
                .texOffs(0, 65).addBox(-0.5F, -0.29F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(-1.125F, 0.0F, -1.8F, 0.0F, 0.48F, 0.0F));
        rHindFoot.addOrReplaceChild("rHindToe1", CubeListBuilder.create()
                .texOffs(106, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.11F, 0.15F))
                .texOffs(4, 65).addBox(-0.5F, -0.31F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.21F, 0.0F)),
                PartPose.offsetAndRotation(-0.375F, 0.0F, -1.8F, 0.0F, 0.16F, 0.0F));
        rHindFoot.addOrReplaceChild("rHindToe2", CubeListBuilder.create()
                .texOffs(114, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, 0.15F))
                .texOffs(8, 65).addBox(-0.5F, -0.35F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(0.375F, 0.0F, -1.8F, 0.0F, -0.16F, 0.0F));
        rHindFoot.addOrReplaceChild("rHindToe3", CubeListBuilder.create()
                .texOffs(122, 55).addBox(-0.5F, -0.37F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.19F, 0.15F))
                .texOffs(12, 65).addBox(-0.5F, -0.35F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(1.125F, 0.0F, -1.8F, 0.0F, -0.48F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(140, 0).addBox(-4.0F, -3.4F, -0.6F, 8.0F, 7.0F, 6.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F))
                .texOffs(0, 16).addBox(-5.5F, -1.9F, -0.6F, 11.0F, 4.0F, 6.0F, new CubeDeformation(-0.2F, 0.0F, -0.24F))
                .texOffs(130, 59).addBox(2.362F, -4.45F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, -0.15F, -0.05F))
                .texOffs(136, 59).addBox(-3.362F, -4.45F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, -0.15F, -0.05F))
                .texOffs(142, 59).addBox(2.362F, -4.552F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, -0.048F, -0.05F))
                .texOffs(148, 59).addBox(-3.362F, -4.552F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, -0.048F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.5F, 12.4F, -0.05F, 0.0F, 0.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(168, 0).addBox(-3.0F, -3.28F, -0.6F, 6.0F, 7.0F, 6.0F, new CubeDeformation(0.2313F, -0.2375F, -0.2F))
                .texOffs(142, 23).addBox(-4.5F, -1.78F, -0.6F, 9.0F, 4.0F, 6.0F, new CubeDeformation(0.2313F, -0.2375F, -0.24F))
                .texOffs(36, 62).addBox(2.0549F, -4.305F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.0625F, -0.05F))
                .texOffs(154, 62).addBox(-3.0549F, -4.305F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.0625F, -0.05F))
                .texOffs(160, 62).addBox(2.0549F, -4.407F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.1645F, -0.05F))
                .texOffs(166, 62).addBox(-3.0549F, -4.407F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.1645F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, -0.05F, 0.03F, 0.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(192, 12).addBox(-2.5F, -2.66F, -0.6F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.1625F, 0.025F, -0.2F))
                .texOffs(0, 26).addBox(-4.0F, -1.16F, -0.6F, 8.0F, 3.0F, 6.0F, new CubeDeformation(0.1625F, 0.025F, -0.24F))
                .texOffs(44, 43).addBox(1.7477F, -4.66F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.225F, -0.05F))
                .texOffs(44, 48).addBox(-2.7477F, -4.66F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.225F, -0.05F))
                .texOffs(232, 49).addBox(1.7477F, -4.762F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.123F, -0.05F))
                .texOffs(238, 49).addBox(-2.7477F, -4.762F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.123F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, -0.02F, 0.05F, 0.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(214, 12).addBox(-2.0F, -2.54F, -0.6F, 4.0F, 6.0F, 6.0F, new CubeDeformation(0.0938F, -0.2125F, -0.2F))
                .texOffs(90, 33).addBox(-3.5F, -1.04F, -0.6F, 7.0F, 3.0F, 6.0F, new CubeDeformation(0.0938F, -0.2125F, -0.24F))
                .texOffs(244, 49).addBox(1.4406F, -4.515F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.0125F, -0.05F))
                .texOffs(250, 49).addBox(-2.4406F, -4.515F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.0125F, -0.05F))
                .texOffs(0, 50).addBox(1.4406F, -4.617F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.0895F, -0.05F))
                .texOffs(6, 50).addBox(-2.4406F, -4.617F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.0895F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.0F, 0.06F, 0.0F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(106, 13).addBox(-1.5F, -1.92F, -0.6F, 3.0F, 5.0F, 6.0F, new CubeDeformation(0.194F, 0.05F, -0.2F))
                .texOffs(232, 33).addBox(-3.0F, -0.42F, -0.6F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.025F, 0.219F, -0.24F))
                .texOffs(50, 50).addBox(1.1335F, -4.37F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.2F, -0.05F))
                .texOffs(56, 50).addBox(-2.1335F, -4.37F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.2F, -0.05F))
                .texOffs(62, 50).addBox(1.1335F, -4.37F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.2F, -0.05F))
                .texOffs(68, 50).addBox(-2.1335F, -4.37F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.2F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.02F, 0.04F, 0.0F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(124, 13).addBox(-1.5F, -1.8F, -0.6F, 3.0F, 5.0F, 6.0F, new CubeDeformation(-0.1245F, -0.1875F, -0.2F))
                .texOffs(190, 41).addBox(-2.5F, -0.3F, -0.6F, 5.0F, 2.0F, 6.0F, new CubeDeformation(-0.0438F, 0.2318F, -0.24F))
                .texOffs(74, 50).addBox(-0.5F, -3.9F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.0875F, -0.05F))
                .texOffs(80, 50).addBox(-0.5F, -3.9F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.0875F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.03F, -0.02F, 0.0F));
        PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(172, 23).addBox(-1.0F, -1.18F, -0.6F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.057F, 0.075F, -0.24F))
                .texOffs(50, 42).addBox(-2.0F, -0.18F, -0.6F, 4.0F, 2.0F, 6.0F, new CubeDeformation(-0.1125F, 0.2445F, -0.2F))
                .texOffs(86, 50).addBox(-0.5F, -3.355F, 0.45F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.1F, -0.05F))
                .texOffs(44, 53).addBox(-0.5F, -3.355F, 3.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, -0.1F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.03F, -0.07F, 0.0F));
        PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create()
                .texOffs(52, 24).addBox(-0.5F, -1.06F, -0.6F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.2385F, -0.1625F, -0.24F))
                .texOffs(116, 33).addBox(-1.5F, -0.56F, -0.6F, 3.0F, 3.0F, 6.0F, new CubeDeformation(-0.1812F, -0.2428F, -0.2F))
                .texOffs(172, 62).addBox(-0.5F, -2.31F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.2125F, -0.05F))
                .texOffs(178, 62).addBox(-0.5F, -2.31F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.2125F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.02F, -0.09F, 0.0F));
        tail7.addOrReplaceChild("tail8", CubeListBuilder.create()
                .texOffs(150, 33).addBox(-0.5F, -0.44F, -0.6F, 1.0F, 3.0F, 6.0F, new CubeDeformation(-0.08F, 0.1F, -0.24F))
                .texOffs(134, 33).addBox(-1.0F, -0.44F, -0.6F, 2.0F, 3.0F, 6.0F, new CubeDeformation(-0.25F, -0.23F, -0.2F))
                .texOffs(184, 62).addBox(-0.5F, -1.765F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.025F, -0.05F))
                .texOffs(190, 62).addBox(-0.5F, -1.765F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.025F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.2F, 0.02F, -0.08F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
