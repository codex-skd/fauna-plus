/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityDeer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelDeer<T extends LivingEntity> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart deer;
    private final ModelPart body;
    private final ModelPart loin;
    private final ModelPart rump;
    private final ModelPart tail;
    private final ModelPart neck;
    private final ModelPart neckUpper;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart lEar;
    private final ModelPart rEar;
    private final ModelPart lLid;
    private final ModelPart rLid;
    private final ModelPart lArm;
    private final ModelPart rArm;
    private final ModelPart lForeLeg;
    private final ModelPart rForeLeg;
    private final ModelPart lHoof;
    private final ModelPart rHoof;
    private final ModelPart lThigh;
    private final ModelPart rThigh;
    private final ModelPart lShin;
    private final ModelPart rShin;
    private final ModelPart lCannon;
    private final ModelPart rCannon;
    private final ModelPart lHindHoof;
    private final ModelPart rHindHoof;

    public ModelDeer(ModelPart root) {
        this.root = root;
        this.deer = root.getChild("deer");
        this.body = deer.getChild("body");
        this.loin = body.getChild("loin");
        this.rump = loin.getChild("rump");
        this.tail = rump.getChild("tail");
        this.neck = body.getChild("neck");
        this.neckUpper = neck.getChild("neckUpper");
        this.head = neckUpper.getChild("head");
        this.jaw = head.getChild("jaw");
        this.lEar = head.getChild("lEar");
        this.rEar = head.getChild("rEar");
        this.lLid = head.getChild("lLid");
        this.rLid = head.getChild("rLid");
        this.lArm = deer.getChild("lArm");
        this.lForeLeg = lArm.getChild("lForeLeg");
        this.lHoof = lForeLeg.getChild("lHoof");
        this.lThigh = deer.getChild("lThigh");
        this.lShin = lThigh.getChild("lShin");
        this.lCannon = lShin.getChild("lCannon");
        this.lHindHoof = lCannon.getChild("lHindHoof");
        this.rArm = deer.getChild("rArm");
        this.rForeLeg = rArm.getChild("rForeLeg");
        this.rHoof = rForeLeg.getChild("rHoof");
        this.rThigh = deer.getChild("rThigh");
        this.rShin = rThigh.getChild("rShin");
        this.rCannon = rShin.getChild("rCannon");
        this.rHindHoof = rCannon.getChild("rHindHoof");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition deer = root.addOrReplaceChild("deer", CubeListBuilder.create(),
                PartPose.offset(0.0F, -0.5923F, 0.0F));
        PartDefinition body = deer.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3.5F, -3.0F, -9.0F, 7.0F, 7.0F, 9.0F, new CubeDeformation(0.1F, 0.0F, 0.0F))
                .texOffs(0, 0).addBox(-2.5F, -4.0F, -8.4F, 5.0F, 9.0F, 8.0F, new CubeDeformation(-0.1F, 0.2F, 0.0F)),
                PartPose.offset(0.0F, 7.5F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(26, 16).addBox(-3.5F, -2.7F, -0.4F, 7.0F, 5.0F, 6.0F, new CubeDeformation(-0.2F, 0.0F, 0.0F))
                .texOffs(80, 0).addBox(-2.0F, -3.4F, -0.4F, 4.0F, 7.0F, 6.0F, new CubeDeformation(0.2F, 0.2F, -0.04F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(52, 16).addBox(-3.5F, -2.6F, -0.4F, 7.0F, 6.0F, 5.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F))
                .texOffs(98, 13).addBox(-2.5F, -3.4F, -0.4F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.1F, 0.2F, -0.04F))
                .texOffs(66, 36).addBox(-2.5F, -2.58F, 4.55F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.14F, -0.02F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, 5.4F, -0.1F, 0.0F, 0.0F));
        rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(118, 46).addBox(-1.5F, -0.2F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.04F))
                .texOffs(46, 42).addBox(-2.0F, 1.2F, 0.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F))
                .texOffs(42, 47).addBox(-1.0F, 5.1F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, -2.6F, 5.2F, 0.3F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2.0F, -6.5F, -3.6F, 4.0F, 9.0F, 7.0F, new CubeDeformation(0.16F, 0.0F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, -7.6F, 0.62F, 0.0F, 0.0F));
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
                PartPose.offsetAndRotation(0.0F, -4.8F, -0.4F, -0.3F, 0.0F, 0.0F));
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
        PartDefinition lArm = deer.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(76, 26).addBox(-1.5F, -4.4F, -2.4F, 3.0F, 5.0F, 5.0F, new CubeDeformation(-0.1F, 0.0F, -0.2F))
                .texOffs(32, 27).addBox(-1.5F, -0.4F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F))
                .texOffs(46, 35).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.1F, 0.0F, -0.1F)),
                PartPose.offsetAndRotation(2.45F, 9.5F, -6.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(116, 26).addBox(-1.0F, -0.4F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.16F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(94, 46).addBox(-1.0F, -0.2F, -1.3F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, 0.0F, 0.2F))
                .texOffs(0, 42).addBox(-1.0F, 0.7F, -1.95F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, -0.1F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition lThigh = deer.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-1.5F, -3.6F, -2.8F, 3.0F, 7.0F, 6.0F, new CubeDeformation(0.1F, -0.2F, -0.2F))
                .texOffs(90, 41).addBox(-1.5F, -4.0F, -1.8F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, 0.0F, -0.2F))
                .texOffs(0, 35).addBox(-1.5F, 2.9F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F, 0.1F, 0.2F)),
                PartPose.offsetAndRotation(2.45F, 7.4F, 7.4F, -0.12F, 0.0F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-1.0F, -0.8F, -1.6F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.2F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 5.4F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(118, 18).addBox(-1.0F, -0.6F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 4.8F, 0.2F, -0.56F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(86, 46).addBox(-1.0F, -0.2F, -1.3F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, 0.0F, 0.2F))
                .texOffs(118, 41).addBox(-1.0F, 0.65F, -1.95F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, -0.15F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 5.2F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rArm = deer.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(16, 27).addBox(-1.5F, -4.4F, -2.4F, 3.0F, 5.0F, 5.0F, new CubeDeformation(-0.1F, 0.0F, -0.2F))
                .texOffs(46, 27).addBox(-1.5F, -0.4F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F))
                .texOffs(56, 35).addBox(-1.0F, 3.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.1F, 0.0F, -0.1F)),
                PartPose.offsetAndRotation(-2.45F, 9.5F, -6.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(68, 27).addBox(-1.0F, -0.4F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 6.4F, 0.0F, -0.16F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(110, 46).addBox(-1.0F, -0.2F, -1.3F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, 0.0F, 0.2F))
                .texOffs(36, 42).addBox(-1.0F, 0.7F, -1.95F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, -0.1F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 5.4F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rThigh = deer.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(80, 13).addBox(-1.5F, -3.6F, -2.8F, 3.0F, 7.0F, 6.0F, new CubeDeformation(0.1F, -0.2F, -0.2F))
                .texOffs(104, 41).addBox(-1.5F, -4.0F, -1.8F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, 0.0F, -0.2F))
                .texOffs(32, 35).addBox(-1.5F, 2.9F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F, 0.1F, 0.2F)),
                PartPose.offsetAndRotation(-2.45F, 7.4F, 7.4F, -0.12F, 0.0F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-1.0F, -0.8F, -1.6F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.2F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 5.4F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(60, 27).addBox(-1.0F, -0.6F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 4.8F, 0.2F, -0.56F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(102, 46).addBox(-1.0F, -0.2F, -1.3F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F, 0.0F, 0.2F))
                .texOffs(26, 42).addBox(-1.0F, 0.65F, -1.95F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1F, -0.15F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 5.2F, 0.0F, 0.06F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, float eat, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float p = swing * 0.666F;
        float run = AnimMath.smooth((amount - 0.6F) / 0.3F);
        float walk = (1F - run) * Math.min(1F, amount * 1.7F);
        float still = 1F - Math.min(1F, amount * 4F);
        float g = eat > 0F ? AnimMath.smooth(Math.min(40F - eat, eat) / 7F) : 0F;

        // walk: four beats, each hind foot followed by the fore foot of its side
        walkLeg(lArm, lForeLeg, lHoof, null, p - Mth.PI / 2F, 1.1F, walk);
        walkLeg(lThigh, lCannon, lHindHoof, lShin, p, -0.35F, walk);
        walkLeg(rArm, rForeLeg, rHoof, null, p + Mth.PI - Mth.PI / 2F, 1.1F, walk);
        walkLeg(rThigh, rCannon, rHindHoof, rShin, p + Mth.PI, -0.35F, walk);
        neck.xRot += 0.05F * Mth.cos(2F * p) * walk;
        head.xRot -= 0.04F * Mth.cos(2F * p) * walk;
        body.zRot += 0.02F * Mth.sin(p) * walk;

        // flight: bounds with a flexing spine and the tail raised
        float up = Math.max(0F, Mth.sin(p));
        deer.y -= 3F * up * run;
        body.xRot += 0.1F * Mth.cos(p) * run;
        loin.xRot += 0.08F * Mth.sin(p) * run;
        rump.xRot -= 0.14F * Mth.sin(p) * run;
        flightLeg(lArm, lForeLeg, lHoof, lThigh, lShin, lCannon, p, run);
        flightLeg(rArm, rForeLeg, rHoof, rThigh, rShin, rCannon, p + 0.5F, run);
        neck.xRot += (0.22F - 0.12F * Mth.cos(p)) * run;
        head.xRot += (-0.2F + 0.06F * Mth.cos(p)) * run;
        tail.xRot += (2.3F + 0.2F * Mth.sin(p)) * run;
        tail.zRot += 0.25F * Mth.sin(p * 2F) * run;

        // grazing: the forelegs open a little and the muzzle tugs at the grass
        neck.xRot += 1.5F * g;
        neckUpper.xRot += 0.42F * g;
        head.xRot += (-0.75F + 0.07F * Mth.sin(t * 0.45F)) * g;
        body.xRot += 0.05F * g;
        lArm.xRot -= 0.22F * g;
        rArm.xRot += 0.16F * g;
        float chew = Math.max(AnimMath.pulse(t, 260F, 60F, 45F), g);
        jaw.xRot += 0.16F * Math.max(0F, Mth.sin(t * 0.55F)) * chew;
        jaw.yRot += 0.07F * Mth.cos(t * 0.55F) * chew;

        // looking around, shared between neck and head
        float free = 1F - g;
        neckUpper.yRot += (yaw * Mth.DEG_TO_RAD) * 0.35F * free;
        head.yRot += (yaw * Mth.DEG_TO_RAD) * 0.55F * free;
        head.xRot += (pitch * Mth.DEG_TO_RAD) * 0.8F * free;

        // small life: breath, ears one at a time, tail, blinking
        neck.xRot += 0.02F * Mth.sin(t * 0.09F);
        lEar.yRot += 0.7F * AnimMath.pulse(t, 97F, 20F, 5F) - 0.5F * AnimMath.pulse(t, 97F, 60F, 14F) + 0.5F * run;
        rEar.yRot -= 0.7F * AnimMath.pulse(t, 113F, 44F, 5F) - 0.5F * AnimMath.pulse(t, 113F, 90F, 14F) + 0.5F * run;
        tail.zRot += 0.5F * Mth.sin(t * 1.2F) * AnimMath.pulse(t, 140F, 30F, 12F) * (1F - run);
        float shut = AnimMath.pulse(t, 71F, 35F, 3F);
        lLid.x += 0.42F * shut;
        rLid.x -= 0.42F * shut;
        body.y += 0.12F * Mth.sin(t * 0.09F) * still;
    }

    private static void walkLeg(ModelPart leg, ModelPart low, ModelPart foot, ModelPart shin, float a, float bend, float walk) {
        float fold = Math.max(0F, -Mth.sin(a)) * walk;
        leg.xRot += -0.5F * Mth.cos(a) * walk;
        low.xRot += bend * fold;
        foot.xRot += 0.5F * fold;
        if (shin != null) {
            shin.xRot += 0.55F * fold;
        }
    }

    private static void flightLeg(ModelPart arm, ModelPart foreLeg, ModelPart hoof, ModelPart thigh, ModelPart shin, ModelPart cannon, float a, float run) {
        arm.xRot += -0.95F * Mth.sin(a) * run;
        foreLeg.xRot += 1.1F * Math.max(0F, Mth.cos(a)) * run;
        hoof.xRot += 0.5F * Math.max(0F, Mth.cos(a)) * run;
        thigh.xRot += 0.9F * Mth.sin(a) * run;
        shin.xRot += 0.5F * Math.max(0F, -Mth.cos(a)) * run;
        cannon.xRot += (0.5F * Math.max(0F, Mth.sin(a)) - 0.5F * Math.max(0F, -Mth.cos(a))) * run;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = ageInTicks - entity.tickCount;
        float eat = 0F;
        if (entity instanceof EntityDeer) {
            EntityDeer deer = (EntityDeer) entity;
            if (deer.getEatTime() > 0) {
                eat = Math.max(0F, deer.getEatTime() - partial);
            }
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, eat, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
