/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class ModelFreshwaterEel<T extends LivingEntity> extends ModelEelBase<T> {

    public ModelFreshwaterEel(ModelPart root, float drop) {
        super(root, drop);
    }

    public static LayerDefinition createLongfinLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-1.5F, -2.5F, -0.2F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.156F, 0.188F, -0.24F))
                .texOffs(30, 8).addBox(-2.5F, -2.0F, -0.2F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F, -0.1184F, -0.2F))
                .texOffs(30, 0).addBox(-1.5F, -2.5F, 2.1F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.196F, 0.148F, -0.24F))
                .texOffs(46, 8).addBox(-2.5F, -2.0F, 2.1F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.14F, -0.1584F, -0.2F)),
                PartPose.offset(0.0F, 17.0F, -13.8F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(62, 15).addBox(-1.0F, -2.0F, -9.4F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.0592F, -0.1184F, -0.24F))
                .texOffs(116, 21).addBox(-1.5F, -1.5F, -9.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.18F, -0.1829F, -0.2F))
                .texOffs(114, 0).addBox(-1.0F, -2.5F, -7.1F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.2096F, -0.0808F, -0.24F))
                .texOffs(0, 16).addBox(-2.0F, -1.5F, -7.1F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.16F, 0.1934F, -0.2F))
                .texOffs(42, 0).addBox(-1.5F, -2.5F, -4.8F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.156F, 0.188F, -0.24F))
                .texOffs(62, 8).addBox(-2.5F, -2.0F, -4.8F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F, -0.1184F, -0.2F))
                .texOffs(54, 0).addBox(-1.5F, -2.5F, -2.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.196F, 0.148F, -0.24F))
                .texOffs(78, 8).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.14F, -0.1584F, -0.2F))
                .texOffs(60, 33).addBox(1.68F, -1.4408F, -5.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.34F, 0.15F, 0.15F))
                .texOffs(60, 35).addBox(1.84F, -1.4408F, -5.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.1425F, -0.1425F))
                .texOffs(124, 35).addBox(-2.68F, -1.4408F, -5.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.34F, 0.15F, 0.15F))
                .texOffs(30, 36).addBox(-2.84F, -1.4408F, -5.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.1425F, -0.1425F))
                .texOffs(34, 36).addBox(0.1F, -1.75F, -9.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(38, 36).addBox(-1.1F, -1.75F, -9.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(68, 22).addBox(-1.0F, -0.15F, -8.2F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.16F, -0.09F, 0.0F))
                .texOffs(102, 15).addBox(-1.5F, 0.0F, -4.6F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, 0.1F, -0.2F))
                .texOffs(0, 0).addBox(-1.0F, -0.65F, -7.56F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F, -0.35F, -0.04F)),
                PartPose.offset(0.0F, 0.9F, -1.6F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-1.5F, -2.5F, -0.2F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.236F, 0.108F, -0.24F))
                .texOffs(94, 8).addBox(-2.5F, -2.0F, -0.2F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.18F, -0.1984F, -0.2F))
                .texOffs(78, 0).addBox(-1.5F, -2.5F, 2.1F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.2795F, 0.061F, -0.24F))
                .texOffs(110, 8).addBox(-2.5F, -2.0F, 2.1F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.2262F, -0.2433F, -0.2F))
                .texOffs(78, 32).addBox(-0.5F, -3.138F, -0.05F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.39F, 0.11F, -0.25F))
                .texOffs(94, 32).addBox(-0.5F, -3.8985F, 2.65F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.0825F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5F, -2.5F, -0.2F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.2186F, 0.1029F, -0.24F))
                .texOffs(30, 15).addBox(-2.5F, -2.0F, -0.2F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.1803F, -0.19F, -0.2F))
                .texOffs(102, 0).addBox(-1.5F, -2.5F, 2.1F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.2498F, 0.0404F, -0.24F))
                .texOffs(46, 15).addBox(-2.5F, -2.0F, 2.1F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.2361F, -0.2337F, -0.2F))
                .texOffs(78, 27).addBox(-0.5F, -4.0929F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.15F, -0.29F))
                .texOffs(100, 32).addBox(-0.5F, -4.0304F, 2.59F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.39F, 0.15F, 0.21F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 8).addBox(-1.0F, -2.5F, -0.2F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.2087F, -0.0026F, -0.24F))
                .texOffs(14, 16).addBox(-2.0F, -1.5F, -0.2F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.2298F, 0.2082F, -0.2F))
                .texOffs(10, 8).addBox(-1.0F, -2.5F, 2.1F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.1579F, -0.1042F, -0.24F))
                .texOffs(102, 21).addBox(-2.0F, -1.5F, 2.1F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.1391F, 0.177F, -0.2F))
                .texOffs(86, 27).addBox(-0.5F, -3.9474F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.15F, -0.29F))
                .texOffs(106, 32).addBox(-0.5F, -3.8458F, 2.59F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.21F, 0.15F, 0.21F))
                .texOffs(86, 32).addBox(-0.5F, 1.8714F, 0.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.39F, 0.074F, -0.25F))
                .texOffs(112, 32).addBox(-0.5F, 1.6043F, 3.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.0915F, -0.25F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(20, 8).addBox(-1.0F, -2.5F, -0.2F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.1136F, -0.223F, -0.24F))
                .texOffs(0, 22).addBox(-2.0F, -1.5F, -0.2F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.0115F, 0.0939F, -0.2F))
                .texOffs(72, 15).addBox(-1.0F, -2.0F, 2.1F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0007F, 0.142F, -0.24F))
                .texOffs(14, 22).addBox(-2.0F, -1.5F, 2.1F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.213F, -0.0006F, -0.2F))
                .texOffs(94, 27).addBox(-0.5F, -3.727F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.15F, -0.29F))
                .texOffs(118, 32).addBox(-0.5F, -3.592F, 2.59F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, 0.15F, 0.21F))
                .texOffs(102, 27).addBox(-0.5F, 1.567F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, -0.01F, -0.29F))
                .texOffs(0, 33).addBox(-0.5F, 1.432F, 2.59F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.39F, -0.01F, 0.21F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(82, 15).addBox(-1.0F, -2.0F, -0.2F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.1131F, -0.0084F, -0.24F))
                .texOffs(28, 22).addBox(-1.5F, -1.5F, -0.2F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0837F, -0.1059F, -0.2F))
                .texOffs(92, 15).addBox(-1.0F, -2.0F, 2.1F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.2266F, -0.1736F, -0.24F))
                .texOffs(40, 22).addBox(-1.5F, -1.5F, 2.1F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.119F, -0.2215F, -0.2F))
                .texOffs(110, 27).addBox(-0.5F, -3.4416F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.15F, -0.29F))
                .texOffs(118, 27).addBox(-0.5F, -3.2764F, 2.09F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.15F, -0.29F))
                .texOffs(0, 28).addBox(-0.5F, 1.2816F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, -0.01F, -0.29F))
                .texOffs(8, 28).addBox(-0.5F, 1.1164F, 2.09F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, -0.01F, -0.29F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(52, 22).addBox(-0.5F, -1.5F, -0.2F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.1614F, 0.1471F, -0.24F))
                .texOffs(80, 22).addBox(-1.0F, -1.0F, -0.2F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1811F, 0.153F, -0.2F))
                .texOffs(60, 22).addBox(-0.5F, -1.5F, 2.1F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0521F, -0.0459F, -0.24F))
                .texOffs(90, 22).addBox(-1.0F, -1.0F, 2.1F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.0141F, 0.0178F, -0.2F))
                .texOffs(16, 28).addBox(-0.5F, -3.0855F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.1383F, -0.29F))
                .texOffs(24, 28).addBox(-0.5F, -2.8253F, 2.09F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.0713F, -0.29F))
                .texOffs(32, 28).addBox(-0.5F, 0.9371F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, -0.01F, -0.29F))
                .texOffs(40, 28).addBox(-0.5F, 0.7441F, 2.09F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, -0.01F, -0.29F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(48, 28).addBox(-0.5F, -1.0F, -0.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.0536F, 0.2477F, -0.24F))
                .texOffs(68, 27).addBox(-1.0F, -1.0F, -0.2F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2028F, -0.1266F, -0.2F))
                .texOffs(6, 33).addBox(-0.5F, -1.0F, 2.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.1545F, 0.0283F, 0.11F))
                .texOffs(24, 36).addBox(-0.5F, -0.5F, 2.45F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1169F, 0.2198F, 0.15F))
                .texOffs(56, 28).addBox(-0.5F, -2.5519F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.0042F, -0.29F))
                .texOffs(12, 33).addBox(-0.5F, -2.2654F, 2.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.0629F, 0.07F))
                .texOffs(64, 32).addBox(-0.5F, 0.4698F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, -0.0779F, -0.29F))
                .texOffs(18, 33).addBox(-0.5F, 0.1724F, 2.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.39F, -0.1559F, 0.07F))
                .texOffs(72, 32).addBox(-0.5F, -1.54F, 4.3F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.12F, 0.2083F, -0.2F))
                .texOffs(124, 32).addBox(-0.5F, -1.0F, 6.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F, -0.1773F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        body.addOrReplaceChild("lFin", CubeListBuilder.create()
                .texOffs(24, 33).addBox(0.15F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.39F, 0.0F))
                .texOffs(30, 33).addBox(1.35F, -0.5F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.35F, 0.2F))
                .texOffs(36, 33).addBox(2.45F, -0.5F, 0.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.39F, -0.1F))
                .texOffs(42, 36).addBox(3.25F, -0.5F, 1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(2.16F, 0.4F, 0.6F, 0.0F, -0.9F, 0.25F));
        body.addOrReplaceChild("rFin", CubeListBuilder.create()
                .texOffs(42, 33).addBox(-1.15F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.39F, 0.0F))
                .texOffs(48, 33).addBox(-2.35F, -0.5F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.35F, 0.2F))
                .texOffs(54, 33).addBox(-3.45F, -0.5F, 0.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.39F, -0.1F))
                .texOffs(46, 36).addBox(-4.25F, -0.5F, 1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(-2.16F, 0.4F, 0.6F, 0.0F, 0.9F, -0.25F));
        return LayerDefinition.create(mesh, 128, 64);
    }


    public static LayerDefinition createSilverLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-1.5F, -2.5F, -0.2F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.156F, 0.188F, -0.24F))
                .texOffs(30, 8).addBox(-2.5F, -2.0F, -0.2F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F, -0.1184F, -0.2F))
                .texOffs(30, 0).addBox(-1.5F, -2.5F, 2.1F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.196F, 0.148F, -0.24F))
                .texOffs(46, 8).addBox(-2.5F, -2.0F, 2.1F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.14F, -0.1584F, -0.2F)),
                PartPose.offset(0.0F, 17.0F, -13.8F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(62, 15).addBox(-1.0F, -2.0F, -9.4F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.0592F, -0.1184F, -0.24F))
                .texOffs(116, 21).addBox(-1.5F, -1.5F, -9.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.18F, -0.1829F, -0.2F))
                .texOffs(114, 0).addBox(-1.0F, -2.5F, -7.1F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.2096F, -0.0808F, -0.24F))
                .texOffs(0, 16).addBox(-2.0F, -1.5F, -7.1F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.16F, 0.1934F, -0.2F))
                .texOffs(42, 0).addBox(-1.5F, -2.5F, -4.8F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.156F, 0.188F, -0.24F))
                .texOffs(62, 8).addBox(-2.5F, -2.0F, -4.8F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F, -0.1184F, -0.2F))
                .texOffs(54, 0).addBox(-1.5F, -2.5F, -2.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.196F, 0.148F, -0.24F))
                .texOffs(78, 8).addBox(-2.5F, -2.0F, -2.5F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.14F, -0.1584F, -0.2F))
                .texOffs(78, 32).addBox(1.68F, -1.9208F, -6.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, -0.07F, -0.05F))
                .texOffs(56, 33).addBox(1.84F, -1.4408F, -5.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.0225F, 0.0225F))
                .texOffs(84, 32).addBox(-2.68F, -1.9208F, -6.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.34F, -0.07F, -0.05F))
                .texOffs(60, 33).addBox(-2.84F, -1.4408F, -5.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.0225F, 0.0225F))
                .texOffs(56, 35).addBox(0.1F, -1.75F, -9.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F))
                .texOffs(60, 35).addBox(-1.1F, -1.75F, -9.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.05F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(68, 22).addBox(-1.0F, -0.15F, -8.2F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.16F, -0.09F, 0.0F))
                .texOffs(102, 15).addBox(-1.5F, 0.0F, -4.6F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, 0.1F, -0.2F))
                .texOffs(0, 0).addBox(-1.0F, -0.65F, -7.56F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F, -0.35F, -0.04F)),
                PartPose.offset(0.0F, 0.9F, -1.6F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-1.5F, -2.5F, -0.2F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.236F, 0.108F, -0.24F))
                .texOffs(94, 8).addBox(-2.5F, -2.0F, -0.2F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.18F, -0.1984F, -0.2F))
                .texOffs(78, 0).addBox(-1.5F, -2.5F, 2.1F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.2795F, 0.061F, -0.24F))
                .texOffs(110, 8).addBox(-2.5F, -2.0F, 2.1F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.2262F, -0.2433F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5F, -2.5F, -0.2F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.2186F, 0.1029F, -0.24F))
                .texOffs(30, 15).addBox(-2.5F, -2.0F, -0.2F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.1803F, -0.19F, -0.2F))
                .texOffs(102, 0).addBox(-1.5F, -2.5F, 2.1F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.2498F, 0.0404F, -0.24F))
                .texOffs(46, 15).addBox(-2.5F, -2.0F, 2.1F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.2361F, -0.2337F, -0.2F))
                .texOffs(70, 32).addBox(-0.5F, -3.0104F, 1.35F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.39F, 0.13F, -0.25F))
                .texOffs(48, 33).addBox(-0.5F, -3.8843F, 3.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F, -0.0362F, -0.05F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 8).addBox(-1.0F, -2.5F, -0.2F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.2087F, -0.0026F, -0.24F))
                .texOffs(14, 16).addBox(-2.0F, -1.5F, -0.2F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.2298F, 0.2082F, -0.2F))
                .texOffs(10, 8).addBox(-1.0F, -2.5F, 2.1F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.1579F, -0.1042F, -0.24F))
                .texOffs(102, 21).addBox(-2.0F, -1.5F, 2.1F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.1391F, 0.177F, -0.2F))
                .texOffs(78, 27).addBox(-0.5F, -3.8889F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.0915F, -0.29F))
                .texOffs(90, 32).addBox(-0.5F, -3.8058F, 2.59F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.39F, 0.11F, 0.21F))
                .texOffs(36, 33).addBox(-0.5F, 1.7698F, 2.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.39F, 0.074F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(20, 8).addBox(-1.0F, -2.5F, -0.2F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.1136F, -0.223F, -0.24F))
                .texOffs(0, 22).addBox(-2.0F, -1.5F, -0.2F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.0115F, 0.0939F, -0.2F))
                .texOffs(72, 15).addBox(-1.0F, -2.0F, 2.1F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0007F, 0.142F, -0.24F))
                .texOffs(14, 22).addBox(-2.0F, -1.5F, 2.1F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.213F, -0.0006F, -0.2F))
                .texOffs(86, 27).addBox(-0.5F, -3.727F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.15F, -0.29F))
                .texOffs(96, 32).addBox(-0.5F, -3.592F, 2.59F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.21F, 0.15F, 0.21F))
                .texOffs(94, 27).addBox(-0.5F, 1.407F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, -0.17F, -0.29F))
                .texOffs(102, 32).addBox(-0.5F, 1.432F, 2.59F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.21F, -0.01F, 0.21F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(82, 15).addBox(-1.0F, -2.0F, -0.2F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.1131F, -0.0084F, -0.24F))
                .texOffs(28, 22).addBox(-1.5F, -1.5F, -0.2F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0837F, -0.1059F, -0.2F))
                .texOffs(92, 15).addBox(-1.0F, -2.0F, 2.1F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.2266F, -0.1736F, -0.24F))
                .texOffs(40, 22).addBox(-1.5F, -1.5F, 2.1F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.119F, -0.2215F, -0.2F))
                .texOffs(102, 27).addBox(-0.5F, -3.4416F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.15F, -0.29F))
                .texOffs(110, 27).addBox(-0.5F, -3.2764F, 2.09F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.15F, -0.29F))
                .texOffs(118, 27).addBox(-0.5F, 1.2816F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, -0.01F, -0.29F))
                .texOffs(0, 28).addBox(-0.5F, 1.1164F, 2.09F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, -0.01F, -0.29F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(52, 22).addBox(-0.5F, -1.5F, -0.2F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.1614F, 0.1471F, -0.24F))
                .texOffs(80, 22).addBox(-1.0F, -1.0F, -0.2F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1811F, 0.153F, -0.2F))
                .texOffs(60, 22).addBox(-0.5F, -1.5F, 2.1F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0521F, -0.0459F, -0.24F))
                .texOffs(90, 22).addBox(-1.0F, -1.0F, 2.1F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.0141F, 0.0178F, -0.2F))
                .texOffs(8, 28).addBox(-0.5F, -3.0971F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, 0.15F, -0.29F))
                .texOffs(16, 28).addBox(-0.5F, -2.8718F, 2.09F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, 0.1177F, -0.29F))
                .texOffs(24, 28).addBox(-0.5F, 0.9371F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F, -0.01F, -0.29F))
                .texOffs(32, 28).addBox(-0.5F, 0.7441F, 2.09F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.39F, -0.01F, -0.29F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(40, 28).addBox(-0.5F, -1.0F, -0.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.0536F, 0.2477F, -0.24F))
                .texOffs(68, 27).addBox(-1.0F, -1.0F, -0.2F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2028F, -0.1266F, -0.2F))
                .texOffs(108, 32).addBox(-0.5F, -1.0F, 2.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.1545F, 0.0283F, 0.11F))
                .texOffs(42, 33).addBox(-0.5F, -0.5F, 2.45F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1169F, 0.2198F, 0.15F))
                .texOffs(48, 28).addBox(-0.5F, -2.5828F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, 0.0351F, -0.29F))
                .texOffs(114, 32).addBox(-0.5F, -2.2809F, 2.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.21F, -0.0474F, 0.07F))
                .texOffs(56, 28).addBox(-0.5F, 0.4854F, -0.21F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F, -0.0623F, -0.29F))
                .texOffs(120, 32).addBox(-0.5F, 0.1802F, 2.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.21F, -0.1481F, 0.07F))
                .texOffs(64, 32).addBox(-0.5F, -1.54F, 4.3F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.12F, 0.2083F, -0.2F))
                .texOffs(52, 33).addBox(-0.5F, -1.0F, 6.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F, -0.1773F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        body.addOrReplaceChild("lFin", CubeListBuilder.create()
                .texOffs(0, 33).addBox(0.15F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.39F, 0.0F))
                .texOffs(6, 33).addBox(1.35F, -0.5F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.35F, 0.2F))
                .texOffs(12, 33).addBox(2.45F, -0.5F, 0.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.39F, -0.1F))
                .texOffs(0, 36).addBox(3.25F, -0.5F, 1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(2.16F, 0.4F, 0.6F, 0.0F, -0.9F, 0.25F));
        body.addOrReplaceChild("rFin", CubeListBuilder.create()
                .texOffs(18, 33).addBox(-1.15F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.39F, 0.0F))
                .texOffs(24, 33).addBox(-2.35F, -0.5F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.35F, 0.2F))
                .texOffs(30, 33).addBox(-3.45F, -0.5F, 0.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.39F, -0.1F))
                .texOffs(4, 36).addBox(-4.25F, -0.5F, 1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(-2.16F, 0.4F, 0.6F, 0.0F, 0.9F, -0.25F));
        return LayerDefinition.create(mesh, 128, 64);
    }

}
