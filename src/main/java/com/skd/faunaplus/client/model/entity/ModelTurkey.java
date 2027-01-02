/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityTurkey;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelTurkey<T extends LivingEntity> extends ModelBirdBase<T> {

    private static final Gait TURKEY = new Gait(Family.FOWL, 1.1F, 1.5F, 0.5F, 0.8F, 0.16F, 0.05F, 0.9F, 2.25F, 0.95F, 1F, 0.9F, 0F);

    public ModelTurkey(ModelPart root) {
        super(root, TURKEY);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-2.0F, -2.76F, -6.0F, 4.0F, 6.0F, 3.0F, new CubeDeformation(-0.02F, 0.16F, -0.24F))
                .texOffs(66, 30).addBox(-3.0F, -1.8F, -6.0F, 6.0F, 4.0F, 3.0F, new CubeDeformation(0.0F, 0.18F, -0.2F))
                .texOffs(0, 0).addBox(-3.0F, -4.5F, -4.2F, 6.0F, 9.0F, 6.0F, new CubeDeformation(-0.228F, -0.1F, -0.04F))
                .texOffs(24, 0).addBox(-4.0F, -3.0F, -4.2F, 8.0F, 6.0F, 6.0F, new CubeDeformation(0.2F, -0.028F, 0.0F))
                .texOffs(52, 0).addBox(-2.5F, -4.0F, 0.9F, 5.0F, 7.0F, 4.0F, new CubeDeformation(0.008F, 0.2F, -0.1F))
                .texOffs(22, 22).addBox(-4.0F, -3.0F, 0.9F, 8.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F, -0.092F, -0.14F))
                .texOffs(112, 27).addBox(-1.5F, -3.7F, 4.2F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.15F, 0.0F, -0.2F))
                .texOffs(94, 30).addBox(-2.5F, -2.7F, 4.2F, 5.0F, 3.0F, 3.0F, new CubeDeformation(-0.04F, 0.15F, -0.24F)),
                PartPose.offsetAndRotation(0.0F, 12.4689F, 0.0F, -0.34F, 0.0F, 0.0F));
        PartDefinition neck0 = body.addOrReplaceChild("neck0", CubeListBuilder.create()
                .texOffs(110, 35).addBox(-1.5F, -3.4F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.2F, 0.2F, 0.2F))
                .texOffs(84, 30).addBox(-1.0F, -3.4F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, 0.16F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -2.0F, -4.4F, 0.89F, 0.0F, 0.0F));
        PartDefinition neck1 = neck0.addOrReplaceChild("neck1", CubeListBuilder.create()
                .texOffs(102, 36).addBox(-1.0F, -3.35F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.15F, 0.15F, 0.2F))
                .texOffs(12, 34).addBox(-0.5F, -3.35F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.15F, 0.11F, 0.2F))
                .texOffs(44, 50).addBox(0.4F, -1.3F, -2.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, 0.2F, 0.0F))
                .texOffs(48, 50).addBox(0.32F, 0.5F, -2.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.02F, -0.2F, -0.1F))
                .texOffs(52, 50).addBox(-1.4F, -1.3F, -2.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, 0.2F, 0.0F))
                .texOffs(56, 50).addBox(-1.32F, 0.5F, -2.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.02F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -3.1F, 0.0F, -0.5F, 0.0F, 0.0F));
        PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create()
                .texOffs(10, 40).addBox(-1.0F, -3.05F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.05F, -0.15F, 0.0F))
                .texOffs(120, 35).addBox(-0.5F, -3.05F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.05F, -0.19F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.05F, 0.0F, 0.0F));
        PartDefinition head = neck2.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(18, 37).addBox(-1.5F, -2.3F, -1.908F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F, 0.0F, 0.2F))
                .texOffs(56, 31).addBox(-1.0F, -2.9F, -1.908F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, -0.1F, -0.2F))
                .texOffs(120, 49).addBox(-1.0F, -2.4F, -2.658F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.05F))
                .texOffs(68, 50).addBox(0.86F, -2.068F, -1.724F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, 0.0F, 0.0F))
                .texOffs(72, 50).addBox(0.96F, -2.343F, -1.999F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.275F, -0.275F))
                .texOffs(76, 50).addBox(-1.86F, -2.068F, -1.724F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, 0.0F, 0.0F))
                .texOffs(80, 50).addBox(-1.96F, -2.343F, -1.999F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.275F, -0.275F))
                .texOffs(84, 50).addBox(-0.5F, -1.75F, -3.308F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.05F, 0.2F))
                .texOffs(88, 50).addBox(-0.5F, -1.5F, -4.258F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, -0.05F))
                .texOffs(40, 50).addBox(-0.5F, -0.5F, -2.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.05F, 0.1F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, -2.4F, 0.0F, -0.02F, 0.0F, 0.0F));
        head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(60, 50).addBox(-0.5F, -0.25F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.25F, 0.16F)),
                PartPose.offset(0.0F, -0.95F, -2.308F));
        head.addOrReplaceChild("snood", CubeListBuilder.create()
                .texOffs(88, 46).addBox(-0.5F, -0.3F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.0F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -2.2F, -2.7F, 0.1F, 0.0F, 0.3F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(0, 52).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.1F, 0.1F)),
                PartPose.offset(1.0F, -1.568F, -1.224F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(60, 52).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.1F, 0.1F)),
                PartPose.offset(-1.0F, -1.568F, -1.224F));
        PartDefinition lLeg = body.addOrReplaceChild("lLeg", CubeListBuilder.create()
                .texOffs(114, 9).addBox(-1.5F, -2.08F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.1F, -0.19F, -0.016F))
                .texOffs(30, 37).addBox(-1.0F, 2.255F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.152F, 0.155F, -0.156F)),
                PartPose.offsetAndRotation(2.3F, 2.4F, 0.4F, 0.7F, 0.0F, 0.0F));
        PartDefinition lShank = lLeg.addOrReplaceChild("lShank", CubeListBuilder.create()
                .texOffs(94, 36).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F, 0.15F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 4.2F, 0.0F, -0.56F, 0.0F, 0.0F));
        PartDefinition lFoot = lShank.addOrReplaceChild("lFoot", CubeListBuilder.create()
                .texOffs(28, 50).addBox(-0.5F, -0.3F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.115F, -0.34F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 4.8F, 0.0F, 0.2F, 0.0F, 0.0F));
        lFoot.addOrReplaceChild("lToeA", CubeListBuilder.create()
                .texOffs(120, 41).addBox(-0.5F, -0.32F, -2.726F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.075F, -0.26F, 0.026F))
                .texOffs(4, 52).addBox(-0.5F, -0.31F, -3.508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.245F, -0.31F, -0.052F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        lFoot.addOrReplaceChild("lToeB", CubeListBuilder.create()
                .texOffs(40, 37).addBox(-0.5F, -0.3F, -3.45F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.075F, -0.2F, -0.25F))
                .texOffs(8, 52).addBox(-0.5F, -0.27F, -3.956F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.245F, -0.27F, -0.052F)),
                PartPose.ZERO);
        lFoot.addOrReplaceChild("lToeC", CubeListBuilder.create()
                .texOffs(94, 42).addBox(-0.5F, -0.32F, -2.726F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.075F, -0.3F, 0.026F))
                .texOffs(12, 52).addBox(-0.5F, -0.31F, -3.508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.245F, -0.35F, -0.052F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition rLeg = body.addOrReplaceChild("rLeg", CubeListBuilder.create()
                .texOffs(114, 18).addBox(-1.5F, -2.08F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.1F, -0.19F, -0.016F))
                .texOffs(60, 37).addBox(-1.0F, 2.255F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.152F, 0.155F, -0.156F)),
                PartPose.offsetAndRotation(-2.3F, 2.4F, 0.4F, 0.7F, 0.0F, 0.0F));
        PartDefinition rShank = rLeg.addOrReplaceChild("rShank", CubeListBuilder.create()
                .texOffs(98, 36).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F, 0.15F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 4.2F, 0.0F, -0.56F, 0.0F, 0.0F));
        PartDefinition rFoot = rShank.addOrReplaceChild("rFoot", CubeListBuilder.create()
                .texOffs(34, 50).addBox(-0.5F, -0.3F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.115F, -0.34F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 4.8F, 0.0F, 0.2F, 0.0F, 0.0F));
        rFoot.addOrReplaceChild("rToeA", CubeListBuilder.create()
                .texOffs(8, 45).addBox(-0.5F, -0.32F, -2.726F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.075F, -0.26F, 0.026F))
                .texOffs(64, 52).addBox(-0.5F, -0.31F, -3.508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.245F, -0.31F, -0.052F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        rFoot.addOrReplaceChild("rToeB", CubeListBuilder.create()
                .texOffs(70, 37).addBox(-0.5F, -0.3F, -3.45F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.075F, -0.2F, -0.25F))
                .texOffs(68, 52).addBox(-0.5F, -0.27F, -3.956F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.245F, -0.27F, -0.052F)),
                PartPose.ZERO);
        rFoot.addOrReplaceChild("rToeC", CubeListBuilder.create()
                .texOffs(102, 45).addBox(-0.5F, -0.32F, -2.726F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.075F, -0.3F, 0.026F))
                .texOffs(72, 52).addBox(-0.5F, -0.31F, -3.508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.245F, -0.35F, -0.052F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(102, 41).addBox(-0.35F, -0.5F, -1.615F, 6.0F, 1.0F, 3.0F, new CubeDeformation(-0.05F, 0.05F, -0.235F))
                .texOffs(0, 49).addBox(-0.22F, -0.5F, 1.07F, 6.0F, 1.0F, 2.0F, new CubeDeformation(-0.22F, -0.1F, 0.15F))
                .texOffs(34, 42).addBox(-0.0667F, -0.54F, 2.668F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1167F, -0.3F, -0.092F))
                .texOffs(44, 42).addBox(1.8F, -0.49F, 2.764F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1167F, -0.3F, 0.004F))
                .texOffs(54, 42).addBox(3.6467F, -0.54F, 2.86F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1367F, -0.3F, 0.1F)),
                PartPose.offsetAndRotation(3.9F, -2.0F, -3.6F, -1.4128F, -1.507F, -0.3218F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(108, 49).addBox(-0.28F, -0.5F, -1.046F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.08F, -0.05F, 0.15F))
                .texOffs(20, 31).addBox(0.06F, -0.54F, 0.828F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.06F, -0.34F, 0.0F))
                .texOffs(32, 31).addBox(1.26F, -0.5F, 0.3124F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.06F, -0.34F, -0.0556F))
                .texOffs(50, 37).addBox(2.46F, -0.54F, 0.0191F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.06F, -0.34F, 0.1111F))
                .texOffs(0, 45).addBox(3.66F, -0.5F, -0.552F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.06F, -0.34F, 0.0F)),
                PartPose.offsetAndRotation(5.6F, 0.0F, 0.0F, 0.4813F, -1.4572F, 2.6779F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(16, 42).addBox(-5.65F, -0.5F, -1.615F, 6.0F, 1.0F, 3.0F, new CubeDeformation(-0.05F, 0.05F, -0.235F))
                .texOffs(92, 49).addBox(-5.78F, -0.5F, 1.07F, 6.0F, 1.0F, 2.0F, new CubeDeformation(-0.22F, -0.1F, 0.15F))
                .texOffs(64, 42).addBox(-1.9333F, -0.54F, 2.668F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1167F, -0.3F, -0.092F))
                .texOffs(74, 42).addBox(-3.8F, -0.49F, 2.764F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1167F, -0.3F, 0.004F))
                .texOffs(84, 42).addBox(-5.6467F, -0.54F, 2.86F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1367F, -0.3F, 0.1F)),
                PartPose.offsetAndRotation(-3.9F, -2.0F, -3.6F, -1.4128F, 1.507F, 0.3218F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(16, 50).addBox(-3.72F, -0.5F, -1.046F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.08F, -0.05F, 0.15F))
                .texOffs(44, 31).addBox(-1.06F, -0.54F, 0.828F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.06F, -0.34F, 0.0F))
                .texOffs(0, 34).addBox(-2.26F, -0.5F, 0.3124F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.06F, -0.34F, -0.0556F))
                .texOffs(80, 37).addBox(-3.46F, -0.54F, 0.0191F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.06F, -0.34F, 0.1111F))
                .texOffs(110, 45).addBox(-4.66F, -0.5F, -0.552F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.06F, -0.34F, 0.0F)),
                PartPose.offsetAndRotation(-5.6F, 0.0F, 0.0F, -0.4408F, 1.4572F, 2.6779F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -2.4F, 6.0F, 0.06F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(46, 22).addBox(-1.0F, -0.5F, 0.23F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.1F, -0.38F, 0.23F))
                .texOffs(118, 45).addBox(-0.5F, -0.5F, 8.505F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.145F)),
                PartPose.offsetAndRotation(-1.98F, 0.72F, 0.0F, 0.0F, 0.22F, 0.0F));
        tail.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-1.0F, -0.5F, -0.216F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, -0.216F))
                .texOffs(16, 46).addBox(-0.5F, -0.5F, 8.634F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.166F)),
                PartPose.offsetAndRotation(-1.584F, 0.56F, 0.0F, 0.0F, 0.176F, 0.0F));
        tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1.0F, -0.5F, -0.162F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, -0.162F))
                .texOffs(32, 46).addBox(-0.5F, -0.5F, 8.763F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.187F)),
                PartPose.offsetAndRotation(-1.188F, 0.4F, 0.0F, 0.0F, 0.132F, 0.0F));
        tail.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(70, 10).addBox(-1.0F, -0.5F, -0.108F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, -0.108F))
                .texOffs(40, 46).addBox(-0.5F, -0.5F, 8.892F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.208F)),
                PartPose.offsetAndRotation(-0.792F, 0.24F, 0.0F, 0.0F, 0.088F, 0.0F));
        tail.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(92, 10).addBox(-1.0F, -0.5F, -0.054F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, -0.054F))
                .texOffs(48, 46).addBox(-0.5F, -0.5F, 9.021F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.229F)),
                PartPose.offsetAndRotation(-0.396F, 0.08F, 0.0F, 0.0F, 0.044F, 0.0F));
        tail.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(24, 12).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, 0.0F))
                .texOffs(0, 40).addBox(-0.5F, -0.5F, 8.65F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.204F, -0.42F, -0.25F)),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(46, 12).addBox(-1.0F, -0.5F, -0.054F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, -0.054F))
                .texOffs(56, 46).addBox(-0.5F, -0.5F, 9.021F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.229F)),
                PartPose.offsetAndRotation(0.396F, 0.16F, 0.0F, 0.0F, -0.044F, 0.0F));
        tail.addOrReplaceChild("tail7", CubeListBuilder.create()
                .texOffs(0, 15).addBox(-1.0F, -0.5F, -0.108F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, -0.108F))
                .texOffs(64, 46).addBox(-0.5F, -0.5F, 8.892F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.208F)),
                PartPose.offsetAndRotation(0.792F, 0.32F, 0.0F, 0.0F, -0.088F, 0.0F));
        tail.addOrReplaceChild("tail8", CubeListBuilder.create()
                .texOffs(68, 20).addBox(-1.0F, -0.5F, -0.162F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, -0.162F))
                .texOffs(72, 46).addBox(-0.5F, -0.5F, 8.763F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.187F)),
                PartPose.offsetAndRotation(1.188F, 0.48F, 0.0F, 0.0F, -0.132F, 0.0F));
        tail.addOrReplaceChild("tail9", CubeListBuilder.create()
                .texOffs(90, 20).addBox(-1.0F, -0.5F, -0.216F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.1F, -0.38F, -0.216F))
                .texOffs(80, 46).addBox(-0.5F, -0.5F, 8.634F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.166F)),
                PartPose.offsetAndRotation(1.584F, 0.64F, 0.0F, 0.0F, -0.176F, 0.0F));
        tail.addOrReplaceChild("tail10", CubeListBuilder.create()
                .texOffs(0, 25).addBox(-1.0F, -0.5F, 0.23F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.1F, -0.38F, 0.23F))
                .texOffs(24, 46).addBox(-0.5F, -0.5F, 8.505F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.204F, -0.42F, 0.145F)),
                PartPose.offsetAndRotation(1.98F, 0.8F, 0.0F, 0.0F, -0.22F, 0.0F));
        body.addOrReplaceChild("beard", CubeListBuilder.create()
                .texOffs(124, 27).addBox(-0.5F, -0.25F, -0.55F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F, -0.25F, -0.05F))
                .texOffs(64, 50).addBox(-0.5F, 5.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -5.6F, 0.46F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float air = 0F;
        float peck = 0F;
        float strut = 0F;
        float young = 0F;
        if (entity instanceof EntityTurkey turkey) {
            air = turkey.getAirPose().get(partial);
            peck = turkey.getPeckPose().get(partial);
            strut = turkey.getStrutPose().get(partial);
            young = turkey.isBaby() ? 1F : 0F;
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, air, peck, strut, 0F, 0F, 0F, 0F, 0F, 0F, this.attackTime, young, 0F, AnimMath.seed(entity));
    }
}
