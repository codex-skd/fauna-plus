/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityPheasant;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelPheasant<T extends LivingEntity> extends ModelBirdBase<T> {

    private static final Gait PHEASANT = new Gait(Family.FOWL, 1.3F, 1.5F, 0.55F, 0.8F, 0.18F, 0.05F, 0.74F, 1.45F, 0.95F, 1.1F, 0.95F, 0F);

    public ModelPheasant(ModelPart root) {
        super(root, PHEASANT);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(68, 12).addBox(-1.5F, -2.8F, -5.1F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.1F, -0.1F, 0.16F))
                .texOffs(68, 25).addBox(-2.0F, -1.8F, -5.1F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, 0.1F, 0.2F))
                .texOffs(84, 0).addBox(-2.0F, -3.0F, -3.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.046F, 0.2F, 0.06F))
                .texOffs(102, 0).addBox(-3.0F, -2.0F, -3.5F, 6.0F, 4.0F, 5.0F, new CubeDeformation(0.1F, 0.146F, 0.1F))
                .texOffs(84, 11).addBox(-2.0F, -2.9F, 1.2F, 4.0F, 5.0F, 3.0F, new CubeDeformation(-0.218F, 0.2F, 0.2F))
                .texOffs(52, 12).addBox(-2.5F, -2.4F, 1.2F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, -0.218F, 0.16F))
                .texOffs(0, 15).addBox(-1.0F, -3.0F, 3.8F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F, -0.2F, -0.2F))
                .texOffs(54, 25).addBox(-2.0F, -2.0F, 3.8F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.28F, 0.0F, -0.24F)),
                PartPose.offsetAndRotation(0.0F, 15.2099F, 0.0F, -0.16F, 0.0F, 0.0F));
        PartDefinition neck0 = body.addOrReplaceChild("neck0", CubeListBuilder.create()
                .texOffs(0, 22).addBox(-2.0F, -3.2F, -1.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F, -0.04F, 0.2F))
                .texOffs(20, 15).addBox(-1.0F, -3.2F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.25F, 0.0F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -1.3F, -3.9F, 0.58F, 0.0F, 0.0F));
        PartDefinition neck1 = neck0.addOrReplaceChild("neck1", CubeListBuilder.create()
                .texOffs(118, 24).addBox(-1.5F, -3.15F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F, -0.05F, -0.2F))
                .texOffs(98, 18).addBox(-1.0F, -3.15F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(-0.2F, -0.09F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -2.7F, 0.0F, -0.4F, 0.0F, 0.0F));
        PartDefinition head = neck1.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(52, 19).addBox(-1.5F, -2.4F, -2.432F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, 0.1F, -0.2F))
                .texOffs(118, 18).addBox(-1.0F, -3.0F, -1.932F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.1F))
                .texOffs(102, 34).addBox(-1.0F, -2.5F, -2.782F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.1F, -0.05F))
                .texOffs(32, 35).addBox(1.06F, -2.18F, -1.796F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, 0.0F, 0.0F))
                .texOffs(36, 35).addBox(1.16F, -2.455F, -2.071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.275F, -0.275F))
                .texOffs(40, 35).addBox(-2.06F, -2.18F, -1.796F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, 0.0F, 0.0F))
                .texOffs(44, 35).addBox(-2.16F, -2.455F, -2.071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.275F, -0.275F))
                .texOffs(108, 34).addBox(-0.5F, -1.85F, -3.982F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.05F, -0.25F))
                .texOffs(48, 35).addBox(-0.5F, -1.7F, -4.582F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.05F))
                .texOffs(42, 31).addBox(1.225F, -1.3F, -2.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.275F, -0.15F, 0.1F))
                .texOffs(48, 31).addBox(-2.225F, -1.3F, -2.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.275F, -0.15F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -2.6F, 0.0F, 0.02F, 0.0F, 0.0F));
        head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(28, 32).addBox(-0.5F, -0.25F, -1.55F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.25F, -0.29F)),
                PartPose.offset(0.0F, -1.0F, -2.432F));
        head.addOrReplaceChild("lTuft", CubeListBuilder.create()
                .texOffs(24, 35).addBox(-0.5F, -1.65F, -0.45F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.15F, -0.05F)),
                PartPose.offsetAndRotation(1.1F, -2.7F, 0.9F, -0.5F, 0.0F, 0.2F));
        head.addOrReplaceChild("rTuft", CubeListBuilder.create()
                .texOffs(28, 35).addBox(-0.5F, -1.65F, -0.45F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.15F, -0.05F)),
                PartPose.offsetAndRotation(-1.1F, -2.7F, 0.9F, -0.5F, 0.0F, -0.2F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(36, 37).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.1F, 0.1F)),
                PartPose.offset(1.2F, -1.68F, -1.296F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(56, 37).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.1F, 0.1F)),
                PartPose.offset(-1.2F, -1.68F, -1.296F));
        PartDefinition lLeg = body.addOrReplaceChild("lLeg", CubeListBuilder.create()
                .texOffs(10, 15).addBox(-1.0F, -1.68F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.25F, -0.24F, 0.05F))
                .texOffs(34, 27).addBox(-1.0F, 1.48F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.12F, 0.05F)),
                PartPose.offsetAndRotation(1.7F, 1.7F, 0.4F, 0.58F, 0.0F, 0.0F));
        PartDefinition lShank = lLeg.addOrReplaceChild("lShank", CubeListBuilder.create()
                .texOffs(110, 25).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 3.2F, 0.0F, -0.62F, 0.0F, 0.0F));
        PartDefinition lFoot = lShank.addOrReplaceChild("lFoot", CubeListBuilder.create()
                .texOffs(32, 37).addBox(-0.5F, -0.3F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.34F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 3.7F, 0.0F, 0.2F, 0.0F, 0.0F));
        lFoot.addOrReplaceChild("lToeA", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-0.5F, -0.32F, -2.554F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.16F, -0.26F, -0.146F))
                .texOffs(40, 37).addBox(-0.5F, -0.31F, -3.132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F, -0.31F, -0.108F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        lFoot.addOrReplaceChild("lToeB", CubeListBuilder.create()
                .texOffs(8, 28).addBox(-0.5F, -0.3F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.16F, -0.2F, 0.05F))
                .texOffs(44, 37).addBox(-0.5F, -0.27F, -3.524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F, -0.27F, -0.108F)),
                PartPose.ZERO);
        lFoot.addOrReplaceChild("lToeC", CubeListBuilder.create()
                .texOffs(16, 28).addBox(-0.5F, -0.32F, -2.554F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.16F, -0.3F, -0.146F))
                .texOffs(48, 37).addBox(-0.5F, -0.31F, -3.132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F, -0.35F, -0.108F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition rLeg = body.addOrReplaceChild("rLeg", CubeListBuilder.create()
                .texOffs(108, 18).addBox(-1.0F, -1.68F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.25F, -0.24F, 0.05F))
                .texOffs(70, 30).addBox(-1.0F, 1.48F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.12F, 0.05F)),
                PartPose.offsetAndRotation(-1.7F, 1.7F, 0.4F, 0.58F, 0.0F, 0.0F));
        PartDefinition rShank = rLeg.addOrReplaceChild("rShank", CubeListBuilder.create()
                .texOffs(114, 25).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 3.2F, 0.0F, -0.62F, 0.0F, 0.0F));
        PartDefinition rFoot = rShank.addOrReplaceChild("rFoot", CubeListBuilder.create()
                .texOffs(52, 37).addBox(-0.5F, -0.3F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.34F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 3.7F, 0.0F, 0.2F, 0.0F, 0.0F));
        rFoot.addOrReplaceChild("rToeA", CubeListBuilder.create()
                .texOffs(78, 30).addBox(-0.5F, -0.32F, -2.554F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.16F, -0.26F, -0.146F))
                .texOffs(60, 37).addBox(-0.5F, -0.31F, -3.132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F, -0.31F, -0.108F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        rFoot.addOrReplaceChild("rToeB", CubeListBuilder.create()
                .texOffs(86, 30).addBox(-0.5F, -0.3F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.16F, -0.2F, 0.05F))
                .texOffs(64, 37).addBox(-0.5F, -0.27F, -3.524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F, -0.27F, -0.108F)),
                PartPose.ZERO);
        rFoot.addOrReplaceChild("rToeC", CubeListBuilder.create()
                .texOffs(94, 30).addBox(-0.5F, -0.32F, -2.554F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.16F, -0.3F, -0.146F))
                .texOffs(68, 37).addBox(-0.5F, -0.31F, -3.132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F, -0.35F, -0.108F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(0, 32).addBox(-0.35F, -0.5F, -1.09F, 5.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F, 0.05F, -0.01F))
                .texOffs(14, 32).addBox(-0.22F, -0.5F, 0.62F, 5.0F, 1.0F, 2.0F, new CubeDeformation(-0.22F, -0.1F, -0.1F))
                .texOffs(114, 34).addBox(0.2667F, -0.54F, 2.304F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2167F, -0.3F, 0.144F))
                .texOffs(120, 34).addBox(1.8F, -0.49F, 2.382F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2167F, -0.3F, 0.222F))
                .texOffs(54, 30).addBox(3.3133F, -0.54F, 1.96F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1967F, -0.3F, -0.2F)),
                PartPose.offsetAndRotation(2.9F, -1.5F, -3.2F, -1.4128F, -1.507F, -0.3218F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(82, 34).addBox(-0.02F, -0.5F, -1.036F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.05F, -0.1F))
                .texOffs(30, 21).addBox(0.16F, -0.54F, 0.548F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.16F, -0.34F, -0.1F))
                .texOffs(80, 25).addBox(1.56F, -0.5F, 0.328F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.16F, -0.34F, 0.22F))
                .texOffs(62, 30).addBox(2.96F, -0.54F, -0.492F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.16F, -0.34F, -0.06F)),
                PartPose.offsetAndRotation(4.6F, 0.0F, 0.0F, 0.4813F, -1.4572F, 2.6779F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(54, 34).addBox(-4.65F, -0.5F, -1.09F, 5.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F, 0.05F, -0.01F))
                .texOffs(68, 34).addBox(-4.78F, -0.5F, 0.62F, 5.0F, 1.0F, 2.0F, new CubeDeformation(-0.22F, -0.1F, -0.1F))
                .texOffs(0, 35).addBox(-1.2667F, -0.54F, 2.304F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2167F, -0.3F, 0.144F))
                .texOffs(6, 35).addBox(-2.8F, -0.49F, 2.382F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2167F, -0.3F, 0.222F))
                .texOffs(102, 30).addBox(-4.3133F, -0.54F, 1.96F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.1967F, -0.3F, -0.2F)),
                PartPose.offsetAndRotation(-2.9F, -1.5F, -3.2F, -1.4128F, 1.507F, 0.3218F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(92, 34).addBox(-2.98F, -0.5F, -1.036F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.05F, -0.1F))
                .texOffs(12, 22).addBox(-1.16F, -0.54F, 0.548F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.16F, -0.34F, -0.1F))
                .texOffs(90, 25).addBox(-2.56F, -0.5F, 0.328F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.16F, -0.34F, 0.22F))
                .texOffs(110, 30).addBox(-3.96F, -0.54F, -0.492F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.16F, -0.34F, -0.06F)),
                PartPose.offsetAndRotation(-4.6F, 0.0F, 0.0F, -0.4408F, 1.4572F, 2.6779F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.8F, 6.0F, 0.36F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(66, 19).addBox(-1.0F, -0.5F, 0.0992F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.25F, -0.38F, 0.0992F))
                .texOffs(12, 35).addBox(-0.5F, -0.5F, 5.1092F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.02F, -0.42F, 0.0108F)),
                PartPose.offsetAndRotation(-1.12F, 0.4F, 0.0F, 0.0F, 0.2F, 0.0F));
        tail.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(102, 9).addBox(-1.0F, -0.5F, 0.0128F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F, -0.38F, 0.0128F))
                .texOffs(118, 30).addBox(-0.5F, -0.5F, 7.9861F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.02F, -0.42F, 0.0605F)),
                PartPose.offsetAndRotation(-0.7467F, 0.24F, 0.0F, 0.0F, 0.1333F, 0.0F));
        tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.0F, -0.5F, -0.0736F, 2.0F, 1.0F, 11.0F, new CubeDeformation(-0.25F, -0.38F, -0.0736F))
                .texOffs(100, 25).addBox(-0.5F, -0.5F, 10.8631F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.02F, -0.42F, 0.1103F)),
                PartPose.offsetAndRotation(-0.3733F, 0.08F, 0.0F, 0.0F, 0.0667F, 0.0F));
        tail.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.0F, -0.5F, -0.16F, 2.0F, 1.0F, 14.0F, new CubeDeformation(-0.25F, -0.38F, -0.16F))
                .texOffs(42, 25).addBox(-0.5F, -0.5F, 13.74F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.02F, -0.42F, 0.16F)),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-1.0F, -0.5F, -0.0736F, 2.0F, 1.0F, 11.0F, new CubeDeformation(-0.25F, -0.38F, -0.0736F))
                .texOffs(24, 27).addBox(-0.5F, -0.5F, 10.8631F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.02F, -0.42F, 0.1103F)),
                PartPose.offsetAndRotation(0.3733F, 0.16F, 0.0F, 0.0F, -0.0667F, 0.0F));
        tail.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(32, 12).addBox(-1.0F, -0.5F, 0.0128F, 2.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F, -0.38F, 0.0128F))
                .texOffs(34, 31).addBox(-0.5F, -0.5F, 7.9861F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.02F, -0.42F, 0.0605F)),
                PartPose.offsetAndRotation(0.7467F, 0.32F, 0.0F, 0.0F, -0.1333F, 0.0F));
        tail.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(80, 19).addBox(-1.0F, -0.5F, 0.0992F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.25F, -0.38F, 0.0992F))
                .texOffs(18, 35).addBox(-0.5F, -0.5F, 5.1092F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.02F, -0.42F, 0.0108F)),
                PartPose.offsetAndRotation(1.12F, 0.48F, 0.0F, 0.0F, -0.2F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float air = 0F;
        float peck = 0F;
        float young = 0F;
        if (entity instanceof EntityPheasant pheasant) {
            air = pheasant.getAirPose().get(partial);
            peck = pheasant.getPeckPose().get(partial);
            young = pheasant.isBaby() ? 1F : 0F;
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, air, peck, 0F, 0F, 0F, 0F, 0F, 0F, 0F, this.attackTime, young, 0F, AnimMath.seed(entity));
    }
}
