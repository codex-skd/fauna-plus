/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class ModelSaltwaterEel<T extends LivingEntity> extends ModelEelBase<T> {

    public ModelSaltwaterEel(ModelPart root, float drop) {
        super(root, drop);
    }

    public static LayerDefinition createCongerLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2.0F, -3.5F, 0.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.04F, 0.175F, -0.04F))
                .texOffs(26, 22).addBox(-3.5F, -2.5F, 0.0F, 7.0F, 5.0F, 4.0F, new CubeDeformation(0.0F, 0.0725F, 0.0F))
                .texOffs(48, 0).addBox(-2.0F, -3.5F, 3.7F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.08F, 0.135F, -0.04F))
                .texOffs(48, 22).addBox(-3.5F, -2.5F, 3.7F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.04F, 0.0325F, 0.0F))
                .texOffs(20, 70).addBox(-0.5F, -4.25F, 5.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.39F, 0.195F, 0.2F)),
                PartPose.offset(0.0F, 17.0F, -22.2F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(110, 31).addBox(-1.5F, -2.5F, -14.8F, 3.0F, 5.0F, 4.0F, new CubeDeformation(-0.128F, 0.0725F, -0.04F))
                .texOffs(0, 42).addBox(-2.5F, -2.0F, -14.8F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.05F, -0.1992F, 0.0F))
                .texOffs(64, 0).addBox(-2.0F, -3.5F, -11.1F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.236F, -0.1925F, -0.04F))
                .texOffs(22, 40).addBox(-3.0F, -2.5F, -11.1F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.15F, -0.1848F, 0.0F))
                .texOffs(80, 0).addBox(-2.0F, -3.5F, -7.4F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.04F, 0.175F, -0.04F))
                .texOffs(70, 22).addBox(-3.5F, -2.5F, -7.4F, 7.0F, 5.0F, 4.0F, new CubeDeformation(0.0F, 0.0725F, 0.0F))
                .texOffs(96, 0).addBox(-2.0F, -3.5F, -3.7F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.08F, 0.135F, -0.04F))
                .texOffs(0, 24).addBox(-3.5F, -2.5F, -3.7F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.04F, 0.0325F, 0.0F))
                .texOffs(8, 70).addBox(2.78F, -2.2863F, -9.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, 0.15F, 0.15F))
                .texOffs(34, 70).addBox(2.94F, -1.7863F, -8.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.1325F, 0.1325F))
                .texOffs(14, 70).addBox(-3.78F, -2.2863F, -9.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, 0.15F, 0.15F))
                .texOffs(38, 70).addBox(-3.94F, -1.7863F, -8.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.1325F, 0.1325F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(22, 31).addBox(-2.0F, -0.21F, -13.81F, 4.0F, 2.0F, 7.0F, new CubeDeformation(-0.1352F, -0.25F, -0.09F))
                .texOffs(0, 14).addBox(-2.5F, 0.19F, -7.495F, 5.0F, 2.0F, 8.0F, new CubeDeformation(0.09F, 0.19F, 0.095F))
                .texOffs(0, 0).addBox(-1.5F, -0.55F, -13.2F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.054F, -0.35F, 0.0F)),
                PartPose.offset(0.0F, 1.12F, -1.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-2.0F, -3.5F, 0.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.12F, 0.095F, -0.04F))
                .texOffs(44, 31).addBox(-3.5F, -2.5F, 0.0F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.08F, -0.0075F, 0.0F))
                .texOffs(32, 11).addBox(-2.0F, -3.5F, 3.7F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.1654F, 0.0449F, -0.04F))
                .texOffs(66, 31).addBox(-3.5F, -2.5F, 3.7F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.1296F, -0.0546F, 0.0F))
                .texOffs(84, 63).addBox(-0.5F, -4.9541F, -0.01F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F, -0.0609F, -0.09F))
                .texOffs(0, 50).addBox(-0.5F, -5.8008F, 3.69F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.1641F, -0.09F)),
                PartPose.offset(0.0F, 0.0F, 7.4F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(48, 11).addBox(-2.0F, -3.5F, 0.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.2349F, -0.0105F, -0.04F))
                .texOffs(88, 31).addBox(-3.5F, -2.5F, 0.0F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.0623F, -0.0133F, 0.0F))
                .texOffs(64, 11).addBox(-2.0F, -3.5F, 3.7F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.2832F, -0.061F, -0.04F))
                .texOffs(0, 33).addBox(-3.5F, -2.5F, 3.7F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.1486F, -0.0767F, 0.0F))
                .texOffs(60, 56).addBox(-0.5F, -5.8595F, -0.01F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.05F, -0.09F))
                .texOffs(70, 56).addBox(-0.5F, -5.769F, 3.69F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, -0.05F, -0.09F)),
                PartPose.offset(0.0F, 0.0F, 7.4F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(80, 11).addBox(-2.0F, -3.5F, 0.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.3474F, -0.1014F, -0.04F))
                .texOffs(42, 40).addBox(-3.0F, -2.5F, 0.0F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.2367F, -0.121F, 0.0F))
                .texOffs(96, 11).addBox(-1.5F, -3.5F, 3.7F, 3.0F, 7.0F, 4.0F, new CubeDeformation(0.114F, -0.2488F, -0.04F))
                .texOffs(62, 40).addBox(-3.0F, -2.5F, 3.7F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.0964F, -0.2241F, 0.0F))
                .texOffs(80, 56).addBox(-0.5F, -5.6486F, -0.01F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.05F, -0.09F))
                .texOffs(90, 56).addBox(-0.5F, -5.5012F, 3.69F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.05F, -0.09F))
                .texOffs(76, 69).addBox(-0.5F, 2.7092F, 2.95F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.39F, 0.158F, -0.05F))
                .texOffs(26, 70).addBox(-0.5F, 2.6881F, 6.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, 0.0968F, -0.05F)),
                PartPose.offset(0.0F, 0.0F, 7.4F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0662F, 0.079F, -0.04F))
                .texOffs(108, 40).addBox(-3.0F, -2.0F, 0.0F, 6.0F, 4.0F, 4.0F, new CubeDeformation(-0.1318F, 0.1553F, 0.0F))
                .texOffs(110, 21).addBox(-1.5F, -3.0F, 3.7F, 3.0F, 6.0F, 4.0F, new CubeDeformation(-0.0632F, -0.1168F, -0.04F))
                .texOffs(108, 48).addBox(-2.5F, -2.0F, 3.7F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0657F, 0.0183F, 0.0F))
                .texOffs(100, 56).addBox(-0.5F, -5.329F, -0.01F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, -0.05F, -0.09F))
                .texOffs(110, 56).addBox(-0.5F, -5.1332F, 3.69F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.05F, -0.09F))
                .texOffs(94, 63).addBox(-0.5F, 2.6064F, -0.01F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.21F, 0.2274F, -0.09F))
                .texOffs(104, 63).addBox(-0.5F, 2.4132F, 3.69F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.39F, 0.23F, -0.09F)),
                PartPose.offset(0.0F, 0.0F, 7.4F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(82, 40).addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(-0.2341F, 0.1652F, -0.04F))
                .texOffs(18, 49).addBox(-2.5F, -2.0F, 0.0F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.2394F, -0.1344F, 0.0F))
                .texOffs(96, 40).addBox(-1.0F, -2.5F, 3.7F, 2.0F, 5.0F, 4.0F, new CubeDeformation(0.0956F, -0.0743F, -0.04F))
                .texOffs(60, 49).addBox(-2.0F, -1.5F, 3.7F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-0.0436F, 0.198F, 0.0F))
                .texOffs(0, 57).addBox(-0.5F, -4.9152F, -0.01F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.05F, -0.09F))
                .texOffs(10, 57).addBox(-0.5F, -4.6757F, 3.69F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, -0.05F, -0.09F))
                .texOffs(114, 63).addBox(-0.5F, 2.1952F, -0.01F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F, 0.23F, -0.09F))
                .texOffs(0, 64).addBox(-0.5F, 1.9557F, 3.69F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.21F, 0.23F, -0.09F)),
                PartPose.offset(0.0F, 0.0F, 7.4F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(36, 49).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(-0.0724F, 0.1657F, -0.04F))
                .texOffs(76, 49).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.1565F, 0.016F, 0.0F))
                .texOffs(48, 49).addBox(-1.0F, -2.0F, 3.7F, 2.0F, 4.0F, 4.0F, new CubeDeformation(-0.2363F, -0.1143F, -0.04F))
                .texOffs(90, 49).addBox(-1.5F, -1.5F, 3.7F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.1362F, -0.18F, 0.0F))
                .texOffs(20, 57).addBox(-0.5F, -4.3824F, -0.01F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.0833F, -0.09F))
                .texOffs(30, 57).addBox(-0.5F, -4.0145F, 3.69F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.1712F, -0.09F))
                .texOffs(10, 64).addBox(-0.5F, 1.6957F, -0.01F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.39F, 0.23F, -0.09F))
                .texOffs(20, 64).addBox(-0.5F, 1.4157F, 3.69F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F, 0.23F, -0.09F)),
                PartPose.offset(0.0F, 0.0F, 7.4F));
        tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(40, 57).addBox(-0.5F, -1.5F, 0.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.1055F, 0.0865F, -0.04F))
                .texOffs(60, 63).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0813F, 0.1105F, 0.0F))
                .texOffs(50, 57).addBox(-0.5F, -1.5F, 3.55F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.0455F, -0.2316F, -0.19F))
                .texOffs(72, 63).addBox(-1.0F, -1.0F, 3.55F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1884F, -0.1121F, -0.15F))
                .texOffs(30, 64).addBox(-0.5F, -3.1273F, -0.01F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F, 0.2409F, -0.09F))
                .texOffs(40, 64).addBox(-0.5F, -2.7214F, 3.55F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.21F, 0.1529F, -0.23F))
                .texOffs(50, 64).addBox(-0.5F, 1.0319F, -0.01F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.21F, 0.1455F, -0.09F))
                .texOffs(60, 69).addBox(-0.5F, 0.6022F, 3.55F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.39F, 0.0337F, -0.23F))
                .texOffs(70, 69).addBox(-0.5F, -2.055F, 7.1F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.12F, 0.2034F, -0.2F))
                .texOffs(30, 70).addBox(-0.5F, -1.0F, 8.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F, 0.0147F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 7.4F));
        body.addOrReplaceChild("lFin", CubeListBuilder.create()
                .texOffs(86, 69).addBox(0.15F, -0.5F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.15F, -0.39F, -0.1F))
                .texOffs(94, 69).addBox(1.35F, -0.5F, 0.38F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.15F, -0.35F, 0.18F))
                .texOffs(102, 69).addBox(2.45F, -0.5F, 0.46F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.05F, -0.39F, -0.24F))
                .texOffs(42, 70).addBox(3.25F, -0.5F, 1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.43F, 0.2F)),
                PartPose.offsetAndRotation(3.15F, 0.4F, 0.6F, 0.0F, -0.9F, 0.25F));
        body.addOrReplaceChild("rFin", CubeListBuilder.create()
                .texOffs(110, 69).addBox(-1.15F, -0.5F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.15F, -0.39F, -0.1F))
                .texOffs(118, 69).addBox(-2.35F, -0.5F, 0.38F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.15F, -0.35F, 0.18F))
                .texOffs(0, 70).addBox(-3.45F, -0.5F, 0.46F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.05F, -0.39F, -0.24F))
                .texOffs(46, 70).addBox(-4.25F, -0.5F, 1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.43F, 0.2F)),
                PartPose.offsetAndRotation(-3.15F, 0.4F, 0.6F, 0.0F, 0.9F, -0.25F));
        return LayerDefinition.create(mesh, 128, 128);
    }


    public static LayerDefinition createDragonLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5F, -4.0F, 0.05F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.18F, 0.05F, 0.01F))
                .texOffs(24, 11).addBox(-3.0F, -3.0F, 0.05F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F, -0.165F, 0.05F))
                .texOffs(12, 0).addBox(-1.5F, -4.0F, 2.85F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.14F, 0.01F, 0.01F))
                .texOffs(42, 11).addBox(-3.0F, -3.0F, 2.85F, 6.0F, 6.0F, 3.0F, new CubeDeformation(-0.04F, -0.205F, 0.05F))
                .texOffs(40, 48).addBox(-0.5F, -4.6122F, 0.04F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.39F, 0.1822F, -0.04F))
                .texOffs(10, 43).addBox(-0.5F, -5.4033F, 2.84F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.0133F, -0.04F))
                .texOffs(124, 48).addBox(2.55F, -0.25F, 1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F))
                .texOffs(124, 50).addBox(-3.55F, -0.25F, 1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F)),
                PartPose.offset(0.0F, 17.0F, -16.8F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(118, 20).addBox(-1.0F, -2.5F, -11.15F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.05F, 0.0313F, 0.01F))
                .texOffs(58, 29).addBox(-2.0F, -2.0F, -11.15F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.125F, -0.2281F, 0.05F))
                .texOffs(96, 10).addBox(-1.5F, -3.5F, -8.35F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.03F, 0.0438F, 0.01F))
                .texOffs(0, 29).addBox(-2.5F, -2.5F, -8.35F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.125F, -0.0194F, 0.05F))
                .texOffs(24, 0).addBox(-1.5F, -4.0F, -5.55F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.18F, 0.05F, 0.01F))
                .texOffs(60, 11).addBox(-3.0F, -3.0F, -5.55F, 6.0F, 6.0F, 3.0F, new CubeDeformation(0.0F, -0.165F, 0.05F))
                .texOffs(36, 0).addBox(-1.5F, -4.0F, -2.75F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.14F, 0.01F, 0.01F))
                .texOffs(78, 11).addBox(-3.0F, -3.0F, -2.75F, 6.0F, 6.0F, 3.0F, new CubeDeformation(-0.04F, -0.205F, 0.05F))
                .texOffs(74, 43).addBox(2.28F, -2.4175F, -7.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, -0.2F, -0.2F))
                .texOffs(64, 51).addBox(2.44F, -1.9175F, -6.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.06F, -0.06F))
                .texOffs(74, 47).addBox(-3.28F, -2.4175F, -7.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, -0.2F, -0.2F))
                .texOffs(68, 51).addBox(-3.44F, -1.9175F, -6.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.06F, -0.06F))
                .texOffs(64, 48).addBox(0.7432F, 0.71F, -10.575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.25F, -0.275F))
                .texOffs(72, 51).addBox(0.7732F, 0.91F, -9.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(68, 48).addBox(0.8032F, 0.69F, -8.025F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.27F, -0.275F))
                .texOffs(76, 51).addBox(0.8332F, 0.91F, -6.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(80, 48).addBox(0.8632F, 0.71F, -5.475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.25F, -0.275F))
                .texOffs(80, 51).addBox(0.8932F, 0.91F, -4.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(84, 48).addBox(-1.7432F, 0.71F, -10.575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.25F, -0.275F))
                .texOffs(84, 51).addBox(-1.7732F, 0.91F, -9.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(88, 48).addBox(-1.8032F, 0.69F, -8.025F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.27F, -0.275F))
                .texOffs(88, 51).addBox(-1.8332F, 0.91F, -6.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(92, 48).addBox(-1.8632F, 0.71F, -5.475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.25F, -0.275F))
                .texOffs(92, 51).addBox(-1.8932F, 0.91F, -4.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(80, 36).addBox(-1.5F, 0.18F, -10.15F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0984F, 0.14F, 0.05F))
                .texOffs(98, 20).addBox(-2.0F, 0.02F, -5.505F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.22F, 0.02F, 0.105F))
                .texOffs(96, 0).addBox(-1.5F, -0.55F, -9.4F, 3.0F, 1.0F, 9.0F, new CubeDeformation(-0.168F, -0.35F, 0.2F))
                .texOffs(96, 48).addBox(0.832F, -1.75F, -10.05F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.25F, -0.25F))
                .texOffs(96, 51).addBox(0.862F, -0.95F, -8.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(100, 48).addBox(0.892F, -1.75F, -7.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.25F, -0.25F))
                .texOffs(100, 51).addBox(0.922F, -0.95F, -6.225F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(104, 48).addBox(0.932F, -1.75F, -4.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.32F, -0.25F, -0.25F))
                .texOffs(104, 51).addBox(0.962F, -0.95F, -3.675F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F, -0.05F, -0.25F))
                .texOffs(108, 48).addBox(-1.832F, -1.75F, -10.05F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.25F, -0.25F))
                .texOffs(108, 51).addBox(-1.862F, -0.95F, -8.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(112, 48).addBox(-1.892F, -1.75F, -7.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.25F, -0.25F))
                .texOffs(112, 51).addBox(-1.922F, -0.95F, -6.225F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(116, 48).addBox(-1.932F, -1.75F, -4.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.32F, -0.25F, -0.25F))
                .texOffs(116, 51).addBox(-1.962F, -0.95F, -3.675F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F, -0.05F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.96F, -1.0F, 0.3F, 0.0F, 0.0F));
        head.addOrReplaceChild("lHorn", CubeListBuilder.create()
                .texOffs(56, 48).addBox(-0.5F, -2.6F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.0F, -0.15F)),
                PartPose.offsetAndRotation(0.9F, -2.4F, -6.8F, -0.5F, 0.0F, 0.3F));
        head.addOrReplaceChild("rHorn", CubeListBuilder.create()
                .texOffs(60, 48).addBox(-0.5F, -2.6F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.0F, -0.15F)),
                PartPose.offsetAndRotation(-0.9F, -2.4F, -6.8F, -0.5F, 0.0F, -0.3F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1.5F, -4.0F, 0.05F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.1F, -0.03F, 0.01F))
                .texOffs(24, 20).addBox(-3.0F, -3.0F, 0.05F, 6.0F, 6.0F, 3.0F, new CubeDeformation(-0.08F, -0.245F, 0.05F))
                .texOffs(60, 0).addBox(-1.5F, -4.0F, 2.85F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0554F, -0.0811F, 0.01F))
                .texOffs(42, 20).addBox(-3.0F, -3.0F, 2.85F, 6.0F, 6.0F, 3.0F, new CubeDeformation(-0.1283F, -0.2928F, 0.05F))
                .texOffs(118, 36).addBox(-0.5F, -6.1944F, 0.04F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.21F, -0.1556F, -0.04F))
                .texOffs(0, 37).addBox(-0.5F, -6.1689F, 2.84F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.39F, -0.25F, -0.04F)),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5F, -4.0F, 0.05F, 3.0F, 8.0F, 3.0F, new CubeDeformation(-0.0099F, -0.1421F, 0.01F))
                .texOffs(60, 20).addBox(-3.0F, -3.0F, 0.05F, 6.0F, 6.0F, 3.0F, new CubeDeformation(-0.2134F, -0.3755F, 0.05F))
                .texOffs(84, 0).addBox(-1.5F, -4.0F, 2.85F, 3.0F, 8.0F, 3.0F, new CubeDeformation(-0.0513F, -0.2019F, 0.01F))
                .texOffs(0, 21).addBox(-3.0F, -2.5F, 2.85F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.1674F, 0.1747F, 0.05F))
                .texOffs(8, 37).addBox(-0.5F, -6.1279F, 0.04F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F, -0.15F, -0.04F))
                .texOffs(16, 37).addBox(-0.5F, -6.0281F, 2.84F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.21F, -0.15F, -0.04F)),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(108, 10).addBox(-1.5F, -3.5F, 0.05F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1064F, 0.2454F, 0.01F))
                .texOffs(98, 28).addBox(-3.0F, -2.5F, 0.05F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.2256F, 0.1218F, 0.05F))
                .texOffs(0, 11).addBox(-1.5F, -3.5F, 2.85F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1737F, 0.083F, 0.01F))
                .texOffs(16, 29).addBox(-2.5F, -2.5F, 2.85F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.1541F, 0.0081F, 0.05F))
                .texOffs(24, 37).addBox(-0.5F, -5.8954F, 0.04F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.39F, -0.15F, -0.04F))
                .texOffs(32, 37).addBox(-0.5F, -5.733F, 2.84F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F, -0.15F, -0.04F))
                .texOffs(48, 48).addBox(-0.5F, 3.013F, 2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.39F, 0.13F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(12, 11).addBox(-1.5F, -3.5F, 0.05F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.2433F, -0.1068F, 0.01F))
                .texOffs(32, 29).addBox(-2.5F, -2.5F, 0.05F, 5.0F, 5.0F, 3.0F, new CubeDeformation(-0.0415F, -0.1248F, 0.05F))
                .texOffs(78, 20).addBox(-1.0F, -3.0F, 2.85F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.1915F, 0.1774F, 0.01F))
                .texOffs(72, 29).addBox(-2.0F, -2.0F, 2.85F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.1992F, 0.2242F, 0.05F))
                .texOffs(40, 37).addBox(-0.5F, -5.5432F, 0.04F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.21F, -0.15F, -0.04F))
                .texOffs(48, 37).addBox(-0.5F, -5.3274F, 2.84F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.39F, -0.15F, -0.04F))
                .texOffs(18, 43).addBox(-0.5F, 2.7192F, 0.04F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.026F, -0.04F))
                .texOffs(26, 43).addBox(-0.5F, 2.6274F, 2.84F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.15F, -0.04F)),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(88, 20).addBox(-1.0F, -3.0F, 0.05F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.0851F, -0.0629F, 0.01F))
                .texOffs(58, 36).addBox(-2.0F, -2.0F, 0.05F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.0623F, 0.056F, 0.05F))
                .texOffs(116, 28).addBox(-1.0F, -2.5F, 2.85F, 2.0F, 5.0F, 3.0F, new CubeDeformation(-0.0609F, 0.1732F, 0.01F))
                .texOffs(86, 29).addBox(-1.5F, -2.0F, 2.85F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.177F, -0.1287F, 0.05F))
                .texOffs(80, 42).addBox(-0.5F, -5.0871F, 0.04F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.3F, -0.15F, -0.04F))
                .texOffs(88, 42).addBox(-0.5F, -4.8232F, 2.84F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.21F, -0.15F, -0.04F))
                .texOffs(34, 43).addBox(-0.5F, 2.3871F, 0.04F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.15F, -0.04F))
                .texOffs(42, 43).addBox(-0.5F, 2.1232F, 2.84F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.15F, -0.04F)),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(48, 29).addBox(-1.0F, -2.5F, 0.05F, 2.0F, 5.0F, 3.0F, new CubeDeformation(-0.2049F, -0.1133F, 0.01F))
                .texOffs(96, 36).addBox(-1.5F, -1.5F, 0.05F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.0802F, 0.1707F, 0.05F))
                .texOffs(72, 36).addBox(-0.5F, -2.0F, 2.85F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.1546F, 0.0782F, 0.01F))
                .texOffs(108, 36).addBox(-1.0F, -1.5F, 2.85F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.169F, -0.0453F, 0.05F))
                .texOffs(96, 42).addBox(-0.5F, -4.477F, 0.04F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.39F, -0.2096F, -0.04F))
                .texOffs(50, 43).addBox(-0.5F, -3.5959F, 2.84F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.2178F, -0.04F))
                .texOffs(58, 43).addBox(-0.5F, 1.8367F, 0.04F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.15F, -0.04F))
                .texOffs(66, 43).addBox(-0.5F, 1.5282F, 2.84F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.15F, -0.04F)),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(104, 42).addBox(-0.5F, -1.5F, 0.05F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.019F, 0.2484F, 0.01F))
                .texOffs(0, 43).addBox(-1.0F, -1.0F, 0.05F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.0732F, 0.2239F, 0.05F))
                .texOffs(112, 42).addBox(-0.5F, -1.5F, 2.7F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.1104F, -0.1021F, -0.14F))
                .texOffs(0, 48).addBox(-0.5F, -1.0F, 2.7F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1957F, -0.0215F, -0.1F))
                .texOffs(8, 48).addBox(-0.5F, -3.1936F, 0.04F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.1452F, -0.04F))
                .texOffs(16, 48).addBox(-0.5F, -2.7705F, 2.7F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.0726F, -0.18F))
                .texOffs(24, 48).addBox(-0.5F, 1.1274F, 0.04F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.0791F, -0.04F))
                .texOffs(32, 48).addBox(-0.5F, 0.6724F, 2.7F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, -0.0255F, -0.18F))
                .texOffs(120, 42).addBox(-0.5F, -2.05F, 5.3F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.16F, 0.2479F, -0.2F))
                .texOffs(120, 48).addBox(-0.5F, -1.0F, 7.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F, 0.1183F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        return LayerDefinition.create(mesh, 128, 64);
    }


    public static LayerDefinition createMorayLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.0F, -5.0F, -0.1F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.04F, 0.25F, -0.14F))
                .texOffs(90, 26).addBox(-3.5F, -3.5F, -0.1F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F, 0.175F, -0.1F))
                .texOffs(16, 0).addBox(-2.0F, -5.0F, 3.4F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.08F, 0.21F, -0.14F))
                .texOffs(16, 27).addBox(-3.5F, -3.5F, 3.4F, 7.0F, 7.0F, 4.0F, new CubeDeformation(-0.04F, 0.135F, -0.1F))
                .texOffs(90, 82).addBox(-0.5F, -6.6953F, -0.11F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.39F, 0.0653F, -0.19F))
                .texOffs(82, 68).addBox(-0.5F, -7.5461F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, -0.0439F, -0.19F))
                .texOffs(34, 83).addBox(3.05F, -0.25F, 1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F))
                .texOffs(38, 83).addBox(-4.05F, -0.25F, 1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F)),
                PartPose.offset(0.0F, 17.0F, -21.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(86, 48).addBox(-1.0F, -3.5F, -14.1F, 2.0F, 7.0F, 4.0F, new CubeDeformation(0.225F, -0.2188F, -0.14F))
                .texOffs(48, 59).addBox(-2.0F, -2.5F, -14.1F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.1875F, -0.2031F, -0.1F))
                .texOffs(62, 14).addBox(-1.5F, -4.5F, -10.6F, 3.0F, 9.0F, 4.0F, new CubeDeformation(0.215F, 0.0938F, -0.14F))
                .texOffs(26, 49).addBox(-3.0F, -3.0F, -10.6F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.0625F, 0.2156F, -0.1F))
                .texOffs(32, 0).addBox(-2.0F, -5.0F, -7.1F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.04F, 0.25F, -0.14F))
                .texOffs(38, 27).addBox(-3.5F, -3.5F, -7.1F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F, 0.175F, -0.1F))
                .texOffs(48, 0).addBox(-2.0F, -5.0F, -3.6F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.08F, 0.21F, -0.14F))
                .texOffs(60, 27).addBox(-3.5F, -3.5F, -3.6F, 7.0F, 7.0F, 4.0F, new CubeDeformation(-0.04F, 0.135F, -0.1F))
                .texOffs(120, 75).addBox(2.78F, -2.8375F, -8.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, -0.25F, -0.25F))
                .texOffs(42, 83).addBox(2.94F, -2.3375F, -8.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.0875F, -0.0875F))
                .texOffs(120, 79).addBox(-3.78F, -2.8375F, -8.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, -0.25F, -0.25F))
                .texOffs(46, 83).addBox(-3.94F, -2.3375F, -8.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.0875F, -0.0875F))
                .texOffs(50, 83).addBox(0.9504F, 1.07F, -13.375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(54, 83).addBox(0.9804F, 1.07F, -11.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(58, 83).addBox(0.9904F, 1.07F, -10.125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F, -0.05F, -0.275F))
                .texOffs(62, 83).addBox(1.0004F, 1.07F, -8.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.34F, -0.05F, -0.275F))
                .texOffs(66, 83).addBox(0.1F, -2.63F, -14.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, 0.0F))
                .texOffs(120, 83).addBox(-1.9504F, 1.07F, -13.375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(124, 83).addBox(-1.9804F, 1.07F, -11.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.275F))
                .texOffs(34, 85).addBox(-1.9904F, 1.07F, -10.125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F, -0.05F, -0.275F))
                .texOffs(38, 85).addBox(-2.0004F, 1.07F, -8.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.34F, -0.05F, -0.275F))
                .texOffs(42, 85).addBox(-1.1F, -2.63F, -14.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, 0.0F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(106, 59).addBox(-2.0F, -0.21F, -12.75F, 4.0F, 2.0F, 6.0F, new CubeDeformation(-0.1352F, -0.25F, 0.25F))
                .texOffs(0, 49).addBox(-2.5F, 0.19F, -7.275F, 5.0F, 2.0F, 8.0F, new CubeDeformation(0.09F, 0.19F, -0.125F))
                .texOffs(16, 14).addBox(-1.5F, -0.55F, -12.3F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.054F, -0.35F, 0.1F))
                .texOffs(46, 85).addBox(1.054F, -0.95F, -12.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(50, 85).addBox(1.084F, -0.95F, -11.225F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(54, 85).addBox(1.114F, -0.95F, -9.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(58, 85).addBox(1.144F, -0.95F, -7.975F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(62, 85).addBox(-2.054F, -0.95F, -12.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(66, 85).addBox(-2.084F, -0.95F, -11.225F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(120, 85).addBox(-2.114F, -0.95F, -9.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(124, 85).addBox(-2.144F, -0.95F, -7.975F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 1.12F, -1.0F, 0.08F, 0.0F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-2.0F, -5.0F, -0.1F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.12F, 0.17F, -0.14F))
                .texOffs(82, 37).addBox(-3.5F, -3.5F, -0.1F, 7.0F, 7.0F, 4.0F, new CubeDeformation(-0.08F, 0.095F, -0.1F))
                .texOffs(80, 0).addBox(-2.0F, -5.0F, 3.4F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.2049F, 0.0768F, -0.14F))
                .texOffs(104, 37).addBox(-3.5F, -3.5F, 3.4F, 7.0F, 7.0F, 4.0F, new CubeDeformation(-0.1288F, 0.0458F, -0.1F))
                .texOffs(92, 68).addBox(-0.5F, -7.65F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, 0.1F, -0.19F))
                .texOffs(0, 69).addBox(-0.5F, -7.6568F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, 0.04F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-2.0F, -5.0F, -0.1F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.1519F, 0.1245F, -0.14F))
                .texOffs(0, 38).addBox(-3.5F, -3.5F, -0.1F, 7.0F, 7.0F, 4.0F, new CubeDeformation(-0.217F, -0.0049F, -0.1F))
                .texOffs(112, 0).addBox(-2.0F, -5.0F, 3.4F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.1961F, 0.0462F, -0.14F))
                .texOffs(22, 38).addBox(-3.5F, -3.5F, 3.4F, 7.0F, 7.0F, 4.0F, new CubeDeformation(-0.1758F, 0.0324F, -0.1F))
                .texOffs(10, 69).addBox(-0.5F, -7.5645F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, 0.1F, -0.19F))
                .texOffs(20, 69).addBox(-0.5F, -7.4462F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, 0.1F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-2.0F, -5.0F, -0.1F, 4.0F, 10.0F, 4.0F, new CubeDeformation(-0.2548F, -0.111F, -0.14F))
                .texOffs(44, 38).addBox(-3.5F, -3.5F, -0.1F, 7.0F, 7.0F, 4.0F, new CubeDeformation(-0.2407F, -0.0777F, -0.1F))
                .texOffs(46, 14).addBox(-2.0F, -4.5F, 3.4F, 4.0F, 9.0F, 4.0F, new CubeDeformation(-0.2866F, 0.1965F, -0.14F))
                .texOffs(66, 48).addBox(-3.0F, -3.5F, 3.4F, 6.0F, 7.0F, 4.0F, new CubeDeformation(0.131F, -0.2124F, -0.1F))
                .texOffs(30, 69).addBox(-0.5F, -7.289F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, 0.1F, -0.19F))
                .texOffs(70, 75).addBox(-0.5F, -7.0965F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, 0.1F, -0.19F))
                .texOffs(20, 83).addBox(-0.5F, 4.389F, -0.11F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.39F, 0.2F, -0.19F))
                .texOffs(100, 82).addBox(-0.5F, 4.1965F, 3.39F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F, 0.2F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(76, 14).addBox(-1.5F, -4.5F, -0.1F, 3.0F, 9.0F, 4.0F, new CubeDeformation(0.1328F, -0.0285F, -0.14F))
                .texOffs(46, 49).addBox(-3.0F, -3.0F, -0.1F, 6.0F, 6.0F, 4.0F, new CubeDeformation(-0.0842F, 0.1301F, -0.1F))
                .texOffs(90, 14).addBox(-1.5F, -4.0F, 3.4F, 3.0F, 8.0F, 4.0F, new CubeDeformation(-0.0294F, 0.2158F, -0.14F))
                .texOffs(0, 59).addBox(-2.5F, -3.0F, 3.4F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.1261F, -0.0489F, -0.1F))
                .texOffs(80, 75).addBox(-0.5F, -6.8715F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, 0.1F, -0.19F))
                .texOffs(90, 75).addBox(-0.5F, -6.6158F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, 0.1F, -0.19F))
                .texOffs(100, 75).addBox(-0.5F, 3.6215F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.15F, -0.19F))
                .texOffs(110, 75).addBox(-0.5F, 3.3658F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.15F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(104, 14).addBox(-1.5F, -4.0F, -0.1F, 3.0F, 8.0F, 4.0F, new CubeDeformation(-0.1929F, -0.069F, -0.14F))
                .texOffs(18, 59).addBox(-2.5F, -3.0F, -0.1F, 5.0F, 6.0F, 4.0F, new CubeDeformation(-0.166F, -0.2483F, -0.1F))
                .texOffs(98, 48).addBox(-1.0F, -3.5F, 3.4F, 2.0F, 7.0F, 4.0F, new CubeDeformation(0.144F, 0.1183F, -0.14F))
                .texOffs(64, 59).addBox(-2.0F, -2.5F, 3.4F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0428F, 0.0328F, -0.1F))
                .texOffs(0, 76).addBox(-0.5F, -6.331F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, 0.1F, -0.19F))
                .texOffs(10, 76).addBox(-0.5F, -6.0133F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, 0.0951F, -0.19F))
                .texOffs(20, 76).addBox(-0.5F, 3.081F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, -0.15F, -0.19F))
                .texOffs(30, 76).addBox(-0.5F, 2.7683F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.15F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(110, 48).addBox(-1.0F, -3.5F, -0.1F, 2.0F, 7.0F, 4.0F, new CubeDeformation(-0.017F, -0.2214F, -0.14F))
                .texOffs(80, 59).addBox(-2.0F, -2.5F, -0.1F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.2446F, -0.205F, -0.1F))
                .texOffs(36, 59).addBox(-1.0F, -3.0F, 3.4F, 2.0F, 6.0F, 4.0F, new CubeDeformation(-0.1742F, -0.087F, -0.14F))
                .texOffs(106, 67).addBox(-1.5F, -2.0F, 3.4F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.0253F, 0.0391F, -0.1F))
                .texOffs(40, 76).addBox(-0.5F, -5.5872F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, 0.0085F, -0.19F))
                .texOffs(50, 76).addBox(-0.5F, -5.135F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, -0.078F, -0.19F))
                .texOffs(60, 76).addBox(-0.5F, 2.4286F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.15F, -0.19F))
                .texOffs(70, 82).addBox(-0.5F, 2.063F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, -0.15F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(96, 59).addBox(-0.5F, -2.5F, -0.1F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.1738F, 0.0221F, -0.14F))
                .texOffs(48, 68).addBox(-1.0F, -2.0F, -0.1F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.2033F, -0.2345F, -0.1F))
                .texOffs(60, 68).addBox(-0.5F, -2.0F, 3.25F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0284F, 0.1067F, -0.29F))
                .texOffs(70, 68).addBox(-1.0F, -1.5F, 3.25F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.0564F, -0.0253F, -0.25F))
                .texOffs(80, 82).addBox(-0.5F, -4.6577F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.1645F, -0.19F))
                .texOffs(110, 82).addBox(-0.5F, -3.6557F, 3.25F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.39F, 0.249F, -0.33F))
                .texOffs(0, 83).addBox(-0.5F, 2.0555F, -0.11F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.21F, 0.2333F, -0.19F))
                .texOffs(10, 83).addBox(-0.5F, 1.5234F, 3.25F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.39F, 0.1167F, -0.33F))
                .texOffs(120, 67).addBox(-0.5F, -3.0625F, 6.7F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.12F, 0.1692F, -0.2F))
                .texOffs(30, 83).addBox(-0.5F, -1.5F, 8.55F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.4F, 0.1854F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }


    public static LayerDefinition createRibbonLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1.0F, -2.5F, -0.1F, 2.0F, 5.0F, 4.0F, new CubeDeformation(0.008F, 0.2F, -0.14F))
                .texOffs(112, 9).addBox(-2.0F, -2.0F, -0.1F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, -0.11F, -0.1F))
                .texOffs(62, 0).addBox(-1.0F, -2.5F, 3.4F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.032F, 0.16F, -0.14F))
                .texOffs(0, 13).addBox(-2.0F, -2.0F, 3.4F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.24F, -0.15F, -0.1F))
                .texOffs(38, 41).addBox(-0.5F, -4.7964F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.2836F, -0.19F))
                .texOffs(48, 41).addBox(-0.5F, -5.2213F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, 0.1813F, -0.19F))
                .texOffs(38, 55).addBox(1.35F, -0.25F, 1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F))
                .texOffs(42, 55).addBox(-2.35F, -0.25F, 1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F)),
                PartPose.offset(0.0F, 17.0F, -21.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 21).addBox(-1.0F, -2.0F, -14.1F, 2.0F, 4.0F, 4.0F, new CubeDeformation(-0.2188F, 0.0925F, -0.14F))
                .texOffs(26, 34).addBox(-1.5F, -1.5F, -14.1F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.105F, -0.0353F, -0.1F))
                .texOffs(74, 0).addBox(-1.0F, -2.5F, -10.6F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.0676F, -0.0025F, -0.14F))
                .texOffs(40, 34).addBox(-1.5F, -1.5F, -10.6F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.165F, 0.2482F, -0.1F))
                .texOffs(86, 0).addBox(-1.0F, -2.5F, -7.1F, 2.0F, 5.0F, 4.0F, new CubeDeformation(0.008F, 0.2F, -0.14F))
                .texOffs(112, 17).addBox(-2.0F, -2.0F, -7.1F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, -0.11F, -0.1F))
                .texOffs(98, 0).addBox(-1.0F, -2.5F, -3.6F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.032F, 0.16F, -0.14F))
                .texOffs(16, 18).addBox(-2.0F, -2.0F, -3.6F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.24F, -0.15F, -0.1F))
                .texOffs(46, 55).addBox(1.08F, -1.445F, -8.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.34F, 0.2F, 0.2F))
                .texOffs(50, 55).addBox(1.24F, -1.445F, -8.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.115F, -0.115F))
                .texOffs(54, 55).addBox(-2.08F, -1.445F, -8.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.34F, 0.2F, 0.2F))
                .texOffs(58, 55).addBox(-2.24F, -1.445F, -8.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.115F, -0.115F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(10, 34).addBox(-1.0F, -0.084F, -13.05F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.121F, -0.124F, 0.25F))
                .texOffs(28, 0).addBox(-1.5F, 0.112F, -7.275F, 3.0F, 1.0F, 8.0F, new CubeDeformation(-0.168F, 0.112F, -0.125F))
                .texOffs(0, 0).addBox(-1.0F, -0.55F, -12.3F, 2.0F, 1.0F, 12.0F, new CubeDeformation(-0.2808F, -0.35F, 0.1F)),
                PartPose.offset(0.0F, 0.576F, -1.0F));
        head.addOrReplaceChild("lHorn", CubeListBuilder.create()
                .texOffs(10, 55).addBox(-0.5F, -1.9F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.2F))
                .texOffs(26, 55).addBox(-1.0F, -2.9F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.1F, -0.3F)),
                PartPose.offsetAndRotation(0.5F, -1.08F, -13.4F, 0.6F, 0.0F, 0.35F));
        head.addOrReplaceChild("rHorn", CubeListBuilder.create()
                .texOffs(14, 55).addBox(-0.5F, -1.9F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.2F))
                .texOffs(32, 55).addBox(-1.0F, -2.9F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.1F, -0.3F)),
                PartPose.offsetAndRotation(-0.5F, -1.08F, -13.4F, 0.6F, 0.0F, -0.35F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.0F, -2.5F, -0.1F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.072F, 0.12F, -0.14F))
                .texOffs(32, 18).addBox(-2.0F, -2.0F, -0.1F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.28F, -0.19F, -0.1F))
                .texOffs(28, 9).addBox(-1.0F, -2.5F, 3.4F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.114F, 0.0747F, -0.14F))
                .texOffs(48, 18).addBox(-2.0F, -2.0F, 3.4F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.3235F, -0.2337F, -0.1F))
                .texOffs(108, 25).addBox(-0.5F, -5.85F, -0.11F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.21F, -0.15F, -0.19F))
                .texOffs(118, 25).addBox(-0.5F, -5.8247F, 3.39F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.39F, -0.21F, -0.19F))
                .texOffs(118, 48).addBox(-0.5F, 1.7647F, 2.85F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.39F, -0.23F, -0.15F))
                .texOffs(18, 55).addBox(-0.5F, 2.2412F, 6.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, 0.2065F, -0.15F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(40, 9).addBox(-1.0F, -2.5F, -0.1F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.1648F, 0.0056F, -0.14F))
                .texOffs(64, 18).addBox(-2.0F, -2.0F, -0.1F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.3829F, -0.294F, -0.1F))
                .texOffs(52, 9).addBox(-1.0F, -2.5F, 3.4F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.2226F, -0.0419F, -0.14F))
                .texOffs(80, 18).addBox(-1.5F, -2.0F, 3.4F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.2454F, -0.1673F, -0.1F))
                .texOffs(12, 26).addBox(-0.5F, -5.8156F, -0.11F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.3F, -0.15F, -0.19F))
                .texOffs(22, 26).addBox(-0.5F, -5.7681F, 3.39F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.21F, -0.15F, -0.19F))
                .texOffs(58, 41).addBox(-0.5F, 1.7574F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.2083F, -0.19F))
                .texOffs(68, 41).addBox(-0.5F, 1.9681F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, 0.05F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(64, 9).addBox(-1.0F, -2.5F, -0.1F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.2862F, -0.1051F, -0.14F))
                .texOffs(94, 18).addBox(-1.5F, -2.0F, -0.1F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.2033F, -0.2115F, -0.1F))
                .texOffs(76, 9).addBox(-1.0F, -2.5F, 3.4F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.235F, -0.0624F, -0.14F))
                .texOffs(54, 34).addBox(-1.5F, -1.5F, 3.4F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.1517F, 0.2343F, -0.1F))
                .texOffs(32, 26).addBox(-0.5F, -5.7049F, -0.11F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.39F, -0.15F, -0.19F))
                .texOffs(42, 26).addBox(-0.5F, -5.6276F, 3.39F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.3F, -0.15F, -0.19F))
                .texOffs(78, 41).addBox(-0.5F, 1.9049F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, 0.05F, -0.19F))
                .texOffs(88, 41).addBox(-0.5F, 1.8276F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, 0.05F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(88, 9).addBox(-1.0F, -2.5F, -0.1F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.2883F, -0.1128F, -0.14F))
                .texOffs(68, 34).addBox(-1.5F, -1.5F, -0.1F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0567F, 0.1711F, -0.1F))
                .texOffs(100, 9).addBox(-1.0F, -2.5F, 3.4F, 2.0F, 5.0F, 4.0F, new CubeDeformation(-0.3231F, -0.2155F, -0.14F))
                .texOffs(82, 34).addBox(-1.5F, -1.5F, 3.4F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.077F, 0.0991F, -0.1F))
                .texOffs(52, 26).addBox(-0.5F, -5.5372F, -0.11F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.21F, -0.15F, -0.19F))
                .texOffs(62, 26).addBox(-0.5F, -5.4345F, 3.39F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.39F, -0.15F, -0.19F))
                .texOffs(98, 41).addBox(-0.5F, 1.7372F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, 0.05F, -0.19F))
                .texOffs(108, 41).addBox(-0.5F, 1.6345F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, 0.05F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(72, 26).addBox(-0.5F, -2.0F, -0.1F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.1415F, 0.1701F, -0.14F))
                .texOffs(0, 41).addBox(-1.5F, -1.5F, -0.1F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.2115F, 0.019F, -0.1F))
                .texOffs(82, 26).addBox(-0.5F, -2.0F, 3.4F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.1064F, 0.0444F, -0.14F))
                .texOffs(14, 41).addBox(-1.0F, -1.5F, 3.4F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.1542F, -0.0689F, -0.1F))
                .texOffs(92, 26).addBox(-0.5F, -5.3201F, -0.11F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.3F, -0.15F, -0.19F))
                .texOffs(0, 29).addBox(-0.5F, -5.1885F, 3.39F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.21F, -0.1559F, -0.19F))
                .texOffs(118, 41).addBox(-0.5F, 1.5201F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, 0.05F, -0.19F))
                .texOffs(0, 48).addBox(-0.5F, 1.3944F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, 0.05F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(102, 33).addBox(-0.5F, -2.0F, -0.1F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0721F, -0.0921F, -0.14F))
                .texOffs(26, 41).addBox(-1.0F, -1.5F, -0.1F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0215F, -0.1644F, -0.1F))
                .texOffs(112, 33).addBox(-0.5F, -2.0F, 3.4F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.0007F, -0.239F, -0.14F))
                .texOffs(106, 48).addBox(-1.0F, -1.0F, 3.4F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.1085F, 0.2327F, -0.1F))
                .texOffs(10, 48).addBox(-0.5F, -4.4482F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, 0.2403F, -0.19F))
                .texOffs(20, 48).addBox(-0.5F, -4.1975F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, 0.1364F, -0.19F))
                .texOffs(30, 48).addBox(-0.5F, 1.2579F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.3F, 0.05F, -0.19F))
                .texOffs(40, 48).addBox(-0.5F, 1.0106F, 3.39F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, -0.0504F, -0.19F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(50, 48).addBox(-0.5F, -1.5F, -0.1F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.0715F, 0.104F, -0.14F))
                .texOffs(106, 54).addBox(-1.0F, -1.0F, -0.1F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.2348F, 0.1228F, -0.1F))
                .texOffs(60, 48).addBox(-0.5F, -1.5F, 3.25F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.1395F, -0.0629F, -0.29F))
                .texOffs(118, 54).addBox(-0.5F, -1.0F, 3.25F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.1437F, 0.006F, -0.25F))
                .texOffs(70, 48).addBox(-0.5F, -3.9366F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.21F, 0.0326F, -0.19F))
                .texOffs(80, 48).addBox(-0.5F, -3.6659F, 3.25F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.0712F, -0.33F))
                .texOffs(90, 48).addBox(-0.5F, 0.747F, -0.11F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.39F, -0.157F, -0.19F))
                .texOffs(0, 55).addBox(-0.5F, 0.9736F, 3.25F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.3F, 0.2365F, -0.33F))
                .texOffs(100, 48).addBox(-0.5F, -2.575F, 6.7F, 1.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F, 0.2121F, -0.2F))
                .texOffs(22, 55).addBox(-0.5F, -1.0F, 8.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F, 0.1497F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }


    public static LayerDefinition createSnowflakeLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-1.5F, -3.5F, -0.05F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.124F, 0.125F, -0.09F))
                .texOffs(78, 10).addBox(-3.0F, -2.5F, -0.05F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, 0.0375F, -0.05F))
                .texOffs(36, 0).addBox(-1.5F, -3.5F, 2.55F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.084F, 0.085F, -0.09F))
                .texOffs(96, 10).addBox(-3.0F, -2.5F, 2.55F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.14F, -0.0025F, -0.05F))
                .texOffs(24, 45).addBox(-0.5F, -4.153F, -0.06F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.39F, 0.148F, -0.14F))
                .texOffs(84, 34).addBox(-0.5F, -4.8961F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, -0.0689F, -0.14F))
                .texOffs(56, 45).addBox(2.45F, -0.25F, 1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F))
                .texOffs(60, 45).addBox(-3.45F, -0.25F, 1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F)),
                PartPose.offset(0.0F, 17.0F, -15.6F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-1.0F, -2.5F, -10.45F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0759F, -0.0984F, -0.09F))
                .texOffs(16, 34).addBox(-2.0F, -1.5F, -10.45F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.0787F, 0.1811F, -0.05F))
                .texOffs(12, 10).addBox(-1.5F, -3.0F, -7.85F, 3.0F, 6.0F, 3.0F, new CubeDeformation(-0.0587F, 0.2172F, -0.09F))
                .texOffs(112, 18).addBox(-2.5F, -2.5F, -7.85F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.0737F, -0.248F, -0.05F))
                .texOffs(48, 0).addBox(-1.5F, -3.5F, -5.25F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.124F, 0.125F, -0.09F))
                .texOffs(58, 18).addBox(-3.0F, -2.5F, -5.25F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, 0.0375F, -0.05F))
                .texOffs(60, 0).addBox(-1.5F, -3.5F, -2.65F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.084F, 0.085F, -0.09F))
                .texOffs(76, 18).addBox(-3.0F, -2.5F, -2.65F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.14F, -0.0025F, -0.05F))
                .texOffs(122, 44).addBox(2.18F, -2.2687F, -6.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, -0.25F, -0.25F))
                .texOffs(64, 45).addBox(2.34F, -1.7687F, -6.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.0875F, -0.0875F))
                .texOffs(40, 45).addBox(-3.18F, -2.2687F, -6.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, -0.25F, -0.25F))
                .texOffs(68, 45).addBox(-3.34F, -1.7687F, -6.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.0875F, -0.0875F))
                .texOffs(96, 45).addBox(0.7018F, 0.918F, -9.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.09F, -0.275F))
                .texOffs(100, 45).addBox(0.7318F, 0.918F, -8.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.09F, -0.275F))
                .texOffs(104, 45).addBox(0.7218F, 0.918F, -7.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.34F, -0.09F, -0.275F))
                .texOffs(108, 45).addBox(0.1F, -2.222F, -11.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, 0.0F))
                .texOffs(56, 47).addBox(-1.7018F, 0.918F, -9.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.09F, -0.275F))
                .texOffs(60, 47).addBox(-1.7318F, 0.918F, -8.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.09F, -0.275F))
                .texOffs(64, 47).addBox(-1.7218F, 0.918F, -7.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.34F, -0.09F, -0.275F))
                .texOffs(68, 47).addBox(-1.1F, -2.222F, -11.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, 0.0F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 34).addBox(-1.5F, 0.158F, -9.51F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0451F, 0.118F, -0.19F))
                .texOffs(58, 10).addBox(-2.0F, -0.014F, -5.285F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.146F, -0.014F, -0.115F))
                .texOffs(0, 0).addBox(-1.5F, -0.55F, -9.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(-0.2124F, -0.35F, -0.2F))
                .texOffs(96, 47).addBox(0.7876F, -0.95F, -9.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(100, 47).addBox(0.8176F, -0.95F, -8.075F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(104, 47).addBox(0.8476F, -0.95F, -6.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(108, 47).addBox(-1.7876F, -0.95F, -9.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(52, 48).addBox(-1.8176F, -0.95F, -8.075F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F))
                .texOffs(122, 48).addBox(-1.8476F, -0.95F, -6.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.25F)),
                PartPose.offset(0.0F, 0.928F, -1.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5F, -3.5F, -0.05F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.044F, 0.045F, -0.09F))
                .texOffs(94, 18).addBox(-3.0F, -2.5F, -0.05F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.18F, -0.0425F, -0.05F))
                .texOffs(84, 0).addBox(-1.5F, -3.5F, 2.55F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.0005F, -0.005F, -0.09F))
                .texOffs(12, 19).addBox(-3.0F, -2.5F, 2.55F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.228F, -0.0895F, -0.05F))
                .texOffs(92, 34).addBox(-0.5F, -5.125F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.2F, -0.14F))
                .texOffs(74, 39).addBox(-0.5F, -5.075F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.12F, -0.14F)),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-1.5F, -3.5F, -0.05F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.0649F, -0.0596F, -0.09F))
                .texOffs(30, 19).addBox(-3.0F, -2.5F, -0.05F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.1517F, -0.0477F, -0.05F))
                .texOffs(108, 0).addBox(-1.5F, -3.5F, 2.55F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1049F, -0.1089F, -0.09F))
                .texOffs(48, 26).addBox(-3.0F, -2.5F, 2.55F, 6.0F, 5.0F, 3.0F, new CubeDeformation(-0.2231F, -0.1102F, -0.05F))
                .texOffs(82, 39).addBox(-0.5F, -5.0604F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.2F, -0.14F))
                .texOffs(90, 39).addBox(-0.5F, -4.9711F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.2F, -0.14F)),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 10).addBox(-1.5F, -3.5F, -0.05F, 3.0F, 7.0F, 3.0F, new CubeDeformation(-0.1582F, -0.1477F, -0.09F))
                .texOffs(66, 26).addBox(-2.5F, -2.5F, -0.05F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.1819F, -0.1534F, -0.05F))
                .texOffs(24, 10).addBox(-1.5F, -3.0F, 2.55F, 3.0F, 6.0F, 3.0F, new CubeDeformation(-0.2233F, 0.207F, -0.09F))
                .texOffs(102, 26).addBox(-2.5F, -2.0F, 2.55F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0656F, 0.2449F, -0.05F))
                .texOffs(116, 39).addBox(-0.5F, -4.8523F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.2F, -0.14F))
                .texOffs(0, 40).addBox(-0.5F, -4.707F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.2F, -0.14F))
                .texOffs(32, 45).addBox(-0.5F, 2.7403F, 0.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.39F, 0.088F, -0.1F))
                .texOffs(46, 45).addBox(-0.5F, 2.4286F, 3.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.0784F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(36, 10).addBox(-1.5F, -3.0F, -0.05F, 3.0F, 6.0F, 3.0F, new CubeDeformation(-0.2892F, 0.0371F, -0.09F))
                .texOffs(10, 27).addBox(-2.5F, -2.0F, -0.05F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.1235F, 0.126F, -0.05F))
                .texOffs(48, 10).addBox(-1.0F, -3.0F, 2.55F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.1505F, -0.156F, -0.09F))
                .texOffs(26, 27).addBox(-2.0F, -2.0F, 2.55F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.1259F, -0.0092F, -0.05F))
                .texOffs(8, 40).addBox(-0.5F, -4.5371F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.2F, -0.14F))
                .texOffs(16, 40).addBox(-0.5F, -4.344F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.2F, -0.14F))
                .texOffs(24, 40).addBox(-0.5F, 2.3671F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.03F, -0.14F))
                .texOffs(32, 40).addBox(-0.5F, 2.174F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.03F, -0.14F)),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(82, 26).addBox(-1.0F, -2.5F, -0.05F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0489F, 0.1289F, -0.09F))
                .texOffs(102, 33).addBox(-2.0F, -2.0F, -0.05F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.1269F, -0.1598F, -0.05F))
                .texOffs(92, 26).addBox(-1.0F, -2.5F, 2.55F, 2.0F, 5.0F, 3.0F, new CubeDeformation(-0.0922F, -0.1073F, -0.09F))
                .texOffs(116, 33).addBox(-1.5F, -1.5F, 2.55F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.1211F, 0.1749F, -0.05F))
                .texOffs(40, 40).addBox(-0.5F, -4.1289F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.2F, -0.14F))
                .texOffs(48, 40).addBox(-0.5F, -3.8927F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.2F, -0.14F))
                .texOffs(56, 40).addBox(-0.5F, 1.9589F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.03F, -0.14F))
                .texOffs(64, 40).addBox(-0.5F, 1.7227F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.03F, -0.14F)),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(118, 26).addBox(-1.0F, -2.0F, -0.05F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.2314F, 0.1362F, -0.09F))
                .texOffs(30, 34).addBox(-1.5F, -1.5F, -0.05F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.1275F, -0.0047F, -0.05F))
                .texOffs(40, 27).addBox(-0.5F, -2.0F, 2.55F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.1328F, -0.1399F, -0.09F))
                .texOffs(42, 34).addBox(-1.0F, -1.5F, 2.55F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.13F, -0.1979F, -0.05F))
                .texOffs(98, 40).addBox(-0.5F, -3.5843F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.1481F, -0.14F))
                .texOffs(106, 40).addBox(-0.5F, -3.2468F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.0867F, -0.14F))
                .texOffs(72, 44).addBox(-0.5F, 1.4662F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.03F, -0.14F))
                .texOffs(80, 44).addBox(-0.5F, 1.1901F, 2.54F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.03F, -0.14F)),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(52, 34).addBox(-0.5F, -1.5F, -0.05F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0017F, 0.0649F, -0.09F))
                .texOffs(74, 34).addBox(-1.0F, -1.0F, -0.05F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.1041F, 0.0954F, -0.05F))
                .texOffs(60, 34).addBox(-0.5F, -1.5F, 2.4F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.1234F, -0.2488F, -0.24F))
                .texOffs(88, 44).addBox(-0.5F, -1.0F, 2.4F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1725F, -0.1242F, -0.2F))
                .texOffs(114, 44).addBox(-0.5F, -2.8902F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.0253F, -0.14F))
                .texOffs(0, 45).addBox(-0.5F, -2.5151F, 2.4F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, -0.0361F, -0.28F))
                .texOffs(8, 45).addBox(-0.5F, 0.8219F, -0.06F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, -0.043F, -0.14F))
                .texOffs(16, 45).addBox(-0.5F, 0.4257F, 2.4F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, -0.1255F, -0.28F))
                .texOffs(68, 34).addBox(-0.5F, -2.0425F, 4.9F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.16F, -0.0263F, -0.2F))
                .texOffs(52, 45).addBox(-0.5F, -1.0F, 6.75F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F, 0.0009F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 5.2F));
        return LayerDefinition.create(mesh, 128, 64);
    }

}
