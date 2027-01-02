/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelGiantSquid<T extends Entity> extends ModelLargeSquid<T> {

    public ModelGiantSquid(ModelPart root) {
        super(root, 8);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(86, 16).addBox(-2.0F, -1.0F, -3.0F, 4.0F, 9.0F, 6.0F, new CubeDeformation(-0.08F, -0.04F, -0.24F))
                .texOffs(30, 19).addBox(-3.0F, -1.0F, -2.0F, 6.0F, 9.0F, 4.0F, new CubeDeformation(0.0F, 0.0F, -0.2336F))
                .texOffs(98, 76).addBox(-1.5F, 7.4F, -2.5F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.1512F, 0.0F, -0.1F))
                .texOffs(42, 77).addBox(-2.5F, 7.4F, -1.5F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.08F, -0.04F, 0.036F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        head.addOrReplaceChild("lEye", CubeListBuilder.create()
                .texOffs(50, 31).addBox(-0.5F, -2.5F, -2.5F, 1.0F, 5.0F, 5.0F)
                .texOffs(26, 61).addBox(0.15F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.35F, 0.0F, 0.0F))
                .texOffs(76, 77).addBox(0.35F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, 0.2F, 0.2F)),
                PartPose.offset(3.0F, 3.78F, -0.4F));
        head.addOrReplaceChild("rEye", CubeListBuilder.create()
                .texOffs(82, 31).addBox(-0.5F, -2.5F, -2.5F, 1.0F, 5.0F, 5.0F)
                .texOffs(36, 61).addBox(-1.15F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.35F, 0.0F, 0.0F))
                .texOffs(0, 78).addBox(-1.35F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, 0.2F, 0.2F)),
                PartPose.offset(-3.0F, 3.78F, -0.4F));
        PartDefinition mantle = head.addOrReplaceChild("mantle", CubeListBuilder.create()
                .texOffs(0, 22).addBox(-2.5F, -3.0F, -4.0F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.06F, 0.0F, -0.2F))
                .texOffs(0, 62).addBox(-4.0F, -3.0F, -2.5F, 8.0F, 3.0F, 5.0F, new CubeDeformation(0.0F, -0.04F, -0.068F))
                .texOffs(0, 0).addBox(-3.0F, -16.0F, -4.5F, 6.0F, 13.0F, 9.0F, new CubeDeformation(0.008F, -0.04F, -0.1F))
                .texOffs(30, 0).addBox(-4.5F, -16.0F, -3.0F, 9.0F, 13.0F, 6.0F, new CubeDeformation(0.2F, 0.0F, -0.184F))
                .texOffs(60, 0).addBox(-2.5F, -27.0F, -4.0F, 5.0F, 11.0F, 8.0F, new CubeDeformation(0.188F, 0.0F, -0.1F))
                .texOffs(86, 0).addBox(-4.0F, -27.0F, -2.5F, 8.0F, 11.0F, 5.0F, new CubeDeformation(0.2F, -0.04F, -0.004F))
                .texOffs(106, 16).addBox(-2.0F, -35.0F, -3.0F, 4.0F, 8.0F, 6.0F, new CubeDeformation(0.112F, 0.0F, 0.1F))
                .texOffs(50, 19).addBox(-3.5F, -35.0F, -2.0F, 7.0F, 8.0F, 4.0F, new CubeDeformation(-0.2F, -0.04F, -0.016F))
                .texOffs(106, 30).addBox(-1.5F, -41.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(-0.028F, 0.0F, 0.1F))
                .texOffs(98, 50).addBox(-2.5F, -41.0F, -1.5F, 5.0F, 6.0F, 3.0F, new CubeDeformation(-0.2F, -0.04F, -0.156F))
                .texOffs(34, 77).addBox(-1.0F, -46.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.168F, 0.0F, 0.2F))
                .texOffs(114, 76).addBox(-1.5F, -46.0F, -1.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F, -0.04F, -0.232F))
                .texOffs(58, 77).addBox(-2.0F, -1.6F, -3.92F, 4.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F)),
                PartPose.offset(0.0F, 0.4F, 0.0F));
        mantle.addOrReplaceChild("siphon", CubeListBuilder.create()
                .texOffs(24, 77).addBox(-1.5F, -1.2F, -1.6F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, -3.0F, -0.25F, 0.0F, 0.0F));
        PartDefinition lFin = mantle.addOrReplaceChild("lFin", CubeListBuilder.create()
                .texOffs(62, 82).addBox(0.2F, -46.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.1F))
                .texOffs(6, 78).addBox(0.0F, -44.4F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, 0.1F))
                .texOffs(6, 81).addBox(0.0F, -42.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, 0.1F))
                .texOffs(70, 81).addBox(0.0F, -39.6F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, 0.1F))
                .texOffs(80, 81).addBox(0.0F, -37.24F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.16F, 0.1F))
                .texOffs(42, 82).addBox(0.0F, -34.76F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.16F, 0.1F)),
                PartPose.offset(0.8F, 0.0F, 0.0F));
        lFin.addOrReplaceChild("lFinTip", CubeListBuilder.create()
                .texOffs(68, 84).addBox(-0.2F, -44.4F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, -0.1F))
                .texOffs(10, 84).addBox(0.2F, -42.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.1F))
                .texOffs(16, 78).addBox(0.0F, -39.6F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, -0.1F))
                .texOffs(16, 84).addBox(0.2F, -37.2F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.1F))
                .texOffs(72, 84).addBox(0.0F, -34.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, -0.1F)),
                PartPose.offset(4.0F, 0.0F, 0.0F));
        PartDefinition rFin = mantle.addOrReplaceChild("rFin", CubeListBuilder.create()
                .texOffs(22, 84).addBox(-2.2F, -46.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.1F))
                .texOffs(52, 82).addBox(-4.0F, -44.4F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, 0.1F))
                .texOffs(98, 83).addBox(-4.0F, -42.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, 0.1F))
                .texOffs(108, 83).addBox(-4.0F, -39.6F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, 0.1F))
                .texOffs(118, 83).addBox(-4.0F, -37.24F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.16F, 0.1F))
                .texOffs(0, 84).addBox(-4.0F, -34.76F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.16F, 0.1F)),
                PartPose.offset(-0.8F, 0.0F, 0.0F));
        rFin.addOrReplaceChild("rFinTip", CubeListBuilder.create()
                .texOffs(76, 84).addBox(-0.8F, -44.4F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, -0.1F))
                .texOffs(28, 84).addBox(-2.2F, -42.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.1F))
                .texOffs(16, 81).addBox(-3.0F, -39.6F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, -0.1F))
                .texOffs(34, 84).addBox(-2.2F, -37.2F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.1F))
                .texOffs(80, 84).addBox(-1.0F, -34.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, -0.1F)),
                PartPose.offset(-4.0F, 0.0F, 0.0F));
        PartDefinition arm00 = head.addOrReplaceChild("arm00", CubeListBuilder.create()
                .texOffs(120, 30).addBox(-1.0F, 0.196F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.2F, 0.196F, 0.2F))
                .texOffs(114, 50).addBox(-1.0F, 0.046F, -1.8F, 2.0F, 8.0F, 1.0F, new CubeDeformation(-0.232F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.6888F, 8.6F, 1.663F, 0.16F, 0.3927F, 0.0F));
        PartDefinition arm01 = arm00.addOrReplaceChild("arm01", CubeListBuilder.create()
                .texOffs(62, 31).addBox(-1.0F, 0.196F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0125F, 0.196F, 0.0125F))
                .texOffs(60, 51).addBox(-0.5F, 0.046F, -1.6125F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.148F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.992F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm02 = arm01.addOrReplaceChild("arm02", CubeListBuilder.create()
                .texOffs(94, 31).addBox(-1.0F, 0.196F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.175F, 0.196F, -0.175F))
                .texOffs(64, 51).addBox(-0.5F, 0.046F, -1.425F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.028F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.992F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm03 = arm02.addOrReplaceChild("arm03", CubeListBuilder.create()
                .texOffs(68, 51).addBox(-0.5F, 0.196F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1375F, 0.196F, 0.1375F))
                .texOffs(72, 51).addBox(-0.5F, 0.046F, -1.2375F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.092F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.992F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm03.addOrReplaceChild("arm04", CubeListBuilder.create()
                .texOffs(76, 51).addBox(-0.5F, 0.196F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.05F, 0.196F, -0.05F))
                .texOffs(80, 51).addBox(-0.5F, 0.046F, -1.05F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.212F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.992F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm10 = head.addOrReplaceChild("arm10", CubeListBuilder.create()
                .texOffs(26, 32).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(92, 68).addBox(-1.0F, 0.25F, -1.8F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.232F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(1.663F, 8.6F, 0.6888F, 0.16F, 1.1781F, 0.0F));
        PartDefinition arm11 = arm10.addOrReplaceChild("arm11", CubeListBuilder.create()
                .texOffs(34, 32).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0125F, -0.1F, 0.0125F))
                .texOffs(26, 69).addBox(-0.5F, 0.25F, -1.6125F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.148F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm12 = arm11.addOrReplaceChild("arm12", CubeListBuilder.create()
                .texOffs(42, 32).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.175F, -0.1F, -0.175F))
                .texOffs(30, 69).addBox(-0.5F, 0.25F, -1.425F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.028F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm13 = arm12.addOrReplaceChild("arm13", CubeListBuilder.create()
                .texOffs(84, 51).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1375F, -0.1F, 0.1375F))
                .texOffs(34, 69).addBox(-0.5F, 0.25F, -1.2375F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.092F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm13.addOrReplaceChild("arm14", CubeListBuilder.create()
                .texOffs(88, 51).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(38, 69).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm20 = head.addOrReplaceChild("arm20", CubeListBuilder.create()
                .texOffs(0, 33).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(98, 68).addBox(-1.0F, 0.25F, -1.8F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.232F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(1.663F, 8.6F, -0.6888F, 0.16F, 1.9635F, 0.0F));
        PartDefinition arm21 = arm20.addOrReplaceChild("arm21", CubeListBuilder.create()
                .texOffs(8, 33).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0125F, -0.1F, 0.0125F))
                .texOffs(42, 69).addBox(-0.5F, 0.25F, -1.6125F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.148F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm22 = arm21.addOrReplaceChild("arm22", CubeListBuilder.create()
                .texOffs(16, 33).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.175F, -0.1F, -0.175F))
                .texOffs(46, 69).addBox(-0.5F, 0.25F, -1.425F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.028F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm23 = arm22.addOrReplaceChild("arm23", CubeListBuilder.create()
                .texOffs(92, 51).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1375F, -0.1F, 0.1375F))
                .texOffs(50, 69).addBox(-0.5F, 0.25F, -1.2375F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.092F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm23.addOrReplaceChild("arm24", CubeListBuilder.create()
                .texOffs(24, 52).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(54, 69).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm30 = head.addOrReplaceChild("arm30", CubeListBuilder.create()
                .texOffs(102, 40).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(104, 68).addBox(-1.0F, 0.25F, -1.8F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.232F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.6888F, 8.6F, -1.663F, 0.16F, 2.7489F, 0.0F));
        PartDefinition arm31 = arm30.addOrReplaceChild("arm31", CubeListBuilder.create()
                .texOffs(110, 40).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0125F, -0.1F, 0.0125F))
                .texOffs(58, 69).addBox(-0.5F, 0.25F, -1.6125F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.148F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm32 = arm31.addOrReplaceChild("arm32", CubeListBuilder.create()
                .texOffs(118, 40).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.175F, -0.1F, -0.175F))
                .texOffs(62, 69).addBox(-0.5F, 0.25F, -1.425F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.028F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm33 = arm32.addOrReplaceChild("arm33", CubeListBuilder.create()
                .texOffs(28, 52).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1375F, -0.1F, 0.1375F))
                .texOffs(66, 69).addBox(-0.5F, 0.25F, -1.2375F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.092F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm33.addOrReplaceChild("arm34", CubeListBuilder.create()
                .texOffs(32, 52).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(70, 69).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm40 = head.addOrReplaceChild("arm40", CubeListBuilder.create()
                .texOffs(50, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(110, 68).addBox(-1.0F, 0.25F, -1.8F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.232F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(-0.6888F, 8.6F, -1.663F, 0.16F, 3.5343F, 0.0F));
        PartDefinition arm41 = arm40.addOrReplaceChild("arm41", CubeListBuilder.create()
                .texOffs(58, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0125F, -0.1F, 0.0125F))
                .texOffs(74, 69).addBox(-0.5F, 0.25F, -1.6125F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.148F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm42 = arm41.addOrReplaceChild("arm42", CubeListBuilder.create()
                .texOffs(66, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.175F, -0.1F, -0.175F))
                .texOffs(78, 69).addBox(-0.5F, 0.25F, -1.425F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.028F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm43 = arm42.addOrReplaceChild("arm43", CubeListBuilder.create()
                .texOffs(36, 52).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1375F, -0.1F, 0.1375F))
                .texOffs(82, 69).addBox(-0.5F, 0.25F, -1.2375F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.092F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm43.addOrReplaceChild("arm44", CubeListBuilder.create()
                .texOffs(40, 52).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(86, 69).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm50 = head.addOrReplaceChild("arm50", CubeListBuilder.create()
                .texOffs(74, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(116, 68).addBox(-1.0F, 0.25F, -1.8F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.232F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(-1.663F, 8.6F, -0.6888F, 0.16F, 4.3197F, 0.0F));
        PartDefinition arm51 = arm50.addOrReplaceChild("arm51", CubeListBuilder.create()
                .texOffs(82, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0125F, -0.1F, 0.0125F))
                .texOffs(0, 70).addBox(-0.5F, 0.25F, -1.6125F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.148F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm52 = arm51.addOrReplaceChild("arm52", CubeListBuilder.create()
                .texOffs(90, 41).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.175F, -0.1F, -0.175F))
                .texOffs(4, 70).addBox(-0.5F, 0.25F, -1.425F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.028F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm53 = arm52.addOrReplaceChild("arm53", CubeListBuilder.create()
                .texOffs(44, 52).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1375F, -0.1F, 0.1375F))
                .texOffs(8, 70).addBox(-0.5F, 0.25F, -1.2375F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.092F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm53.addOrReplaceChild("arm54", CubeListBuilder.create()
                .texOffs(0, 53).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(12, 70).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm60 = head.addOrReplaceChild("arm60", CubeListBuilder.create()
                .texOffs(24, 42).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.2F))
                .texOffs(122, 68).addBox(-1.0F, 0.25F, -1.8F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.232F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(-1.663F, 8.6F, 0.6888F, 0.16F, 5.1051F, 0.0F));
        PartDefinition arm61 = arm60.addOrReplaceChild("arm61", CubeListBuilder.create()
                .texOffs(32, 42).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0125F, -0.1F, 0.0125F))
                .texOffs(16, 70).addBox(-0.5F, 0.25F, -1.6125F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.148F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm62 = arm61.addOrReplaceChild("arm62", CubeListBuilder.create()
                .texOffs(40, 42).addBox(-1.0F, -0.1F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.175F, -0.1F, -0.175F))
                .texOffs(20, 70).addBox(-0.5F, 0.25F, -1.425F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.028F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm63 = arm62.addOrReplaceChild("arm63", CubeListBuilder.create()
                .texOffs(4, 53).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1375F, -0.1F, 0.1375F))
                .texOffs(90, 76).addBox(-0.5F, 0.25F, -1.2375F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.092F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm63.addOrReplaceChild("arm64", CubeListBuilder.create()
                .texOffs(8, 53).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(94, 76).addBox(-0.5F, 0.25F, -1.05F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.212F, 0.05F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.4F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition arm70 = head.addOrReplaceChild("arm70", CubeListBuilder.create()
                .texOffs(0, 43).addBox(-1.0F, 0.196F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.2F, 0.196F, 0.2F))
                .texOffs(120, 50).addBox(-1.0F, 0.046F, -1.8F, 2.0F, 8.0F, 1.0F, new CubeDeformation(-0.232F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(-0.6888F, 8.6F, 1.663F, 0.16F, 5.8905F, 0.0F));
        PartDefinition arm71 = arm70.addOrReplaceChild("arm71", CubeListBuilder.create()
                .texOffs(8, 43).addBox(-1.0F, 0.196F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0125F, 0.196F, 0.0125F))
                .texOffs(12, 53).addBox(-0.5F, 0.046F, -1.6125F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.148F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.992F, 0.0F, -0.04F, 0.0F, 0.0F));
        PartDefinition arm72 = arm71.addOrReplaceChild("arm72", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-1.0F, 0.196F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(-0.175F, 0.196F, -0.175F))
                .texOffs(16, 53).addBox(-0.5F, 0.046F, -1.425F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.028F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.992F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition arm73 = arm72.addOrReplaceChild("arm73", CubeListBuilder.create()
                .texOffs(20, 53).addBox(-0.5F, 0.196F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1375F, 0.196F, 0.1375F))
                .texOffs(96, 59).addBox(-0.5F, 0.046F, -1.2375F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.092F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.992F, 0.0F, -0.04F, 0.0F, 0.0F));
        arm73.addOrReplaceChild("arm74", CubeListBuilder.create()
                .texOffs(100, 59).addBox(-0.5F, 0.196F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.05F, 0.196F, -0.05F))
                .texOffs(104, 59).addBox(-0.5F, 0.046F, -1.05F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.212F, -0.154F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 7.992F, 0.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition lTent0 = head.addOrReplaceChild("lTent0", CubeListBuilder.create()
                .texOffs(108, 59).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1F, 0.2F, 0.1F)),
                PartPose.offsetAndRotation(2.4F, 8.4F, -1.0F, 0.1F, 1.5708F, 0.0F));
        PartDefinition lTent1 = lTent0.addOrReplaceChild("lTent1", CubeListBuilder.create()
                .texOffs(112, 59).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0386F, 0.2F, 0.0786F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition lTent2 = lTent1.addOrReplaceChild("lTent2", CubeListBuilder.create()
                .texOffs(116, 59).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.0629F, 0.2F, 0.0171F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        PartDefinition lTent3 = lTent2.addOrReplaceChild("lTent3", CubeListBuilder.create()
                .texOffs(120, 59).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.0043F, 0.2F, 0.0357F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.03F, 0.0F, 0.0F));
        PartDefinition lTent4 = lTent3.addOrReplaceChild("lTent4", CubeListBuilder.create()
                .texOffs(124, 59).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.0657F, 0.2F, 0.0143F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.02F, 0.0F, 0.0F));
        PartDefinition lTent5 = lTent4.addOrReplaceChild("lTent5", CubeListBuilder.create()
                .texOffs(48, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.1271F, 0.2F, -0.0071F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition lTent6 = lTent5.addOrReplaceChild("lTent6", CubeListBuilder.create()
                .texOffs(52, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.1886F, 0.2F, -0.0286F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition lTent7 = lTent6.addOrReplaceChild("lTent7", CubeListBuilder.create()
                .texOffs(56, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.09F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        lTent7.addOrReplaceChild("lClub", CubeListBuilder.create()
                .texOffs(72, 19).addBox(-1.5F, -0.2F, -1.0F, 3.0F, 9.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, -0.22F))
                .texOffs(70, 77).addBox(-1.0F, 8.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.168F, -0.2F, 0.15F))
                .texOffs(48, 51).addBox(-1.0F, 0.4F, -1.43F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.04F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.05F, 0.0F, 0.0F));
        PartDefinition rTent0 = head.addOrReplaceChild("rTent0", CubeListBuilder.create()
                .texOffs(60, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.1F, 0.2F, 0.1F)),
                PartPose.offsetAndRotation(-2.4F, 8.4F, -1.0F, 0.1F, -1.5708F, 0.0F));
        PartDefinition rTent1 = rTent0.addOrReplaceChild("rTent1", CubeListBuilder.create()
                .texOffs(64, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0386F, 0.2F, 0.0786F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition rTent2 = rTent1.addOrReplaceChild("rTent2", CubeListBuilder.create()
                .texOffs(68, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.0629F, 0.2F, 0.0171F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        PartDefinition rTent3 = rTent2.addOrReplaceChild("rTent3", CubeListBuilder.create()
                .texOffs(72, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.0043F, 0.2F, 0.0357F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.03F, 0.0F, 0.0F));
        PartDefinition rTent4 = rTent3.addOrReplaceChild("rTent4", CubeListBuilder.create()
                .texOffs(76, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.0657F, 0.2F, 0.0143F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, -0.02F, 0.0F, 0.0F));
        PartDefinition rTent5 = rTent4.addOrReplaceChild("rTent5", CubeListBuilder.create()
                .texOffs(80, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.1271F, 0.2F, -0.0071F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition rTent6 = rTent5.addOrReplaceChild("rTent6", CubeListBuilder.create()
                .texOffs(84, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.1886F, 0.2F, -0.0286F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.02F, 0.0F, 0.0F));
        PartDefinition rTent7 = rTent6.addOrReplaceChild("rTent7", CubeListBuilder.create()
                .texOffs(88, 60).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.09F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        rTent7.addOrReplaceChild("rClub", CubeListBuilder.create()
                .texOffs(72, 30).addBox(-1.5F, -0.2F, -1.0F, 3.0F, 9.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, -0.22F))
                .texOffs(82, 77).addBox(-1.0F, 8.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.168F, -0.2F, 0.15F))
                .texOffs(54, 51).addBox(-1.0F, 0.4F, -1.43F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.04F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.05F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
