/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityHoatzin;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelHoatzin<T extends LivingEntity> extends ModelBAP<T> {

    private static final float[] L_WING_FOLD = {-1.4766F, -1.4681F, -0.1974F};
    private static final float[] R_WING_FOLD = {-1.4766F, 1.4681F, 0.1974F};
    private static final float[] L_TIP_FOLD = {0.0F, -1.1342F, 3.1416F};
    private static final float[] R_TIP_FOLD = {0.0F, 1.1342F, 3.1416F};

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart neckUpper;
    private final ModelPart head;
    private final ModelPart beak;
    private final ModelPart crest;
    private final ModelPart lWing;
    private final ModelPart rWing;
    private final ModelPart lWingTip;
    private final ModelPart rWingTip;
    private final ModelPart lLeg;
    private final ModelPart rLeg;
    private final ModelPart lShank;
    private final ModelPart rShank;
    private final ModelPart lFoot;
    private final ModelPart rFoot;
    private final ModelPart tail;
    private final ModelPart[] tailParts;
    private final ModelPart lLid;
    private final ModelPart rLid;

    public ModelHoatzin(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.neck = body.getChild("neck");
        this.neckUpper = neck.getChild("neckUpper");
        this.head = neckUpper.getChild("head");
        this.beak = head.getChild("beak");
        this.crest = head.getChild("crest");
        this.lWing = body.getChild("lWing");
        this.lWingTip = lWing.getChild("lWingTip");
        this.rWing = body.getChild("rWing");
        this.rWingTip = rWing.getChild("rWingTip");
        this.lLeg = body.getChild("lLeg");
        this.lShank = lLeg.getChild("lShank");
        this.lFoot = lShank.getChild("lFoot");
        this.rLeg = body.getChild("rLeg");
        this.rShank = rLeg.getChild("rShank");
        this.rFoot = rShank.getChild("rFoot");
        this.tail = body.getChild("tail");
        this.tailParts = new ModelPart[]{
                tail.getChild("tailm2"), tail.getChild("tailm1"), tail.getChild("tail0"),
                tail.getChild("tail1"), tail.getChild("tail2")
        };
        this.lLid = head.getChild("lLid");
        this.rLid = head.getChild("rLid");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(22, 0).addBox(-2.5F, -1.9F, -2.9F, 5.0F, 4.0F, 6.0F, new CubeDeformation(-0.1F, -0.2F, 0.2F))
                .texOffs(0, 0).addBox(-2.0F, -2.4F, -3.5F, 4.0F, 5.0F, 7.0F, new CubeDeformation(-0.2F, 0.0F, 0.1F))
                .texOffs(36, 19).addBox(-2.0F, -3.0F, -3.22F, 4.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F, 0.0F, -0.22F))
                .texOffs(40, 34).addBox(-2.0F, 1.9F, -2.4F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, 0.1F, 0.0F))
                .texOffs(44, 46).addBox(-1.5F, -1.6F, 3.4F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, 0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 16.6914F, 0.0F, -0.32F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(0, 21).addBox(-1.5F, -3.6875F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, -0.1125F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -1.0F, -2.8F, 0.72F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(0, 41).addBox(-1.0F, -3.325F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.1F, -0.075F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -3.25F, 0.0F, -0.36F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 29).addBox(-1.5F, -2.5F, -1.9F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, -0.1F, 0.2F))
                .texOffs(16, 52).addBox(-1.5F, -2.0F, -2.2F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.12F, 0.0F, 0.1F))
                .texOffs(10, 59).addBox(-1.0F, -1.4F, -3.8F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, 0.2F, -0.1F))
                .texOffs(48, 59).addBox(-0.5F, -1.22F, -4.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.05F, -0.02F, -0.1F))
                .texOffs(52, 59).addBox(1.195F, -1.6F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.425F, 0.1F, 0.1F))
                .texOffs(48, 61).addBox(1.32F, -1.6F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, -0.2F, -0.2F))
                .texOffs(52, 61).addBox(-2.195F, -1.6F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.425F, 0.1F, 0.1F))
                .texOffs(56, 61).addBox(-2.32F, -1.6F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -3.25F, -0.1F, 0.02F, 0.0F, 0.0F));
        head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(58, 55).addBox(-0.5F, -0.35F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.25F, -0.1F)),
                PartPose.offset(0.0F, -0.2F, -2.2F));
        PartDefinition crest = head.addOrReplaceChild("crest", CubeListBuilder.create(),
                PartPose.offset(0.0F, -2.2F, 0.2F));
        crest.addOrReplaceChild("crest00", CubeListBuilder.create()
                .texOffs(8, 41).addBox(-0.5F, -4.5176F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -0.8F, 0.25F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest11", CubeListBuilder.create()
                .texOffs(16, 41).addBox(-0.5F, -4.8088F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(0.5F, 0.0F, -0.44F, 0.02F, 0.0F, 0.2F));
        crest.addOrReplaceChild("crest1m1", CubeListBuilder.create()
                .texOffs(12, 41).addBox(-0.5F, -4.8088F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(-0.5F, 0.0F, -0.44F, 0.02F, 0.0F, -0.2F));
        crest.addOrReplaceChild("crest20", CubeListBuilder.create()
                .texOffs(20, 41).addBox(-0.5F, -5.1F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.34F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -0.08F, -0.21F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest31", CubeListBuilder.create()
                .texOffs(28, 41).addBox(-0.5F, -4.8088F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.34F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(0.5F, 0.0F, 0.28F, -0.44F, 0.0F, 0.2F));
        crest.addOrReplaceChild("crest3m1", CubeListBuilder.create()
                .texOffs(24, 41).addBox(-0.5F, -4.8088F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.34F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 0.28F, -0.44F, 0.0F, -0.2F));
        crest.addOrReplaceChild("crest40", CubeListBuilder.create()
                .texOffs(32, 41).addBox(-0.5F, -4.5176F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.38F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.64F, -0.67F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest51", CubeListBuilder.create()
                .texOffs(40, 46).addBox(-0.5F, -4.2264F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.38F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(0.5F, 0.0F, 1.0F, -0.9F, 0.0F, 0.2F));
        crest.addOrReplaceChild("crest5m1", CubeListBuilder.create()
                .texOffs(36, 41).addBox(-0.5F, -4.2264F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.38F, 0.1F, -0.1F)),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 1.0F, -0.9F, 0.0F, -0.2F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(60, 61).addBox(-0.52F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.42F, 0.2F, 0.2F)),
                PartPose.offset(1.4F, -1.1F, -1.1F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(0, 62).addBox(-0.48F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.42F, 0.2F, 0.2F)),
                PartPose.offset(-1.4F, -1.1F, -1.1F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(0, 56).addBox(0.1F, -0.5F, -0.8F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, 0.0F, 0.2F))
                .texOffs(44, 51).addBox(0.1F, -0.5F, 1.3F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.06F, -0.25F, 0.1F)),
                PartPose.offset(2.2F, -2.0F, -2.0F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(28, 56).addBox(0.0F, -0.5F, -0.95F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.1F, -0.05F))
                .texOffs(36, 27).addBox(0.02F, -0.5F, 0.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.02F, -0.38F, 0.0F))
                .texOffs(50, 27).addBox(1.05F, -0.53F, 0.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, -0.38F, -0.2F))
                .texOffs(0, 35).addBox(2.1F, -0.56F, 0.3F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, -0.38F, 0.1F))
                .texOffs(12, 35).addBox(3.15F, -0.59F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, -0.38F, -0.1F))
                .texOffs(54, 46).addBox(4.2F, -0.62F, 0.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.38F, 0.2F))
                .texOffs(0, 47).addBox(5.25F, -0.65F, -0.1F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.38F, 0.0F)),
                PartPose.offset(5.2F, 0.0F, 0.0F));
        PartDefinition lLeg = body.addOrReplaceChild("lLeg", CubeListBuilder.create()
                .texOffs(34, 52).addBox(-1.0F, -0.4F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, 0.2F, 0.0F)),
                PartPose.offsetAndRotation(1.4F, 1.8F, 0.4F, 0.5F, 0.0F, 0.0F));
        PartDefinition lShank = lLeg.addOrReplaceChild("lShank", CubeListBuilder.create()
                .texOffs(30, 47).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, -0.18F, 0.0F, 0.0F));
        PartDefinition lFoot = lShank.addOrReplaceChild("lFoot", CubeListBuilder.create()
                .texOffs(26, 52).addBox(-0.5F, -0.25F, -2.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.25F, -0.2F))
                .texOffs(58, 58).addBox(-0.5F, -0.25F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.19F, -0.41F, -0.2F)),
                PartPose.offset(0.0F, 3.4F, 0.0F));
        lFoot.addOrReplaceChild("lToeA", CubeListBuilder.create()
                .texOffs(18, 59).addBox(-0.5F, -0.25F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.31F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        lFoot.addOrReplaceChild("lToeB", CubeListBuilder.create()
                .texOffs(24, 59).addBox(-0.5F, -0.25F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.35F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(14, 56).addBox(-5.1F, -0.5F, -0.8F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, 0.0F, 0.2F))
                .texOffs(0, 52).addBox(-5.1F, -0.5F, 1.3F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.06F, -0.25F, 0.1F)),
                PartPose.offset(-2.2F, -2.0F, -2.0F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(0, 59).addBox(-3.0F, -0.5F, -0.95F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, -0.1F, -0.05F))
                .texOffs(12, 28).addBox(-1.02F, -0.5F, 0.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.02F, -0.38F, 0.0F))
                .texOffs(26, 34).addBox(-2.05F, -0.53F, 0.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, -0.38F, -0.2F))
                .texOffs(40, 40).addBox(-3.1F, -0.56F, 0.3F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, -0.38F, 0.1F))
                .texOffs(52, 40).addBox(-4.15F, -0.59F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, -0.38F, -0.1F))
                .texOffs(10, 47).addBox(-5.2F, -0.62F, 0.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.38F, 0.2F))
                .texOffs(20, 47).addBox(-6.25F, -0.65F, -0.1F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, -0.38F, 0.0F)),
                PartPose.offset(-5.2F, 0.0F, 0.0F));
        PartDefinition rLeg = body.addOrReplaceChild("rLeg", CubeListBuilder.create()
                .texOffs(50, 55).addBox(-1.0F, -0.4F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, 0.2F, 0.0F)),
                PartPose.offsetAndRotation(-1.4F, 1.8F, 0.4F, 0.5F, 0.0F, 0.0F));
        PartDefinition rShank = rLeg.addOrReplaceChild("rShank", CubeListBuilder.create()
                .texOffs(34, 47).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, -0.25F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, -0.18F, 0.0F, 0.0F));
        PartDefinition rFoot = rShank.addOrReplaceChild("rFoot", CubeListBuilder.create()
                .texOffs(42, 55).addBox(-0.5F, -0.25F, -2.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.25F, -0.2F))
                .texOffs(30, 59).addBox(-0.5F, -0.25F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.19F, -0.41F, -0.2F)),
                PartPose.offset(0.0F, 3.4F, 0.0F));
        rFoot.addOrReplaceChild("rToeA", CubeListBuilder.create()
                .texOffs(36, 59).addBox(-0.5F, -0.25F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.31F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        rFoot.addOrReplaceChild("rToeB", CubeListBuilder.create()
                .texOffs(42, 59).addBox(-0.5F, -0.25F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.35F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.0F, 5.0F, -0.02F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tailm2", CubeListBuilder.create()
                .texOffs(40, 10).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.2F, -0.4F, 0.0F)),
                PartPose.offsetAndRotation(-0.8F, 0.2F, 0.0F, 0.0F, -0.22F, 0.0F));
        tail.addOrReplaceChild("tailm1", CubeListBuilder.create()
                .texOffs(22, 10).addBox(-0.5F, -0.5F, 0.25F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.2F, -0.4F, 0.25F)),
                PartPose.offsetAndRotation(-0.4F, 0.1F, 0.0F, 0.0F, -0.11F, 0.0F));
        tail.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.2F, -0.4F, 0.0F)),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-0.5F, -0.5F, 0.25F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.2F, -0.44F, 0.25F)),
                PartPose.offsetAndRotation(0.4F, 0.1F, 0.0F, 0.0F, 0.11F, 0.0F));
        tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(18, 19).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.2F, -0.4F, 0.0F)),
                PartPose.offsetAndRotation(0.8F, 0.2F, 0.0F, 0.0F, 0.22F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** fly: 0 perched, 1 flying, eased over a few ticks from isFlying(). */
    public void animate(float swing, float amount, float age, float yaw, float pitch, float fly, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float f = AnimMath.smooth(fly);
        float g = 1F - f;
        float w = t * 0.785F; // one wingbeat every eight ticks
        float go = Math.min(1F, amount * 4F) * g;
        float still = g * (1F - Math.min(1F, amount * 4F));
        float p = swing * 1.6F;

        wing(1F, lWing, lWingTip, lLeg, lShank, lFoot, L_WING_FOLD, L_TIP_FOLD, w, f, g, p, go);
        wing(-1F, rWing, rWingTip, rLeg, rShank, rFoot, R_WING_FOLD, R_TIP_FOLD, w, f, g, p, go);

        body.xRot += 0.3F * f;
        body.y += 0.8F * Mth.cos(w) * f - 0.25F * Math.abs(Mth.sin(p)) * go;
        neck.xRot += 0.3F * f + 0.16F * Mth.sin(2F * p) * go; // the head stays behind and catches up at every step
        neckUpper.xRot -= 0.1F * Mth.sin(2F * p) * go;
        head.xRot -= 0.45F * f + 0.06F * Mth.sin(2F * p) * go;
        head.yRot += (yaw * Mth.DEG_TO_RAD) * 0.8F;
        head.xRot += (pitch * Mth.DEG_TO_RAD) * 0.6F;

        // perched: hoarse call with the crest wide open, quick looks, preening pecks and a balancing tail
        float call = Math.max(AnimMath.pulse(t, 170F, 30F, 9F), AnimMath.pulse(t, 170F, 48F, 9F)) * still;
        float glance = (AnimMath.pulse(t, 170F, 78F, 9F) - AnimMath.pulse(t, 170F, 100F, 9F)) * still;
        float peck = Math.max(AnimMath.pulse(t, 170F, 130F, 7F), AnimMath.pulse(t, 170F, 142F, 6F)) * still;
        neck.xRot += 0.03F * Mth.sin(t * 0.1F) * g - 0.14F * call + 0.75F * peck;
        neckUpper.xRot += 0.45F * peck;
        head.xRot += 0.35F * peck - 0.18F * call;
        head.yRot += 0.6F * glance;
        head.zRot += 0.2F * glance;
        beak.xRot += 0.55F * call + 0.25F * Math.max(0F, Mth.sin(t * 1.4F)) * peck;
        body.xRot += 0.22F * peck;
        lLeg.xRot -= 0.22F * peck;
        rLeg.xRot -= 0.22F * peck;
        float open = 0.25F + 0.75F * call + 0.06F * Mth.sin(t * 0.1F); // 0 laid back, 1 raised
        crest.xRot += -0.6F + 0.75F * open - 0.15F * f;
        tail.xRot += -0.16F * peck + 0.14F * call + 0.06F * Mth.sin(p * 2F) * go + 0.1F * Mth.cos(w) * f;
        for (int i = -2; i <= 2; i++) {
            tailParts[i + 2].yRot += i * (0.09F * f + 0.06F * call);
        }
        float shut = AnimMath.pulse(t, 53F, 12F, 3F);
        lLid.x += 0.42F * shut;
        rLid.x -= 0.42F * shut;
    }

    private static void wing(float s, ModelPart wing, ModelPart wingTip, ModelPart leg, ModelPart shank, ModelPart foot,
                             float[] foldWing, float[] foldTip, float w, float f, float g, float p, float go) {
        float flapX = 0F;
        float flapY = 0F;
        float flapZ = -s * (0.25F + 0.75F * Mth.sin(w)); // the tip lags behind and folds on the way up
        float tipX = 0F;
        float tipY = -s * 0.25F * Math.max(0F, Mth.cos(w));
        float tipZ = -s * (0.1F + 0.5F * Mth.sin(w - 1F));
        wing.xRot += foldWing[0] * g + flapX * f;
        wing.yRot += foldWing[1] * g + flapY * f;
        wing.zRot += foldWing[2] * g + flapZ * f;
        wingTip.xRot += foldTip[0] * g + tipX * f;
        wingTip.yRot += foldTip[1] * g + tipY * f;
        wingTip.zRot += foldTip[2] * g + tipZ * f;
        float phase = p + (s < 0F ? Mth.PI : 0F);
        leg.xRot += 0.9F * f + 0.55F * Mth.cos(phase) * go;
        shank.xRot += 0.5F * f + 0.5F * Math.max(0F, Mth.sin(phase)) * go;
        foot.xRot += 0.7F * f - 0.3F * Mth.cos(phase) * go;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float fly = 0F;
        if (entity instanceof EntityHoatzin) {
            EntityHoatzin hoatzin = (EntityHoatzin) entity;
            fly = hoatzin.getFlyAmount(ageInTicks - entity.tickCount);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, fly, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
