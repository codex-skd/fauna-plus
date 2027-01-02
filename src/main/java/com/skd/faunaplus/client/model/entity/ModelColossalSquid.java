/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelColossalSquid<T extends Entity> extends ModelLargeSquid<T> {

    public ModelColossalSquid(ModelPart root) {
        super(root, 7);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(172, 0).addBox(-3.0F, -1.0F, -4.0F, 6.0F, 9.0F, 8.0F, new CubeDeformation(-0.12F, 0.0F, 0.14F))
                .texOffs(138, 17).addBox(-4.5F, -1.0F, -2.5F, 9.0F, 9.0F, 5.0F, new CubeDeformation(0.0F, -0.04F, 0.1496F))
                .texOffs(108, 40).addBox(-2.5F, 7.4F, -3.5F, 5.0F, 2.0F, 7.0F, new CubeDeformation(-0.0232F, -0.04F, 0.1F))
                .texOffs(72, 50).addBox(-4.0F, 7.4F, -2.5F, 8.0F, 2.0F, 5.0F, new CubeDeformation(-0.13F, 0.0F, -0.196F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        head.addOrReplaceChild("lEye", CubeListBuilder.create()
                .texOffs(38, 33).addBox(-0.5F, -2.5F, -2.5F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.0F, 0.2F, 0.2F))
                .texOffs(16, 45).addBox(0.15F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.35F, 0.2F, 0.2F))
                .texOffs(8, 54).addBox(0.35F, -1.5F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.35F, -0.18F, -0.18F)),
                PartPose.offset(4.5F, 3.78F, -0.4F));
        head.addOrReplaceChild("rEye", CubeListBuilder.create()
                .texOffs(50, 33).addBox(-0.5F, -2.5F, -2.5F, 1.0F, 5.0F, 5.0F, new CubeDeformation(0.0F, 0.2F, 0.2F))
                .texOffs(26, 45).addBox(-1.15F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.35F, 0.2F, 0.2F))
                .texOffs(88, 57).addBox(-1.35F, -1.5F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.35F, -0.18F, -0.18F)),
                PartPose.offset(-4.5F, 3.78F, -0.4F));
        PartDefinition mantle = head.addOrReplaceChild("mantle", CubeListBuilder.create()
                .texOffs(200, 16).addBox(-4.0F, -3.0F, -6.0F, 8.0F, 3.0F, 12.0F, new CubeDeformation(0.16F, 0.0F, 0.0F))
                .texOffs(72, 20).addBox(-6.5F, -3.0F, -4.0F, 13.0F, 3.0F, 8.0F, new CubeDeformation(0.0F, -0.04F, -0.16F))
                .texOffs(0, 0).addBox(-5.0F, -14.0F, -7.0F, 10.0F, 11.0F, 14.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F))
                .texOffs(48, 0).addBox(-7.5F, -14.0F, -4.5F, 15.0F, 11.0F, 9.0F, new CubeDeformation(0.0F, -0.04F, -0.148F))
                .texOffs(96, 0).addBox(-4.5F, -22.0F, -6.0F, 9.0F, 8.0F, 12.0F, new CubeDeformation(-0.148F, 0.0F, 0.2F))
                .texOffs(200, 0).addBox(-7.0F, -22.0F, -4.0F, 14.0F, 8.0F, 8.0F, new CubeDeformation(-0.2F, -0.04F, -0.032F))
                .texOffs(138, 0).addBox(-3.5F, -29.0F, -5.0F, 7.0F, 7.0F, 10.0F, new CubeDeformation(0.02F, 0.0F, 0.0F))
                .texOffs(166, 17).addBox(-5.5F, -29.0F, -3.0F, 11.0F, 7.0F, 6.0F, new CubeDeformation(0.0F, -0.04F, 0.2F))
                .texOffs(48, 20).addBox(-2.5F, -35.0F, -3.5F, 5.0F, 6.0F, 7.0F, new CubeDeformation(0.06F, 0.0F, 0.1F))
                .texOffs(0, 25).addBox(-4.0F, -35.0F, -2.5F, 8.0F, 6.0F, 5.0F, new CubeDeformation(0.0F, -0.04F, -0.196F))
                .texOffs(114, 20).addBox(-1.5F, -40.0F, -2.5F, 3.0F, 5.0F, 5.0F, new CubeDeformation(0.1F, 0.0F, -0.2F))
                .texOffs(46, 43).addBox(-2.5F, -40.0F, -1.5F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, -0.04F, -0.028F))
                .texOffs(72, 57).addBox(-1.0F, -44.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.232F, 0.0F, 0.2F))
                .texOffs(80, 57).addBox(-1.0F, -44.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.2F, -0.04F, -0.232F))
                .texOffs(96, 57).addBox(-2.5F, -1.6F, -5.78F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, 0.0F, -0.2F)),
                PartPose.offset(0.0F, 0.4F, 0.0F));
        mantle.addOrReplaceChild("siphon", CubeListBuilder.create()
                .texOffs(132, 50).addBox(-1.5F, -1.2F, -1.6F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, -4.5F, -0.25F, 0.0F, 0.0F));
        PartDefinition lFin = mantle.addOrReplaceChild("lFin", CubeListBuilder.create()
                .texOffs(0, 61).addBox(0.0F, -45.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(142, 61).addBox(0.2F, -42.0F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, 0.1F))
                .texOffs(126, 57).addBox(0.0F, -39.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(142, 57).addBox(0.0F, -36.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(158, 57).addBox(0.0F, -33.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(174, 57).addBox(0.0F, -30.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(190, 57).addBox(0.0F, -27.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(206, 57).addBox(0.0F, -24.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F)),
                PartPose.offset(1.0F, 0.0F, 0.0F));
        lFin.addOrReplaceChild("lFinTip", CubeListBuilder.create()
                .texOffs(106, 62).addBox(-0.2F, -39.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, 0.0F, -0.1F))
                .texOffs(60, 58).addBox(0.0F, -36.0F, -0.5F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(156, 61).addBox(0.2F, -33.0F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.1F))
                .texOffs(170, 61).addBox(0.0F, -30.0F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(212, 61).addBox(0.2F, -27.0F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.1F))
                .texOffs(114, 62).addBox(-0.2F, -24.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, 0.0F, -0.1F)),
                PartPose.offset(7.0F, 0.0F, 0.0F));
        PartDefinition rFin = mantle.addOrReplaceChild("rFin", CubeListBuilder.create()
                .texOffs(222, 62).addBox(-3.0F, -45.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(184, 61).addBox(-6.2F, -42.0F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, 0.1F))
                .texOffs(44, 58).addBox(-7.0F, -39.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(222, 58).addBox(-7.0F, -36.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(238, 58).addBox(-7.0F, -33.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(8, 60).addBox(-7.0F, -30.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(24, 60).addBox(-7.0F, -27.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F))
                .texOffs(126, 61).addBox(-7.0F, -24.0F, -0.5F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, 0.1F)),
                PartPose.offset(-1.0F, 0.0F, 0.0F));
        rFin.addOrReplaceChild("rFinTip", CubeListBuilder.create()
                .texOffs(230, 62).addBox(-2.8F, -39.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, 0.0F, -0.1F))
                .texOffs(54, 62).addBox(-5.0F, -36.0F, -0.5F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(198, 61).addBox(-6.2F, -33.0F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.1F))
                .texOffs(40, 62).addBox(-6.0F, -30.0F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(96, 62).addBox(-4.2F, -27.0F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.1F))
                .texOffs(238, 62).addBox(-2.8F, -24.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, 0.0F, -0.1F)),
                PartPose.offset(-7.0F, 0.0F, 0.0F));
        PartDefinition arm00 = head.addOrReplaceChild("arm00", CubeListBuilder.create()
                .texOffs(240, 22).addBox(-1.5F, 0.156F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, 0.156F, 0.2F))
                .texOffs(62, 43).addBox(-1.0F, 0.006F, -2.3F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.088F, -0.194F, -0.35F)),
                PartPose.offsetAndRotation(1.0332F, 8.6F, 2.4945F, 0.16F, 0.3927F, 0.0F));
        PartDefinition arm01 = arm00.addOrReplaceChild("arm01", CubeListBuilder.create()
                .texOffs(26, 25).addBox(-1.5F, 0.156F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1125F, 0.156F, -0.1125F))
                .texOffs(0, 46).addBox(-1.0F, 0.006F, -1.9875F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.112F, -0.194F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.912F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm02 = arm01.addOrReplaceChild("arm02", CubeListBuilder.create()
                .texOffs(16, 36).addBox(-1.0F, 0.156F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.075F, 0.156F, 0.075F))
                .texOffs(12, 46).addBox(-0.5F, 0.006F, -1.675F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.188F, -0.194F, -0.35F))
                .texOffs(66, 62).addBox(-0.5F, 0.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(122, 62).addBox(-0.5F, 2.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(246, 62).addBox(-0.5F, 4.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 6.912F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm03 = arm02.addOrReplaceChild("arm03", CubeListBuilder.create()
                .texOffs(162, 40).addBox(-1.0F, 0.156F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2375F, 0.156F, -0.2375F))
                .texOffs(112, 49).addBox(-0.5F, 0.006F, -1.3625F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.012F, -0.194F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.912F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm03.addOrReplaceChild("arm04", CubeListBuilder.create()
                .texOffs(116, 49).addBox(-0.5F, 0.156F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.05F, 0.156F, -0.05F))
                .texOffs(120, 49).addBox(-0.5F, 0.006F, -1.05F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.212F, -0.194F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.912F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm10 = head.addOrReplaceChild("arm10", CubeListBuilder.create()
                .texOffs(114, 30).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(98, 50).addBox(-1.0F, 0.25F, -2.3F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.088F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(2.4945F, 8.6F, 1.0332F, 0.16F, 1.1781F, 0.0F));
        PartDefinition arm11 = arm10.addOrReplaceChild("arm11", CubeListBuilder.create()
                .texOffs(126, 30).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1125F, -0.1F, -0.1125F))
                .texOffs(142, 50).addBox(-1.0F, 0.25F, -1.9875F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.112F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm12 = arm11.addOrReplaceChild("arm12", CubeListBuilder.create()
                .texOffs(170, 40).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.075F, -0.1F, 0.075F))
                .texOffs(46, 51).addBox(-0.5F, 0.25F, -1.675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.188F, 0.05F, -0.35F))
                .texOffs(250, 62).addBox(-0.5F, 0.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(70, 63).addBox(-0.5F, 2.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(74, 63).addBox(-0.5F, 4.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm13 = arm12.addOrReplaceChild("arm13", CubeListBuilder.create()
                .texOffs(178, 40).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2375F, -0.1F, -0.2375F))
                .texOffs(50, 51).addBox(-0.5F, 0.25F, -1.3625F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.012F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm13.addOrReplaceChild("arm14", CubeListBuilder.create()
                .texOffs(124, 49).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(54, 51).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm20 = head.addOrReplaceChild("arm20", CubeListBuilder.create()
                .texOffs(166, 30).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(148, 50).addBox(-1.0F, 0.25F, -2.3F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.088F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(2.4945F, 8.6F, -1.0332F, 0.16F, 1.9635F, 0.0F));
        PartDefinition arm21 = arm20.addOrReplaceChild("arm21", CubeListBuilder.create()
                .texOffs(178, 30).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1125F, -0.1F, -0.1125F))
                .texOffs(154, 50).addBox(-1.0F, 0.25F, -1.9875F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.112F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm22 = arm21.addOrReplaceChild("arm22", CubeListBuilder.create()
                .texOffs(70, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.075F, -0.1F, 0.075F))
                .texOffs(58, 51).addBox(-0.5F, 0.25F, -1.675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.188F, 0.05F, -0.35F))
                .texOffs(78, 63).addBox(-0.5F, 0.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(82, 63).addBox(-0.5F, 2.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(86, 63).addBox(-0.5F, 4.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm23 = arm22.addOrReplaceChild("arm23", CubeListBuilder.create()
                .texOffs(78, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2375F, -0.1F, -0.2375F))
                .texOffs(62, 51).addBox(-0.5F, 0.25F, -1.3625F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.012F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm23.addOrReplaceChild("arm24", CubeListBuilder.create()
                .texOffs(128, 49).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(232, 51).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm30 = head.addOrReplaceChild("arm30", CubeListBuilder.create()
                .texOffs(72, 31).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(184, 50).addBox(-1.0F, 0.25F, -2.3F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.088F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(1.0332F, 8.6F, -2.4945F, 0.16F, 2.7489F, 0.0F));
        PartDefinition arm31 = arm30.addOrReplaceChild("arm31", CubeListBuilder.create()
                .texOffs(84, 31).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1125F, -0.1F, -0.1125F))
                .texOffs(190, 50).addBox(-1.0F, 0.25F, -1.9875F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.112F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm32 = arm31.addOrReplaceChild("arm32", CubeListBuilder.create()
                .texOffs(86, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.075F, -0.1F, 0.075F))
                .texOffs(236, 51).addBox(-0.5F, 0.25F, -1.675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.188F, 0.05F, -0.35F))
                .texOffs(90, 63).addBox(-0.5F, 0.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(8, 64).addBox(-0.5F, 2.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(12, 64).addBox(-0.5F, 4.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm33 = arm32.addOrReplaceChild("arm33", CubeListBuilder.create()
                .texOffs(94, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2375F, -0.1F, -0.2375F))
                .texOffs(240, 51).addBox(-0.5F, 0.25F, -1.3625F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.012F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm33.addOrReplaceChild("arm34", CubeListBuilder.create()
                .texOffs(160, 49).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(244, 51).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm40 = head.addOrReplaceChild("arm40", CubeListBuilder.create()
                .texOffs(96, 31).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(196, 50).addBox(-1.0F, 0.25F, -2.3F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.088F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(-1.0332F, 8.6F, -2.4945F, 0.16F, 3.5343F, 0.0F));
        PartDefinition arm41 = arm40.addOrReplaceChild("arm41", CubeListBuilder.create()
                .texOffs(138, 31).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1125F, -0.1F, -0.1125F))
                .texOffs(202, 50).addBox(-1.0F, 0.25F, -1.9875F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.112F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm42 = arm41.addOrReplaceChild("arm42", CubeListBuilder.create()
                .texOffs(132, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.075F, -0.1F, 0.075F))
                .texOffs(36, 52).addBox(-0.5F, 0.25F, -1.675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.188F, 0.05F, -0.35F))
                .texOffs(16, 64).addBox(-0.5F, 0.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(20, 64).addBox(-0.5F, 2.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(24, 64).addBox(-0.5F, 4.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm43 = arm42.addOrReplaceChild("arm43", CubeListBuilder.create()
                .texOffs(140, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2375F, -0.1F, -0.2375F))
                .texOffs(40, 52).addBox(-0.5F, 0.25F, -1.3625F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.012F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm43.addOrReplaceChild("arm44", CubeListBuilder.create()
                .texOffs(164, 49).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(16, 53).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm50 = head.addOrReplaceChild("arm50", CubeListBuilder.create()
                .texOffs(150, 31).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(208, 50).addBox(-1.0F, 0.25F, -2.3F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.088F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(-2.4945F, 8.6F, -1.0332F, 0.16F, 4.3197F, 0.0F));
        PartDefinition arm51 = arm50.addOrReplaceChild("arm51", CubeListBuilder.create()
                .texOffs(190, 31).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1125F, -0.1F, -0.1125F))
                .texOffs(214, 50).addBox(-1.0F, 0.25F, -1.9875F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.112F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm52 = arm51.addOrReplaceChild("arm52", CubeListBuilder.create()
                .texOffs(148, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.075F, -0.1F, 0.075F))
                .texOffs(20, 53).addBox(-0.5F, 0.25F, -1.675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.188F, 0.05F, -0.35F))
                .texOffs(28, 64).addBox(-0.5F, 0.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(32, 64).addBox(-0.5F, 2.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(36, 64).addBox(-0.5F, 4.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm53 = arm52.addOrReplaceChild("arm53", CubeListBuilder.create()
                .texOffs(186, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2375F, -0.1F, -0.2375F))
                .texOffs(24, 53).addBox(-0.5F, 0.25F, -1.3625F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.012F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm53.addOrReplaceChild("arm54", CubeListBuilder.create()
                .texOffs(168, 49).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(28, 53).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm60 = head.addOrReplaceChild("arm60", CubeListBuilder.create()
                .texOffs(202, 31).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(220, 50).addBox(-1.0F, 0.25F, -2.3F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.088F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(-2.4945F, 8.6F, 1.0332F, 0.16F, 5.1051F, 0.0F));
        PartDefinition arm61 = arm60.addOrReplaceChild("arm61", CubeListBuilder.create()
                .texOffs(214, 31).addBox(-1.5F, -0.1F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1125F, -0.1F, -0.1125F))
                .texOffs(226, 50).addBox(-1.0F, 0.25F, -1.9875F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.112F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm62 = arm61.addOrReplaceChild("arm62", CubeListBuilder.create()
                .texOffs(194, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.075F, -0.1F, 0.075F))
                .texOffs(32, 53).addBox(-0.5F, 0.25F, -1.675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.188F, 0.05F, -0.35F))
                .texOffs(66, 64).addBox(-0.5F, 0.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(122, 64).addBox(-0.5F, 2.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(246, 64).addBox(-0.5F, 4.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm63 = arm62.addOrReplaceChild("arm63", CubeListBuilder.create()
                .texOffs(202, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2375F, -0.1F, -0.2375F))
                .texOffs(0, 54).addBox(-0.5F, 0.25F, -1.3625F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.012F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm63.addOrReplaceChild("arm64", CubeListBuilder.create()
                .texOffs(172, 49).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(4, 54).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm70 = head.addOrReplaceChild("arm70", CubeListBuilder.create()
                .texOffs(226, 31).addBox(-1.5F, 0.156F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, 0.156F, 0.2F))
                .texOffs(6, 46).addBox(-1.0F, 0.006F, -2.3F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.088F, -0.194F, -0.35F)),
                PartPose.offsetAndRotation(-1.0332F, 8.6F, 2.4945F, 0.16F, 5.8905F, 0.0F));
        PartDefinition arm71 = arm70.addOrReplaceChild("arm71", CubeListBuilder.create()
                .texOffs(238, 32).addBox(-1.5F, 0.156F, -1.5F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1125F, 0.156F, -0.1125F))
                .texOffs(106, 49).addBox(-1.0F, 0.006F, -1.9875F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.112F, -0.194F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.912F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm72 = arm71.addOrReplaceChild("arm72", CubeListBuilder.create()
                .texOffs(210, 41).addBox(-1.0F, 0.156F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.075F, 0.156F, 0.075F))
                .texOffs(176, 49).addBox(-0.5F, 0.006F, -1.675F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.188F, -0.194F, -0.35F))
                .texOffs(250, 64).addBox(-0.5F, 0.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(0, 65).addBox(-0.5F, 2.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F))
                .texOffs(4, 65).addBox(-0.5F, 4.9F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 6.912F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm73 = arm72.addOrReplaceChild("arm73", CubeListBuilder.create()
                .texOffs(218, 41).addBox(-1.0F, 0.156F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(-0.2375F, 0.156F, -0.2375F))
                .texOffs(180, 49).addBox(-0.5F, 0.006F, -1.3625F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.012F, -0.194F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.912F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm73.addOrReplaceChild("arm74", CubeListBuilder.create()
                .texOffs(250, 49).addBox(-0.5F, 0.156F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.05F, 0.156F, -0.05F))
                .texOffs(68, 50).addBox(-0.5F, 0.006F, -1.05F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.212F, -0.194F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 6.912F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition lTent0 = head.addOrReplaceChild("lTent0", CubeListBuilder.create()
                .texOffs(62, 33).addBox(-1.0F, 0.2F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.2F, 0.2F, -0.2F)),
                PartPose.offsetAndRotation(3.6F, 8.4F, -1.0F, 0.1F, 1.5708F, 0.0F));
        PartDefinition lTent1 = lTent0.addOrReplaceChild("lTent1", CubeListBuilder.create()
                .texOffs(26, 35).addBox(-1.0F, 0.2F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.2333F, 0.2F, -0.2333F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition lTent2 = lTent1.addOrReplaceChild("lTent2", CubeListBuilder.create()
                .texOffs(252, 22).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.2333F, 0.2F, 0.2333F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        PartDefinition lTent3 = lTent2.addOrReplaceChild("lTent3", CubeListBuilder.create()
                .texOffs(252, 31).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.03F, 0.0F, 0.0F));
        PartDefinition lTent4 = lTent3.addOrReplaceChild("lTent4", CubeListBuilder.create()
                .texOffs(34, 35).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1667F, 0.2F, 0.1667F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.02F, 0.0F, 0.0F));
        PartDefinition lTent5 = lTent4.addOrReplaceChild("lTent5", CubeListBuilder.create()
                .texOffs(250, 40).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1333F, 0.2F, 0.1333F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition lTent6 = lTent5.addOrReplaceChild("lTent6", CubeListBuilder.create()
                .texOffs(102, 41).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1F, 0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        lTent6.addOrReplaceChild("lClub", CubeListBuilder.create()
                .texOffs(244, 0).addBox(-2.0F, -0.2F, -1.0F, 4.0F, 9.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.08F))
                .texOffs(110, 57).addBox(-1.0F, 8.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.152F, -0.2F, -0.1F))
                .texOffs(226, 41).addBox(-1.5F, 0.4F, -1.73F, 3.0F, 8.0F, 1.0F, new CubeDeformation(-0.06F, -0.2F, -0.25F))
                .texOffs(70, 65).addBox(-1.3F, 1.1F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(74, 65).addBox(0.3F, 1.1F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(78, 65).addBox(-1.3F, 3.0F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(82, 65).addBox(0.3F, 3.0F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(86, 65).addBox(-1.3F, 4.9F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(90, 65).addBox(0.3F, 4.9F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(126, 65).addBox(-1.3F, 6.8F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(130, 65).addBox(0.3F, 6.8F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.05F, 0.0F, 0.0F));
        PartDefinition rTent0 = head.addOrReplaceChild("rTent0", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1.0F, 0.2F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.2F, 0.2F, -0.2F)),
                PartPose.offsetAndRotation(-3.6F, 8.4F, -1.0F, 0.1F, -1.5708F, 0.0F));
        PartDefinition rTent1 = rTent0.addOrReplaceChild("rTent1", CubeListBuilder.create()
                .texOffs(8, 36).addBox(-1.0F, 0.2F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.2333F, 0.2F, -0.2333F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition rTent2 = rTent1.addOrReplaceChild("rTent2", CubeListBuilder.create()
                .texOffs(156, 41).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.2333F, 0.2F, 0.2333F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        PartDefinition rTent3 = rTent2.addOrReplaceChild("rTent3", CubeListBuilder.create()
                .texOffs(242, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.03F, 0.0F, 0.0F));
        PartDefinition rTent4 = rTent3.addOrReplaceChild("rTent4", CubeListBuilder.create()
                .texOffs(246, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1667F, 0.2F, 0.1667F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.02F, 0.0F, 0.0F));
        PartDefinition rTent5 = rTent4.addOrReplaceChild("rTent5", CubeListBuilder.create()
                .texOffs(38, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1333F, 0.2F, 0.1333F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition rTent6 = rTent5.addOrReplaceChild("rTent6", CubeListBuilder.create()
                .texOffs(42, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1F, 0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        rTent6.addOrReplaceChild("rClub", CubeListBuilder.create()
                .texOffs(244, 11).addBox(-2.0F, -0.2F, -1.0F, 4.0F, 9.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.08F))
                .texOffs(118, 57).addBox(-1.0F, 8.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.152F, -0.2F, -0.1F))
                .texOffs(234, 42).addBox(-1.5F, 0.4F, -1.73F, 3.0F, 8.0F, 1.0F, new CubeDeformation(-0.06F, -0.2F, -0.25F))
                .texOffs(134, 65).addBox(-1.3F, 1.1F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(138, 65).addBox(0.3F, 1.1F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(142, 65).addBox(-1.3F, 3.0F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(146, 65).addBox(0.3F, 3.0F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(150, 65).addBox(-1.3F, 4.9F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(154, 65).addBox(0.3F, 4.9F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(158, 65).addBox(-1.3F, 6.8F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F))
                .texOffs(162, 65).addBox(0.3F, 6.8F, -2.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.1F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.05F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
