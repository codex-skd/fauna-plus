/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityLammergeier;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ModelLammergeier<T extends EntityLammergeier> extends ModelBirdBase<T> {

    private static final Gait LAMMERGEIER = new Gait(Family.VULTURE, 0.9F, 1.5F, 0.5F, 0.7F, 0.08F, 0.09F, 0.85F, 1.35F, 0.7F, 0.34F, 0.62F, 0F);

    public ModelLammergeier(ModelPart root) {
        super(root, LAMMERGEIER);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(28, 20).addBox(-1.5F, -2.5F, -4.6F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.15F, 0.1F, 0.16F))
                .texOffs(100, 27).addBox(-2.5F, -2.0F, -4.6F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0F, -0.25F, 0.2F))
                .texOffs(0, 0).addBox(-2.0F, -3.5F, -3.4F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.178F, -0.2F, 0.0F))
                .texOffs(38, 10).addBox(-3.5F, -2.0F, -3.4F, 7.0F, 4.0F, 5.0F, new CubeDeformation(-0.2F, 0.178F, -0.04F))
                .texOffs(14, 20).addBox(-2.0F, -2.8F, 1.0F, 4.0F, 5.0F, 3.0F, new CubeDeformation(-0.152F, 0.2F, 0.2F))
                .texOffs(82, 27).addBox(-3.0F, -1.8F, 1.0F, 6.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, 0.248F, 0.16F))
                .texOffs(28, 27).addBox(-1.0F, -2.8F, 3.6F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.1F, -0.2F, -0.2F))
                .texOffs(92, 33).addBox(-2.0F, -1.8F, 3.6F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F, 0.0F, -0.24F)),
                PartPose.offsetAndRotation(0.0F, 14.6283F, 0.0F, -0.4F, 0.0F, 0.0F));
        PartDefinition neck0 = body.addOrReplaceChild("neck0", CubeListBuilder.create()
                .texOffs(68, 27).addBox(-2.0F, -3.3F, -1.5F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F))
                .texOffs(0, 21).addBox(-1.5F, -3.3F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.15F, 0.06F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, -1.5F, -3.6F, 1.02F, 0.0F, 0.0F));
        PartDefinition head = neck0.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(52, 27).addBox(-2.0F, -3.1F, -2.504F, 4.0F, 3.0F, 4.0F, new CubeDeformation(-0.25F, -0.2F, 0.1F))
                .texOffs(82, 33).addBox(-1.0F, -3.2F, -2.004F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.25F, 0.2F, 0.2F))
                .texOffs(8, 46).addBox(-1.0F, -2.7F, -3.154F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.25F, 0.1F, -0.05F))
                .texOffs(16, 39).addBox(1.31F, -2.768F, -2.512F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.44F, -0.25F, -0.25F))
                .texOffs(50, 46).addBox(1.41F, -2.6805F, -2.4245F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.1625F, -0.1625F))
                .texOffs(22, 39).addBox(-2.31F, -2.768F, -2.512F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.44F, -0.25F, -0.25F))
                .texOffs(54, 46).addBox(-2.41F, -2.6805F, -2.4245F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.1625F, -0.1625F))
                .texOffs(38, 43).addBox(-1.0F, -2.0F, -4.754F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F, 0.2F, 0.15F))
                .texOffs(58, 46).addBox(-0.5F, -1.9F, -5.854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.2F, 0.15F))
                .texOffs(124, 45).addBox(-0.5F, -1.55F, -6.554F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.15F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, -2.9F, 0.0F, -0.5F, 0.0F, 0.0F));
        head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(46, 43).addBox(-0.5F, -0.25F, -1.95F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.06F, -0.25F, 0.15F)),
                PartPose.offset(0.0F, -0.8F, -2.804F));
        head.addOrReplaceChild("lBeard", CubeListBuilder.create()
                .texOffs(88, 39).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, -0.05F, -0.15F))
                .texOffs(62, 46).addBox(-0.5F, 2.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.3F)),
                PartPose.offsetAndRotation(0.5F, -0.7F, -3.1F, -0.25F, 0.0F, -0.16F));
        head.addOrReplaceChild("rBeard", CubeListBuilder.create()
                .texOffs(74, 42).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, -0.05F, -0.15F))
                .texOffs(78, 46).addBox(-0.5F, 2.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.05F, -0.3F)),
                PartPose.offsetAndRotation(-0.5F, -0.7F, -3.1F, -0.25F, 0.0F, 0.16F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(28, 39).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.37F, -0.15F, -0.15F)),
                PartPose.offset(1.45F, -1.768F, -1.512F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(34, 39).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.37F, -0.15F, -0.15F)),
                PartPose.offset(-1.45F, -1.768F, -1.512F));
        neck0.addOrReplaceChild("ruff0", CubeListBuilder.create()
                .texOffs(40, 39).addBox(-1.0F, -0.35F, -0.45F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.05F, -0.15F)),
                PartPose.offsetAndRotation(1.6F, -0.8F, -1.2F, -0.3F, 0.0F, -0.288F));
        neck0.addOrReplaceChild("ruff1", CubeListBuilder.create()
                .texOffs(46, 39).addBox(-1.0F, -0.35F, -0.45F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.05F, -0.15F)),
                PartPose.offsetAndRotation(-1.6F, -0.8F, -1.2F, -0.3F, 0.0F, 0.288F));
        neck0.addOrReplaceChild("ruff2", CubeListBuilder.create()
                .texOffs(82, 39).addBox(-1.0F, -0.35F, -0.45F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.05F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, -1.9F, -0.3F, 0.0F, 0.0F));
        neck0.addOrReplaceChild("ruff3", CubeListBuilder.create()
                .texOffs(52, 42).addBox(-1.0F, -0.35F, -0.45F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.05F, -0.15F)),
                PartPose.offsetAndRotation(1.7F, -1.0F, 0.5F, 0.35F, 0.0F, -0.306F));
        neck0.addOrReplaceChild("ruff4", CubeListBuilder.create()
                .texOffs(58, 42).addBox(-1.0F, -0.35F, -0.45F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.05F, -0.15F)),
                PartPose.offsetAndRotation(-1.7F, -1.0F, 0.5F, 0.35F, 0.0F, 0.306F));
        neck0.addOrReplaceChild("ruff5", CubeListBuilder.create()
                .texOffs(64, 42).addBox(-1.0F, -0.35F, -0.45F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F, -0.05F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, -1.2F, 1.5F, 0.35F, 0.0F, 0.0F));
        PartDefinition lLeg = body.addOrReplaceChild("lLeg", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-1.5F, -2.08F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.15F, -0.19F, 0.046F))
                .texOffs(118, 33).addBox(-1.0F, 2.255F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.188F, 0.155F, -0.114F)),
                PartPose.offsetAndRotation(1.9F, 2.0F, 0.3F, 0.6F, 0.0F, 0.0F));
        PartDefinition lShank = lLeg.addOrReplaceChild("lShank", CubeListBuilder.create()
                .texOffs(70, 42).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, 0.15F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 4.2F, 0.0F, -0.25F, 0.0F, 0.0F));
        PartDefinition lFoot = lShank.addOrReplaceChild("lFoot", CubeListBuilder.create()
                .texOffs(14, 46).addBox(-0.5F, -0.3F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0125F, -0.34F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 2.8F, 0.0F, 0.05F, 0.0F, 0.0F));
        lFoot.addOrReplaceChild("lToeA", CubeListBuilder.create()
                .texOffs(74, 34).addBox(-0.5F, -0.32F, -2.898F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0525F, -0.26F, 0.198F))
                .texOffs(66, 46).addBox(-0.5F, -0.31F, -3.884F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1685F, -0.31F, 0.004F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        lFoot.addOrReplaceChild("lToeB", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-0.5F, -0.3F, -3.65F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0525F, -0.2F, -0.05F))
                .texOffs(70, 46).addBox(-0.5F, -0.27F, -4.388F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1685F, -0.27F, 0.004F)),
                PartPose.ZERO);
        lFoot.addOrReplaceChild("lToeC", CubeListBuilder.create()
                .texOffs(74, 38).addBox(-0.5F, -0.32F, -2.898F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0525F, -0.3F, 0.198F))
                .texOffs(74, 46).addBox(-0.5F, -0.31F, -3.884F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1685F, -0.35F, 0.004F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition rLeg = body.addOrReplaceChild("rLeg", CubeListBuilder.create()
                .texOffs(38, 19).addBox(-1.5F, -2.08F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.15F, -0.19F, 0.046F))
                .texOffs(34, 34).addBox(-1.0F, 2.255F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.188F, 0.155F, -0.114F)),
                PartPose.offsetAndRotation(-1.9F, 2.0F, 0.3F, 0.6F, 0.0F, 0.0F));
        PartDefinition rShank = rLeg.addOrReplaceChild("rShank", CubeListBuilder.create()
                .texOffs(78, 42).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, 0.15F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 4.2F, 0.0F, -0.25F, 0.0F, 0.0F));
        PartDefinition rFoot = rShank.addOrReplaceChild("rFoot", CubeListBuilder.create()
                .texOffs(20, 46).addBox(-0.5F, -0.3F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0125F, -0.34F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 2.8F, 0.0F, 0.05F, 0.0F, 0.0F));
        rFoot.addOrReplaceChild("rToeA", CubeListBuilder.create()
                .texOffs(102, 38).addBox(-0.5F, -0.32F, -2.898F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0525F, -0.26F, 0.198F))
                .texOffs(50, 48).addBox(-0.5F, -0.31F, -3.884F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1685F, -0.31F, 0.004F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        rFoot.addOrReplaceChild("rToeB", CubeListBuilder.create()
                .texOffs(44, 34).addBox(-0.5F, -0.3F, -3.65F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0525F, -0.2F, -0.05F))
                .texOffs(54, 48).addBox(-0.5F, -0.27F, -4.388F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1685F, -0.27F, 0.004F)),
                PartPose.ZERO);
        rFoot.addOrReplaceChild("rToeC", CubeListBuilder.create()
                .texOffs(110, 38).addBox(-0.5F, -0.32F, -2.898F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0525F, -0.3F, 0.198F))
                .texOffs(58, 48).addBox(-0.5F, -0.31F, -3.884F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1685F, -0.35F, 0.004F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(92, 42).addBox(-0.45F, -0.5F, -1.1F, 8.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, 0.05F, 0.1F))
                .texOffs(20, 43).addBox(0.18F, -0.5F, 0.8F, 7.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.1F, 0.0F))
                .texOffs(116, 45).addBox(-0.075F, -0.54F, 2.63F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.125F, -0.3F, 0.23F))
                .texOffs(54, 34).addBox(1.775F, -0.49F, 2.22F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.3F, -0.18F))
                .texOffs(64, 34).addBox(3.625F, -0.54F, 2.31F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.3F, -0.09F))
                .texOffs(0, 35).addBox(5.455F, -0.49F, 2.4F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F, -0.3F, 0.0F)),
                PartPose.offsetAndRotation(3.0F, -2.0F, -2.9F, -1.4128F, -1.507F, -0.3218F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(112, 42).addBox(-0.16F, -0.5F, -1.04F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.04F, -0.05F, 0.0F))
                .texOffs(18, 0).addBox(0.0933F, -0.54F, 0.72F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0933F, -0.34F, 0.0F))
                .texOffs(38, 0).addBox(1.36F, -0.5F, 0.48F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0933F, -0.34F, 0.0F))
                .texOffs(58, 0).addBox(2.6267F, -0.54F, 0.06F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0933F, -0.34F, -0.18F))
                .texOffs(82, 10).addBox(3.8933F, -0.5F, -0.04F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0933F, -0.34F, -0.04F))
                .texOffs(88, 19).addBox(5.16F, -0.54F, -0.32F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0933F, -0.34F, -0.08F))
                .texOffs(38, 28).addBox(6.4267F, -0.5F, -0.28F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0933F, -0.34F, 0.2F)),
                PartPose.offsetAndRotation(7.4F, 0.0F, 0.0F, 2.8629F, -1.4014F, 0.3029F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(0, 43).addBox(-7.55F, -0.5F, -1.1F, 8.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, 0.05F, 0.1F))
                .texOffs(82, 45).addBox(-7.18F, -0.5F, 0.8F, 7.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.1F, 0.0F))
                .texOffs(0, 46).addBox(-1.925F, -0.54F, 2.63F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.125F, -0.3F, 0.23F))
                .texOffs(54, 38).addBox(-3.775F, -0.49F, 2.22F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.3F, -0.18F))
                .texOffs(64, 38).addBox(-5.625F, -0.54F, 2.31F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.3F, -0.09F))
                .texOffs(92, 38).addBox(-7.455F, -0.49F, 2.4F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F, -0.3F, 0.0F)),
                PartPose.offsetAndRotation(-3.0F, -2.0F, -2.9F, -1.4128F, 1.507F, 0.3218F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(100, 45).addBox(-5.84F, -0.5F, -1.04F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.04F, -0.05F, 0.0F))
                .texOffs(78, 0).addBox(-1.0933F, -0.54F, 0.72F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0933F, -0.34F, 0.0F))
                .texOffs(98, 0).addBox(-2.36F, -0.5F, 0.48F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0933F, -0.34F, 0.0F))
                .texOffs(18, 10).addBox(-3.6267F, -0.54F, 0.06F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0933F, -0.34F, -0.18F))
                .texOffs(100, 10).addBox(-4.8933F, -0.5F, -0.04F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0933F, -0.34F, -0.04F))
                .texOffs(104, 19).addBox(-6.16F, -0.54F, -0.32F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0933F, -0.34F, -0.08F))
                .texOffs(0, 29).addBox(-7.4267F, -0.5F, -0.28F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0933F, -0.34F, 0.2F)),
                PartPose.offsetAndRotation(-7.4F, 0.0F, 0.0F, -2.8227F, 1.4014F, 0.3029F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.4F, 5.4F, 0.2F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(106, 33).addBox(-1.0F, -0.5F, -0.02F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, -0.38F, -0.02F))
                .texOffs(26, 46).addBox(-0.5F, -0.5F, 3.63F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.076F, -0.42F, -0.23F)),
                PartPose.offsetAndRotation(-1.47F, 0.4F, 0.0F, 0.0F, 0.16F, 0.0F));
        tail.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(114, 27).addBox(-1.0F, -0.5F, 0.14F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.38F, 0.14F))
                .texOffs(32, 46).addBox(-0.5F, -0.5F, 5.2067F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.076F, -0.42F, 0.0267F)),
                PartPose.offsetAndRotation(-0.98F, 0.24F, 0.0F, 0.0F, 0.1067F, 0.0F));
        tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(52, 19).addBox(-1.0F, -0.5F, -0.2F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F, -0.38F, -0.2F))
                .texOffs(118, 38).addBox(-0.5F, -0.5F, 6.2833F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.076F, -0.42F, -0.2167F)),
                PartPose.offsetAndRotation(-0.49F, 0.08F, 0.0F, 0.0F, 0.0533F, 0.0F));
        tail.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(62, 10).addBox(-1.0F, -0.5F, -0.04F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F, -0.38F, -0.04F))
                .texOffs(0, 39).addBox(-0.5F, -0.5F, 7.86F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.076F, -0.42F, 0.04F)),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(70, 19).addBox(-1.0F, -0.5F, -0.2F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F, -0.38F, -0.2F))
                .texOffs(8, 39).addBox(-0.5F, -0.5F, 6.2833F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.076F, -0.42F, -0.2167F)),
                PartPose.offsetAndRotation(0.49F, 0.16F, 0.0F, 0.0F, -0.0533F, 0.0F));
        tail.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(14, 28).addBox(-1.0F, -0.5F, 0.14F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.38F, 0.14F))
                .texOffs(38, 46).addBox(-0.5F, -0.5F, 5.2067F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.076F, -0.42F, 0.0267F)),
                PartPose.offsetAndRotation(0.98F, 0.32F, 0.0F, 0.0F, -0.1067F, 0.0F));
        tail.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(12, 34).addBox(-1.0F, -0.5F, -0.02F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, -0.38F, -0.02F))
                .texOffs(44, 46).addBox(-0.5F, -0.5F, 3.63F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.076F, -0.42F, -0.23F)),
                PartPose.offsetAndRotation(1.47F, 0.48F, 0.0F, 0.0F, -0.16F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float seed = AnimMath.seed(entity);
        float air = 0F;
        float sit = 0F;
        float carry = 0F;
        float glide = 0F;
        float dive = 0F;
        if (entity instanceof EntityLammergeier lam) {
            air = lam.getAirPose().get(partial);
            sit = lam.getSitPose().get(partial);
            carry = lam.getCarryPose().get(partial);
            float climb = lam.getClimbPose().get(partial);
            dive = lam.getDive(partial);
            glide = 1F - Math.max(Math.max(climb, carry), AnimMath.pulse(ageInTicks + seed, 90F, 30F, 25F));
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, air, 0F, 0F, 0F, 0F, sit, carry, glide, dive, this.attackTime, 0F, 0F, seed);
    }
}
