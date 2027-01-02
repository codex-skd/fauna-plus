/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityCoyote;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelCoyote<T extends LivingEntity> extends ModelFurredBase<T> {

    private static final Gait COYOTE = new Gait(Family.DOG, 1.25F, 1.6F, 0.5F, 0.55F, 0.25F, 1.6F, false, 1.05F, 0.4F, -0.3F, 0.72F);

    public ModelCoyote(ModelPart root) {
        super(root, COYOTE);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition animal = root.addOrReplaceChild("animal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition body = animal.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-2.5F, -0.92F, -6.976F, 5.0F, 4.0F, 2.0F, new CubeDeformation(-0.0448F, -0.056F, 0.224F))
                .texOffs(118, 0).addBox(-1.5F, -1.92F, -6.976F, 3.0F, 6.0F, 2.0F, new CubeDeformation(0.0912F, -0.192F, 0.184F))
                .texOffs(52, 0).addBox(-3.0F, -1.312F, -4.948F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.0096F, 0.056F, 0.236F))
                .texOffs(0, 0).addBox(-2.0F, -2.312F, -4.948F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.1456F, -0.08F, 0.196F))
                .texOffs(28, 23).addBox(-1.5F, -2.804F, -6.04F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.2024F, 0.148F, 0.152F))
                .texOffs(28, 26).addBox(-1.5F, -2.588F, -3.88F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.084F, 0.148F, 0.152F)),
                PartPose.offset(0.0F, 12.48F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(52, 10).addBox(-2.5F, -1.032F, 0.16F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0265F, -0.024F, 0.12F))
                .texOffs(74, 0).addBox(-1.5F, -2.032F, 0.16F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.1625F, -0.16F, 0.16F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(26, 11).addBox(-2.5F, -0.9168F, -0.372F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.1928F, 0.0192F, 0.188F))
                .texOffs(104, 0).addBox(-2.0F, -1.9168F, -0.372F, 4.0F, 5.0F, 3.0F, new CubeDeformation(-0.1712F, -0.1168F, 0.228F))
                .texOffs(94, 26).addBox(-2.0F, 0.076F, 2.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.0992F, 0.22F, 0.036F))
                .texOffs(104, 22).addBox(-1.0F, -0.924F, 2.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0368F, 0.084F, 0.076F)),
                PartPose.offset(0.0F, 0.0F, 4.488F));
        PartDefinition tail = rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(16, 23).addBox(-1.0F, -0.454F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.136F, 0.046F, -0.136F))
                .texOffs(44, 22).addBox(-0.5F, -0.454F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.136F, -0.154F, -0.136F)),
                PartPose.offsetAndRotation(0.0F, -0.864F, 3.168F, 0.62F, 0.0F, 0.0F));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(50, 22).addBox(-1.0F, -0.666F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.224F, -0.166F, 0.224F))
                .texOffs(56, 22).addBox(-0.5F, -0.166F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.224F, 0.134F, 0.224F)),
                PartPose.offsetAndRotation(0.0F, 2.192F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(0, 18).addBox(-1.5F, -0.31F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.204F, 0.19F, -0.204F))
                .texOffs(92, 16).addBox(-1.0F, -0.31F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.204F, -0.01F, -0.204F)),
                PartPose.offsetAndRotation(0.0F, 2.768F, 0.0F, -0.14F, 0.0F, 0.0F));
        tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(80, 26).addBox(-1.0F, -0.386F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.248F, 0.114F, -0.208F))
                .texOffs(22, 23).addBox(-0.5F, -0.386F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.208F, -0.086F, -0.208F)),
                PartPose.offsetAndRotation(0.0F, 2.48F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-2.0F, -3.5F, -2.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.0327F, 0.1F, -0.2478F))
                .texOffs(36, 0).addBox(-1.0F, -3.1F, -3.0F, 2.0F, 5.0F, 6.0F, new CubeDeformation(0.1673F, 0.1F, 0.0522F))
                .texOffs(102, 16).addBox(-1.5F, -2.716F, -2.8386F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.044F, -0.124F, 0.076F))
                .texOffs(116, 26).addBox(-1.0F, 1.66F, -2.951F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0296F, 0.22F, 0.056F))
                .texOffs(74, 9).addBox(1.4673F, -2.432F, -1.572F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.068F, 0.016F, 0.156F))
                .texOffs(18, 11).addBox(-2.4673F, -2.432F, -1.572F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.068F, 0.016F, 0.156F)),
                PartPose.offsetAndRotation(0.0F, -0.288F, -5.76F, 0.86F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5F, -2.396F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.2487F, 0.196F, -0.079F)),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.0F, -2.3053F, -2.9922F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2133F, -0.0157F, 0.0606F))
                .texOffs(74, 22).addBox(-2.0F, -2.7133F, -2.1106F, 4.0F, 1.0F, 3.0F, new CubeDeformation(-0.2446F, -0.0421F, 0.0264F))
                .texOffs(38, 17).addBox(-1.5F, -1.5F, -4.2054F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.1027F, -0.0499F, -0.2368F))
                .texOffs(112, 15).addBox(-1.0F, -0.8092F, -7.2661F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.046F, -0.1223F, 0.2133F))
                .texOffs(74, 26).addBox(-0.5F, -1.1869F, -5.2634F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0724F, -0.1184F, 0.1706F))
                .texOffs(6, 27).addBox(-0.5F, -0.8816F, -7.903F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1869F, 0.0342F, -0.1184F))
                .texOffs(10, 27).addBox(0.0342F, 0.9119F, -7.5214F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.271F, -0.0039F, -0.271F))
                .texOffs(14, 27).addBox(1.2935F, -1.3014F, -3.5528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0039F, -0.1566F, -0.3855F))
                .texOffs(18, 27).addBox(1.1027F, -1.3014F, -3.6291F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3092F, -0.1966F, -0.3855F))
                .texOffs(22, 27).addBox(1.7133F, -1.3014F, -3.1512F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3855F, -0.1966F, -0.1384F))
                .texOffs(38, 27).addBox(-1.0342F, 0.9119F, -7.5214F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.271F, -0.0039F, -0.271F))
                .texOffs(42, 27).addBox(-2.2935F, -1.3014F, -3.5528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0039F, -0.1566F, -0.3855F))
                .texOffs(46, 27).addBox(-2.1027F, -1.3014F, -3.6291F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3092F, -0.1966F, -0.3855F))
                .texOffs(50, 27).addBox(-2.7133F, -1.3014F, -3.1512F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3855F, -0.1966F, -0.1384F)),
                PartPose.offsetAndRotation(0.0F, -1.792F, -0.4F, -0.56F, 0.0F, 0.0F));
        head.addOrReplaceChild("lCheek", CubeListBuilder.create()
                .texOffs(110, 21).addBox(-0.5F, -1.3168F, -0.5421F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0342F, -0.0957F, 0.2211F)),
                PartPose.offsetAndRotation(2.0606F, 0.1526F, -1.0685F, 0.0F, 0.35F, 0.0F));
        head.addOrReplaceChild("rCheek", CubeListBuilder.create()
                .texOffs(38, 22).addBox(-0.5F, -1.3168F, -0.5421F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0342F, -0.0957F, 0.2211F)),
                PartPose.offsetAndRotation(-2.0606F, 0.1526F, -1.0685F, 0.0F, -0.35F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(70, 16).addBox(-0.5F, -0.1566F, -4.637F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.225F, -0.0039F, 0.2475F))
                .texOffs(54, 27).addBox(-0.1184F, -0.8253F, -4.9647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3092F, -0.1384F, -0.3092F))
                .texOffs(58, 27).addBox(-0.8816F, -0.8253F, -4.9647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3092F, -0.1384F, -0.3092F)),
                PartPose.offset(0.0F, 0.9922F, -2.2896F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(104, 26).addBox(-1.0F, -0.9579F, -0.5382F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.183F, 0.1869F, -0.0802F))
                .texOffs(110, 26).addBox(-1.0F, -2.1027F, -0.5229F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1246F, 0.1869F, -0.1566F))
                .texOffs(62, 27).addBox(-0.5F, -3.2475F, -0.5076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0268F, 0.1869F, -0.2329F))
                .texOffs(86, 26).addBox(-0.5F, -2.0303F, -0.9961F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1625F, 0.0303F, -0.4237F)),
                PartPose.offsetAndRotation(1.5264F, -2.2896F, -0.1526F, 0.06F, -0.28F, 0.16F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(122, 26).addBox(-1.0F, -0.9579F, -0.5382F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.183F, 0.1869F, -0.0802F))
                .texOffs(0, 27).addBox(-1.0F, -2.1027F, -0.5229F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1246F, 0.1869F, -0.1566F))
                .texOffs(4, 29).addBox(-0.5F, -3.2475F, -0.5076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0268F, 0.1869F, -0.2329F))
                .texOffs(90, 26).addBox(-0.5F, -2.0303F, -0.9961F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1625F, 0.0303F, -0.4237F)),
                PartPose.offsetAndRotation(-1.5264F, -2.2896F, -0.1526F, 0.06F, 0.28F, -0.16F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(0, 29).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1348F, -0.0566F, -0.123F)),
                PartPose.offset(1.6626F, -0.8014F, -2.5666F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(48, 29).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1348F, -0.0566F, -0.123F)),
                PartPose.offset(-1.6626F, -0.8014F, -2.5666F));
        PartDefinition lArm = animal.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(42, 11).addBox(-1.0F, -2.7156F, -1.4374F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.1236F, 0.1446F, -0.0603F))
                .texOffs(10, 18).addBox(-0.5F, -0.3559F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2452F, -0.0699F, 0.0731F))
                .texOffs(16, 18).addBox(-0.5F, 2.0752F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.126F, -0.0699F, -0.1952F)),
                PartPose.offsetAndRotation(1.98F, 13.0924F, -4.032F, 0.1F, 0.0F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(62, 22).addBox(-0.5F, -0.2549F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0067F, 0.1451F, 0.0664F)),
                PartPose.offsetAndRotation(0.0F, 4.5762F, 0.0F, -0.16F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(106, 28).addBox(-0.5F, -0.15F, -0.649F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0962F, 0.05F, 0.1856F))
                .texOffs(96, 22).addBox(-1.0F, 0.7F, -1.1669F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1654F, -0.2F, 0.1017F))
                .texOffs(110, 28).addBox(-0.9173F, 1.38F, -1.901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1827F, 0.08F, -0.2317F))
                .texOffs(114, 28).addBox(-0.9173F, 1.6F, -2.3692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2997F, -0.2F, -0.2F))
                .texOffs(118, 28).addBox(-0.0827F, 1.38F, -1.901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1827F, 0.08F, -0.2317F))
                .texOffs(122, 28).addBox(-0.0827F, 1.6F, -2.3692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2997F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 3.8612F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition lThigh = animal.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(88, 8).addBox(-1.0F, -2.0654F, -1.8748F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0015F, 0.1573F, -0.2473F))
                .texOffs(48, 17).addBox(-1.0F, 1.8765F, -1.5298F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.1952F, 0.046F, -0.2183F)),
                PartPose.offsetAndRotation(1.8216F, 11.92F, 5.04F, -0.12F, 0.0F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(26, 17).addBox(-0.5F, -0.7695F, -1.0298F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.1856F, -0.1695F, -0.1356F)),
                PartPose.offsetAndRotation(0.0F, 3.5302F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(22, 18).addBox(-0.5F, -0.6388F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0067F, -0.0388F, 0.0664F)),
                PartPose.offsetAndRotation(0.0F, 3.138F, 0.2F, -0.56F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(66, 27).addBox(-0.5F, -0.15F, -0.649F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0962F, 0.05F, 0.1856F))
                .texOffs(88, 22).addBox(-1.0F, 0.7F, -1.1669F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1654F, -0.2F, 0.1017F))
                .texOffs(70, 27).addBox(-0.9173F, 1.38F, -1.901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1827F, 0.08F, -0.2317F))
                .texOffs(94, 28).addBox(-0.9173F, 1.6F, -2.3692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2997F, -0.2F, -0.2F))
                .texOffs(98, 28).addBox(-0.0827F, 1.38F, -1.901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1827F, 0.08F, -0.2317F))
                .texOffs(102, 28).addBox(-0.0827F, 1.6F, -2.3692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2997F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 3.3995F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rArm = animal.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(82, 16).addBox(-1.0F, -2.7156F, -1.4374F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.1236F, 0.1446F, -0.0603F))
                .texOffs(116, 21).addBox(-0.5F, -0.3559F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.2452F, -0.0699F, 0.0731F))
                .texOffs(122, 21).addBox(-0.5F, 2.0752F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.126F, -0.0699F, -0.1952F)),
                PartPose.offsetAndRotation(-1.98F, 13.0924F, -4.032F, 0.1F, 0.0F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(70, 22).addBox(-0.5F, -0.2549F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0067F, 0.1451F, 0.0664F)),
                PartPose.offsetAndRotation(0.0F, 4.5762F, 0.0F, -0.16F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(28, 29).addBox(-0.5F, -0.15F, -0.649F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0962F, 0.05F, 0.1856F))
                .texOffs(8, 23).addBox(-1.0F, 0.7F, -1.1669F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1654F, -0.2F, 0.1017F))
                .texOffs(32, 29).addBox(-0.9173F, 1.38F, -1.901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1827F, 0.08F, -0.2317F))
                .texOffs(36, 29).addBox(-0.9173F, 1.6F, -2.3692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2997F, -0.2F, -0.2F))
                .texOffs(40, 29).addBox(-0.0827F, 1.38F, -1.901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1827F, 0.08F, -0.2317F))
                .texOffs(44, 29).addBox(-0.0827F, 1.6F, -2.3692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2997F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 3.8612F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rThigh = animal.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(100, 8).addBox(-1.0F, -2.0654F, -1.8748F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0015F, 0.1573F, -0.2473F))
                .texOffs(58, 17).addBox(-1.0F, 1.8765F, -1.5298F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.1952F, 0.046F, -0.2183F)),
                PartPose.offsetAndRotation(-1.8216F, 11.92F, 5.04F, -0.12F, 0.0F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(32, 17).addBox(-0.5F, -0.7695F, -1.0298F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.1856F, -0.1695F, -0.1356F)),
                PartPose.offsetAndRotation(0.0F, 3.5302F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(66, 22).addBox(-0.5F, -0.6388F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0067F, -0.0388F, 0.0664F)),
                PartPose.offsetAndRotation(0.0F, 3.138F, 0.2F, -0.56F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(8, 29).addBox(-0.5F, -0.15F, -0.649F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0962F, 0.05F, 0.1856F))
                .texOffs(0, 23).addBox(-1.0F, 0.7F, -1.1669F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1654F, -0.2F, 0.1017F))
                .texOffs(12, 29).addBox(-0.9173F, 1.38F, -1.901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1827F, 0.08F, -0.2317F))
                .texOffs(16, 29).addBox(-0.9173F, 1.6F, -2.3692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2997F, -0.2F, -0.2F))
                .texOffs(20, 29).addBox(-0.0827F, 1.38F, -1.901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1827F, 0.08F, -0.2317F))
                .texOffs(24, 29).addBox(-0.0827F, 1.6F, -2.3692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2997F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 3.3995F, 0.0F, 0.06F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float sit = 0F;
        float tail = 0F;
        float tame = 0F;
        float snarl = 0F;
        float attack = 0F;
        if (entity instanceof EntityCoyote coyote) {
            sit = coyote.getSitPose().get(partial);
            // A badly hurt pet tucks its tail without putting it through its belly.
            tail = Math.max(-0.5F, coyote.getTailRotation());
            tame = coyote.isTame() ? 1F : 0F;
            attack = coyote.getChargeVisuals().getBlow(partial);
            snarl = coyote.getChargeVisuals().getCharge(partial);
            if (!coyote.isTame() && (!coyote.isDaytime() || coyote.isHostileDaytime())) {
                snarl = Math.max(snarl, 0.5F);
            }
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, 0F, 0F,
                0F, sit, tail, tame, snarl, attack, 0F, AnimMath.seed(entity));
    }
}
