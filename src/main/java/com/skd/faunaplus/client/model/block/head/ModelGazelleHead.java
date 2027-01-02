/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelGazelleHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelGazelleHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBlackbuckLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.0F, -2.5F, -3.8F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.0F, -0.5F, -1.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.0F, -5.594F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(-0.2F, -0.794F, -0.2F))
                .texOffs(86, 0).addBox(-1.0F, -5.3234F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F, -0.9234F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 0.75F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(50, 21).addBox(-1.5F, -4.2F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -4.2F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-2.0F, -3.0F, -3.2F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F, 0.0F, 0.2F))
                .texOffs(0, 29).addBox(-1.5F, -2.2F, -5.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, 0.1F, -0.2F))
                .texOffs(12, 29).addBox(-1.0F, -1.55F, -8.1F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, 0.15F, -0.1F))
                .texOffs(38, 36).addBox(-1.0F, -1.8F, -8.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.1F))
                .texOffs(68, 33).addBox(1.45F, -1.85F, -3.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F))
                .texOffs(116, 33).addBox(-2.45F, -1.85F, -3.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -3.4F, -0.4F, -0.27F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(74, 21).addBox(-1.0F, -0.4F, -5.9F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, 0.0F, -0.1F)),
                PartPose.offset(0.0F, 0.8F, -1.8F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(56, 36).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.14F))
                .texOffs(122, 33).addBox(1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(60, 36).addBox(3.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.06F, -0.1F))
                .texOffs(44, 36).addBox(1.0F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(1.6F, -2.4F, 0.3F, 0.0F, -0.4F, -0.4F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(64, 36).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.14F))
                .texOffs(12, 34).addBox(-3.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(68, 36).addBox(-4.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.06F, -0.1F))
                .texOffs(50, 36).addBox(-3.0F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(-1.6F, -2.4F, 0.3F, 0.0F, 0.4F, 0.4F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(100, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.15F)),
                PartPose.offset(1.7F, -1.35F, -2.05F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(106, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.15F)),
                PartPose.offset(-1.7F, -1.35F, -2.05F));
        PartDefinition lHorn = head.addOrReplaceChild("lHorn", CubeListBuilder.create(),
                PartPose.offset(1.1F, -3.0F, -0.8F));
        lHorn.addOrReplaceChild("lHornRod0", CubeListBuilder.create()
                .texOffs(18, 34).addBox(-0.5F, -2.0815F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.0815F, 0.2F)),
                PartPose.offsetAndRotation(0.2F, 0.0F, 0.0F, 0.189F, 0.0F, 0.7545F));
        lHorn.addOrReplaceChild("lHornRod1", CubeListBuilder.create()
                .texOffs(22, 34).addBox(-0.46F, -1.8607F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.125F, -0.1393F, 0.165F)),
                PartPose.offsetAndRotation(1.4533F, -1.3333F, -0.35F, 0.2439F, 0.0F, -0.2591F));
        lHorn.addOrReplaceChild("lHornRod2", CubeListBuilder.create()
                .texOffs(26, 34).addBox(-0.5F, -2.084F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.13F, 0.084F, 0.13F)),
                PartPose.offsetAndRotation(1.0999F, -2.6667F, -0.6933F, -0.7428F, 0.0F, -0.2496F));
        lHorn.addOrReplaceChild("lHornRod3", CubeListBuilder.create()
                .texOffs(118, 29).addBox(-0.5F, -2.7599F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.095F, -0.2401F, 0.095F)),
                PartPose.offsetAndRotation(0.7601F, -4.0F, 0.5701F, -0.5944F, 0.0F, 0.7598F));
        lHorn.addOrReplaceChild("lHornRod4", CubeListBuilder.create()
                .texOffs(30, 34).addBox(-0.52F, -2.0783F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.04F, 0.0783F, 0.06F)),
                PartPose.offsetAndRotation(2.0268F, -5.3333F, 1.8132F, 0.197F, 0.0F, 0.749F));
        lHorn.addOrReplaceChild("lHornRod5", CubeListBuilder.create()
                .texOffs(34, 34).addBox(-0.5F, -1.8608F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.025F, -0.1392F, 0.025F)),
                PartPose.offsetAndRotation(3.2665F, -6.6667F, 1.4499F, 0.234F, 0.0F, -0.2684F));
        lHorn.addOrReplaceChild("lHornRod6", CubeListBuilder.create()
                .texOffs(74, 34).addBox(-0.5F, -2.0873F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F, 0.0873F, -0.01F)),
                PartPose.offsetAndRotation(2.8998F, -8.0F, 1.1203F, -0.7492F, 0.0F, -0.2399F));
        lHorn.addOrReplaceChild("lHornRod7", CubeListBuilder.create()
                .texOffs(122, 29).addBox(-0.5F, -2.7599F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.045F, -0.2401F, -0.045F)),
                PartPose.offsetAndRotation(2.5737F, -9.3333F, 2.3969F, -0.587F, 0.0F, 0.7649F));
        lHorn.addOrReplaceChild("lHornRod8", CubeListBuilder.create()
                .texOffs(78, 34).addBox(-0.5F, -2.075F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.08F, 0.075F, -0.08F)),
                PartPose.offsetAndRotation(3.8536F, -10.6667F, 3.6262F, 0.2049F, 0.0F, 0.7434F));
        PartDefinition rHorn = head.addOrReplaceChild("rHorn", CubeListBuilder.create(),
                PartPose.offset(-1.1F, -3.0F, -0.8F));
        rHorn.addOrReplaceChild("rHornRod0", CubeListBuilder.create()
                .texOffs(82, 34).addBox(-0.5F, -2.0815F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.0815F, 0.2F)),
                PartPose.offsetAndRotation(-0.2F, 0.0F, 0.0F, 0.189F, 0.0F, -0.7545F));
        rHorn.addOrReplaceChild("rHornRod1", CubeListBuilder.create()
                .texOffs(86, 34).addBox(-0.54F, -1.8607F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.125F, -0.1393F, 0.165F)),
                PartPose.offsetAndRotation(-1.4533F, -1.3333F, -0.35F, 0.2439F, 0.0F, 0.2591F));
        rHorn.addOrReplaceChild("rHornRod2", CubeListBuilder.create()
                .texOffs(90, 34).addBox(-0.5F, -2.084F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.13F, 0.084F, 0.13F)),
                PartPose.offsetAndRotation(-1.0999F, -2.6667F, -0.6933F, -0.7428F, 0.0F, 0.2496F));
        rHorn.addOrReplaceChild("rHornRod3", CubeListBuilder.create()
                .texOffs(22, 30).addBox(-0.5F, -2.7599F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.095F, -0.2401F, 0.095F)),
                PartPose.offsetAndRotation(-0.7601F, -4.0F, 0.5701F, -0.5944F, 0.0F, -0.7598F));
        rHorn.addOrReplaceChild("rHornRod4", CubeListBuilder.create()
                .texOffs(94, 34).addBox(-0.48F, -2.0783F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.04F, 0.0783F, 0.06F)),
                PartPose.offsetAndRotation(-2.0268F, -5.3333F, 1.8132F, 0.197F, 0.0F, -0.749F));
        rHorn.addOrReplaceChild("rHornRod5", CubeListBuilder.create()
                .texOffs(0, 35).addBox(-0.5F, -1.8608F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.025F, -0.1392F, 0.025F)),
                PartPose.offsetAndRotation(-3.2665F, -6.6667F, 1.4499F, 0.234F, 0.0F, 0.2684F));
        rHorn.addOrReplaceChild("rHornRod6", CubeListBuilder.create()
                .texOffs(4, 35).addBox(-0.5F, -2.0873F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F, 0.0873F, -0.01F)),
                PartPose.offsetAndRotation(-2.8998F, -8.0F, 1.1203F, -0.7492F, 0.0F, 0.2399F));
        rHorn.addOrReplaceChild("rHornRod7", CubeListBuilder.create()
                .texOffs(26, 30).addBox(-0.5F, -2.7599F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.045F, -0.2401F, -0.045F)),
                PartPose.offsetAndRotation(-2.5737F, -9.3333F, 2.3969F, -0.587F, 0.0F, -0.7649F));
        rHorn.addOrReplaceChild("rHornRod8", CubeListBuilder.create()
                .texOffs(8, 35).addBox(-0.5F, -2.075F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.08F, 0.075F, -0.08F)),
                PartPose.offsetAndRotation(-3.8536F, -10.6667F, 3.6262F, 0.2049F, 0.0F, -0.7434F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createChinkaraLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.0F, -2.5F, -3.8F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.0F, -0.5F, -1.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.0F, -5.594F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(-0.2F, -0.794F, -0.2F))
                .texOffs(86, 0).addBox(-1.0F, -5.3234F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F, -0.9234F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 0.75F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(50, 21).addBox(-1.5F, -4.2F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -4.2F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-2.0F, -3.0F, -3.2F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F, 0.0F, 0.2F))
                .texOffs(0, 29).addBox(-1.5F, -2.2F, -5.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, 0.1F, -0.2F))
                .texOffs(12, 29).addBox(-1.0F, -1.55F, -8.1F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, 0.15F, -0.1F))
                .texOffs(34, 34).addBox(-1.0F, -1.8F, -8.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.1F))
                .texOffs(68, 33).addBox(1.45F, -1.85F, -3.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F))
                .texOffs(12, 34).addBox(-2.45F, -1.85F, -3.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -3.4F, -0.4F, -0.27F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(74, 21).addBox(-1.0F, -0.4F, -5.9F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, 0.0F, -0.1F)),
                PartPose.offset(0.0F, 0.8F, -1.8F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(86, 34).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.14F))
                .texOffs(18, 34).addBox(1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(90, 34).addBox(3.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.06F, -0.1F))
                .texOffs(74, 34).addBox(1.0F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(1.6F, -2.4F, 0.3F, 0.0F, -0.4F, -0.4F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(94, 34).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.14F))
                .texOffs(24, 34).addBox(-3.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(0, 35).addBox(-4.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.06F, -0.1F))
                .texOffs(80, 34).addBox(-3.0F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(-1.6F, -2.4F, 0.3F, 0.0F, 0.4F, 0.4F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(100, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.15F)),
                PartPose.offset(1.7F, -1.35F, -2.05F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(106, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.15F)),
                PartPose.offset(-1.7F, -1.35F, -2.05F));
        PartDefinition lHorn = head.addOrReplaceChild("lHorn", CubeListBuilder.create(),
                PartPose.offset(1.1F, -3.0F, -0.8F));
        lHorn.addOrReplaceChild("lHornRod0", CubeListBuilder.create()
                .texOffs(118, 29).addBox(-0.5F, -2.9624F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, -0.0376F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4748F, 0.0F, 0.1722F));
        lHorn.addOrReplaceChild("lHornRod1", CubeListBuilder.create()
                .texOffs(122, 29).addBox(-0.5F, -3.0455F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, 0.0455F, 0.05F)),
                PartPose.offsetAndRotation(0.4F, -2.3F, 1.2F, -0.5674F, 0.0F, 0.2141F));
        lHorn.addOrReplaceChild("lHornRod2", CubeListBuilder.create()
                .texOffs(22, 30).addBox(-0.5F, -2.8747F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.1253F, 0.0F)),
                PartPose.offsetAndRotation(0.9F, -4.6F, 2.7F, -0.4205F, 0.0F, 0.1799F));
        lHorn.addOrReplaceChild("lHornRod3", CubeListBuilder.create()
                .texOffs(124, 33).addBox(-0.5F, -2.0528F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0528F, -0.1F)),
                PartPose.offsetAndRotation(1.3F, -6.8F, 3.7F, -0.0554F, 0.0F, 0.0555F));
        PartDefinition rHorn = head.addOrReplaceChild("rHorn", CubeListBuilder.create(),
                PartPose.offset(-1.1F, -3.0F, -0.8F));
        rHorn.addOrReplaceChild("rHornRod0", CubeListBuilder.create()
                .texOffs(26, 30).addBox(-0.5F, -2.9624F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, -0.0376F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4748F, 0.0F, -0.1722F));
        rHorn.addOrReplaceChild("rHornRod1", CubeListBuilder.create()
                .texOffs(30, 30).addBox(-0.5F, -3.0455F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, 0.0455F, 0.05F)),
                PartPose.offsetAndRotation(-0.4F, -2.3F, 1.2F, -0.5674F, 0.0F, -0.2141F));
        rHorn.addOrReplaceChild("rHornRod2", CubeListBuilder.create()
                .texOffs(40, 33).addBox(-0.5F, -2.8747F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.1253F, 0.0F)),
                PartPose.offsetAndRotation(-0.9F, -4.6F, 2.7F, -0.4205F, 0.0F, -0.1799F));
        rHorn.addOrReplaceChild("rHornRod3", CubeListBuilder.create()
                .texOffs(30, 34).addBox(-0.5F, -2.0528F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0528F, -0.1F)),
                PartPose.offsetAndRotation(-1.3F, -6.8F, 3.7F, -0.0554F, 0.0F, -0.0555F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createErlangerLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-2.0F, -2.5F, -3.8F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.0F, -0.5F, -1.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-2.0F, -5.594F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(-0.2F, -0.794F, -0.2F))
                .texOffs(88, 0).addBox(-1.0F, -5.3234F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F, -0.9234F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 0.75F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(52, 21).addBox(-1.5F, -4.2F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -4.2F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-2.0F, -3.0F, -3.2F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F, 0.0F, 0.2F))
                .texOffs(0, 29).addBox(-1.5F, -2.2F, -5.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, 0.1F, -0.2F))
                .texOffs(12, 29).addBox(-1.0F, -1.55F, -8.1F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, 0.15F, -0.1F))
                .texOffs(76, 34).addBox(-1.0F, -1.8F, -8.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.1F))
                .texOffs(12, 34).addBox(1.45F, -1.85F, -3.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F))
                .texOffs(18, 34).addBox(-2.45F, -1.85F, -3.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -3.4F, -0.4F, -0.27F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(76, 21).addBox(-1.0F, -0.4F, -5.9F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, 0.0F, -0.1F)),
                PartPose.offset(0.0F, 0.8F, -1.8F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(40, 34).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.14F))
                .texOffs(24, 34).addBox(1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(94, 34).addBox(3.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.06F, -0.1F))
                .texOffs(82, 34).addBox(1.0F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(1.6F, -2.4F, 0.3F, 0.0F, -0.4F, -0.4F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(98, 34).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.14F))
                .texOffs(30, 34).addBox(-3.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(0, 35).addBox(-4.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.06F, -0.1F))
                .texOffs(88, 34).addBox(-3.0F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(-1.6F, -2.4F, 0.3F, 0.0F, 0.4F, 0.4F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(102, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.15F)),
                PartPose.offset(1.7F, -1.35F, -2.05F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(108, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.15F)),
                PartPose.offset(-1.7F, -1.35F, -2.05F));
        PartDefinition lHorn = head.addOrReplaceChild("lHorn", CubeListBuilder.create(),
                PartPose.offset(1.1F, -3.0F, -0.8F));
        lHorn.addOrReplaceChild("lHornRod0", CubeListBuilder.create()
                .texOffs(120, 29).addBox(-0.5F, -3.0365F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0365F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4475F, 0.0F, 0.2838F));
        lHorn.addOrReplaceChild("lHornRod1", CubeListBuilder.create()
                .texOffs(124, 29).addBox(-0.5F, -3.174F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, 0.174F, 0.15F)),
                PartPose.offsetAndRotation(0.7F, -2.4F, 1.2F, -0.8064F, 0.0F, 0.5485F));
        lHorn.addOrReplaceChild("lHornRod2", CubeListBuilder.create()
                .texOffs(22, 30).addBox(-0.5F, -2.9916F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, -0.0084F, 0.05F)),
                PartPose.offsetAndRotation(1.8F, -4.2F, 3.4F, -0.8411F, 0.0F, 0.4636F));
        lHorn.addOrReplaceChild("lHornRod3", CubeListBuilder.create()
                .texOffs(72, 33).addBox(-0.5F, -2.2142F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.2142F, -0.05F)),
                PartPose.offsetAndRotation(2.6F, -5.8F, 5.4F, -0.8507F, 0.0F, 0.0713F));
        PartDefinition rHorn = head.addOrReplaceChild("rHorn", CubeListBuilder.create(),
                PartPose.offset(-1.1F, -3.0F, -0.8F));
        rHorn.addOrReplaceChild("rHornRod0", CubeListBuilder.create()
                .texOffs(26, 30).addBox(-0.5F, -3.0365F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0365F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4475F, 0.0F, -0.2838F));
        rHorn.addOrReplaceChild("rHornRod1", CubeListBuilder.create()
                .texOffs(30, 30).addBox(-0.5F, -3.174F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, 0.174F, 0.15F)),
                PartPose.offsetAndRotation(-0.7F, -2.4F, 1.2F, -0.8064F, 0.0F, -0.5485F));
        rHorn.addOrReplaceChild("rHornRod2", CubeListBuilder.create()
                .texOffs(44, 33).addBox(-0.5F, -2.9916F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, -0.0084F, 0.05F)),
                PartPose.offsetAndRotation(-1.8F, -4.2F, 3.4F, -0.8411F, 0.0F, -0.4636F));
        rHorn.addOrReplaceChild("rHornRod3", CubeListBuilder.create()
                .texOffs(36, 34).addBox(-0.5F, -2.2142F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.2142F, -0.05F)),
                PartPose.offsetAndRotation(-2.6F, -5.8F, 5.4F, -0.8507F, 0.0F, -0.0713F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createSpringbokLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.0F, -2.5F, -3.8F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.0F, -0.5F, -1.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.0F, -5.594F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(-0.2F, -0.794F, -0.2F))
                .texOffs(86, 0).addBox(-1.0F, -5.3234F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F, -0.9234F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -2.2F, 0.75F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(50, 21).addBox(-1.5F, -4.2F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -4.2F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-2.0F, -3.0F, -3.2F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F, 0.0F, 0.2F))
                .texOffs(0, 29).addBox(-1.5F, -2.2F, -5.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, 0.1F, -0.2F))
                .texOffs(12, 29).addBox(-1.0F, -1.55F, -8.1F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, 0.15F, -0.1F))
                .texOffs(78, 34).addBox(-1.0F, -1.8F, -8.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.1F))
                .texOffs(68, 33).addBox(1.45F, -1.85F, -3.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F))
                .texOffs(12, 34).addBox(-2.45F, -1.85F, -3.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -3.4F, -0.4F, -0.27F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(74, 21).addBox(-1.0F, -0.4F, -5.9F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, 0.0F, -0.1F)),
                PartPose.offset(0.0F, 0.8F, -1.8F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(96, 34).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.14F))
                .texOffs(18, 34).addBox(1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(0, 35).addBox(3.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.06F, -0.1F))
                .texOffs(84, 34).addBox(1.0F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(1.6F, -2.4F, 0.3F, 0.0F, -0.4F, -0.4F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(4, 35).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.14F))
                .texOffs(24, 34).addBox(-3.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(8, 35).addBox(-4.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.06F, -0.1F))
                .texOffs(90, 34).addBox(-3.0F, -0.5F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, 0.06F, -0.4F)),
                PartPose.offsetAndRotation(-1.6F, -2.4F, 0.3F, 0.0F, 0.4F, 0.4F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(100, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.15F)),
                PartPose.offset(1.7F, -1.35F, -2.05F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(106, 29).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.25F, -0.15F)),
                PartPose.offset(-1.7F, -1.35F, -2.05F));
        PartDefinition lHorn = head.addOrReplaceChild("lHorn", CubeListBuilder.create(),
                PartPose.offset(1.1F, -3.0F, -0.8F));
        lHorn.addOrReplaceChild("lHornRod0", CubeListBuilder.create()
                .texOffs(118, 29).addBox(-0.5F, -2.903F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, -0.097F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1603F, 0.0F, 0.245F));
        lHorn.addOrReplaceChild("lHornRod1", CubeListBuilder.create()
                .texOffs(122, 29).addBox(-0.5F, -2.9615F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, -0.0385F, 0.15F)),
                PartPose.offsetAndRotation(0.6F, -2.4F, 0.4F, -0.4752F, 0.0F, 0.5404F));
        lHorn.addOrReplaceChild("lHornRod2", CubeListBuilder.create()
                .texOffs(22, 30).addBox(-0.5F, -2.9F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, -0.1F, 0.05F)),
                PartPose.offsetAndRotation(1.8F, -4.4F, 1.6F, -0.5007F, 0.0F, 0.4229F));
        lHorn.addOrReplaceChild("lHornRod3", CubeListBuilder.create()
                .texOffs(124, 33).addBox(-0.5F, -1.9214F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.0786F, 0.0F)),
                PartPose.offsetAndRotation(2.7F, -6.4F, 2.8F, -0.13F, 0.0F, -0.1974F));
        lHorn.addOrReplaceChild("lHornRod4", CubeListBuilder.create()
                .texOffs(30, 34).addBox(-0.5F, -1.8301F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.1699F, -0.1F)),
                PartPose.offsetAndRotation(2.4F, -7.9F, 3.0F, 0.4569F, 0.0F, -0.9601F));
        PartDefinition rHorn = head.addOrReplaceChild("rHorn", CubeListBuilder.create(),
                PartPose.offset(-1.1F, -3.0F, -0.8F));
        rHorn.addOrReplaceChild("rHornRod0", CubeListBuilder.create()
                .texOffs(26, 30).addBox(-0.5F, -2.903F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, -0.097F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1603F, 0.0F, -0.245F));
        rHorn.addOrReplaceChild("rHornRod1", CubeListBuilder.create()
                .texOffs(30, 30).addBox(-0.5F, -2.9615F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, -0.0385F, 0.15F)),
                PartPose.offsetAndRotation(-0.6F, -2.4F, 0.4F, -0.4752F, 0.0F, -0.5404F));
        rHorn.addOrReplaceChild("rHornRod2", CubeListBuilder.create()
                .texOffs(40, 33).addBox(-0.5F, -2.9F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, -0.1F, 0.05F)),
                PartPose.offsetAndRotation(-1.8F, -4.4F, 1.6F, -0.5007F, 0.0F, -0.4229F));
        rHorn.addOrReplaceChild("rHornRod3", CubeListBuilder.create()
                .texOffs(34, 34).addBox(-0.5F, -1.9214F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.0786F, 0.0F)),
                PartPose.offsetAndRotation(-2.7F, -6.4F, 2.8F, -0.13F, 0.0F, 0.1974F));
        rHorn.addOrReplaceChild("rHornRod4", CubeListBuilder.create()
                .texOffs(74, 34).addBox(-0.5F, -1.8301F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.1699F, -0.1F)),
                PartPose.offsetAndRotation(-2.4F, -7.9F, 3.0F, 0.4569F, 0.0F, 0.9601F));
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
        return 4F;
    }

    @Override
    public float wallOffsetY() {
        return -4F;
    }
}
