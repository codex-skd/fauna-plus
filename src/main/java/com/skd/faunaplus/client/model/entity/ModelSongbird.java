/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntitySongbird;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelSongbird<T extends LivingEntity> extends ModelBirdBase<T> {

    private static final Gait SONGBIRD = new Gait(Family.SONGBIRD, 1.6F, 2.5F, 0.5F, 0.8F, 0F, 0F, 1.05F, 0.7F, 0.5F, 2F, 0.95F, 1F);

    public ModelSongbird(ModelPart root) {
        super(root, SONGBIRD);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1.5F, -2.4F, -4.354F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.02F, -0.16F, -0.094F))
                .texOffs(12, 15).addBox(-2.5F, -1.4F, -4.354F, 5.0F, 3.0F, 2.0F, new CubeDeformation(-0.22F, 0.04F, -0.054F))
                .texOffs(0, 0).addBox(-2.0F, -3.0F, -2.946F, 4.0F, 6.0F, 4.0F, new CubeDeformation(-0.02F, 0.0F, 0.15F))
                .texOffs(16, 0).addBox(-3.0F, -2.0F, -2.946F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F, -0.02F, 0.11F))
                .texOffs(50, 7).addBox(-1.5F, -2.8F, 1.064F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.1236F, -0.1F, 0.204F))
                .texOffs(0, 20).addBox(-2.5F, -1.8F, 1.064F, 5.0F, 3.0F, 2.0F, new CubeDeformation(-0.04F, 0.0636F, 0.164F))
                .texOffs(30, 25).addBox(-1.0F, -2.1F, 2.956F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.18F, 0.06F, 0.032F))
                .texOffs(38, 25).addBox(-1.5F, -1.6F, 2.956F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.08F, -0.24F, -0.008F)),
                PartPose.offsetAndRotation(0.0F, 17.1753F, 0.0F, -0.42F, 0.0F, 0.0F));
        PartDefinition neck0 = body.addOrReplaceChild("neck0", CubeListBuilder.create()
                .texOffs(14, 20).addBox(-2.0F, -1.4F, -1.5F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, 0.16F, 0.04F))
                .texOffs(32, 8).addBox(-1.5F, -1.4F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.1F, 0.2F, 0.04F)),
                PartPose.offsetAndRotation(0.0F, -1.2F, -2.924F, 0.67F, 0.0F, 0.0F));
        PartDefinition head = neck0.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(16, 8).addBox(-2.0F, -3.5F, -2.5386F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.2F, 0.2F, 0.244F))
                .texOffs(36, 0).addBox(-1.5F, -4.1F, -2.5386F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.2F, 0.1F, -0.156F))
                .texOffs(48, 25).addBox(-1.5F, -3.6F, -3.3326F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.05F))
                .texOffs(58, 39).addBox(1.76F, -2.81F, -2.1157F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, 0.125F, 0.125F))
                .texOffs(0, 40).addBox(1.86F, -3.1538F, -2.4594F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.2188F, -0.2188F))
                .texOffs(54, 41).addBox(-2.76F, -2.81F, -2.1157F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, 0.125F, 0.125F))
                .texOffs(58, 41).addBox(-2.86F, -3.1538F, -2.4594F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.2188F, -0.2188F))
                .texOffs(46, 36).addBox(-0.5F, -2.1F, -4.4326F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, 0.0F, -0.25F))
                .texOffs(0, 42).addBox(-0.5F, -2.02F, -4.9826F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.17F, -0.17F, 0.0F))
                .texOffs(0, 34).addBox(-1.0F, -2.2F, -4.4826F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, 0.15F, -0.15F))
                .texOffs(4, 42).addBox(-0.5F, -2.1F, -5.0326F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F, -0.04F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -1.1F, 0.0F, -0.23F, 0.0F, 0.0F));
        head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(54, 39).addBox(-0.5F, -0.27F, -0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.02F, -0.27F, 0.15F))
                .texOffs(58, 33).addBox(-0.5F, -0.05F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.1F, -0.25F)),
                PartPose.offset(0.0F, -1.1F, -2.9826F));
        PartDefinition crest = head.addOrReplaceChild("crest", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, -1.2F, 0.1F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest0", CubeListBuilder.create()
                .texOffs(40, 36).addBox(-1.0F, -1.76F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.25F, 0.16F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, -0.4F, -0.5F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest1", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-1.0F, -2.56F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.03F, -0.04F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, 0.4F, -0.7F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest2", CubeListBuilder.create()
                .texOffs(58, 14).addBox(-1.0F, -3.36F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.19F, -0.24F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, 1.2F, -0.9F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest3", CubeListBuilder.create()
                .texOffs(58, 19).addBox(-0.5F, -3.66F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.09F, 0.06F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, 2.0F, -1.1F, 0.0F, 0.0F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(16, 42).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.225F, 0.225F)),
                PartPose.offset(1.9F, -2.31F, -1.6157F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(40, 42).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.225F, 0.225F)),
                PartPose.offset(-1.9F, -2.31F, -1.6157F));
        PartDefinition lLeg = body.addOrReplaceChild("lLeg", CubeListBuilder.create()
                .texOffs(56, 25).addBox(-1.0F, -0.81F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.045F, 0.054F))
                .texOffs(12, 42).addBox(-0.5F, 0.9725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.112F, 0.0225F, 0.214F)),
                PartPose.offsetAndRotation(1.2F, 1.8F, 0.5F, 0.92F, 0.0F, 0.0F));
        PartDefinition lShank = lLeg.addOrReplaceChild("lShank", CubeListBuilder.create()
                .texOffs(6, 30).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, -0.75F, 0.0F, 0.0F));
        PartDefinition lFoot = lShank.addOrReplaceChild("lFoot", CubeListBuilder.create()
                .texOffs(8, 42).addBox(-0.5F, -0.3F, 0.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.285F, -0.34F, 0.025F)),
                PartPose.offsetAndRotation(0.0F, 2.9F, 0.0F, 0.25F, 0.0F, 0.0F));
        lFoot.addOrReplaceChild("lToeA", CubeListBuilder.create()
                .texOffs(52, 36).addBox(-0.5F, -0.32F, -1.753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.26F, 0.053F))
                .texOffs(20, 42).addBox(-0.5F, -0.31F, -2.474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.31F, -0.206F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        lFoot.addOrReplaceChild("lToeB", CubeListBuilder.create()
                .texOffs(58, 36).addBox(-0.5F, -0.3F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.2F, 0.2F))
                .texOffs(24, 42).addBox(-0.5F, -0.27F, -2.768F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.27F, -0.206F)),
                PartPose.ZERO);
        lFoot.addOrReplaceChild("lToeC", CubeListBuilder.create()
                .texOffs(0, 37).addBox(-0.5F, -0.32F, -1.753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.3F, 0.053F))
                .texOffs(28, 42).addBox(-0.5F, -0.31F, -2.474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.35F, -0.206F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition rLeg = body.addOrReplaceChild("rLeg", CubeListBuilder.create()
                .texOffs(46, 29).addBox(-1.0F, -0.81F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.045F, 0.054F))
                .texOffs(36, 42).addBox(-0.5F, 0.9725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.112F, 0.0225F, 0.214F)),
                PartPose.offsetAndRotation(-1.2F, 1.8F, 0.5F, 0.92F, 0.0F, 0.0F));
        PartDefinition rShank = rLeg.addOrReplaceChild("rShank", CubeListBuilder.create()
                .texOffs(10, 30).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, 0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, -0.75F, 0.0F, 0.0F));
        PartDefinition rFoot = rShank.addOrReplaceChild("rFoot", CubeListBuilder.create()
                .texOffs(32, 42).addBox(-0.5F, -0.3F, 0.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.285F, -0.34F, 0.025F)),
                PartPose.offsetAndRotation(0.0F, 2.9F, 0.0F, 0.25F, 0.0F, 0.0F));
        rFoot.addOrReplaceChild("rToeA", CubeListBuilder.create()
                .texOffs(6, 39).addBox(-0.5F, -0.32F, -1.753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.26F, 0.053F))
                .texOffs(44, 42).addBox(-0.5F, -0.31F, -2.474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.31F, -0.206F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        rFoot.addOrReplaceChild("rToeB", CubeListBuilder.create()
                .texOffs(12, 39).addBox(-0.5F, -0.3F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.2F, 0.2F))
                .texOffs(48, 42).addBox(-0.5F, -0.27F, -2.768F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.27F, -0.206F)),
                PartPose.ZERO);
        rFoot.addOrReplaceChild("rToeC", CubeListBuilder.create()
                .texOffs(18, 39).addBox(-0.5F, -0.32F, -1.753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.3F, 0.053F))
                .texOffs(52, 43).addBox(-0.5F, -0.31F, -2.474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.35F, -0.206F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(14, 30).addBox(-0.344F, -0.5F, -1.075F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.044F, 0.05F, -0.175F))
                .texOffs(26, 30).addBox(-0.214F, -0.5F, 0.35F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.214F, -0.1F, -0.25F))
                .texOffs(8, 36).addBox(-0.097F, -0.54F, 1.6892F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.147F, -0.3F, -0.1108F))
                .texOffs(16, 36).addBox(1.689F, -0.49F, 1.746F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.167F, -0.3F, -0.054F)),
                PartPose.offsetAndRotation(2.9F, -1.32F, -2.58F, -1.4128F, -1.507F, -0.3218F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(38, 33).addBox(-0.2552F, -0.5F, -1.03F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.0552F, -0.05F, -0.25F))
                .texOffs(28, 20).addBox(0.062F, -0.54F, 0.69F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.062F, -0.34F, 0.15F))
                .texOffs(38, 20).addBox(1.266F, -0.5F, 0.0788F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.062F, -0.34F, -0.0112F))
                .texOffs(38, 29).addBox(2.47F, -0.54F, -0.57F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.062F, -0.34F, -0.21F)),
                PartPose.offsetAndRotation(3.612F, 0.0F, 0.0F, 0.4813F, -1.4572F, 2.6779F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(14, 33).addBox(-3.656F, -0.5F, -1.075F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.044F, 0.05F, -0.175F))
                .texOffs(26, 33).addBox(-3.786F, -0.5F, 0.35F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.214F, -0.1F, -0.25F))
                .texOffs(24, 36).addBox(-1.903F, -0.54F, 1.6892F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.147F, -0.3F, -0.1108F))
                .texOffs(32, 36).addBox(-3.689F, -0.49F, 1.746F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.167F, -0.3F, -0.054F)),
                PartPose.offsetAndRotation(-2.9F, -1.32F, -2.58F, -1.4128F, 1.507F, 0.3218F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(48, 33).addBox(-2.7448F, -0.5F, -1.03F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.0552F, -0.05F, -0.25F))
                .texOffs(48, 20).addBox(-1.062F, -0.54F, 0.69F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.062F, -0.34F, 0.15F))
                .texOffs(0, 25).addBox(-2.266F, -0.5F, 0.0788F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.062F, -0.34F, -0.0112F))
                .texOffs(54, 29).addBox(-3.47F, -0.54F, -0.57F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.062F, -0.34F, -0.21F)),
                PartPose.offsetAndRotation(-3.612F, 0.0F, 0.0F, -0.4408F, 1.4572F, 2.6779F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -0.9F, 4.3F, 0.52F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(10, 25).addBox(-0.5F, -0.5F, 0.052F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.15F, -0.38F, 0.052F))
                .texOffs(24, 39).addBox(-0.5F, -0.5F, 3.802F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.084F, -0.42F, -0.202F)),
                PartPose.offsetAndRotation(-0.85F, 0.24F, 0.0F, 0.0F, 0.1F, 0.0F));
        tail.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 10).addBox(-0.5F, -0.5F, -0.106F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.15F, -0.38F, -0.106F))
                .texOffs(30, 39).addBox(-0.5F, -0.5F, 4.619F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.084F, -0.42F, -0.069F)),
                PartPose.offsetAndRotation(-0.425F, 0.08F, 0.0F, 0.0F, 0.05F, 0.0F));
        tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(32, 14).addBox(-0.5F, -0.5F, 0.236F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.15F, -0.38F, 0.236F))
                .texOffs(36, 39).addBox(-0.5F, -0.5F, 5.436F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.084F, -0.42F, 0.064F)),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(44, 14).addBox(-0.5F, -0.5F, -0.106F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.15F, -0.38F, -0.106F))
                .texOffs(42, 39).addBox(-0.5F, -0.5F, 4.619F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.084F, -0.42F, -0.069F)),
                PartPose.offsetAndRotation(0.425F, 0.16F, 0.0F, 0.0F, -0.05F, 0.0F));
        tail.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(20, 25).addBox(-0.5F, -0.5F, 0.052F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.15F, -0.38F, 0.052F))
                .texOffs(48, 39).addBox(-0.5F, -0.5F, 3.802F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.084F, -0.42F, -0.202F)),
                PartPose.offsetAndRotation(0.85F, 0.32F, 0.0F, 0.0F, -0.1F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float air = 0F;
        if (entity instanceof EntitySongbird bird) {
            air = bird.getAirPose().get(partial);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, air, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, this.attackTime, 0F, 0F, AnimMath.seed(entity));
    }
}
