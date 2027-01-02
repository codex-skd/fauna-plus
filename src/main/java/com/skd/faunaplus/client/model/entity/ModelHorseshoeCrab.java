/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelHorseshoeCrab<T extends LivingEntity> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart abdomen;
    private final ModelPart tail;
    private final ModelPart tailTip;
    private final ModelPart[] lLeg = new ModelPart[5];
    private final ModelPart[] rLeg = new ModelPart[5];
    private final ModelPart[] lSpine = new ModelPart[5];
    private final ModelPart[] rSpine = new ModelPart[5];

    public ModelHorseshoeCrab(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.abdomen = body.getChild("abdomen");
        this.tail = abdomen.getChild("tail");
        this.tailTip = tail.getChild("tailTip");
        for (int i = 0; i < 5; i++) {
            this.lLeg[i] = body.getChild("lLeg" + i);
            this.rLeg[i] = body.getChild("rLeg" + i);
            this.lSpine[i] = abdomen.getChild("lSpine" + i);
            this.rSpine[i] = abdomen.getChild("rSpine" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-3.5F, 0.54F, -7.1F, 7.0F, 2.0F, 9.0F, new CubeDeformation(-0.1F, -0.06F, 0.1F))
                .texOffs(0, 0).addBox(-5.5F, 0.5F, -6.44F, 11.0F, 2.0F, 9.0F, new CubeDeformation(-0.1F, 0.06F, -0.04F))
                .texOffs(72, 0).addBox(-7.0F, 0.5F, -4.6F, 14.0F, 2.0F, 7.0F, new CubeDeformation(-0.2F, 0.1F, 0.2F))
                .texOffs(122, 23).addBox(4.7F, 0.48F, 2.6F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, 0.08F, 0.0F))
                .texOffs(122, 26).addBox(-6.7F, 0.48F, 2.6F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, 0.08F, 0.0F))
                .texOffs(34, 18).addBox(-7.5F, 0.66F, -2.62F, 15.0F, 2.0F, 5.0F, new CubeDeformation(0.1F, -0.14F, 0.18F))
                .texOffs(62, 29).addBox(5.5F, 0.7F, 2.62F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, -0.1F, -0.02F))
                .texOffs(70, 29).addBox(-7.5F, 0.7F, 2.62F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, -0.1F, -0.02F))
                .texOffs(72, 9).addBox(-3.0F, -0.42F, -6.02F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F, 0.14F, -0.02F))
                .texOffs(0, 11).addBox(-5.0F, -0.42F, -4.9F, 10.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, 0.18F, 0.1F))
                .texOffs(74, 18).addBox(-6.0F, -0.3F, -3.36F, 12.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.1F, -0.16F))
                .texOffs(100, 9).addBox(-2.5F, -1.52F, -4.84F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.1F, 0.08F, -0.24F))
                .texOffs(0, 19).addBox(-4.0F, -1.45F, -3.2F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, 0.05F, 0.2F))
                .texOffs(110, 17).addBox(-2.0F, -2.3F, -2.96F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, -0.1F, -0.16F))
                .texOffs(110, 23).addBox(-0.5F, -2.7F, -3.2F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F))
                .texOffs(106, 29).addBox(4.0F, -1.45F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F, 0.01F, -0.2F))
                .texOffs(112, 29).addBox(-5.0F, -1.45F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F, 0.01F, -0.2F)),
                PartPose.offset(0.0F, 20.8671F, -1.0F));
        PartDefinition lLeg0 = body.addOrReplaceChild("lLeg0", CubeListBuilder.create()
                .texOffs(104, 32).addBox(0.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(2.5F, 1.1F, -4.0F, 0.0F, 0.5F, 0.12F));
        lLeg0.addOrReplaceChild("lShin0", CubeListBuilder.create()
                .texOffs(68, 33).addBox(0.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(3.0F, 0.2F, 0.0F, 0.0F, 0.0F, 0.32F));
        PartDefinition lLeg1 = body.addOrReplaceChild("lLeg1", CubeListBuilder.create()
                .texOffs(112, 32).addBox(0.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(2.5F, 1.1F, -2.5F, 0.0F, 0.2F, 0.12F));
        lLeg1.addOrReplaceChild("lShin1", CubeListBuilder.create()
                .texOffs(74, 33).addBox(0.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(3.0F, 0.2F, 0.0F, 0.0F, 0.0F, 0.32F));
        PartDefinition lLeg2 = body.addOrReplaceChild("lLeg2", CubeListBuilder.create()
                .texOffs(120, 32).addBox(0.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(2.5F, 1.1F, -1.0F, 0.0F, -0.1F, 0.12F));
        lLeg2.addOrReplaceChild("lShin2", CubeListBuilder.create()
                .texOffs(80, 33).addBox(0.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(3.0F, 0.2F, 0.0F, 0.0F, 0.0F, 0.32F));
        PartDefinition lLeg3 = body.addOrReplaceChild("lLeg3", CubeListBuilder.create()
                .texOffs(12, 33).addBox(0.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(2.5F, 1.1F, 0.5F, 0.0F, -0.4F, 0.12F));
        lLeg3.addOrReplaceChild("lShin3", CubeListBuilder.create()
                .texOffs(86, 33).addBox(0.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(3.0F, 0.2F, 0.0F, 0.0F, 0.0F, 0.32F));
        PartDefinition lLeg4 = body.addOrReplaceChild("lLeg4", CubeListBuilder.create()
                .texOffs(20, 33).addBox(0.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(2.5F, 1.1F, 2.0F, 0.0F, -0.7F, 0.12F));
        lLeg4.addOrReplaceChild("lShin4", CubeListBuilder.create()
                .texOffs(0, 34).addBox(0.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(3.0F, 0.2F, 0.0F, 0.0F, 0.0F, 0.32F));
        PartDefinition rLeg0 = body.addOrReplaceChild("rLeg0", CubeListBuilder.create()
                .texOffs(28, 33).addBox(-3.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(-2.5F, 1.1F, -4.0F, 0.0F, -0.5F, -0.12F));
        rLeg0.addOrReplaceChild("rShin0", CubeListBuilder.create()
                .texOffs(6, 34).addBox(-2.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(-3.0F, 0.2F, 0.0F, 0.0F, 0.0F, -0.32F));
        PartDefinition rLeg1 = body.addOrReplaceChild("rLeg1", CubeListBuilder.create()
                .texOffs(36, 33).addBox(-3.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(-2.5F, 1.1F, -2.5F, 0.0F, -0.2F, -0.12F));
        rLeg1.addOrReplaceChild("rShin1", CubeListBuilder.create()
                .texOffs(92, 34).addBox(-2.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(-3.0F, 0.2F, 0.0F, 0.0F, 0.0F, -0.32F));
        PartDefinition rLeg2 = body.addOrReplaceChild("rLeg2", CubeListBuilder.create()
                .texOffs(44, 33).addBox(-3.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(-2.5F, 1.1F, -1.0F, 0.0F, 0.1F, -0.12F));
        rLeg2.addOrReplaceChild("rShin2", CubeListBuilder.create()
                .texOffs(98, 34).addBox(-2.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(-3.0F, 0.2F, 0.0F, 0.0F, 0.0F, -0.32F));
        PartDefinition rLeg3 = body.addOrReplaceChild("rLeg3", CubeListBuilder.create()
                .texOffs(52, 33).addBox(-3.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(-2.5F, 1.1F, 0.5F, 0.0F, 0.4F, -0.12F));
        rLeg3.addOrReplaceChild("rShin3", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-2.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(-3.0F, 0.2F, 0.0F, 0.0F, 0.0F, -0.32F));
        PartDefinition rLeg4 = body.addOrReplaceChild("rLeg4", CubeListBuilder.create()
                .texOffs(60, 33).addBox(-3.1F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, -0.1F)),
                PartPose.offsetAndRotation(-2.5F, 1.1F, 2.0F, 0.0F, 0.7F, -0.12F));
        rLeg4.addOrReplaceChild("rShin4", CubeListBuilder.create()
                .texOffs(110, 34).addBox(-2.2F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(-3.0F, 0.2F, 0.0F, 0.0F, 0.0F, -0.32F));
        PartDefinition abdomen = body.addOrReplaceChild("abdomen", CubeListBuilder.create()
                .texOffs(44, 25).addBox(-5.0F, -0.3F, 0.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, 0.1F, 0.0F))
                .texOffs(68, 25).addBox(-4.5F, -0.3F, 2.0F, 9.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F))
                .texOffs(90, 25).addBox(-3.5F, -0.25F, 3.8F, 7.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, -0.15F, -0.2F))
                .texOffs(94, 32).addBox(-2.0F, 0.3F, 5.7F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.1F))
                .texOffs(12, 25).addBox(-3.5F, -1.3F, -0.18F, 7.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, 0.0F, -0.22F))
                .texOffs(94, 29).addBox(-2.0F, -1.05F, 3.5F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, -0.1F))
                .texOffs(54, 29).addBox(-0.5F, -1.95F, 0.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.15F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.2F, 2.4F, 0.06F, 0.0F, 0.0F));
        abdomen.addOrReplaceChild("lSpine0", CubeListBuilder.create()
                .texOffs(78, 29).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(4.8F, 1.0F, 0.9F, 0.0F, 0.95F, 0.0F));
        abdomen.addOrReplaceChild("rSpine0", CubeListBuilder.create()
                .texOffs(86, 29).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(-4.8F, 1.0F, 0.9F, 0.0F, -0.95F, 0.0F));
        abdomen.addOrReplaceChild("lSpine1", CubeListBuilder.create()
                .texOffs(118, 29).addBox(-0.5F, -0.5F, 0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.2F)),
                PartPose.offsetAndRotation(4.38F, 1.0F, 2.05F, 0.0F, 0.89F, 0.0F));
        abdomen.addOrReplaceChild("rSpine1", CubeListBuilder.create()
                .texOffs(30, 30).addBox(-0.5F, -0.5F, 0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.2F)),
                PartPose.offsetAndRotation(-4.38F, 1.0F, 2.05F, 0.0F, -0.89F, 0.0F));
        abdomen.addOrReplaceChild("lSpine2", CubeListBuilder.create()
                .texOffs(12, 30).addBox(-0.5F, -0.5F, 0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(3.96F, 1.0F, 3.2F, 0.0F, 0.83F, 0.0F));
        abdomen.addOrReplaceChild("rSpine2", CubeListBuilder.create()
                .texOffs(36, 30).addBox(-0.5F, -0.5F, 0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(-3.96F, 1.0F, 3.2F, 0.0F, -0.83F, 0.0F));
        abdomen.addOrReplaceChild("lSpine3", CubeListBuilder.create()
                .texOffs(18, 30).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(3.54F, 1.0F, 4.35F, 0.0F, 0.77F, 0.0F));
        abdomen.addOrReplaceChild("rSpine3", CubeListBuilder.create()
                .texOffs(0, 31).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(-3.54F, 1.0F, 4.35F, 0.0F, -0.77F, 0.0F));
        abdomen.addOrReplaceChild("lSpine4", CubeListBuilder.create()
                .texOffs(24, 30).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(3.12F, 1.0F, 5.5F, 0.0F, 0.71F, 0.0F));
        abdomen.addOrReplaceChild("rSpine4", CubeListBuilder.create()
                .texOffs(6, 31).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(-3.12F, 1.0F, 5.5F, 0.0F, -0.71F, 0.0F));
        PartDefinition tail = abdomen.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(44, 29).addBox(-1.0F, -0.5F, -0.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, 0.1F, 0.2F))
                .texOffs(34, 25).addBox(-0.5F, -0.5F, 3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.05F, -0.05F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.7F, 6.6F, 0.05F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tailTip", CubeListBuilder.create()
                .texOffs(0, 25).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 6.8F, 0.05F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float go = AnimMath.smooth(amount * 6F);
        float still = 1F - go;
        float p = swing * 1.4F;
        body.y -= (0.15F + 0.15F * Mth.sin(2F * p)) * go;
        body.zRot += 0.03F * Mth.sin(p) * go;
        abdomen.xRot += 0.07F * Mth.sin(p) * go + 0.03F * Mth.sin(t * 0.06F) * still;
        tail.yRot += 0.3F * Mth.sin(p) * go;
        tailTip.yRot += 0.18F * Mth.sin(p - 0.8F) * go;
        float probe = AnimMath.pulse(t, 220F, 70F, 34F) * still; // the tail lifts and feels around
        tail.xRot += 0.55F * probe;
        tail.yRot += 0.4F * Mth.sin(t * 0.22F) * probe;
        tailTip.xRot += 0.2F * probe;
        abdomen.xRot += 0.1F * probe;
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart[] legs = side == 0 ? lLeg : rLeg;
            ModelPart[] spines = side == 0 ? lSpine : rSpine;
            for (int i = 0; i < 5; i++) {
                float a = 2F * p - i * 1.1F + (s > 0F ? 0F : Mth.PI); // a wave that runs along the legs
                legs[i].yRot += 0.32F * Mth.sin(a) * go;
                legs[i].zRot -= s * 0.2F * Math.max(0F, Mth.cos(a)) * go;
                spines[i].yRot += s * 0.16F * Mth.sin(t * 0.07F - i * 0.5F);
            }
        }
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
