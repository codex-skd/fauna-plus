/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityMoose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelMoose<T extends LivingEntity> extends ModelHoofedBase<T> {

    private static final Gait MOOSE = new Gait(Kind.MOOSE, 0.58F, 1.4F, 0.58F, 0.6F, 0.35F, 0F, 1.2F, 1.2F, 0.62F, -0.62F, 0.3F, 0.7F, 0.5F, false);

    public ModelMoose(ModelPart root) {
        super(root, MOOSE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition animal = root.addOrReplaceChild("animal", CubeListBuilder.create(),
                PartPose.ZERO);
        PartDefinition body = animal.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(46, 34).addBox(-4.0F, -3.2F, -11.0F, 8.0F, 7.0F, 4.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(0, 21).addBox(-2.5F, -4.7F, -11.0F, 5.0F, 10.0F, 4.0F, new CubeDeformation(0.2F, 0.1F, -0.04F))
                .texOffs(58, 0).addBox(-5.0F, -5.3F, -8.0F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.0F, 0.2F, 0.0F))
                .texOffs(0, 0).addBox(-3.5F, -6.8F, -8.0F, 7.0F, 13.0F, 8.0F, new CubeDeformation(0.0F, 0.2F, -0.04F))
                .texOffs(44, 64).addBox(-3.0F, -7.6F, -7.2F, 6.0F, 1.0F, 6.0F, new CubeDeformation(-0.04F, 0.2F, 0.2F))
                .texOffs(0, 72).addBox(-2.0F, -8.5F, -6.2F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F, 0.1F, 0.2F)),
                PartPose.offset(0.0F, 5.0F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-4.5F, -3.8F, -0.4F, 9.0F, 8.0F, 8.0F, new CubeDeformation(0.2F, -0.1F, 0.0F))
                .texOffs(30, 0).addBox(-3.0F, -5.3F, -0.4F, 6.0F, 11.0F, 8.0F, new CubeDeformation(0.2F, -0.1F, -0.04F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(18, 34).addBox(-4.5F, -3.3F, -0.4F, 9.0F, 7.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, 0.2F))
                .texOffs(30, 19).addBox(-3.0F, -4.8F, -0.4F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, 0.16F))
                .texOffs(52, 71).addBox(-3.5F, -1.9F, 4.5F, 7.0F, 4.0F, 2.0F, new CubeDeformation(-0.1F, -0.2F, -0.14F))
                .texOffs(26, 55).addBox(-2.0F, -3.4F, 4.5F, 4.0F, 7.0F, 2.0F, new CubeDeformation(-0.1F, -0.2F, -0.1F)),
                PartPose.offset(0.0F, 0.0F, 7.6F));
        rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(88, 77).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 6.2F, 0.2F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(94, 16).addBox(-3.0F, -5.4F, -4.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F, 0.0F, -0.2F))
                .texOffs(58, 18).addBox(-2.0F, -5.0F, -4.5F, 4.0F, 7.0F, 9.0F, new CubeDeformation(0.2F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -2.0F, -9.4F, 1.12F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(46, 45).addBox(-2.5F, -4.2F, -3.0F, 5.0F, 5.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -4.8F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(90, 45).addBox(-2.5F, -3.1F, -3.8F, 5.0F, 5.0F, 5.0F, new CubeDeformation(-0.04F, 0.1F, 0.2F))
                .texOffs(110, 54).addBox(-2.0F, -2.82F, -7.5F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F, -0.22F, -0.1F))
                .texOffs(110, 45).addBox(-2.5F, -3.0F, -11.2F, 5.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F, -0.1F, 0.2F))
                .texOffs(24, 77).addBox(-2.0F, -2.3F, -12.2F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, 0.0F))
                .texOffs(12, 82).addBox(-1.5F, -2.3F, -12.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, 0.0F))
                .texOffs(44, 82).addBox(2.05F, -1.65F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.15F, 0.2F))
                .texOffs(48, 82).addBox(-3.05F, -1.65F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.15F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -3.4F, -0.4F, -0.58F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(68, 45).addBox(-1.5F, -0.6F, -8.0F, 3.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, -0.2F, 0.0F)),
                PartPose.offset(0.0F, 1.8F, -2.0F));
        head.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(102, 71).addBox(-1.0F, -0.2F, -1.4F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.2F, -0.2F, 0.2F))
                .texOffs(120, 71).addBox(-1.0F, 2.2F, -0.9F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F))
                .texOffs(124, 81).addBox(-0.5F, 4.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 2.2F, -2.4F, -0.3F, 0.0F, 0.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(20, 82).addBox(-0.25F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.22F, -0.14F))
                .texOffs(0, 82).addBox(1.5F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.25F, 0.2F, -0.1F))
                .texOffs(52, 82).addBox(3.875F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.125F, 0.172F, -0.1F))
                .texOffs(26, 82).addBox(1.5F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.172F, -0.4F)),
                PartPose.offsetAndRotation(2.2F, -2.8F, 0.0F, 0.0F, -0.5F, -0.75F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(32, 82).addBox(-1.75F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.22F, -0.14F))
                .texOffs(6, 82).addBox(-3.5F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.25F, 0.2F, -0.1F))
                .texOffs(56, 82).addBox(-4.875F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.125F, 0.172F, -0.1F))
                .texOffs(38, 82).addBox(-3.5F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.172F, -0.4F)),
                PartPose.offsetAndRotation(-2.2F, -2.8F, 0.0F, 0.0F, 0.5F, 0.75F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(76, 77).addBox(-0.52F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.37F, -0.25F, -0.2F)),
                PartPose.offset(2.3F, -1.15F, -2.5F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(82, 77).addBox(-0.48F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.37F, -0.25F, -0.2F)),
                PartPose.offset(-2.3F, -1.15F, -2.5F));
        PartDefinition lAntler = head.addOrReplaceChild("lAntler", CubeListBuilder.create(),
                PartPose.offset(1.8F, -2.6F, -1.4F));
        lAntler.addOrReplaceChild("lAntlerRod0", CubeListBuilder.create()
                .texOffs(120, 76).addBox(-1.0F, -3.183F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.183F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0653F, 0.0F, 1.3734F));
        lAntler.addOrReplaceChild("lAntlerRod1", CubeListBuilder.create()
                .texOffs(34, 77).addBox(-1.0F, -3.0065F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, 0.0065F, -0.2F)),
                PartPose.offsetAndRotation(3.0F, -0.6F, -0.2F, -0.148F, 0.0F, 1.1071F));
        PartDefinition lPalm = lAntler.addOrReplaceChild("lPalm", CubeListBuilder.create()
                .texOffs(70, 71).addBox(0.0F, -0.5F, -2.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, 0.05F, 0.0F))
                .texOffs(16, 46).addBox(2.0F, -0.5F, -2.8F, 5.0F, 1.0F, 8.0F)
                .texOffs(88, 55).addBox(6.4F, -0.5F, -2.0F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F, -0.05F, -0.2F)),
                PartPose.offsetAndRotation(5.0F, -1.7F, 0.2F, 0.12F, -0.12F, -0.78F));
        lPalm.addOrReplaceChild("lPalmRod0", CubeListBuilder.create()
                .texOffs(94, 77).addBox(-0.5F, -3.1671F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.1671F, 0.0F)),
                PartPose.offsetAndRotation(7.8F, 0.0F, -1.4F, 0.2896F, 0.0F, 1.2194F));
        lPalm.addOrReplaceChild("lPalmRod1", CubeListBuilder.create()
                .texOffs(68, 77).addBox(-0.5F, -3.7946F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.2054F, 0.0F)),
                PartPose.offsetAndRotation(8.0F, 0.0F, 0.8F, 0.0937F, 0.0F, 1.2579F));
        lPalm.addOrReplaceChild("lPalmRod2", CubeListBuilder.create()
                .texOffs(98, 77).addBox(-0.5F, -3.1038F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.1038F, 0.0F)),
                PartPose.offsetAndRotation(8.0F, 0.0F, 3.0F, -0.0874F, 0.0F, 1.2194F));
        lPalm.addOrReplaceChild("lPalmRod3", CubeListBuilder.create()
                .texOffs(102, 77).addBox(-0.5F, -3.0617F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0617F, 0.0F)),
                PartPose.offsetAndRotation(6.8F, 0.0F, 5.0F, -0.2723F, 0.0F, 1.1965F));
        lPalm.addOrReplaceChild("lPalmSpike4", CubeListBuilder.create()
                .texOffs(106, 77).addBox(-0.5F, -2.8601F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, -0.1399F, -0.15F)),
                PartPose.offsetAndRotation(2.4F, 0.0F, -1.4F, 0.2985F, 0.0F, 1.5708F));
        lPalm.addOrReplaceChild("lPalmSpike5", CubeListBuilder.create()
                .texOffs(110, 77).addBox(-0.5F, -3.1008F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.1008F, -0.15F)),
                PartPose.offsetAndRotation(2.4F, 0.0F, 0.5F, -0.0312F, 0.0F, 1.5708F));
        lPalm.addOrReplaceChild("lPalmSpike6", CubeListBuilder.create()
                .texOffs(114, 77).addBox(-0.5F, -2.8928F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, -0.1072F, -0.15F)),
                PartPose.offsetAndRotation(2.4F, 0.0F, 2.2F, -0.3672F, 0.0F, 1.5708F));
        lAntler.addOrReplaceChild("lAntlerRod3", CubeListBuilder.create()
                .texOffs(44, 71).addBox(-0.5F, -5.9136F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F, -0.0864F, 0.05F)),
                PartPose.offsetAndRotation(2.2F, -0.8F, -0.4F, 1.225F, 0.0F, 0.2812F));
        lAntler.addOrReplaceChild("lAntlerRod4", CubeListBuilder.create()
                .texOffs(112, 71).addBox(-0.5F, -5.0174F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.05F, 0.0174F, 0.05F)),
                PartPose.offsetAndRotation(3.4F, -0.8F, -0.4F, 1.0909F, 0.0F, 0.6032F));
        PartDefinition rAntler = head.addOrReplaceChild("rAntler", CubeListBuilder.create(),
                PartPose.offset(-1.8F, -2.6F, -1.4F));
        rAntler.addOrReplaceChild("rAntlerRod0", CubeListBuilder.create()
                .texOffs(52, 77).addBox(-1.0F, -3.183F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F, 0.183F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0653F, 0.0F, -1.3734F));
        rAntler.addOrReplaceChild("rAntlerRod1", CubeListBuilder.create()
                .texOffs(60, 77).addBox(-1.0F, -3.0065F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, 0.0065F, -0.2F)),
                PartPose.offsetAndRotation(-3.0F, -0.6F, -0.2F, -0.148F, 0.0F, -1.1071F));
        PartDefinition rPalm = rAntler.addOrReplaceChild("rPalm", CubeListBuilder.create()
                .texOffs(86, 71).addBox(-3.0F, -0.5F, -2.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, 0.05F, 0.0F))
                .texOffs(0, 55).addBox(-7.0F, -0.5F, -2.8F, 5.0F, 1.0F, 8.0F)
                .texOffs(38, 56).addBox(-8.4F, -0.5F, -2.0F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F, -0.05F, -0.2F)),
                PartPose.offsetAndRotation(-5.0F, -1.7F, 0.2F, 0.12F, 0.12F, 0.78F));
        rPalm.addOrReplaceChild("rPalmRod0", CubeListBuilder.create()
                .texOffs(42, 78).addBox(-0.5F, -3.1671F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.1671F, 0.0F)),
                PartPose.offsetAndRotation(-7.8F, 0.0F, -1.4F, 0.2896F, 0.0F, -1.2194F));
        rPalm.addOrReplaceChild("rPalmRod1", CubeListBuilder.create()
                .texOffs(72, 77).addBox(-0.5F, -3.7946F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, -0.2054F, 0.0F)),
                PartPose.offsetAndRotation(-8.0F, 0.0F, 0.8F, 0.0937F, 0.0F, -1.2579F));
        rPalm.addOrReplaceChild("rPalmRod2", CubeListBuilder.create()
                .texOffs(46, 78).addBox(-0.5F, -3.1038F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.1038F, 0.0F)),
                PartPose.offsetAndRotation(-8.0F, 0.0F, 3.0F, -0.0874F, 0.0F, -1.2194F));
        rPalm.addOrReplaceChild("rPalmRod3", CubeListBuilder.create()
                .texOffs(76, 81).addBox(-0.5F, -3.0617F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, 0.0617F, 0.0F)),
                PartPose.offsetAndRotation(-6.8F, 0.0F, 5.0F, -0.2723F, 0.0F, -1.1965F));
        rPalm.addOrReplaceChild("rPalmSpike4", CubeListBuilder.create()
                .texOffs(80, 81).addBox(-0.5F, -2.8601F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, -0.1399F, -0.15F)),
                PartPose.offsetAndRotation(-2.4F, 0.0F, -1.4F, 0.2985F, 0.0F, -1.5708F));
        rPalm.addOrReplaceChild("rPalmSpike5", CubeListBuilder.create()
                .texOffs(84, 81).addBox(-0.5F, -3.1008F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.1008F, -0.15F)),
                PartPose.offsetAndRotation(-2.4F, 0.0F, 0.5F, -0.0312F, 0.0F, -1.5708F));
        rPalm.addOrReplaceChild("rPalmSpike6", CubeListBuilder.create()
                .texOffs(88, 81).addBox(-0.5F, -2.8928F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, -0.1072F, -0.15F)),
                PartPose.offsetAndRotation(-2.4F, 0.0F, 2.2F, -0.3672F, 0.0F, -1.5708F));
        rAntler.addOrReplaceChild("rAntlerRod3", CubeListBuilder.create()
                .texOffs(48, 71).addBox(-0.5F, -5.9136F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.05F, -0.0864F, 0.05F)),
                PartPose.offsetAndRotation(-2.2F, -0.8F, -0.4F, 1.225F, 0.0F, -0.2812F));
        rAntler.addOrReplaceChild("rAntlerRod4", CubeListBuilder.create()
                .texOffs(116, 71).addBox(-0.5F, -5.0174F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.05F, 0.0174F, 0.05F)),
                PartPose.offsetAndRotation(-3.4F, -0.8F, -0.4F, 1.0909F, 0.0F, -0.6032F));
        PartDefinition lArm = animal.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(0, 35).addBox(-1.5F, -4.2586F, -2.392F, 3.0F, 5.0F, 5.0F, new CubeDeformation(0.012F, -0.1207F, -0.016F))
                .texOffs(0, 64).addBox(-1.5F, -0.3448F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.15F, 0.069F, -0.056F))
                .texOffs(68, 64).addBox(-1.0F, 3.1724F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.134F, 0.069F, -0.042F)),
                PartPose.offsetAndRotation(3.4F, 9.3362F, -6.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(120, 63).addBox(-1.0F, -0.2966F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.082F, 0.1034F, 0.026F)),
                PartPose.offsetAndRotation(0.0F, 6.6207F, 0.0F, -0.16F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(100, 81).addBox(-1.0F, -0.15F, -1.27F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.08F, 0.05F, 0.242F))
                .texOffs(28, 72).addBox(-1.5F, 0.65F, -2.0346F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.1932F, -0.15F, 0.2226F)),
                PartPose.offsetAndRotation(0.0F, 5.5862F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition lThigh = animal.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(84, 32).addBox(-1.5F, -3.6043F, -2.784F, 3.0F, 7.0F, 6.0F, new CubeDeformation(0.228F, -0.0583F, 0.024F))
                .texOffs(88, 63).addBox(-1.5F, 3.089F, -2.554F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.042F, 0.1687F, -0.178F)),
                PartPose.offsetAndRotation(3.2F, 6.1737F, 9.4F, -0.12F, 0.0F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(68, 55).addBox(-1.0F, -0.6798F, -1.554F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.242F, -0.0798F, 0.066F)),
                PartPose.offsetAndRotation(0.0F, 5.6319F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(56, 56).addBox(-1.0F, -0.4712F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.082F, 0.1288F, 0.026F)),
                PartPose.offsetAndRotation(0.0F, 5.0061F, 0.2F, -0.56F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(92, 81).addBox(-1.0F, -0.15F, -1.27F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.08F, 0.05F, 0.242F))
                .texOffs(16, 72).addBox(-1.5F, 0.65F, -2.0346F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.1932F, -0.15F, 0.2226F)),
                PartPose.offsetAndRotation(0.0F, 5.4233F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rArm = animal.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(0, 45).addBox(-1.5F, -4.2586F, -2.392F, 3.0F, 5.0F, 5.0F, new CubeDeformation(0.012F, -0.1207F, -0.016F))
                .texOffs(14, 64).addBox(-1.5F, -0.3448F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.15F, 0.069F, -0.056F))
                .texOffs(78, 64).addBox(-1.0F, 3.1724F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.134F, 0.069F, -0.042F)),
                PartPose.offsetAndRotation(-3.4F, 9.3362F, -6.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(36, 64).addBox(-1.0F, -0.2966F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.082F, 0.1034F, 0.026F)),
                PartPose.offsetAndRotation(0.0F, 6.6207F, 0.0F, -0.16F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(116, 81).addBox(-1.0F, -0.15F, -1.27F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.08F, 0.05F, 0.242F))
                .texOffs(12, 77).addBox(-1.5F, 0.65F, -2.0346F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.1932F, -0.15F, 0.2226F)),
                PartPose.offsetAndRotation(0.0F, 5.5862F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rThigh = animal.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(102, 32).addBox(-1.5F, -3.6043F, -2.784F, 3.0F, 7.0F, 6.0F, new CubeDeformation(0.228F, -0.0583F, 0.024F))
                .texOffs(104, 63).addBox(-1.5F, 3.089F, -2.554F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.042F, 0.1687F, -0.178F)),
                PartPose.offsetAndRotation(-3.2F, 6.1737F, 9.4F, -0.12F, 0.0F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(78, 55).addBox(-1.0F, -0.6798F, -1.554F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.242F, -0.0798F, 0.066F)),
                PartPose.offsetAndRotation(0.0F, 5.6319F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(28, 64).addBox(-1.0F, -0.4712F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.082F, 0.1288F, 0.026F)),
                PartPose.offsetAndRotation(0.0F, 5.0061F, 0.2F, -0.56F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(108, 81).addBox(-1.0F, -0.15F, -1.27F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.08F, 0.05F, 0.242F))
                .texOffs(0, 77).addBox(-1.5F, 0.65F, -2.0346F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.1932F, -0.15F, 0.2226F)),
                PartPose.offsetAndRotation(0.0F, 5.4233F, 0.0F, 0.06F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float graze = 0F;
        float charge = 0F;
        float attack = 0F;
        if (entity instanceof EntityMoose moose) {
            graze = grazing(Math.max(0F, moose.getEatTime() - partial));
            charge = moose.getChargeVisuals().getCharge(partial);
            attack = moose.getChargeVisuals().getBlow(partial);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, graze, charge, attack, 0F, 0F, entity.isBaby(), AnimMath.seed(entity));
    }
}
