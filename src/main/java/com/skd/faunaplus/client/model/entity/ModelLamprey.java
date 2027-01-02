/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class ModelLamprey<T extends LivingEntity> extends ModelEelBase<T> {

    public ModelLamprey(ModelPart root) {
        super(root, 3.65F);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5F, -3.0F, 0.2F, 3.0F, 6.0F, 2.0F, new CubeDeformation(0.012F, -0.084F, 0.16F))
                .texOffs(28, 15).addBox(-2.5F, -2.0F, 0.2F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.2F, 0.0412F, 0.2F))
                .texOffs(10, 0).addBox(-1.5F, -3.0F, 2.3F, 3.0F, 6.0F, 2.0F, new CubeDeformation(-0.028F, -0.124F, 0.16F))
                .texOffs(42, 15).addBox(-2.5F, -2.0F, 2.3F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.16F, 0.0012F, 0.2F))
                .texOffs(4, 51).addBox(2.25F, -0.55F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(8, 51).addBox(2.25F, -0.55F, 1.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(12, 51).addBox(2.25F, -0.55F, 3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(16, 51).addBox(-3.25F, -0.55F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(20, 51).addBox(-3.25F, -0.55F, 1.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(24, 51).addBox(-3.25F, -0.55F, 3.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F)),
                PartPose.offset(0.0F, 17.0F, -12.6F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(20, 8).addBox(-1.5F, -2.5F, -8.2F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.2148F, -0.0214F, 0.16F))
                .texOffs(42, 33).addBox(-2.5F, -1.5F, -8.2F, 5.0F, 3.0F, 2.0F, new CubeDeformation(-0.205F, 0.235F, 0.2F))
                .texOffs(20, 0).addBox(-1.5F, -3.0F, -6.1F, 3.0F, 6.0F, 2.0F, new CubeDeformation(-0.0636F, -0.2298F, 0.16F))
                .texOffs(0, 16).addBox(-2.5F, -2.0F, -6.1F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.065F, -0.0609F, 0.2F))
                .texOffs(30, 0).addBox(-1.5F, -3.0F, -4.0F, 3.0F, 6.0F, 2.0F, new CubeDeformation(0.012F, -0.084F, 0.16F))
                .texOffs(28, 21).addBox(-2.5F, -2.0F, -4.0F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.2F, 0.0412F, 0.2F))
                .texOffs(40, 0).addBox(-1.5F, -3.0F, -1.9F, 3.0F, 6.0F, 2.0F, new CubeDeformation(-0.028F, -0.124F, 0.16F))
                .texOffs(42, 21).addBox(-2.5F, -2.0F, -1.9F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.16F, 0.0012F, 0.2F))
                .texOffs(32, 43).addBox(1.97F, -2.1F, -6.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.25F, -0.25F))
                .texOffs(28, 51).addBox(2.09F, -1.6F, -5.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.1F, -0.1F))
                .texOffs(38, 43).addBox(-2.97F, -2.1F, -6.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.25F, -0.25F))
                .texOffs(0, 53).addBox(-3.09F, -1.6F, -5.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.1F, -0.1F))
                .texOffs(4, 53).addBox(-0.5F, -3.08F, -4.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.37F, -0.1F))
                .texOffs(8, 53).addBox(2.25F, -0.55F, -2.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(12, 53).addBox(2.25F, -0.55F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(16, 53).addBox(-3.25F, -0.55F, -2.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(20, 53).addBox(-3.25F, -0.55F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F)),
                PartPose.ZERO);
        head.addOrReplaceChild("mouth", CubeListBuilder.create()
                .texOffs(32, 47).addBox(-2.0F, -3.0F, -1.55F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.03F, -0.1F, -0.15F))
                .texOffs(44, 47).addBox(-2.0F, 2.0F, -1.55F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.03F, -0.1F, -0.15F))
                .texOffs(26, 33).addBox(-3.0F, -2.0F, -1.55F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.1F, 0.03F, -0.15F))
                .texOffs(32, 33).addBox(2.0F, -2.0F, -1.55F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.1F, 0.03F, -0.15F))
                .texOffs(56, 47).addBox(-2.588F, -2.588F, -1.55F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, 0.05F, -0.25F))
                .texOffs(0, 48).addBox(-2.588F, 1.588F, -1.55F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, 0.05F, -0.25F))
                .texOffs(6, 48).addBox(1.588F, -2.588F, -1.55F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, 0.05F, -0.25F))
                .texOffs(12, 48).addBox(1.588F, 1.588F, -1.55F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, 0.05F, -0.25F))
                .texOffs(14, 28).addBox(-2.5F, -2.5F, -0.7F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F))
                .texOffs(24, 53).addBox(-0.5F, -0.5F, -0.97F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.35F))
                .texOffs(28, 53).addBox(1.307F, 0.0871F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(32, 53).addBox(0.6168F, 1.0371F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(36, 53).addBox(-0.5F, 1.4F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(40, 53).addBox(-1.6168F, 1.0371F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(44, 53).addBox(-2.307F, 0.0871F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(48, 53).addBox(-2.307F, -1.0871F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(52, 53).addBox(-1.6168F, -2.0371F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(56, 53).addBox(-0.5F, -2.4F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(60, 53).addBox(0.6168F, -2.0371F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(0, 55).addBox(1.307F, -1.0871F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.15F))
                .texOffs(4, 55).addBox(0.5548F, 0.109F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.2F))
                .texOffs(8, 55).addBox(-0.5F, 0.718F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.2F))
                .texOffs(12, 55).addBox(-1.5548F, 0.109F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.2F))
                .texOffs(16, 55).addBox(-1.5548F, -1.109F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.2F))
                .texOffs(20, 55).addBox(-0.5F, -1.718F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.2F))
                .texOffs(24, 55).addBox(0.5548F, -1.109F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.25F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.3F, -8.5F, 0.12F, 0.0F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1.5F, -3.0F, 0.2F, 3.0F, 6.0F, 2.0F, new CubeDeformation(-0.072F, -0.1717F, 0.16F))
                .texOffs(0, 22).addBox(-2.5F, -2.0F, 0.2F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0729F, -0.0842F, 0.2F))
                .texOffs(0, 8).addBox(-1.5F, -3.0F, 2.3F, 3.0F, 6.0F, 2.0F, new CubeDeformation(-0.1738F, -0.2537F, 0.16F))
                .texOffs(14, 22).addBox(-2.5F, -2.0F, 2.3F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.114F, -0.0336F, 0.2F))
                .texOffs(28, 55).addBox(2.25F, -0.55F, 0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(32, 55).addBox(2.25F, -0.55F, 2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(36, 55).addBox(-3.25F, -0.55F, 0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F))
                .texOffs(40, 55).addBox(-3.25F, -0.55F, 2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, 4.2F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(10, 8).addBox(-1.5F, -3.0F, 0.2F, 3.0F, 6.0F, 2.0F, new CubeDeformation(-0.1294F, -0.2025F, 0.16F))
                .texOffs(28, 27).addBox(-2.5F, -2.0F, 0.2F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0503F, -0.0817F, 0.2F))
                .texOffs(30, 8).addBox(-1.5F, -2.5F, 2.3F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.1769F, 0.2061F, 0.16F))
                .texOffs(42, 27).addBox(-2.5F, -2.0F, 2.3F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0056F, -0.1458F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 4.2F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(40, 8).addBox(-1.5F, -2.5F, 0.2F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.2349F, 0.0942F, 0.16F))
                .texOffs(0, 28).addBox(-2.5F, -2.0F, 0.2F, 5.0F, 4.0F, 2.0F, new CubeDeformation(-0.098F, -0.1841F, 0.2F))
                .texOffs(50, 8).addBox(-1.5F, -2.5F, 2.3F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.3027F, -0.0367F, 0.16F))
                .texOffs(0, 34).addBox(-2.5F, -1.5F, 2.3F, 5.0F, 3.0F, 2.0F, new CubeDeformation(-0.2192F, 0.2243F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 4.2F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(20, 15).addBox(-1.0F, -2.5F, 0.2F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.1339F, -0.1854F, 0.16F))
                .texOffs(14, 34).addBox(-2.0F, -1.5F, 0.2F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0963F, 0.1202F, 0.2F))
                .texOffs(56, 15).addBox(-1.0F, -2.0F, 2.3F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0412F, 0.149F, 0.16F))
                .texOffs(42, 38).addBox(-2.0F, -1.5F, 2.3F, 4.0F, 3.0F, 2.0F, new CubeDeformation(-0.1408F, 0.0043F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 4.2F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(56, 21).addBox(-1.0F, -2.0F, 0.2F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.0916F, -0.0328F, 0.16F))
                .texOffs(54, 38).addBox(-1.5F, -1.5F, 0.2F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.1222F, -0.123F, 0.2F))
                .texOffs(56, 27).addBox(-1.0F, -2.0F, 2.3F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2229F, -0.2303F, 0.16F))
                .texOffs(24, 39).addBox(-1.5F, -1.0F, 2.3F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.1123F, 0.2388F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 4.2F));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(0, 39).addBox(-0.5F, -1.5F, 0.2F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.1484F, 0.057F, 0.16F))
                .texOffs(34, 39).addBox(-1.0F, -1.0F, 0.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.1579F, 0.0899F, 0.2F))
                .texOffs(6, 39).addBox(-0.5F, -1.5F, 2.3F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0236F, -0.1702F, 0.16F))
                .texOffs(24, 43).addBox(-1.0F, -1.0F, 2.3F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.065F, -0.0692F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 4.2F));
        PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(44, 43).addBox(-0.5F, -1.0F, 0.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0962F, 0.0882F, 0.16F))
                .texOffs(50, 43).addBox(-0.5F, -1.0F, 0.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.2211F, -0.2383F, 0.2F))
                .texOffs(56, 43).addBox(-0.5F, -1.0F, 2.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2099F, -0.1673F, 0.01F))
                .texOffs(18, 48).addBox(-0.5F, -0.5F, 2.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.018F, 0.0829F, 0.05F)),
                PartPose.offset(0.0F, 0.0F, 4.2F));
        tail6.addOrReplaceChild("fluke", CubeListBuilder.create()
                .texOffs(38, 33).addBox(-0.5F, -2.6F, 0.1F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.1F))
                .texOffs(20, 39).addBox(-0.5F, -2.1F, 1.3F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.1F))
                .texOffs(28, 47).addBox(-0.5F, -1.6F, 2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.1F)),
                PartPose.offset(0.0F, 0.0F, 3.8F));
        tail5.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(0, 51).addBox(-0.5F, -0.6F, 0.125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.125F))
                .texOffs(32, 50).addBox(-0.5F, -1.1416F, 1.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.125F))
                .texOffs(36, 50).addBox(-0.5F, -0.9416F, 2.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.125F))
                .texOffs(40, 50).addBox(-0.5F, -1.0971F, 3.875F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.125F)),
                PartPose.offset(0.0F, 1.3298F, 2.4F));
        tail4.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(56, 50).addBox(-0.5F, -1.1F, 0.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.125F))
                .texOffs(12, 44).addBox(-0.5F, -2.0025F, 1.375F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.125F))
                .texOffs(12, 39).addBox(-0.5F, -2.6899F, 2.625F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.125F))
                .texOffs(16, 39).addBox(-0.5F, -2.6899F, 3.875F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.125F))
                .texOffs(16, 44).addBox(-0.5F, -1.7626F, 5.125F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.125F))
                .texOffs(20, 44).addBox(-0.5F, -1.5626F, 6.335F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.085F))
                .texOffs(24, 47).addBox(-0.5F, -1.121F, 7.625F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.125F))
                .texOffs(60, 50).addBox(-0.5F, -0.2656F, 8.875F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.125F)),
                PartPose.offset(0.0F, -1.9672F, 1.2F));
        tail2.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(44, 50).addBox(-0.5F, -1.0F, 0.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.125F))
                .texOffs(48, 50).addBox(-0.5F, -1.2692F, 1.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.125F))
                .texOffs(0, 44).addBox(-0.5F, -2.0692F, 2.625F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.125F))
                .texOffs(4, 44).addBox(-0.5F, -2.0205F, 3.875F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.125F))
                .texOffs(8, 44).addBox(-0.5F, -1.6549F, 5.125F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.125F))
                .texOffs(52, 50).addBox(-0.5F, -0.7549F, 6.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.125F)),
                PartPose.offset(0.0F, -2.5942F, 1.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

}
