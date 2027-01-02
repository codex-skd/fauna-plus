/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelDeerHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelDeerHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(26, 16).addBox(-3.5F, -1.6F, -4.6F, 7.0F, 5.0F, 6.0F, new CubeDeformation(-0.6F, 1.8F, -1.4F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.0F, -7.6F, -3.6F, 4.0F, 9.0F, 7.0F, new CubeDeformation(0.16F, -1.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.6F, -1.4F, 0.94F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(0, 17).addBox(-1.5F, -5.4F, -2.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.21F, 0.2F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -6.0F, -0.2F, -0.12F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(98, 25).addBox(-2.0F, -4.4F, -3.8F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.2F, -0.2F, 0.0F))
                .texOffs(116, 34).addBox(-1.5F, -3.6F, -6.2F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, -0.2F, -0.2F))
                .texOffs(96, 35).addBox(-1.5F, -2.9F, -8.9F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F))
                .texOffs(36, 47).addBox(-1.0F, -2.7F, -9.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, 0.0F))
                .texOffs(0, 47).addBox(1.75F, -2.85F, -3.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F))
                .texOffs(6, 47).addBox(-2.75F, -2.85F, -3.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, 0.15F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -4.8F, -0.4F, -0.6F, 0.0F, 0.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(12, 47).addBox(0.2F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.14F))
                .texOffs(76, 42).addBox(1.2F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.2F, -0.1F))
                .texOffs(48, 47).addBox(4.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, -0.14F))
                .texOffs(20, 47).addBox(1.2F, -0.5F, -0.95F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(1.9F, -3.2F, 0.4F, 0.0F, -0.35F, -0.3F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(16, 47).addBox(-1.2F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.14F))
                .texOffs(14, 43).addBox(-4.2F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.2F, -0.1F))
                .texOffs(52, 47).addBox(-5.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.2F, -0.14F))
                .texOffs(28, 47).addBox(-4.2F, -0.5F, -0.95F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(-1.9F, -3.2F, 0.4F, 0.0F, 0.35F, 0.3F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-1.0F, -0.4F, -6.2F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.1F, 0.2F)),
                PartPose.offset(0.0F, 0.2F, -2.0F));
        PartDefinition lAntler = head.addOrReplaceChild("lAntler", CubeListBuilder.create(),
                PartPose.offset(1.2F, -4.2F, 0.6F));
        lAntler.addOrReplaceChild("lAntlerBeam0", CubeListBuilder.create()
                .texOffs(108, 35).addBox(-1.0F, -4.1248F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F, 0.1248F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5908F, 0.0F, 0.6557F));
        lAntler.addOrReplaceChild("lAntlerBeam1", CubeListBuilder.create()
                .texOffs(10, 42).addBox(-0.5F, -4.0813F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F, 0.0813F, 0.2F)),
                PartPose.offsetAndRotation(2.0F, -2.6F, 2.2F, 0.1037F, 0.0F, 0.8961F));
        lAntler.addOrReplaceChild("lAntlerBrow2", CubeListBuilder.create()
                .texOffs(22, 43).addBox(-0.5F, -3.0329F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.0329F, -0.1F)),
                PartPose.offsetAndRotation(0.3F, -0.8F, 0.0F, 0.6169F, 0.0F, 0.2235F));
        lAntler.addOrReplaceChild("lAntlerTine3", CubeListBuilder.create()
                .texOffs(86, 36).addBox(-0.5F, -5.154F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.154F, -0.05F)),
                PartPose.offsetAndRotation(2.0F, -2.6F, 2.2F, 0.0399F, 0.0F, 0.04F));
        lAntler.addOrReplaceChild("lAntlerBeam4", CubeListBuilder.create()
                .texOffs(56, 42).addBox(-0.5F, -4.2043F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.1F, 0.2043F, 0.1F)),
                PartPose.offsetAndRotation(5.0F, -5.0F, 1.8F, 1.068F, 0.0F, 0.7854F));
        lAntler.addOrReplaceChild("lAntlerBeam5", CubeListBuilder.create()
                .texOffs(60, 42).addBox(-0.5F, -4.0182F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, 0.0182F, 0.0F)),
                PartPose.offsetAndRotation(6.4F, -6.4F, -1.8F, 1.2998F, 0.0F, -0.9273F));
        lAntler.addOrReplaceChild("lAntlerTine6", CubeListBuilder.create()
                .texOffs(92, 26).addBox(-0.5F, -6.1782F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.05F, 0.1782F, -0.05F)),
                PartPose.offsetAndRotation(5.0F, -5.0F, 1.8F, 0.1325F, 0.0F, 0.0333F));
        lAntler.addOrReplaceChild("lAntlerTine7", CubeListBuilder.create()
                .texOffs(14, 37).addBox(-0.5F, -4.9845F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, -0.0155F, -0.05F)),
                PartPose.offsetAndRotation(6.4F, -6.4F, -1.8F, 0.1722F, 0.0F, 0.0F));
        PartDefinition rAntler = head.addOrReplaceChild("rAntler", CubeListBuilder.create(),
                PartPose.offset(-1.2F, -4.2F, 0.6F));
        rAntler.addOrReplaceChild("rAntlerBeam0", CubeListBuilder.create()
                .texOffs(78, 36).addBox(-1.0F, -4.1248F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F, 0.1248F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5908F, 0.0F, -0.6557F));
        rAntler.addOrReplaceChild("rAntlerBeam1", CubeListBuilder.create()
                .texOffs(64, 42).addBox(-0.5F, -4.0813F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.2F, 0.0813F, 0.2F)),
                PartPose.offsetAndRotation(-2.0F, -2.6F, 2.2F, 0.1037F, 0.0F, -0.8961F));
        rAntler.addOrReplaceChild("rAntlerBrow2", CubeListBuilder.create()
                .texOffs(82, 46).addBox(-0.5F, -3.0329F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.0329F, -0.1F)),
                PartPose.offsetAndRotation(-0.3F, -0.8F, 0.0F, 0.6169F, 0.0F, -0.2235F));
        rAntler.addOrReplaceChild("rAntlerTine3", CubeListBuilder.create()
                .texOffs(18, 37).addBox(-0.5F, -5.154F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.154F, -0.05F)),
                PartPose.offsetAndRotation(-2.0F, -2.6F, 2.2F, 0.0399F, 0.0F, -0.04F));
        rAntler.addOrReplaceChild("rAntlerBeam4", CubeListBuilder.create()
                .texOffs(68, 42).addBox(-0.5F, -4.2043F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.1F, 0.2043F, 0.1F)),
                PartPose.offsetAndRotation(-5.0F, -5.0F, 1.8F, 1.068F, 0.0F, -0.7854F));
        rAntler.addOrReplaceChild("rAntlerBeam5", CubeListBuilder.create()
                .texOffs(72, 42).addBox(-0.5F, -4.0182F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, 0.0182F, 0.0F)),
                PartPose.offsetAndRotation(-6.4F, -6.4F, -1.8F, 1.2998F, 0.0F, 0.9273F));
        rAntler.addOrReplaceChild("rAntlerTine6", CubeListBuilder.create()
                .texOffs(92, 33).addBox(-0.5F, -6.1782F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.05F, 0.1782F, -0.05F)),
                PartPose.offsetAndRotation(-5.0F, -5.0F, 1.8F, 0.1325F, 0.0F, -0.0333F));
        rAntler.addOrReplaceChild("rAntlerTine7", CubeListBuilder.create()
                .texOffs(22, 37).addBox(-0.5F, -4.9845F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, -0.0155F, -0.05F)),
                PartPose.offsetAndRotation(-6.4F, -6.4F, -1.8F, 0.1722F, 0.0F, 0.0F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(84, 42).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.15F, -0.05F)),
                PartPose.offset(1.95F, -2.35F, -2.15F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(76, 46).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.15F, -0.05F)),
                PartPose.offset(-1.95F, -2.35F, -2.15F));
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
}
