/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityQuetzal;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelQuetzal<T extends LivingEntity> extends ModelBAP<T> {

    private static final int N = 6;
    private static final float[][] FOLD_L = {
            {0.0883F, -1.8824F, 1.3734F},
            {0.0F, 1.2649F, 0.0F}
    };
    private static final float[][] FOLD_R = {
            {0.0883F, 1.8824F, -1.3734F},
            {0.0F, -1.2649F, 0.0F}
    };

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart beak;
    private final ModelPart crest;
    private final ModelPart tail;
    private final ModelPart[] tails;
    private final ModelPart lWing;
    private final ModelPart lWingTip;
    private final ModelPart rWing;
    private final ModelPart rWingTip;
    private final ModelPart lLeg;
    private final ModelPart lFoot;
    private final ModelPart rLeg;
    private final ModelPart rFoot;
    private final ModelPart lLid;
    private final ModelPart rLid;
    private final ModelPart[] lTrain;
    private final ModelPart[] rTrain;

    public ModelQuetzal(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.neck = body.getChild("neck");
        this.head = neck.getChild("head");
        this.beak = head.getChild("beak");
        this.crest = head.getChild("crest");
        this.tail = body.getChild("tail");
        this.tails = new ModelPart[]{
                tail.getChild("tailm1"), tail.getChild("tail0"), tail.getChild("tail1")
        };
        this.lWing = body.getChild("lWing");
        this.lWingTip = lWing.getChild("lWingTip");
        this.rWing = body.getChild("rWing");
        this.rWingTip = rWing.getChild("rWingTip");
        this.lLeg = body.getChild("lLeg");
        this.lFoot = lLeg.getChild("lShank").getChild("lFoot");
        this.rLeg = body.getChild("rLeg");
        this.rFoot = rLeg.getChild("rShank").getChild("rFoot");
        this.lLid = head.getChild("lLid");
        this.rLid = head.getChild("rLid");
        this.lTrain = new ModelPart[N];
        this.rTrain = new ModelPart[N];
        lTrain[0] = body.getChild("lTrain00");
        rTrain[0] = body.getChild("rTrain00");
        for (int i = 1; i < N; i++) {
            lTrain[i] = lTrain[i - 1].getChild("lTrain0" + i);
            rTrain[i] = rTrain[i - 1].getChild("rTrain0" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-1.5F, -2.5F, -4.4F, 3.0F, 5.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F))
                .texOffs(44, 22).addBox(-2.5F, -1.5F, -4.4F, 5.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, -0.04F))
                .texOffs(0, 0).addBox(-1.5F, -2.5F, -2.0F, 3.0F, 5.0F, 5.0F, new CubeDeformation(0.0F, 0.1F, -0.2F))
                .texOffs(40, 0).addBox(-2.5F, -1.5F, -2.0F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.2F, -0.1F, -0.24F))
                .texOffs(116, 27).addBox(-1.0F, -2.0F, 2.6F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.1F, 0.0F, 0.2F))
                .texOffs(0, 30).addBox(-2.0F, -1.0F, 2.6F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, 0.0F, 0.16F))
                .texOffs(16, 0).addBox(-2.0F, -3.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 17.7843F, 0.0F, -0.78F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(88, 15).addBox(-2.0F, -2.05F, -2.1F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.2F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, -3.8F, 0.3F, 0.0F, 0.0F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-2.0F, -2.1F, -3.5F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F, -0.1F, -0.1F))
                .texOffs(62, 33).addBox(-1.5F, -2.6F, -2.9F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.1F, 0.1F))
                .texOffs(44, 28).addBox(-2.5F, -1.6F, -2.5F, 5.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.2F))
                .texOffs(116, 43).addBox(-1.0F, -0.6F, -4.3F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1F, 0.2F))
                .texOffs(122, 43).addBox(-0.5F, -0.45F, -5.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.1F, -0.15F))
                .texOffs(0, 44).addBox(1.875F, -0.8F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.425F, 0.1F, 0.1F))
                .texOffs(4, 44).addBox(-2.875F, -0.8F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.425F, 0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -0.1F, -1.5F, 0.6F, 0.0F, 0.0F));
        head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(122, 40).addBox(-0.5F, -0.2F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.2F, -0.1F)),
                PartPose.offset(0.0F, 0.3F, -3.2F));
        PartDefinition crest = head.addOrReplaceChild("crest", CubeListBuilder.create(),
                PartPose.offset(0.0F, -2.1F, -1.4F));
        crest.addOrReplaceChild("crest00", CubeListBuilder.create()
                .texOffs(72, 41).addBox(-0.5F, -1.5816F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.09F, -0.1184F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.4F, 0.75F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest11", CubeListBuilder.create()
                .texOffs(80, 41).addBox(-0.5F, -1.7308F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.0308F, 0.0F)),
                PartPose.offsetAndRotation(0.8F, 0.0F, -0.8F, 0.45F, 0.0F, 0.28F));
        crest.addOrReplaceChild("crest1m1", CubeListBuilder.create()
                .texOffs(76, 41).addBox(-0.5F, -1.7308F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.0308F, 0.0F)),
                PartPose.offsetAndRotation(-0.8F, 0.0F, -0.8F, 0.45F, 0.0F, -0.28F));
        crest.addOrReplaceChild("crest20", CubeListBuilder.create()
                .texOffs(84, 41).addBox(-0.5F, -1.7982F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.0982F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -0.2F, 0.15F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest31", CubeListBuilder.create()
                .texOffs(92, 41).addBox(-0.5F, -1.7671F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.0671F, 0.0F)),
                PartPose.offsetAndRotation(0.8F, 0.0F, 0.4F, -0.15F, 0.0F, 0.28F));
        crest.addOrReplaceChild("crest3m1", CubeListBuilder.create()
                .texOffs(88, 41).addBox(-0.5F, -1.7671F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, 0.0671F, 0.0F)),
                PartPose.offsetAndRotation(-0.8F, 0.0F, 0.4F, -0.15F, 0.0F, -0.28F));
        crest.addOrReplaceChild("crest40", CubeListBuilder.create()
                .texOffs(96, 41).addBox(-0.5F, -1.6452F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.0548F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, -0.45F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest51", CubeListBuilder.create()
                .texOffs(104, 41).addBox(-0.5F, -1.4626F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.2374F, 0.0F)),
                PartPose.offsetAndRotation(0.8F, 0.0F, 1.6F, -0.75F, 0.0F, 0.28F));
        crest.addOrReplaceChild("crest5m1", CubeListBuilder.create()
                .texOffs(100, 41).addBox(-0.5F, -1.4626F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.2374F, 0.0F)),
                PartPose.offsetAndRotation(-0.8F, 0.0F, 1.6F, -0.75F, 0.0F, -0.28F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(12, 44).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F, 0.2F, 0.2F)),
                PartPose.offset(2.1F, -0.3F, -1.8F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(20, 44).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F, 0.2F, 0.2F)),
                PartPose.offset(-2.1F, -0.3F, -1.8F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(112, 37).addBox(0.2F, -0.5F, -0.7F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, 0.0F, 0.2F))
                .texOffs(30, 33).addBox(0.28F, -0.5F, 1.3F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.08F, -0.3F, 0.1F))
                .texOffs(12, 41).addBox(0.35F, -0.85F, 1.47F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.3F, 0.23F))
                .texOffs(18, 41).addBox(1.65F, -0.85F, 1.22F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.3F, -0.02F))
                .texOffs(24, 41).addBox(2.95F, -0.85F, 1.47F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.3F, 0.23F))
                .texOffs(30, 41).addBox(4.25F, -0.85F, 1.22F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.3F, -0.02F)),
                PartPose.offset(2.75F, 1.1F, -2.8F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(14, 38).addBox(0.22F, -0.5F, -0.9F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.15F, -0.2F))
                .texOffs(60, 15).addBox(-0.025F, -0.5F, 0.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.025F, -0.4F, 0.1F))
                .texOffs(74, 15).addBox(0.775F, -0.54F, 0.095F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.025F, -0.4F, -0.125F))
                .texOffs(116, 21).addBox(1.575F, -0.58F, 0.29F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.025F, -0.4F, 0.15F))
                .texOffs(88, 22).addBox(2.375F, -0.62F, -0.015F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.025F, -0.4F, -0.075F))
                .texOffs(68, 28).addBox(3.175F, -0.66F, 0.18F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.025F, -0.4F, 0.2F))
                .texOffs(78, 28).addBox(3.975F, -0.7F, -0.125F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.025F, -0.4F, -0.025F)),
                PartPose.offset(5.4F, 0.0F, 0.0F));
        PartDefinition lLeg = body.addOrReplaceChild("lLeg", CubeListBuilder.create()
                .texOffs(108, 28).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(1.2F, 1.9F, 1.2F, 0.78F, 0.0F, 0.0F));
        PartDefinition lShank = lLeg.addOrReplaceChild("lShank", CubeListBuilder.create()
                .texOffs(108, 41).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.15F)),
                PartPose.offset(0.0F, 1.6F, 0.0F));
        lShank.addOrReplaceChild("lFoot", CubeListBuilder.create()
                .texOffs(0, 41).addBox(-1.1F, -0.3F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.25F, 0.1F))
                .texOffs(6, 41).addBox(0.1F, -0.3F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.25F, 0.1F))
                .texOffs(8, 44).addBox(-0.5F, -0.3F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.2F)),
                PartPose.offset(0.0F, 1.4F, 0.0F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-5.2F, -0.5F, -0.7F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, 0.0F, 0.2F))
                .texOffs(46, 33).addBox(-5.28F, -0.5F, 1.3F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.08F, -0.3F, 0.1F))
                .texOffs(48, 41).addBox(-1.35F, -0.85F, 1.47F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.3F, 0.23F))
                .texOffs(54, 41).addBox(-2.65F, -0.85F, 1.22F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.3F, -0.02F))
                .texOffs(60, 41).addBox(-3.95F, -0.85F, 1.47F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.3F, 0.23F))
                .texOffs(66, 41).addBox(-5.25F, -0.85F, 1.22F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.05F, -0.3F, -0.02F)),
                PartPose.offset(-2.75F, 1.1F, -2.8F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(112, 40).addBox(-3.22F, -0.5F, -0.9F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.15F, -0.2F))
                .texOffs(102, 21).addBox(-0.975F, -0.5F, 0.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.025F, -0.4F, 0.1F))
                .texOffs(30, 22).addBox(-1.775F, -0.54F, 0.095F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.025F, -0.4F, -0.125F))
                .texOffs(14, 23).addBox(-2.575F, -0.58F, 0.29F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.025F, -0.4F, 0.15F))
                .texOffs(0, 24).addBox(-3.375F, -0.62F, -0.015F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.025F, -0.4F, -0.075F))
                .texOffs(98, 28).addBox(-4.175F, -0.66F, 0.18F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.025F, -0.4F, 0.2F))
                .texOffs(12, 29).addBox(-4.975F, -0.7F, -0.125F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.025F, -0.4F, -0.025F)),
                PartPose.offset(-5.4F, 0.0F, 0.0F));
        PartDefinition rLeg = body.addOrReplaceChild("rLeg", CubeListBuilder.create()
                .texOffs(22, 29).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(-1.2F, 1.9F, 1.2F, 0.78F, 0.0F, 0.0F));
        PartDefinition rShank = rLeg.addOrReplaceChild("rShank", CubeListBuilder.create()
                .texOffs(112, 43).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.15F)),
                PartPose.offset(0.0F, 1.6F, 0.0F));
        rShank.addOrReplaceChild("rFoot", CubeListBuilder.create()
                .texOffs(36, 41).addBox(-1.1F, -0.3F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.25F, 0.1F))
                .texOffs(42, 41).addBox(0.1F, -0.3F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.25F, 0.1F))
                .texOffs(16, 44).addBox(-0.5F, -0.3F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.25F, 0.2F)),
                PartPose.offset(0.0F, 1.4F, 0.0F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.3F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tailm1", CubeListBuilder.create()
                .texOffs(16, 9).addBox(-1.0F, -0.5F, 0.05F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, -0.44F, 0.05F))
                .texOffs(60, 22).addBox(-1.0F, -0.25F, 0.2F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, -0.44F, 0.0F)),
                PartPose.offsetAndRotation(-0.9F, 0.3F, 0.0F, 0.0F, -0.1F, 0.0F));
        tail.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-1.0F, -0.5F, -0.2F, 2.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F, -0.4F, -0.2F))
                .texOffs(0, 10).addBox(-1.0F, -0.25F, 0.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F, -0.4F, -0.2F)),
                PartPose.offset(0.0F, 0.3F, 0.0F));
        tail.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(104, 14).addBox(-1.0F, -0.5F, 0.05F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, -0.44F, 0.05F))
                .texOffs(74, 22).addBox(-1.0F, -0.25F, 0.2F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, -0.44F, 0.0F)),
                PartPose.offsetAndRotation(0.9F, 0.3F, 0.0F, 0.0F, 0.1F, 0.0F));
        PartDefinition lTrain00 = body.addOrReplaceChild("lTrain00", CubeListBuilder.create()
                .texOffs(106, 0).addBox(-1.0F, -0.5F, -0.25F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.05F, -0.38F, -0.25F))
                .texOffs(74, 33).addBox(-1.6F, -0.48F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F))
                .texOffs(82, 33).addBox(0.6F, -0.48F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F)),
                PartPose.offsetAndRotation(0.9F, -1.3F, 3.6F, 0.36F, 0.03F, 0.0F));
        PartDefinition lTrain01 = lTrain00.addOrReplaceChild("lTrain01", CubeListBuilder.create()
                .texOffs(106, 7).addBox(-1.0F, -0.5F, -0.25F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.13F, -0.38F, -0.25F))
                .texOffs(90, 33).addBox(-1.52F, -0.48F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F))
                .texOffs(98, 33).addBox(0.52F, -0.48F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.2F, 0.0F, 0.0F));
        PartDefinition lTrain02 = lTrain01.addOrReplaceChild("lTrain02", CubeListBuilder.create()
                .texOffs(40, 8).addBox(-1.0F, -0.5F, -0.25F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.21F, -0.38F, -0.25F))
                .texOffs(106, 33).addBox(-1.44F, -0.48F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F))
                .texOffs(114, 33).addBox(0.44F, -0.48F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.12F, 0.0F, 0.0F));
        PartDefinition lTrain03 = lTrain02.addOrReplaceChild("lTrain03", CubeListBuilder.create()
                .texOffs(32, 15).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.21F, -0.38F, -0.25F))
                .texOffs(0, 34).addBox(-1.36F, -0.48F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F))
                .texOffs(8, 34).addBox(0.36F, -0.48F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.08F, 0.0F, 0.0F));
        PartDefinition lTrain04 = lTrain03.addOrReplaceChild("lTrain04", CubeListBuilder.create()
                .texOffs(46, 15).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.13F, -0.38F, -0.25F))
                .texOffs(16, 34).addBox(-1.28F, -0.5F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.45F, -0.1F))
                .texOffs(24, 37).addBox(0.28F, -0.48F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.02F, 0.0F, 0.0F));
        lTrain04.addOrReplaceChild("lTrain05", CubeListBuilder.create()
                .texOffs(58, 28).addBox(-0.5F, -0.5F, 0.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.42F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.4F));
        PartDefinition rTrain00 = body.addOrReplaceChild("rTrain00", CubeListBuilder.create()
                .texOffs(56, 8).addBox(-1.0F, -0.5F, -0.25F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.05F, -0.38F, -0.25F))
                .texOffs(32, 37).addBox(-1.6F, -0.48F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F))
                .texOffs(40, 37).addBox(0.6F, -0.5F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.45F, -0.1F)),
                PartPose.offsetAndRotation(-0.9F, -1.3F, 3.6F, 0.36F, -0.03F, 0.0F));
        PartDefinition rTrain01 = rTrain00.addOrReplaceChild("rTrain01", CubeListBuilder.create()
                .texOffs(72, 8).addBox(-1.0F, -0.5F, -0.25F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.13F, -0.38F, -0.25F))
                .texOffs(48, 37).addBox(-1.52F, -0.5F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.45F, -0.1F))
                .texOffs(56, 37).addBox(0.52F, -0.48F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.2F, 0.0F, 0.0F));
        PartDefinition rTrain02 = rTrain01.addOrReplaceChild("rTrain02", CubeListBuilder.create()
                .texOffs(88, 8).addBox(-1.0F, -0.5F, -0.25F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.21F, -0.38F, -0.25F))
                .texOffs(64, 37).addBox(-1.44F, -0.48F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F))
                .texOffs(72, 37).addBox(0.44F, -0.48F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.12F, 0.0F, 0.0F));
        PartDefinition rTrain03 = rTrain02.addOrReplaceChild("rTrain03", CubeListBuilder.create()
                .texOffs(16, 16).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.21F, -0.38F, -0.25F))
                .texOffs(80, 37).addBox(-1.36F, -0.48F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F))
                .texOffs(88, 37).addBox(0.36F, -0.48F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.08F, 0.0F, 0.0F));
        PartDefinition rTrain04 = rTrain03.addOrReplaceChild("rTrain04", CubeListBuilder.create()
                .texOffs(0, 17).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.13F, -0.38F, -0.25F))
                .texOffs(96, 37).addBox(-1.28F, -0.48F, 1.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.43F, -0.1F))
                .texOffs(104, 37).addBox(0.28F, -0.5F, 2.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.45F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.4F, 0.02F, 0.0F, 0.0F));
        rTrain04.addOrReplaceChild("rTrain05", CubeListBuilder.create()
                .texOffs(88, 28).addBox(-0.5F, -0.5F, 0.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.42F, 0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.4F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** fly: 0 perched, 1 flying, eased over a few ticks from isFlying(). */
    public void animate(float swing, float amount, float age, float yaw, float pitch, float fly, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float f = AnimMath.smooth(fly);
        float g = 1F - f;
        float go = AnimMath.smooth(amount * 4F) * g;
        float still = g - go;
        float w = t * 0.785F; // one wingbeat every eight ticks
        float p = swing * 1.4F;
        float hop = Math.abs(Mth.sin(p)) * go; // short legs: it hops with both feet
        float call = Math.max(AnimMath.pulse(t, 200F, 40F, 8F), AnimMath.pulse(t, 200F, 58F, 8F)) * still;
        float glance = (AnimMath.pulse(t, 200F, 90F, 12F) - AnimMath.pulse(t, 200F, 118F, 12F)) * still;
        float preen = AnimMath.pulse(t, 200F, 160F, 18F) * still;

        ModelPart b = body;
        b.y += 0.8F * Mth.cos(w) * f - 1.6F * hop;
        b.xRot += 0.02F * Mth.sin(t * 0.1F) * still - 0.06F * call + 0.16F * hop + (-0.14F + 0.04F * Mth.sin(w) - b.xRot) * f;
        neck.xRot += -neck.xRot * f + 0.15F * preen;
        neck.yRot += 0.7F * preen;
        head.xRot += (0.1F - 0.04F * Mth.sin(w) - head.xRot) * f - 0.22F * call + 0.5F * preen - 0.1F * hop + Math.max(-0.6F, Math.min(0.6F, pitch / 57.3F)) * 0.6F;
        head.yRot += 0.8F * glance + 0.9F * preen + Math.max(-1F, Math.min(1F, yaw / 57.3F)) * 0.8F * (1F - preen);
        head.zRot += 0.22F * glance;
        beak.xRot += 0.5F * call + 0.2F * Math.max(0F, Mth.sin(t * 1.5F)) * preen;
        crest.xRot += -0.12F + 0.3F * call + 0.04F * Mth.sin(t * 0.1F) - 0.2F * f;
        tail.xRot += 0.12F * call + 0.1F * Mth.cos(w) * f - 0.12F * f + 0.12F * hop;
        for (int i = -1; i <= 1; i++) {
            tails[i + 1].yRot += i * 0.14F * f;
        }
        float shut = AnimMath.pulse(t, 61F, 12F, 3F);
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            float[] fw = (side == 0 ? FOLD_L : FOLD_R)[0];
            float[] ft = (side == 0 ? FOLD_L : FOLD_R)[1];
            ModelPart wing = side == 0 ? lWing : rWing;
            ModelPart wingTip = side == 0 ? lWingTip : rWingTip;
            ModelPart leg = side == 0 ? lLeg : rLeg;
            ModelPart foot = side == 0 ? lFoot : rFoot;
            ModelPart lid = side == 0 ? lLid : rLid;
            ModelPart[] train = side == 0 ? lTrain : rTrain;
            float[] flap = {0F, s * 0.12F, -s * (0.12F + 0.75F * Mth.sin(w))}; // the tip lags behind and folds on the way up
            float[] tip = {0F, -s * 0.28F * Math.max(0F, Mth.cos(w)), -s * (0.05F + 0.5F * Mth.sin(w - 1F))};
            wing.xRot += fw[0] * g + flap[0] * f;
            wing.yRot += fw[1] * g + flap[1] * f;
            wing.zRot += fw[2] * g + flap[2] * f;
            wingTip.xRot += ft[0] * g + tip[0] * f;
            wingTip.yRot += ft[1] * g + tip[1] * f;
            wingTip.zRot += ft[2] * g + tip[2] * f;
            wing.yRot -= s * 0.1F * hop;
            leg.xRot += (1.3F - leg.xRot) * f - (0.16F + 0.5F * Mth.sin(2F * p)) * hop;
            foot.xRot += 0.7F * f + 0.5F * Mth.sin(2F * p) * hop;
            lid.x += s * 0.5F * shut;
            for (int i = 0; i < N; i++) { // the train rests on the ground, ripples in the air
                ModelPart j = train[i];
                j.xRot += ((i == 0 ? 0.06F : -0.01F) + (0.05F + 0.035F * i) * Mth.sin(w - 1F - 0.75F * i) - j.xRot) * f;
                j.xRot += (i == 0 ? 0.12F : -0.03F) * hop + (i == 0 ? 0.08F * call : 0F);
                j.yRot += 0.035F * Mth.sin(t * 0.06F - 0.7F * i + s) * g + (0.02F * Mth.sin(w * 0.5F + i + s) + s * 0.025F) * f;
            }
        }
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = ageInTicks - entity.tickCount;
        float fly = entity instanceof EntityQuetzal ? ((EntityQuetzal) entity).getFlyAmount(partial) : 0F;
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, fly, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
