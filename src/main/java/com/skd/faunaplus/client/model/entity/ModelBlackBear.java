/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityBearNeutral;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ModelBlackBear<T extends EntityBearNeutral> extends ModelFurredBase<T> {

    private static final Gait BLACK_BEAR = new Gait(Family.BEAR, 0.68F, 1.3F, 0.44F, 0.6F, 0.3F, 1.2F, true, 0.42F, 0.2F, 0.12F, 1F);

    public ModelBlackBear(ModelPart root) {
        super(root, BLACK_BEAR);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition animal = root.addOrReplaceChild("animal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition body = animal.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(130, 38).addBox(-6.0F, -2.9F, -11.2F, 12.0F, 9.0F, 4.0F, new CubeDeformation(0.0F, -0.1F, 0.0F))
                .texOffs(40, 23).addBox(-4.0F, -4.4F, -11.2F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.2F, 0.2F, -0.04F))
                .texOffs(156, 0).addBox(-7.5F, -4.1F, -8.0F, 15.0F, 11.0F, 8.0F, new CubeDeformation(-0.2F, 0.1F, 0.0F))
                .texOffs(0, 0).addBox(-5.5F, -6.1F, -8.0F, 11.0F, 15.0F, 8.0F, new CubeDeformation(0.0F, -0.1F, -0.04F))
                .texOffs(202, 62).addBox(-4.0F, 8.15F, -5.8F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.05F, 0.2F))
                .texOffs(126, 62).addBox(-4.5F, 8.15F, -0.8F, 9.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.05F, 0.2F))
                .texOffs(224, 62).addBox(-4.0F, 8.15F, 4.2F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.05F, 0.2F)),
                PartPose.offset(0.0F, 9.0F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-7.5F, -4.95F, -0.6F, 15.0F, 12.0F, 8.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F))
                .texOffs(38, 0).addBox(-5.5F, -6.45F, -0.6F, 11.0F, 15.0F, 8.0F, new CubeDeformation(0.1F, 0.05F, -0.24F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-7.0F, -5.6F, -0.8F, 14.0F, 12.0F, 6.0F, new CubeDeformation(0.2F, -0.2F, -0.2F))
                .texOffs(76, 0).addBox(-5.5F, -7.1F, -0.8F, 11.0F, 15.0F, 6.0F, new CubeDeformation(-0.1F, 0.1F, -0.24F))
                .texOffs(154, 61).addBox(-5.5F, -3.2F, 4.4F, 11.0F, 7.0F, 2.0F, new CubeDeformation(-0.14F, 0.0F, -0.04F))
                .texOffs(188, 38).addBox(-3.5F, -5.2F, 4.4F, 7.0F, 11.0F, 2.0F, new CubeDeformation(0.1F, -0.2F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, 7.2F));
        rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(116, 62).addBox(-1.5F, 0.0F, -1.3F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, 0.0F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -2.0F, 6.8F, 0.25F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(110, 20).addBox(-5.0F, -4.5F, -5.5F, 10.0F, 7.0F, 11.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(202, 0).addBox(-4.5F, -4.1F, -6.5F, 9.0F, 6.0F, 13.0F, new CubeDeformation(-0.1F, 0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.4F, -9.8F, 1.3F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(94, 38).addBox(-4.5F, -3.2F, -4.5F, 9.0F, 4.0F, 9.0F, new CubeDeformation(0.0F, 0.0F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(162, 38).addBox(-3.5F, -3.6F, -4.4F, 7.0F, 7.0F, 6.0F, new CubeDeformation(0.2F, 0.0F, 0.0F))
                .texOffs(96, 62).addBox(-3.0F, -4.1F, -3.2F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F, 0.2F, 0.2F))
                .texOffs(182, 51).addBox(-4.0F, -1.2F, -2.6F, 8.0F, 4.0F, 4.0F, new CubeDeformation(0.2F, 0.2F, 0.0F))
                .texOffs(64, 62).addBox(-2.5F, -2.4F, -6.6F, 5.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, -0.2F, -0.2F))
                .texOffs(80, 62).addBox(-2.0F, -1.75F, -9.8F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F, -0.25F, -0.2F))
                .texOffs(26, 63).addBox(-1.0F, -2.05F, -10.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.25F, 0.0F))
                .texOffs(132, 66).addBox(0.83F, 1.8F, -9.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.17F, 0.2F, -0.15F))
                .texOffs(136, 66).addBox(-1.83F, 1.8F, -9.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.17F, 0.2F, -0.15F))
                .texOffs(140, 66).addBox(3.25F, -1.5F, -4.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.05F))
                .texOffs(144, 66).addBox(-4.25F, -1.5F, -4.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.05F))
                .texOffs(202, 66).addBox(1.8F, -1.5F, -4.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.35F))
                .texOffs(206, 66).addBox(-2.8F, -1.5F, -4.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, -2.4F, -0.4F, -0.94F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 61).addBox(-1.5F, -0.55F, -5.8F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, -0.25F, 0.2F))
                .texOffs(210, 66).addBox(0.6F, -0.8F, -5.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F))
                .texOffs(214, 66).addBox(-1.6F, -0.8F, -5.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.15F)),
                PartPose.offset(0.0F, 2.3F, -3.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(246, 62).addBox(-1.5F, -1.44F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(32, 63).addBox(-1.0F, -2.1F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.04F))
                .texOffs(46, 66).addBox(-1.0F, -1.204F, -1.05F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.16F, -0.4F)),
                PartPose.offsetAndRotation(3.0F, -3.5F, -0.6F, 0.0F, -0.2F, 0.45F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(18, 63).addBox(-1.5F, -1.44F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(38, 63).addBox(-1.0F, -2.1F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.04F))
                .texOffs(58, 66).addBox(-1.0F, -1.204F, -1.05F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, 0.16F, -0.4F)),
                PartPose.offsetAndRotation(-3.0F, -3.5F, -0.6F, 0.0F, 0.2F, -0.45F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(52, 66).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, 0.025F)),
                PartPose.offset(2.7F, -1.0F, -3.725F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(126, 66).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, 0.025F)),
                PartPose.offset(-2.7F, -1.0F, -3.725F));
        PartDefinition lArm = animal.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(220, 19).addBox(-3.0F, -3.526F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(-0.15F, -0.042F, 0.034F))
                .texOffs(40, 39).addBox(-3.5F, -2.294F, -2.386F, 7.0F, 7.0F, 5.0F, new CubeDeformation(-0.194F, -0.15F, 0.236F)),
                PartPose.offsetAndRotation(4.9F, 10.6382F, -5.8F, 0.1F, 0.08F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(24, 51).addBox(-2.5F, -0.55F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.049F, -0.15F, 0.179F)),
                PartPose.offsetAndRotation(0.0F, 5.628F, 0.0F, -0.16F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(154, 51).addBox(-3.0F, 0.08F, -5.248F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, 0.08F, -0.1F))
                .texOffs(56, 63).addBox(-2.75F, 0.33F, -5.398F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(234, 66).addBox(-2.75F, 1.0336F, -6.398F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(60, 63).addBox(-1.25F, 0.33F, -5.748F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(238, 66).addBox(-1.25F, 1.0336F, -6.748F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(150, 65).addBox(0.25F, 0.33F, -5.748F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(242, 66).addBox(0.25F, 1.0336F, -6.748F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(246, 65).addBox(1.75F, 0.33F, -5.398F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(96, 67).addBox(1.75F, 1.0336F, -6.398F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 5.612F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition lThigh = animal.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(156, 19).addBox(-3.5F, -4.184F, -4.3746F, 7.0F, 10.0F, 9.0F, new CubeDeformation(-0.2396F, -0.104F, 0.0144F))
                .texOffs(220, 36).addBox(-4.0F, -2.548F, -3.3119F, 8.0F, 7.0F, 7.0F, new CubeDeformation(-0.238F, -0.1F, -0.0515F)),
                PartPose.offsetAndRotation(4.8F, 11.4819F, 8.2F, -0.14F, -0.08F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(206, 50).addBox(-2.5F, -0.644F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.1334F, -0.144F, -0.1158F)),
                PartPose.offsetAndRotation(0.0F, 4.896F, 0.2F, 0.42F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(0, 53).addBox(-2.5F, -0.368F, -2.5F, 5.0F, 3.0F, 5.0F, new CubeDeformation(-0.2428F, 0.132F, 0.008F)),
                PartPose.offsetAndRotation(0.0F, 4.896F, 0.2F, -0.28F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(94, 51).addBox(-3.0F, 0.08F, -5.94F, 6.0F, 2.0F, 9.0F, new CubeDeformation(0.0F, 0.08F, 0.0F))
                .texOffs(150, 62).addBox(-2.75F, 0.33F, -6.19F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(218, 66).addBox(-2.75F, 1.0336F, -7.19F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(44, 63).addBox(-1.25F, 0.33F, -6.54F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(222, 66).addBox(-1.25F, 1.0336F, -7.54F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(48, 63).addBox(0.25F, 0.33F, -6.54F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(226, 66).addBox(0.25F, 1.0336F, -7.54F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(52, 63).addBox(1.75F, 0.33F, -6.19F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(230, 66).addBox(1.75F, 1.0336F, -7.19F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F)),
                PartPose.offset(0.0F, 0.832F, 0.0F));
        PartDefinition rArm = animal.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(76, 21).addBox(-3.0F, -3.526F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(-0.15F, -0.042F, 0.034F))
                .texOffs(0, 41).addBox(-3.5F, -2.294F, -2.386F, 7.0F, 7.0F, 5.0F, new CubeDeformation(-0.194F, -0.15F, 0.236F)),
                PartPose.offsetAndRotation(-4.9F, 10.6382F, -5.8F, 0.1F, -0.08F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(44, 51).addBox(-2.5F, -0.55F, -2.5F, 5.0F, 7.0F, 5.0F, new CubeDeformation(-0.049F, -0.15F, 0.179F)),
                PartPose.offsetAndRotation(0.0F, 5.628F, 0.0F, -0.16F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(64, 52).addBox(-3.0F, 0.08F, -5.248F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.0F, 0.08F, -0.1F))
                .texOffs(30, 66).addBox(-2.75F, 0.33F, -5.398F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(116, 67).addBox(-2.75F, 1.0336F, -6.398F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(34, 66).addBox(-1.25F, 0.33F, -5.748F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(120, 67).addBox(-1.25F, 1.0336F, -6.748F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(38, 66).addBox(0.25F, 0.33F, -5.748F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(180, 67).addBox(0.25F, 1.0336F, -6.748F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(42, 66).addBox(1.75F, 0.33F, -5.398F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(184, 67).addBox(1.75F, 1.0336F, -6.398F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 5.612F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rThigh = animal.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(188, 19).addBox(-3.5F, -4.184F, -4.3746F, 7.0F, 10.0F, 9.0F, new CubeDeformation(-0.2396F, -0.104F, 0.0144F))
                .texOffs(64, 38).addBox(-4.0F, -2.548F, -3.3119F, 8.0F, 7.0F, 7.0F, new CubeDeformation(-0.238F, -0.1F, -0.0515F)),
                PartPose.offsetAndRotation(-4.8F, 11.4819F, 8.2F, -0.14F, 0.08F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(228, 50).addBox(-2.5F, -0.644F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.1334F, -0.144F, -0.1158F)),
                PartPose.offsetAndRotation(0.0F, 4.896F, 0.2F, 0.42F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(182, 59).addBox(-2.5F, -0.368F, -2.5F, 5.0F, 3.0F, 5.0F, new CubeDeformation(-0.2428F, 0.132F, 0.008F)),
                PartPose.offsetAndRotation(0.0F, 4.896F, 0.2F, -0.28F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(124, 51).addBox(-3.0F, 0.08F, -5.94F, 6.0F, 2.0F, 9.0F, new CubeDeformation(0.0F, 0.08F, 0.0F))
                .texOffs(250, 65).addBox(-2.75F, 0.33F, -6.19F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(100, 67).addBox(-2.75F, 1.0336F, -7.19F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(18, 66).addBox(-1.25F, 0.33F, -6.54F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(104, 67).addBox(-1.25F, 1.0336F, -7.54F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(22, 66).addBox(0.25F, 0.33F, -6.54F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(108, 67).addBox(0.25F, 1.0336F, -7.54F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F))
                .texOffs(26, 66).addBox(1.75F, 0.33F, -6.19F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.19F, -0.21F, 0.1F))
                .texOffs(112, 67).addBox(1.75F, 1.0336F, -7.19F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.1544F, 0.2F)),
                PartPose.offset(0.0F, 0.832F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float rear = AnimMath.smooth(entity.getStandingAnimationScale(partial));
        float graze = grazing(Math.max(0F, entity.getEatTime() - partial));
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, graze, rear,
                0F, 0F, 0F, 0F, 0F, 0F, 0F, AnimMath.seed(entity));
    }
}
