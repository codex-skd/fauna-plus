/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelReindeerHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelReindeerHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-3.0F, -3.5F, -4.8F, 6.0F, 9.0F, 7.0F, new CubeDeformation(-0.1F, -0.5F, -2.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-3.0F, -7.687F, -3.5F, 6.0F, 9.0F, 7.0F, new CubeDeformation(-0.2F, -1.687F, 0.2F))
                .texOffs(26, 0).addBox(-2.0F, -7.3245F, -4.5F, 4.0F, 8.0F, 9.0F, new CubeDeformation(0.0F, -1.7245F, 0.0F))
                .texOffs(46, 30).addBox(-2.0F, -5.8F, -5.5F, 4.0F, 7.0F, 2.0F, new CubeDeformation(-0.04F, -1.4F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 0.87F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(28, 17).addBox(-2.5F, -4.3F, -3.0F, 5.0F, 5.0F, 6.0F, new CubeDeformation(-0.2F, 0.1F, -0.2F))
                .texOffs(0, 54).addBox(-1.5F, -3.0F, -3.8F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.1F, 0.0F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -5.4F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(28, 28).addBox(-2.0F, -3.6F, -3.8F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.2F, -0.2F, 0.0F))
                .texOffs(104, 43).addBox(-2.0F, -2.8F, -6.4F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.2F, -0.1F, 0.0F))
                .texOffs(42, 53).addBox(-1.5F, -2.12F, -9.2F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.2F, 0.18F, 0.0F))
                .texOffs(64, 59).addBox(-1.5F, -2.3F, -9.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, 0.0F))
                .texOffs(72, 59).addBox(1.75F, -2.05F, -2.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.15F, 0.2F))
                .texOffs(64, 61).addBox(-2.75F, -2.05F, -2.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.15F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -3.6F, -0.4F, -0.37F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(26, 38).addBox(-1.0F, -0.25F, -6.9F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.2F, 0.15F, -0.1F)),
                PartPose.offset(0.0F, 1.0F, -2.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(68, 61).addBox(0.01F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F, 0.1F, -0.14F))
                .texOffs(52, 59).addBox(0.7F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F, 0.0F, -0.1F))
                .texOffs(72, 61).addBox(2.475F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.075F, 0.06F, -0.1F))
                .texOffs(104, 61).addBox(1.2F, -0.5F, -0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.248F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(1.9F, -2.8F, 0.6F, 0.0F, -0.4F, -0.35F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(108, 61).addBox(-1.01F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F, 0.1F, -0.14F))
                .texOffs(58, 59).addBox(-2.7F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F, 0.0F, -0.1F))
                .texOffs(112, 61).addBox(-3.475F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.075F, 0.06F, -0.1F))
                .texOffs(116, 61).addBox(-2.2F, -0.5F, -0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.248F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(-1.9F, -2.8F, 0.6F, 0.0F, 0.4F, 0.35F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(82, 58).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.2F)),
                PartPose.offset(2.0F, -1.55F, -2.3F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(88, 58).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.2F)),
                PartPose.offset(-2.0F, -1.55F, -2.3F));
        PartDefinition lAntler = head.addOrReplaceChild("lAntler", CubeListBuilder.create(),
                PartPose.offset(1.3F, -3.2F, -0.8F));
        lAntler.addOrReplaceChild("lAntlerRod0", CubeListBuilder.create()
                .texOffs(76, 46).addBox(-1.0F, -4.7548F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F, -0.2452F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7933F, 0.0F, 0.4939F));
        lAntler.addOrReplaceChild("lAntlerRod1", CubeListBuilder.create()
                .texOffs(38, 46).addBox(-0.5F, -5.8277F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.2F, -0.1723F, 0.2F)),
                PartPose.offsetAndRotation(1.4F, -2.6F, 3.0F, -0.5069F, 0.0F, 0.3488F));
        lAntler.addOrReplaceChild("lAntlerRod2", CubeListBuilder.create()
                .texOffs(118, 50).addBox(-0.5F, -4.8636F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F, -0.1364F, 0.1F)),
                PartPose.offsetAndRotation(3.0F, -7.0F, 5.6F, 0.1359F, 0.0F, 0.4229F));
        lAntler.addOrReplaceChild("lAntlerRod3", CubeListBuilder.create()
                .texOffs(122, 50).addBox(-0.5F, -4.8883F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.05F, -0.1117F, 0.05F)),
                PartPose.offsetAndRotation(4.8F, -11.0F, 5.0F, 0.6757F, 0.0F, 0.2311F));
        lAntler.addOrReplaceChild("lAntlerRod4", CubeListBuilder.create()
                .texOffs(104, 56).addBox(-0.5F, -3.8617F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, -0.1383F, -0.05F)),
                PartPose.offsetAndRotation(3.0F, -7.0F, 5.6F, -1.0681F, 0.0F, 0.245F));
        lAntler.addOrReplaceChild("lAntlerRod5", CubeListBuilder.create()
                .texOffs(108, 56).addBox(-0.5F, -3.8617F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, -0.1383F, -0.05F)),
                PartPose.offsetAndRotation(4.8F, -11.0F, 5.0F, -1.0681F, 0.0F, 0.245F));
        lAntler.addOrReplaceChild("lAntlerRod6", CubeListBuilder.create()
                .texOffs(54, 53).addBox(-0.5F, -4.7994F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, -0.2006F, -0.05F)),
                PartPose.offsetAndRotation(4.8F, -11.0F, 5.0F, -0.0932F, 0.0F, 0.6528F));
        lAntler.addOrReplaceChild("lAntlerRod7", CubeListBuilder.create()
                .texOffs(4, 59).addBox(-0.5F, -3.1129F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.1129F, -0.05F)),
                PartPose.offsetAndRotation(5.6F, -14.4F, 2.2F, -0.4226F, 0.0F, -0.2268F));
        lAntler.addOrReplaceChild("lAntlerRod8", CubeListBuilder.create()
                .texOffs(112, 56).addBox(-0.5F, -4.1147F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, 0.1147F, -0.05F)),
                PartPose.offsetAndRotation(5.6F, -14.4F, 2.2F, 0.9517F, 0.0F, 0.2663F));
        lAntler.addOrReplaceChild("lAntlerRod9", CubeListBuilder.create()
                .texOffs(58, 53).addBox(-0.5F, -4.8249F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, -0.1751F, -0.05F)),
                PartPose.offsetAndRotation(5.6F, -14.4F, 2.2F, 1.1671F, 0.0F, -1.212F));
        lAntler.addOrReplaceChild("lAntlerRod10", CubeListBuilder.create()
                .texOffs(124, 35).addBox(-0.5F, -7.0797F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F, 0.0797F, 0.0F)),
                PartPose.offsetAndRotation(0.7F, -1.4F, 1.6F, 1.0076F, 0.0F, 0.6107F));
        lAntler.addOrReplaceChild("lAntlerRod11", CubeListBuilder.create()
                .texOffs(100, 58).addBox(-0.5F, -3.0677F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.0677F, -0.05F)),
                PartPose.offsetAndRotation(2.8F, -4.4F, -4.2F, 0.286F, 0.0F, 0.2985F));
        lAntler.addOrReplaceChild("lAntlerRod12", CubeListBuilder.create()
                .texOffs(0, 59).addBox(-0.5F, -3.0783F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.0783F, -0.05F)),
                PartPose.offsetAndRotation(2.8F, -4.4F, -4.2F, 1.3714F, 0.0F, -0.7854F));
        lAntler.addOrReplaceChild("lAntlerRod13", CubeListBuilder.create()
                .texOffs(8, 54).addBox(-0.5F, -4.2188F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, 0.2188F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 1.0553F, 0.0F, -0.1974F));
        lAntler.addOrReplaceChild("shovel", CubeListBuilder.create()
                .texOffs(92, 46).addBox(-0.5F, -2.5F, -2.8F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F, -0.1F, 0.2F))
                .texOffs(120, 61).addBox(-0.5F, -3.0F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F, 0.0F, 0.2F))
                .texOffs(124, 61).addBox(-0.5F, -0.6F, -3.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F, 0.0F, 0.2F)),
                PartPose.offsetAndRotation(-0.4F, -2.4F, -3.6F, 0.1F, 0.0F, 0.0F));
        PartDefinition rAntler = head.addOrReplaceChild("rAntler", CubeListBuilder.create(),
                PartPose.offset(-1.3F, -3.2F, -0.8F));
        rAntler.addOrReplaceChild("rAntlerRod0", CubeListBuilder.create()
                .texOffs(84, 46).addBox(-1.0F, -4.7548F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.25F, -0.2452F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7933F, 0.0F, -0.4939F));
        rAntler.addOrReplaceChild("rAntlerRod1", CubeListBuilder.create()
                .texOffs(100, 46).addBox(-0.5F, -5.8277F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.2F, -0.1723F, 0.2F)),
                PartPose.offsetAndRotation(-1.4F, -2.6F, 3.0F, -0.5069F, 0.0F, -0.3488F));
        rAntler.addOrReplaceChild("rAntlerRod2", CubeListBuilder.create()
                .texOffs(62, 53).addBox(-0.5F, -4.8636F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.1F, -0.1364F, 0.1F)),
                PartPose.offsetAndRotation(-3.0F, -7.0F, 5.6F, 0.1359F, 0.0F, -0.4229F));
        rAntler.addOrReplaceChild("rAntlerRod3", CubeListBuilder.create()
                .texOffs(66, 53).addBox(-0.5F, -4.8883F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.05F, -0.1117F, 0.05F)),
                PartPose.offsetAndRotation(-4.8F, -11.0F, 5.0F, 0.6757F, 0.0F, -0.2311F));
        rAntler.addOrReplaceChild("rAntlerRod4", CubeListBuilder.create()
                .texOffs(120, 56).addBox(-0.5F, -3.8617F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, -0.1383F, -0.05F)),
                PartPose.offsetAndRotation(-3.0F, -7.0F, 5.6F, -1.0681F, 0.0F, -0.245F));
        rAntler.addOrReplaceChild("rAntlerRod5", CubeListBuilder.create()
                .texOffs(124, 56).addBox(-0.5F, -3.8617F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, -0.1383F, -0.05F)),
                PartPose.offsetAndRotation(-4.8F, -11.0F, 5.0F, -1.0681F, 0.0F, -0.245F));
        rAntler.addOrReplaceChild("rAntlerRod6", CubeListBuilder.create()
                .texOffs(70, 53).addBox(-0.5F, -4.7994F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, -0.2006F, -0.05F)),
                PartPose.offsetAndRotation(-4.8F, -11.0F, 5.0F, -0.0932F, 0.0F, -0.6528F));
        rAntler.addOrReplaceChild("rAntlerRod7", CubeListBuilder.create()
                .texOffs(16, 59).addBox(-0.5F, -3.1129F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.1129F, -0.05F)),
                PartPose.offsetAndRotation(-5.6F, -14.4F, 2.2F, -0.4226F, 0.0F, 0.2268F));
        rAntler.addOrReplaceChild("rAntlerRod8", CubeListBuilder.create()
                .texOffs(78, 58).addBox(-0.5F, -4.1147F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, 0.1147F, -0.05F)),
                PartPose.offsetAndRotation(-5.6F, -14.4F, 2.2F, 0.9517F, 0.0F, -0.2663F));
        rAntler.addOrReplaceChild("rAntlerRod9", CubeListBuilder.create()
                .texOffs(74, 53).addBox(-0.5F, -4.8249F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, -0.1751F, -0.05F)),
                PartPose.offsetAndRotation(-5.6F, -14.4F, 2.2F, 1.1671F, 0.0F, 1.212F));
        rAntler.addOrReplaceChild("rAntlerRod10", CubeListBuilder.create()
                .texOffs(100, 38).addBox(-0.5F, -7.0797F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F, 0.0797F, 0.0F)),
                PartPose.offsetAndRotation(-0.7F, -1.4F, 1.6F, 1.0076F, 0.0F, -0.6107F));
        rAntler.addOrReplaceChild("rAntlerRod11", CubeListBuilder.create()
                .texOffs(8, 59).addBox(-0.5F, -3.0677F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.0677F, -0.05F)),
                PartPose.offsetAndRotation(-2.8F, -4.4F, -4.2F, 0.286F, 0.0F, -0.2985F));
        rAntler.addOrReplaceChild("rAntlerRod12", CubeListBuilder.create()
                .texOffs(12, 59).addBox(-0.5F, -3.0783F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.0783F, -0.05F)),
                PartPose.offsetAndRotation(-2.8F, -4.4F, -4.2F, 1.3714F, 0.0F, 0.7854F));
        rAntler.addOrReplaceChild("rAntlerRod13", CubeListBuilder.create()
                .texOffs(116, 56).addBox(-0.5F, -3.9638F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, -0.0362F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, 1.0803F, 0.0F, -0.3588F));
        return LayerDefinition.create(mesh, 128, 64);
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
        return 5.4F;
    }

    @Override
    public float wallOffsetY() {
        return -5.4F;
    }
}
