/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityWalrus;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelWalrus<T extends LivingEntity> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart loin;
    private final ModelPart rump;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart lArm;
    private final ModelPart rArm;
    private final ModelPart lFlipper;
    private final ModelPart rFlipper;
    private final ModelPart lHindLeg;
    private final ModelPart rHindLeg;

    public ModelWalrus(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.loin = body.getChild("loin");
        this.rump = loin.getChild("rump");
        this.lHindLeg = rump.getChild("lHindLeg");
        this.rHindLeg = rump.getChild("rHindLeg");
        this.neck = body.getChild("neck");
        this.head = neck.getChild("head");
        this.jaw = head.getChild("jaw");
        this.lArm = body.getChild("lArm");
        this.lFlipper = lArm.getChild("lFlipper");
        this.rArm = body.getChild("rArm");
        this.rFlipper = rArm.getChild("rFlipper");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(218, 45).addBox(-5.0F, -11.4F, -14.9F, 10.0F, 16.0F, 4.0F, new CubeDeformation(-0.24F, 0.0F, 0.02F))
                .texOffs(0, 66).addBox(-7.0F, -10.08F, -14.9F, 14.0F, 14.0F, 4.0F, new CubeDeformation(-0.03F, 0.2F, 0.1F))
                .texOffs(0, 101).addBox(-8.5F, -7.78F, -14.9F, 17.0F, 11.0F, 4.0F, new CubeDeformation(0.0F, -0.22F, 0.06F))
                .texOffs(140, 0).addBox(-6.0F, -12.4F, -10.9F, 12.0F, 20.0F, 4.0F, new CubeDeformation(-0.12F, -0.2F, 0.02F))
                .texOffs(0, 26).addBox(-8.5F, -11.008F, -10.9F, 17.0F, 18.0F, 4.0F, new CubeDeformation(0.11F, -0.18F, 0.1F))
                .texOffs(36, 67).addBox(-10.5F, -7.528F, -10.9F, 21.0F, 13.0F, 4.0F, new CubeDeformation(0.0F, -0.032F, 0.06F))
                .texOffs(36, 0).addBox(-6.5F, -11.8F, -6.9F, 13.0F, 21.0F, 4.0F, new CubeDeformation(0.052F, 0.2F, 0.02F))
                .texOffs(172, 23).addBox(-9.5F, -10.372F, -6.9F, 19.0F, 19.0F, 4.0F, new CubeDeformation(0.094F, 0.13F, 0.1F))
                .texOffs(188, 65).addBox(-11.5F, -6.802F, -6.9F, 23.0F, 14.0F, 4.0F, new CubeDeformation(0.2F, 0.062F, 0.06F))
                .texOffs(0, 0).addBox(-7.0F, -11.2F, -2.9F, 14.0F, 22.0F, 4.0F, new CubeDeformation(-0.168F, -0.2F, 0.02F))
                .texOffs(172, 0).addBox(-10.0F, -9.268F, -2.9F, 20.0F, 19.0F, 4.0F, new CubeDeformation(0.004F, 0.22F, 0.1F))
                .texOffs(132, 65).addBox(-12.0F, -5.688F, -2.9F, 24.0F, 14.0F, 4.0F, new CubeDeformation(0.2F, 0.128F, 0.06F))
                .texOffs(106, 0).addBox(-7.0F, -9.92F, 1.2F, 14.0F, 21.0F, 3.0F, new CubeDeformation(-0.112F, -0.12F, 0.12F))
                .texOffs(118, 24).addBox(-10.0F, -8.484F, 1.2F, 20.0F, 19.0F, 3.0F, new CubeDeformation(0.086F, -0.14F, 0.2F))
                .texOffs(116, 83).addBox(-12.5F, -4.944F, 1.2F, 25.0F, 14.0F, 3.0F, new CubeDeformation(-0.2F, -0.136F, 0.16F)),
                PartPose.offset(0.0F, 12.5728F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-7.0F, -9.8F, 0.1F, 14.0F, 20.0F, 4.0F, new CubeDeformation(-0.168F, -0.2F, 0.02F))
                .texOffs(70, 24).addBox(-10.0F, -8.408F, 0.1F, 20.0F, 18.0F, 4.0F, new CubeDeformation(0.004F, -0.18F, 0.1F))
                .texOffs(172, 83).addBox(-12.0F, -4.928F, 0.1F, 24.0F, 13.0F, 4.0F, new CubeDeformation(0.2F, -0.032F, 0.06F))
                .texOffs(218, 23).addBox(-6.5F, -8.02F, 4.1F, 13.0F, 18.0F, 4.0F, new CubeDeformation(0.052F, -0.02F, 0.02F))
                .texOffs(86, 46).addBox(-9.5F, -6.64F, 4.1F, 19.0F, 16.0F, 4.0F, new CubeDeformation(0.094F, 0.1F, 0.1F))
                .texOffs(150, 100).addBox(-11.5F, -3.74F, 4.1F, 23.0F, 12.0F, 4.0F, new CubeDeformation(0.2F, -0.06F, 0.06F))
                .texOffs(132, 46).addBox(-6.0F, -6.14F, 8.2F, 12.0F, 16.0F, 3.0F, new CubeDeformation(0.048F, 0.06F, 0.12F))
                .texOffs(0, 48).addBox(-9.0F, -5.276F, 8.2F, 18.0F, 15.0F, 3.0F, new CubeDeformation(-0.144F, -0.21F, 0.2F))
                .texOffs(32, 116).addBox(-11.0F, -2.466F, 8.2F, 22.0F, 11.0F, 3.0F, new CubeDeformation(-0.2F, -0.154F, 0.16F)),
                PartPose.offset(0.0F, 1.0F, 4.0F));
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(86, 66).addBox(-5.5F, -7.1F, -0.1F, 11.0F, 14.0F, 4.0F, new CubeDeformation(-0.068F, 0.1F, -0.18F))
                .texOffs(48, 84).addBox(-8.0F, -6.316F, -0.1F, 16.0F, 13.0F, 4.0F, new CubeDeformation(-0.046F, -0.11F, -0.1F))
                .texOffs(204, 116).addBox(-9.5F, -3.606F, -0.1F, 19.0F, 9.0F, 4.0F, new CubeDeformation(0.2F, 0.186F, -0.14F))
                .texOffs(204, 100).addBox(-4.5F, -4.92F, 3.4F, 9.0F, 12.0F, 4.0F, new CubeDeformation(-0.02F, -0.12F, -0.28F))
                .texOffs(42, 101).addBox(-6.5F, -4.164F, 3.4F, 13.0F, 11.0F, 4.0F, new CubeDeformation(0.06F, -0.19F, -0.2F))
                .texOffs(204, 129).addBox(-8.0F, -2.074F, 3.4F, 16.0F, 8.0F, 4.0F, new CubeDeformation(0.0F, -0.106F, -0.24F))
                .texOffs(120, 117).addBox(-3.5F, -2.15F, 7.1F, 7.0F, 9.0F, 3.0F, new CubeDeformation(-0.14F, 0.05F, 0.02F))
                .texOffs(120, 129).addBox(-5.0F, -1.488F, 7.1F, 10.0F, 8.0F, 3.0F, new CubeDeformation(-0.08F, 0.075F, 0.1F))
                .texOffs(146, 130).addBox(-6.0F, -0.013F, 7.1F, 12.0F, 6.0F, 3.0F, new CubeDeformation(0.0F, 0.003F, 0.06F))
                .texOffs(244, 129).addBox(-2.0F, 0.4F, 10.0F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.072F, 0.0F, -0.08F))
                .texOffs(224, 141).addBox(-3.0F, 1.02F, 10.0F, 6.0F, 5.0F, 2.0F, new CubeDeformation(0.034F, 0.2F, 0.0F))
                .texOffs(134, 148).addBox(-3.5F, 1.78F, 10.0F, 7.0F, 4.0F, 2.0F, new CubeDeformation(0.2F, -0.06F, -0.04F)),
                PartPose.offset(0.0F, 3.0F, 11.0F));
        PartDefinition lHindLeg = rump.addOrReplaceChild("lHindLeg", CubeListBuilder.create()
                .texOffs(64, 130).addBox(-2.6F, -2.52F, -2.8F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F, 0.08F, -0.2F)),
                PartPose.offsetAndRotation(5.4F, 3.2F, 7.0F, 0.0F, -0.62F, 0.0F));
        lHindLeg.addOrReplaceChild("lHindFlipper", CubeListBuilder.create()
                .texOffs(0, 131).addBox(-1.55F, -1.0F, -3.5F, 7.0F, 2.0F, 7.0F, new CubeDeformation(-0.05F, -0.2F, 0.2F))
                .texOffs(38, 152).addBox(5.2F, -0.55F, -3.485F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.05F, 0.115F))
                .texOffs(168, 153).addBox(9.15F, -1.2F, -3.423F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F))
                .texOffs(50, 152).addBox(4.849F, -0.51F, -2.005F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.151F, 0.05F, 0.115F))
                .texOffs(172, 153).addBox(8.448F, -1.16F, -1.943F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F))
                .texOffs(118, 152).addBox(4.998F, -0.47F, -0.525F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F, 0.05F, 0.115F))
                .texOffs(176, 153).addBox(7.746F, -1.12F, -0.463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F))
                .texOffs(242, 152).addBox(5.147F, -0.43F, 0.955F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.147F, 0.05F, 0.115F))
                .texOffs(180, 153).addBox(7.044F, -1.08F, 1.017F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F))
                .texOffs(0, 153).addBox(4.796F, -0.39F, 2.435F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F, 0.05F, 0.115F))
                .texOffs(184, 153).addBox(6.342F, -1.04F, 2.497F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F)),
                PartPose.offsetAndRotation(2.8F, 3.0F, 0.6F, 0.0F, 0.1F, 0.0F));
        PartDefinition rHindLeg = rump.addOrReplaceChild("rHindLeg", CubeListBuilder.create()
                .texOffs(88, 130).addBox(-3.4F, -2.52F, -2.8F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F, 0.08F, -0.2F)),
                PartPose.offsetAndRotation(-5.4F, 3.2F, 7.0F, 0.0F, 0.62F, 0.0F));
        rHindLeg.addOrReplaceChild("rHindFlipper", CubeListBuilder.create()
                .texOffs(174, 139).addBox(-5.45F, -1.0F, -3.5F, 7.0F, 2.0F, 7.0F, new CubeDeformation(-0.05F, -0.2F, 0.2F))
                .texOffs(74, 152).addBox(-10.2F, -0.55F, -3.485F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.05F, 0.115F))
                .texOffs(40, 154).addBox(-10.15F, -1.2F, -3.423F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F))
                .texOffs(86, 152).addBox(-9.849F, -0.51F, -2.005F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.151F, 0.05F, 0.115F))
                .texOffs(44, 154).addBox(-9.448F, -1.16F, -1.943F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F))
                .texOffs(224, 152).addBox(-8.998F, -0.47F, -0.525F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F, 0.05F, 0.115F))
                .texOffs(48, 154).addBox(-8.746F, -1.12F, -0.463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F))
                .texOffs(16, 153).addBox(-8.147F, -0.43F, 0.955F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.147F, 0.05F, 0.115F))
                .texOffs(52, 154).addBox(-8.044F, -1.08F, 1.017F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F))
                .texOffs(24, 153).addBox(-7.796F, -0.39F, 2.435F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F, 0.05F, 0.115F))
                .texOffs(56, 154).addBox(-7.342F, -1.04F, 2.497F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.241F)),
                PartPose.offsetAndRotation(-2.8F, 3.0F, 0.6F, 0.0F, -0.1F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(220, 0).addBox(-5.0F, -7.4F, -4.0F, 10.0F, 16.0F, 7.0F, new CubeDeformation(0.22F, 0.2F, -0.08F))
                .texOffs(42, 46).addBox(-7.5F, -6.4F, -4.0F, 15.0F, 14.0F, 7.0F, new CubeDeformation(-0.192F, 0.216F, 0.0F))
                .texOffs(0, 84).addBox(-8.5F, -4.4F, -4.0F, 17.0F, 10.0F, 7.0F, new CubeDeformation(0.2F, 0.248F, -0.04F))
                .texOffs(162, 46).addBox(-4.5F, -7.3F, -7.2F, 9.0F, 15.0F, 4.0F, new CubeDeformation(0.12F, -0.2F, -0.28F))
                .texOffs(88, 100).addBox(-6.5F, -6.3F, -7.2F, 13.0F, 13.0F, 4.0F, new CubeDeformation(-0.032F, -0.076F, -0.2F))
                .texOffs(82, 117).addBox(-7.5F, -4.3F, -7.2F, 15.0F, 9.0F, 4.0F, new CubeDeformation(0.2F, 0.172F, -0.24F))
                .texOffs(230, 100).addBox(-4.0F, -6.7F, -9.6F, 8.0F, 13.0F, 3.0F, new CubeDeformation(0.02F, -0.1F, -0.08F))
                .texOffs(150, 116).addBox(-5.5F, -5.7F, -9.6F, 11.0F, 11.0F, 3.0F, new CubeDeformation(0.128F, 0.132F, 0.0F))
                .texOffs(32, 130).addBox(-6.5F, -4.2F, -9.6F, 13.0F, 8.0F, 3.0F, new CubeDeformation(0.2F, 0.096F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, -3.0F, -12.0F, -0.34F, 0.0F, 0.0F));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 116).addBox(-5.0F, -5.0F, -4.6F, 10.0F, 9.0F, 6.0F, new CubeDeformation(0.2F, -0.2F, 0.0F))
                .texOffs(178, 116).addBox(-4.0F, -5.2F, -4.0F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.2F, 0.2F, 0.2F))
                .texOffs(86, 141).addBox(-4.5F, -3.7F, -6.4F, 9.0F, 6.0F, 2.0F, new CubeDeformation(0.1F, 0.2F, 0.2F))
                .texOffs(152, 148).addBox(-3.0F, -3.2F, -8.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, 0.0F, 0.0F))
                .texOffs(204, 148).addBox(4.6F, -3.15F, -4.75F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.25F, -0.25F))
                .texOffs(16, 149).addBox(4.58F, -3.55F, -4.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.42F, -0.25F, 0.05F))
                .texOffs(128, 152).addBox(0.7F, -2.7F, -8.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.35F))
                .texOffs(210, 148).addBox(-5.6F, -3.15F, -4.75F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.25F, -0.25F))
                .texOffs(86, 149).addBox(-5.58F, -3.55F, -4.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.42F, -0.25F, 0.05F))
                .texOffs(250, 152).addBox(-1.7F, -2.7F, -8.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, -1.2F, -9.4F, 0.46F, 0.0F, 0.0F));
        head.addOrReplaceChild("lPad", CubeListBuilder.create()
                .texOffs(22, 141).addBox(-2.5F, -2.3F, -2.6F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.1F, 0.0F, 0.0F))
                .texOffs(58, 141).addBox(-2.0F, -2.8F, -2.0F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.1F, 0.0F, 0.2F))
                .texOffs(184, 148).addBox(-2.0F, -1.8F, -3.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.06F, 0.0F, 0.0F))
                .texOffs(92, 149).addBox(-2.0F, 0.4F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.35F))
                .texOffs(96, 149).addBox(-2.0F, 1.35F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.39F, 0.0F, -0.39F))
                .texOffs(100, 149).addBox(-2.0F, 2.3F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.43F, 0.0F, -0.43F))
                .texOffs(104, 149).addBox(-0.95F, 0.55F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.15F, -0.35F))
                .texOffs(108, 149).addBox(-0.95F, 1.5F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.39F, 0.15F, -0.39F))
                .texOffs(112, 149).addBox(-0.95F, 2.45F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.43F, 0.15F, -0.43F))
                .texOffs(108, 141).addBox(0.1F, 0.2F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F))
                .texOffs(108, 145).addBox(0.1F, 1.15F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.39F, -0.2F, -0.39F))
                .texOffs(216, 148).addBox(0.1F, 2.1F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.43F, -0.2F, -0.43F))
                .texOffs(220, 148).addBox(1.15F, 0.35F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.05F, -0.35F))
                .texOffs(224, 148).addBox(1.15F, 1.3F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.39F, -0.05F, -0.39F))
                .texOffs(228, 148).addBox(1.15F, 2.25F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.43F, -0.05F, -0.43F)),
                PartPose.offsetAndRotation(2.7F, 0.6F, -7.2F, 0.0F, -0.12F, 0.0F));
        PartDefinition lTusk = head.addOrReplaceChild("lTusk", CubeListBuilder.create()
                .texOffs(244, 137).addBox(-1.0F, -0.8F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F, 0.2F, 0.0F)),
                PartPose.offsetAndRotation(2.6F, 2.4F, -7.6F, -0.06F, 0.0F, -0.05F));
        lTusk.addOrReplaceChild("lTuskTip", CubeListBuilder.create()
                .texOffs(240, 145).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F))
                .texOffs(116, 149).addBox(-0.5F, 4.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 5.2F, 0.0F, 0.12F, 0.0F, 0.07F));
        head.addOrReplaceChild("rPad", CubeListBuilder.create()
                .texOffs(40, 141).addBox(-2.5F, -2.3F, -2.6F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.1F, -0.04F, 0.0F))
                .texOffs(72, 141).addBox(-2.0F, -2.8F, -2.0F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.1F, 0.0F, 0.2F))
                .texOffs(194, 148).addBox(-2.0F, -1.8F, -3.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.06F, 0.0F, 0.0F))
                .texOffs(120, 149).addBox(1.0F, 0.4F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, -0.35F))
                .texOffs(124, 149).addBox(1.0F, 1.35F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.39F, 0.0F, -0.39F))
                .texOffs(128, 149).addBox(1.0F, 2.3F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.43F, 0.0F, -0.43F))
                .texOffs(22, 150).addBox(-0.05F, 0.55F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.15F, -0.35F))
                .texOffs(26, 150).addBox(-0.05F, 1.5F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.39F, 0.15F, -0.39F))
                .texOffs(30, 150).addBox(-0.05F, 2.45F, -3.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.43F, 0.15F, -0.43F))
                .texOffs(232, 148).addBox(-1.1F, 0.2F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F))
                .texOffs(236, 148).addBox(-1.1F, 1.15F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.39F, -0.2F, -0.39F))
                .texOffs(0, 149).addBox(-1.1F, 2.1F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.43F, -0.2F, -0.43F))
                .texOffs(4, 149).addBox(-2.15F, 0.35F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.05F, -0.35F))
                .texOffs(8, 149).addBox(-2.15F, 1.3F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.39F, -0.05F, -0.39F))
                .texOffs(12, 149).addBox(-2.15F, 2.25F, -3.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.43F, -0.05F, -0.43F)),
                PartPose.offsetAndRotation(-2.7F, 0.6F, -7.2F, 0.0F, 0.12F, 0.0F));
        PartDefinition rTusk = head.addOrReplaceChild("rTusk", CubeListBuilder.create()
                .texOffs(134, 140).addBox(-1.0F, -0.8F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F, 0.2F, 0.0F)),
                PartPose.offsetAndRotation(-2.6F, 2.4F, -7.6F, -0.06F, 0.0F, 0.05F));
        rTusk.addOrReplaceChild("rTuskTip", CubeListBuilder.create()
                .texOffs(248, 145).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F))
                .texOffs(34, 150).addBox(-0.5F, 4.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 5.2F, 0.0F, 0.12F, 0.0F, -0.07F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(202, 141).addBox(-3.0F, -0.2F, -4.2F, 6.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F))
                .texOffs(168, 148).addBox(-2.0F, -0.6F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.2F, -0.3F, 0.0F)),
                PartPose.offset(0.0F, 2.6F, -3.4F));
        PartDefinition lArm = body.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(228, 83).addBox(-3.0F, -3.1F, -3.8F, 6.0F, 9.0F, 8.0F, new CubeDeformation(-0.2F, 0.1F, -0.2F))
                .texOffs(0, 140).addBox(-2.5F, 4.2F, -2.8F, 5.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(9.4F, 3.6F, -8.0F, 0.1F, 0.0F, -0.5F));
        lArm.addOrReplaceChild("lFlipper", CubeListBuilder.create()
                .texOffs(176, 130).addBox(-1.35F, -1.0F, -3.5F, 7.0F, 2.0F, 7.0F, new CubeDeformation(0.15F, -0.2F, 0.1F))
                .texOffs(38, 150).addBox(5.3F, -0.55F, -3.405F, 6.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, 0.095F))
                .texOffs(32, 153).addBox(9.95F, -1.2F, -3.344F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F))
                .texOffs(66, 150).addBox(5.423F, -0.51F, -1.965F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.023F, 0.05F, 0.095F))
                .texOffs(152, 153).addBox(9.196F, -1.16F, -1.904F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F))
                .texOffs(98, 152).addBox(5.546F, -0.47F, -0.525F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.146F, 0.05F, 0.095F))
                .texOffs(156, 153).addBox(8.442F, -1.12F, -0.464F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F))
                .texOffs(108, 152).addBox(5.169F, -0.43F, 0.915F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.231F, 0.05F, 0.095F))
                .texOffs(160, 153).addBox(7.688F, -1.08F, 0.976F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F))
                .texOffs(234, 152).addBox(5.292F, -0.39F, 2.355F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F, 0.05F, 0.095F))
                .texOffs(164, 153).addBox(6.934F, -1.04F, 2.416F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F)),
                PartPose.offsetAndRotation(0.4F, 7.6287F, 0.0F, 0.0F, -0.5F, 0.5F));
        PartDefinition rArm = body.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(122, 100).addBox(-3.0F, -3.1F, -3.8F, 6.0F, 9.0F, 8.0F, new CubeDeformation(-0.2F, 0.1F, -0.2F))
                .texOffs(112, 140).addBox(-2.5F, 4.2F, -2.8F, 5.0F, 3.0F, 6.0F, new CubeDeformation(-0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(-9.4F, 3.6F, -8.0F, 0.1F, 0.0F, 0.5F));
        rArm.addOrReplaceChild("rFlipper", CubeListBuilder.create()
                .texOffs(146, 139).addBox(-5.65F, -1.0F, -3.5F, 7.0F, 2.0F, 7.0F, new CubeDeformation(0.15F, -0.2F, 0.1F))
                .texOffs(52, 150).addBox(-11.3F, -0.55F, -3.405F, 6.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.05F, 0.095F))
                .texOffs(188, 153).addBox(-10.95F, -1.2F, -3.344F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F))
                .texOffs(62, 152).addBox(-10.423F, -0.51F, -1.965F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.023F, 0.05F, 0.095F))
                .texOffs(192, 153).addBox(-10.196F, -1.16F, -1.904F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F))
                .texOffs(204, 152).addBox(-9.546F, -0.47F, -0.525F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.146F, 0.05F, 0.095F))
                .texOffs(196, 153).addBox(-9.442F, -1.12F, -0.464F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F))
                .texOffs(214, 152).addBox(-9.169F, -0.43F, 0.915F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.231F, 0.05F, 0.095F))
                .texOffs(200, 153).addBox(-8.688F, -1.08F, 0.976F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F))
                .texOffs(8, 153).addBox(-8.292F, -0.39F, 2.355F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F, 0.05F, 0.095F))
                .texOffs(36, 154).addBox(-7.934F, -1.04F, 2.416F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.35F, -0.248F)),
                PartPose.offsetAndRotation(-0.4F, 7.6287F, 0.0F, 0.0F, 0.5F, -0.5F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** swim: 0..1, in the water. charge, blow: of ChargeVisuals. */
    public void animate(float swing, float amount, float age, float yaw, float pitch, float swim, float charge, float blow, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float land = 1F - swim;
        float m = Math.min(1F, amount * 1.6F);
        float k = m * land;
        float w = swing * 1.1F;
        float still = (1F - m) * land * (1F - charge);
        float look = (float) Math.toRadians(Mth.clamp(yaw, -50F, 50F));
        float up = (float) Math.toRadians(Mth.clamp(pitch, -40F, 40F));
        neck.yRot += 0.4F * look;
        head.yRot += 0.6F * look;
        neck.xRot += 0.35F * up;
        head.xRot += 0.65F * up;

        // breath
        float b = Mth.sin(t * 0.06F);
        neck.xRot += 0.025F * b * still;
        loin.xRot += 0.01F * b * still;

        animateLand(k, w);
        animateSwim(swim, amount, t, swing);
        animateIdle(t, still);
        animateHit(land, charge, blow);
    }

    // on land it heaves itself forward: one hand and then the other, and the rump follows with a hunch
    private void animateLand(float k, float w) {
        float h = 0.5F - 0.5F * Mth.cos(2F * w);
        body.xRot -= 0.07F * k * h;
        body.y -= 0.9F * k * h;
        loin.xRot += 0.11F * k * h;
        rump.xRot -= 0.05F * k * h;
        body.zRot += 0.05F * k * Mth.sin(w);
        loin.yRot += 0.05F * k * Mth.sin(w);
        neck.xRot += 0.08F * k * Mth.sin(2F * w - 0.5F);
        animateLandSide(lArm, lFlipper, lHindLeg, 1F, k, w);
        animateLandSide(rArm, rFlipper, rHindLeg, -1F, k, w);
    }

    private void animateLandSide(ModelPart arm, ModelPart flipper, ModelPart hindLeg, float s, float k, float w) {
        float a = s * Mth.sin(w); // the hands are half a cycle apart
        float lift = Math.max(0F, -s * Mth.cos(w)); // off the ground while it goes forward
        arm.xRot += 0.38F * k * a;
        flipper.xRot -= 0.38F * k * a;
        arm.zRot -= s * (0.26F * k * lift + 0.05F * k * Mth.sin(w) * s);
        flipper.zRot += s * 0.1F * k * lift;
        hindLeg.yRot -= s * 0.22F * k * s * Mth.sin(w + 0.6F);
    }

    // in the water it stretches out, sweeps the hind flippers from side to side and steers with the hands
    private void animateSwim(float swim, float amount, float t, float swing) {
        float v = 0.45F + 0.55F * Math.min(1F, amount);
        float x = t * 0.09F + swing * 0.18F;
        neck.xRot += 0.3F * swim;
        head.xRot -= 0.42F * swim;
        body.yRot += 0.05F * v * Mth.sin(x) * swim;
        body.xRot += 0.03F * Mth.sin(x * 0.5F) * swim;
        loin.yRot += 0.11F * v * Mth.sin(x - 0.6F) * swim;
        rump.yRot += 0.19F * v * Mth.sin(x - 1.2F) * swim;
        rump.xRot += 0.1F * swim;
        animateSwimSide(lArm, lFlipper, lHindLeg, 1F, v, x, swim);
        animateSwimSide(rArm, rFlipper, rHindLeg, -1F, v, x, swim);
    }

    private void animateSwimSide(ModelPart arm, ModelPart flipper, ModelPart hindLeg, float s, float v, float x, float swim) {
        arm.zRot += s * (0.1F + 0.12F * v * Mth.sin(x)) * swim;
        arm.xRot += 0.9F * swim;
        flipper.yRot -= s * 0.5F * swim;
        hindLeg.yRot -= (s * 0.72F - 0.28F * v * Mth.sin(x - 1.8F)) * swim;
        hindLeg.zRot += s * 0.5F * swim;
    }

    // now and then, at rest: looks around, bellows, scratches with a hand
    private void animateIdle(float t, float still) {
        float f = AnimMath.pulse(t, 360F, 60F, 26F) * still;
        float g = AnimMath.pulse(t, 360F, 120F, 26F) * still;
        neck.yRot += 0.22F * (f - g);
        head.yRot += 0.26F * (f - g);
        float r = AnimMath.pulse(t, 620F, 260F, 34F) * still;
        neck.xRot -= 0.3F * r;
        head.xRot -= 0.22F * r;
        jaw.xRot += r * (0.34F + 0.06F * Mth.sin(t * 1.1F));
        float c = AnimMath.pulse(t, 540F, 430F, 34F) * still;
        lArm.zRot -= c * (0.55F + 0.07F * Mth.sin(t * 0.8F));
        lFlipper.zRot -= 1.35F * c;
        body.zRot += 0.05F * c;
    }

    // attack: raises the tusks and drives them down
    private void animateHit(float land, float charge, float blow) {
        float u = AnimMath.clamp01(blow);
        float rear = 0.3F * charge + 0.7F * AnimMath.smooth(u / 0.35F) * (1F - AnimMath.smooth((u - 0.45F) / 0.2F));
        float down = AnimMath.smooth((u - 0.45F) / 0.2F) * (1F - AnimMath.smooth((u - 0.7F) / 0.3F));
        body.xRot -= 0.1F * rear * land;
        body.y -= 0.4F * rear * land;
        loin.xRot += 0.13F * rear * land;
        neck.xRot += 0.32F * down - 0.42F * rear;
        head.xRot += 0.2F * down - 0.28F * rear;
        jaw.xRot += 0.4F * rear;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float swim = 0F, charge = 0F, blow = 0F;
        if (entity instanceof EntityWalrus walrus) {
            swim = walrus.getSwimPose().get(partial);
            charge = walrus.getChargeVisuals().getCharge(partial);
            blow = walrus.getChargeVisuals().getBlow(partial);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, swim, charge, blow, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
