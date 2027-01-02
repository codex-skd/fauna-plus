/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelMooseHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelMooseHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(94, 16).addBox(-3.0F, -3.8F, -5.3F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.2F, -0.2F, -2.7F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(94, 16).addBox(-3.0F, -7.0368F, -4.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F, -1.6368F, -0.2F))
                .texOffs(58, 18).addBox(-2.0F, -6.71F, -4.5F, 4.0F, 7.0F, 9.0F, new CubeDeformation(0.2F, -1.71F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 0.82F, 0.0F, 0.0F));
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
                PartPose.offsetAndRotation(0.0F, -3.4F, -0.4F, -0.2F, 0.0F, 0.0F));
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
        return LayerDefinition.create(mesh, 128, 128);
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
        return 5.3F;
    }

    @Override
    public float wallOffsetY() {
        return -5.3F;
    }
}
