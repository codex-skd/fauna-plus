/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityGoose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelGoose<T extends LivingEntity> extends ModelBirdBase<T> {

    private static final Gait GOOSE = new Gait(Family.GOOSE, 1.2F, 1.5F, 0.5F, 0.7F, 0.05F, 0.11F, 0.4F, 2F, 0.7F, 0.8F, 0.9F, 0F);

    public ModelGoose(ModelPart root) {
        super(root, GOOSE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-2.0F, -3.6F, -7.2F, 4.0F, 6.0F, 3.0F, new CubeDeformation(-0.218F, -0.2F, -0.24F))
                .texOffs(96, 8).addBox(-2.5F, -2.6F, -7.2F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, -0.118F, -0.2F))
                .texOffs(0, 0).addBox(-2.5F, -4.0F, -5.4F, 5.0F, 8.0F, 7.0F, new CubeDeformation(0.14F, -0.1F, 0.0F))
                .texOffs(24, 0).addBox(-4.0F, -2.5F, -5.4F, 8.0F, 5.0F, 7.0F, new CubeDeformation(0.0F, 0.04F, -0.04F))
                .texOffs(54, 0).addBox(-2.5F, -3.9F, 1.0F, 5.0F, 7.0F, 4.0F, new CubeDeformation(-0.124F, -0.2F, 0.2F))
                .texOffs(86, 0).addBox(-3.5F, -2.4F, 1.0F, 7.0F, 4.0F, 4.0F, new CubeDeformation(0.1F, 0.076F, 0.16F))
                .texOffs(110, 15).addBox(-1.5F, -3.0F, 4.8F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.15F, 0.2F, 0.2F))
                .texOffs(68, 16).addBox(-2.5F, -2.5F, 4.8F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, -0.15F, 0.16F))
                .texOffs(66, 22).addBox(-2.5F, 3.1F, 3.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 15.1357F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition neck0 = body.addOrReplaceChild("neck0", CubeListBuilder.create()
                .texOffs(24, 12).addBox(-2.0F, -3.35F, -1.5F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.15F, 0.15F, -0.1F))
                .texOffs(108, 0).addBox(-1.5F, -3.35F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.15F, 0.11F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -1.4F, -5.4F, 0.87F, 0.0F, 0.0F));
        PartDefinition neck1 = neck0.addOrReplaceChild("neck1", CubeListBuilder.create()
                .texOffs(14, 15).addBox(-1.5F, -4.15F, -1.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.19F, -0.05F, -0.1F))
                .texOffs(86, 8).addBox(-1.0F, -4.15F, -1.5F, 2.0F, 5.0F, 3.0F, new CubeDeformation(-0.15F, -0.09F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.87F, 0.0F, 0.0F));
        PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create()
                .texOffs(0, 22).addBox(-1.0F, -3.35F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.25F, 0.15F, -0.25F))
                .texOffs(8, 22).addBox(-1.0F, -3.35F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.25F, 0.11F, 0.25F)),
                PartPose.offsetAndRotation(0.0F, -3.6F, 0.0F, 0.22F, 0.0F, 0.0F));
        PartDefinition head = neck2.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(52, 18).addBox(-1.5F, -2.45F, -2.48F, 3.0F, 2.0F, 4.0F, new CubeDeformation(-0.05F, 0.15F, 0.0F))
                .texOffs(36, 19).addBox(-1.0F, -3.05F, -1.98F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.05F, 0.05F, 0.1F))
                .texOffs(56, 32).addBox(-1.0F, -2.55F, -3.03F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.05F, -0.05F))
                .texOffs(68, 35).addBox(1.01F, -2.422F, -1.94F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, -0.025F, -0.025F))
                .texOffs(72, 35).addBox(1.11F, -2.6832F, -2.2012F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.2863F, -0.2863F))
                .texOffs(76, 35).addBox(-2.01F, -2.422F, -1.94F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, -0.025F, -0.025F))
                .texOffs(80, 35).addBox(-2.11F, -2.6832F, -2.2012F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.2863F, -0.2863F))
                .texOffs(76, 27).addBox(-1.0F, -2.45F, -4.28F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, -0.25F, -0.1F))
                .texOffs(62, 35).addBox(-1.0F, -1.72F, -5.18F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.02F, 0.2F))
                .texOffs(84, 35).addBox(-0.5F, -2.3F, -5.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.25F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.02F, 0.0F, 0.0F));
        head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(32, 33).addBox(-1.0F, -0.25F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.25F, 0.2F)),
                PartPose.offset(0.0F, -0.75F, -2.68F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(88, 35).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.075F, 0.075F)),
                PartPose.offset(1.15F, -1.922F, -1.44F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(16, 36).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.075F, 0.075F)),
                PartPose.offset(-1.15F, -1.922F, -1.44F));
        PartDefinition lLeg = body.addOrReplaceChild("lLeg", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5F, -1.21F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.05F, 0.095F, -0.202F))
                .texOffs(108, 27).addBox(-1.0F, 1.2475F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.044F, -0.2025F, 0.218F)),
                PartPose.offsetAndRotation(2.0F, 2.6F, 0.6F, 0.44F, 0.0F, 0.0F));
        PartDefinition lShank = lLeg.addOrReplaceChild("lShank", CubeListBuilder.create()
                .texOffs(122, 15).addBox(-0.5F, -0.55F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F, -0.25F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 2.9F, 0.0F, -0.44F, 0.0F, 0.0F));
        lShank.addOrReplaceChild("lFoot", CubeListBuilder.create()
                .texOffs(116, 22).addBox(-1.0F, -0.32F, -2.07F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.24F, -0.32F, -0.17F))
                .texOffs(118, 34).addBox(-1.5F, -0.24F, -3.318F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.132F, -0.34F, -0.05F))
                .texOffs(46, 35).addBox(-1.5F, -0.24F, -3.768F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.21F, -0.39F, 0.032F))
                .texOffs(84, 27).addBox(-1.868F, -0.39F, -4.03F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0325F, -0.29F, 0.02F))
                .texOffs(92, 27).addBox(-0.5F, -0.39F, -4.03F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0325F, -0.29F, 0.02F))
                .texOffs(100, 27).addBox(0.868F, -0.39F, -4.03F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0325F, -0.29F, 0.02F))
                .texOffs(10, 35).addBox(-0.5F, -0.3F, -0.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0325F, -0.22F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.12F, 0.0F, 0.0F));
        PartDefinition rLeg = body.addOrReplaceChild("rLeg", CubeListBuilder.create()
                .texOffs(38, 12).addBox(-1.5F, -1.21F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.05F, 0.095F, -0.202F))
                .texOffs(116, 30).addBox(-1.0F, 1.2475F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.044F, -0.2025F, 0.218F)),
                PartPose.offsetAndRotation(-2.0F, 2.6F, 0.6F, 0.44F, 0.0F, 0.0F));
        PartDefinition rShank = rLeg.addOrReplaceChild("rShank", CubeListBuilder.create()
                .texOffs(46, 19).addBox(-0.5F, -0.55F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.05F, -0.25F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 2.9F, 0.0F, -0.44F, 0.0F, 0.0F));
        rShank.addOrReplaceChild("rFoot", CubeListBuilder.create()
                .texOffs(46, 24).addBox(-1.0F, -0.32F, -2.07F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.24F, -0.32F, -0.17F))
                .texOffs(0, 35).addBox(-1.5F, -0.24F, -3.318F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.132F, -0.34F, -0.05F))
                .texOffs(54, 35).addBox(-1.5F, -0.24F, -3.768F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.21F, -0.39F, 0.032F))
                .texOffs(16, 29).addBox(-1.868F, -0.39F, -4.03F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0325F, -0.29F, 0.02F))
                .texOffs(24, 29).addBox(-0.5F, -0.39F, -4.03F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0325F, -0.29F, 0.02F))
                .texOffs(32, 29).addBox(0.868F, -0.39F, -4.03F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0325F, -0.29F, 0.02F))
                .texOffs(40, 35).addBox(-0.5F, -0.3F, -0.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0325F, -0.22F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.12F, 0.0F, 0.0F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(94, 31).addBox(-0.05F, -0.5F, -1.11F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.25F, 0.05F, 0.21F))
                .texOffs(0, 32).addBox(0.08F, -0.5F, 0.98F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.08F, -0.1F, 0.1F))
                .texOffs(0, 28).addBox(0.275F, -0.54F, 2.452F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.225F, -0.3F, -0.188F))
                .texOffs(8, 28).addBox(1.825F, -0.49F, 2.548F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.225F, -0.3F, -0.092F))
                .texOffs(46, 28).addBox(3.375F, -0.54F, 2.644F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.225F, -0.3F, 0.004F))
                .texOffs(54, 28).addBox(4.905F, -0.49F, 2.74F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.205F, -0.3F, 0.1F)),
                PartPose.offsetAndRotation(3.8F, -1.6F, -3.8F, -1.4128F, -1.507F, -0.3218F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(94, 34).addBox(-0.2F, -0.5F, -1.044F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.05F, 0.1F))
                .texOffs(72, 9).addBox(0.085F, -0.54F, 0.992F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.085F, -0.34F, 0.2F))
                .texOffs(54, 11).addBox(1.335F, -0.5F, 0.4809F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.085F, -0.34F, 0.1289F))
                .texOffs(84, 16).addBox(2.585F, -0.54F, 0.1142F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.085F, -0.34F, 0.2022F))
                .texOffs(96, 22).addBox(3.835F, -0.5F, -0.608F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.085F, -0.34F, -0.08F)),
                PartPose.offsetAndRotation(6.2F, 0.0F, 0.0F, 0.4813F, -1.4572F, 2.6779F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(40, 32).addBox(-5.95F, -0.5F, -1.11F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.25F, 0.05F, 0.21F))
                .texOffs(16, 33).addBox(-6.08F, -0.5F, 0.98F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.08F, -0.1F, 0.1F))
                .texOffs(62, 31).addBox(-1.275F, -0.54F, 2.452F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.225F, -0.3F, -0.188F))
                .texOffs(70, 31).addBox(-2.825F, -0.49F, 2.548F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.225F, -0.3F, -0.092F))
                .texOffs(78, 31).addBox(-4.375F, -0.54F, 2.644F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.225F, -0.3F, 0.004F))
                .texOffs(86, 31).addBox(-5.905F, -0.49F, 2.74F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.205F, -0.3F, 0.1F)),
                PartPose.offsetAndRotation(-3.8F, -1.6F, -3.8F, -1.4128F, 1.507F, 0.3218F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(106, 34).addBox(-3.8F, -0.5F, -1.044F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.05F, 0.1F))
                .texOffs(0, 15).addBox(-1.085F, -0.54F, 0.992F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.085F, -0.34F, 0.2F))
                .texOffs(96, 15).addBox(-2.335F, -0.5F, 0.4809F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.085F, -0.34F, 0.1289F))
                .texOffs(24, 19).addBox(-3.585F, -0.54F, 0.1142F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.085F, -0.34F, 0.2022F))
                .texOffs(106, 22).addBox(-4.835F, -0.5F, -0.608F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.085F, -0.34F, -0.08F)),
                PartPose.offsetAndRotation(-6.2F, 0.0F, 0.0F, -0.4408F, 1.4572F, 2.6779F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.7F, 7.4F, 0.28F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(56, 24).addBox(-1.0F, -0.5F, -0.15F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.38F, -0.15F))
                .texOffs(20, 36).addBox(-0.5F, -0.5F, 2.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, -0.42F, 0.025F)),
                PartPose.offsetAndRotation(-1.75F, 0.4F, 0.0F, 0.0F, 0.3F, 0.0F));
        tail.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(16, 25).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.38F, 0.0F))
                .texOffs(24, 36).addBox(-0.5F, -0.5F, 2.9833F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, -0.42F, 0.0833F)),
                PartPose.offsetAndRotation(-1.1667F, 0.24F, 0.0F, 0.0F, 0.2F, 0.0F));
        tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(26, 25).addBox(-1.0F, -0.5F, 0.15F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.38F, 0.15F))
                .texOffs(28, 36).addBox(-0.5F, -0.5F, 3.3417F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, -0.42F, 0.1417F)),
                PartPose.offsetAndRotation(-0.5833F, 0.08F, 0.0F, 0.0F, 0.1F, 0.0F));
        tail.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(84, 22).addBox(-1.0F, -0.5F, -0.2F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F, -0.38F, -0.2F))
                .texOffs(32, 36).addBox(-0.5F, -0.5F, 3.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, -0.42F, 0.2F)),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(36, 25).addBox(-1.0F, -0.5F, 0.15F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.38F, 0.15F))
                .texOffs(36, 36).addBox(-0.5F, -0.5F, 3.3417F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, -0.42F, 0.1417F)),
                PartPose.offsetAndRotation(0.5833F, 0.16F, 0.0F, 0.0F, -0.1F, 0.0F));
        tail.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(116, 26).addBox(-1.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.38F, 0.0F))
                .texOffs(46, 37).addBox(-0.5F, -0.5F, 2.9833F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, -0.42F, 0.0833F)),
                PartPose.offsetAndRotation(1.1667F, 0.32F, 0.0F, 0.0F, -0.2F, 0.0F));
        tail.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(66, 27).addBox(-1.0F, -0.5F, -0.15F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.38F, -0.15F))
                .texOffs(50, 37).addBox(-0.5F, -0.5F, 2.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, -0.42F, 0.025F)),
                PartPose.offsetAndRotation(1.75F, 0.48F, 0.0F, 0.0F, -0.3F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float air = 0F;
        float hiss = 0F;
        float swim = 0F;
        float young = 0F;
        if (entity instanceof EntityGoose goose) {
            air = goose.getAirPose().get(partial);
            hiss = goose.getHissPose().get(partial);
            swim = goose.getSwimPose().get(partial);
            young = goose.isBaby() ? 1F : 0F;
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, air, 0F, 0F, hiss, swim, 0F, 0F, 0F, 0F, this.attackTime, young, 0F, AnimMath.seed(entity));
    }
}
