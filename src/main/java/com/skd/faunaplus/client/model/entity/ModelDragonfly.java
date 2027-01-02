/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityDragonfly;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;

public class ModelDragonfly<T extends LivingEntity> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart thorax;
    private final ModelPart head;
    private final ModelPart lAntenna;
    private final ModelPart rAntenna;
    private final ModelPart[] abdomen = new ModelPart[4];
    private final ModelPart lForeWing;
    private final ModelPart rForeWing;
    private final ModelPart lHindWing;
    private final ModelPart rHindWing;
    private final ModelPart[] lLeg = new ModelPart[3];
    private final ModelPart[] rLeg = new ModelPart[3];
    private final ModelPart[] lShin = new ModelPart[3];
    private final ModelPart[] rShin = new ModelPart[3];
    private double shiftX;
    private double shiftZ;

    public ModelDragonfly(ModelPart root) {
        this.root = root;
        this.thorax = root.getChild("thorax");
        this.head = thorax.getChild("head");
        this.lAntenna = head.getChild("lAntenna");
        this.rAntenna = head.getChild("rAntenna");
        this.abdomen[0] = thorax.getChild("abdomen0");
        for (int i = 1; i < 4; i++) {
            this.abdomen[i] = abdomen[i - 1].getChild("abdomen" + i);
        }
        this.lForeWing = thorax.getChild("lForeWing");
        this.rForeWing = thorax.getChild("rForeWing");
        this.lHindWing = thorax.getChild("lHindWing");
        this.rHindWing = thorax.getChild("rHindWing");
        for (int i = 0; i < 3; i++) {
            this.lLeg[i] = thorax.getChild("lLeg" + i);
            this.rLeg[i] = thorax.getChild("rLeg" + i);
            this.lShin[i] = lLeg[i].getChild("lShin" + i);
            this.rShin[i] = rLeg[i].getChild("rShin" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition thorax = root.addOrReplaceChild("thorax", CubeListBuilder.create()
                .texOffs(0, 18).addBox(-1.5F, -1.5F, -2.6F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.2F, 0.1F, 0.0F))
                .texOffs(16, 18).addBox(-1.5F, -2.0F, -2.1F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, 0.0F, -0.1F)),
                PartPose.offset(0.0F, 18.7184F, 0.0F));
        PartDefinition head = thorax.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.0F, -0.8F, -1.7F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F, 0.1F, -0.1F))
                .texOffs(56, 4).addBox(0.2F, -1.35F, -1.75F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.15F, 0.15F))
                .texOffs(56, 8).addBox(-2.2F, -1.35F, -1.75F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.05F, 0.15F, 0.15F)),
                PartPose.offset(0.0F, -0.2F, -2.7F));
        head.addOrReplaceChild("lAntenna", CubeListBuilder.create()
                .texOffs(56, 12).addBox(-0.5F, -0.5F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F, -0.4F, -0.05F)),
                PartPose.offsetAndRotation(0.4F, -0.9F, -1.6F, 0.5F, -0.5F, 0.0F));
        head.addOrReplaceChild("rAntenna", CubeListBuilder.create()
                .texOffs(56, 21).addBox(-0.5F, -0.5F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.4F, -0.4F, -0.05F)),
                PartPose.offsetAndRotation(-0.4F, -0.9F, -1.6F, 0.5F, 0.5F, 0.0F));
        PartDefinition abdomen0 = thorax.addOrReplaceChild("abdomen0", CubeListBuilder.create()
                .texOffs(0, 40).addBox(-1.0F, -1.0F, -0.05F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.05F, -0.05F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, -0.5F, 2.2F, -0.03F, 0.0F, 0.0F));
        PartDefinition abdomen1 = abdomen0.addOrReplaceChild("abdomen1", CubeListBuilder.create()
                .texOffs(14, 40).addBox(-1.0F, -1.0F, -0.05F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.14F, -0.14F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.7F, -0.03F, 0.0F, 0.0F));
        PartDefinition abdomen2 = abdomen1.addOrReplaceChild("abdomen2", CubeListBuilder.create()
                .texOffs(28, 40).addBox(-1.0F, -1.0F, -0.05F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.23F, -0.23F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.7F, -0.03F, 0.0F, 0.0F));
        abdomen2.addOrReplaceChild("abdomen3", CubeListBuilder.create()
                .texOffs(42, 40).addBox(-1.0F, -1.0F, -0.05F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.07F, -0.07F, -0.05F))
                .texOffs(24, 47).addBox(-0.15F, -0.55F, 4.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.35F, 0.1F))
                .texOffs(28, 47).addBox(-0.85F, -0.55F, 4.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.35F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.7F, -0.03F, 0.0F, 0.0F));
        thorax.addOrReplaceChild("lForeWing", CubeListBuilder.create()
                .texOffs(0, 26).addBox(0.04F, -0.5F, -3.02F, 20.0F, 1.0F, 6.0F, new CubeDeformation(-0.04F, -0.48F, -0.02F))
                .texOffs(56, 15).addBox(0.22F, -0.48F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.27F, -0.2F)),
                PartPose.offset(0.9F, -1.75F, -1.2F));
        thorax.addOrReplaceChild("rForeWing", CubeListBuilder.create()
                .texOffs(0, 33).addBox(-20.04F, -0.5F, -3.02F, 20.0F, 1.0F, 6.0F, new CubeDeformation(-0.04F, -0.48F, -0.02F))
                .texOffs(56, 24).addBox(-1.22F, -0.48F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.27F, -0.2F)),
                PartPose.offset(-0.9F, -1.75F, -1.2F));
        thorax.addOrReplaceChild("lHindWing", CubeListBuilder.create()
                .texOffs(0, 0).addBox(0.0F, -0.5F, -2.98F, 19.0F, 1.0F, 8.0F, new CubeDeformation(0.0F, -0.44F, -0.02F))
                .texOffs(56, 18).addBox(0.22F, -0.48F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.27F, -0.2F)),
                PartPose.offset(0.9F, -1.75F, 1.0F));
        thorax.addOrReplaceChild("rHindWing", CubeListBuilder.create()
                .texOffs(0, 9).addBox(-19.0F, -0.5F, -2.98F, 19.0F, 1.0F, 8.0F, new CubeDeformation(0.0F, -0.44F, -0.02F))
                .texOffs(56, 27).addBox(-1.22F, -0.48F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.27F, -0.2F)),
                PartPose.offset(-0.9F, -1.75F, 1.0F));
        PartDefinition lLeg0 = thorax.addOrReplaceChild("lLeg0", CubeListBuilder.create()
                .texOffs(56, 30).addBox(-0.1F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(0.9F, 1.4F, -1.9F, 0.0F, 0.95F, 0.5F));
        lLeg0.addOrReplaceChild("lShin0", CubeListBuilder.create()
                .texOffs(56, 36).addBox(-0.15F, -0.495F, -0.515F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.375F, -0.395F)),
                PartPose.offsetAndRotation(2.7F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F));
        PartDefinition rLeg0 = thorax.addOrReplaceChild("rLeg0", CubeListBuilder.create()
                .texOffs(56, 42).addBox(-2.9F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(-0.9F, 1.4F, -1.9F, 0.0F, -0.95F, -0.5F));
        rLeg0.addOrReplaceChild("rShin0", CubeListBuilder.create()
                .texOffs(0, 47).addBox(-2.85F, -0.495F, -0.515F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.375F, -0.395F)),
                PartPose.offsetAndRotation(-2.7F, 0.0F, 0.0F, 0.0F, 0.0F, -0.75F));
        PartDefinition lLeg1 = thorax.addOrReplaceChild("lLeg1", CubeListBuilder.create()
                .texOffs(56, 32).addBox(-0.1F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(0.9F, 1.4F, -0.9F, 0.0F, 0.4F, 0.5F));
        lLeg1.addOrReplaceChild("lShin1", CubeListBuilder.create()
                .texOffs(56, 38).addBox(-0.15F, -0.495F, -0.515F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.375F, -0.395F)),
                PartPose.offsetAndRotation(2.7F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F));
        PartDefinition rLeg1 = thorax.addOrReplaceChild("rLeg1", CubeListBuilder.create()
                .texOffs(56, 44).addBox(-2.9F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(-0.9F, 1.4F, -0.9F, 0.0F, -0.4F, -0.5F));
        rLeg1.addOrReplaceChild("rShin1", CubeListBuilder.create()
                .texOffs(8, 47).addBox(-2.85F, -0.495F, -0.515F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.375F, -0.395F)),
                PartPose.offsetAndRotation(-2.7F, 0.0F, 0.0F, 0.0F, 0.0F, -0.75F));
        PartDefinition lLeg2 = thorax.addOrReplaceChild("lLeg2", CubeListBuilder.create()
                .texOffs(56, 34).addBox(-0.1F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(0.9F, 1.4F, 0.1F, 0.0F, -0.15F, 0.5F));
        lLeg2.addOrReplaceChild("lShin2", CubeListBuilder.create()
                .texOffs(56, 40).addBox(-0.15F, -0.495F, -0.495F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.375F, -0.415F)),
                PartPose.offsetAndRotation(2.7F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F));
        PartDefinition rLeg2 = thorax.addOrReplaceChild("rLeg2", CubeListBuilder.create()
                .texOffs(56, 46).addBox(-2.9F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.35F, -0.35F)),
                PartPose.offsetAndRotation(-0.9F, 1.4F, 0.1F, 0.0F, 0.15F, -0.5F));
        rLeg2.addOrReplaceChild("rShin2", CubeListBuilder.create()
                .texOffs(16, 47).addBox(-2.85F, -0.495F, -0.495F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.375F, -0.415F)),
                PartPose.offsetAndRotation(-2.7F, 0.0F, 0.0F, 0.0F, 0.0F, -0.75F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    private void wings(float fore, float hind, float sweep, float hsweep) {
        lForeWing.yRot = sweep;
        lForeWing.zRot = -fore;
        rForeWing.yRot = -sweep;
        rForeWing.zRot = fore;
        lHindWing.yRot = hsweep;
        lHindWing.zRot = -hind;
        rHindWing.yRot = -hsweep;
        rHindWing.zRot = hind;
    }

    /** Legs hanging in flight. */
    private void trail() {
        for (int i = 0; i < 3; i++) {
            lLeg[i].zRot += 0.35F;
            rLeg[i].zRot -= 0.35F;
            lShin[i].zRot += 0.4F;
            rShin[i].zRot -= 0.4F;
        }
    }

    public void animate(float age, float landed, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        if (landed != 0F) { // wings swept forwards and down, sudden turns of the head, pumping abdomen
            float k = AnimMath.pulse(t, 170F, 90F, 9F);
            wings(-0.1F + 0.25F * k, -0.1F + 0.25F * k, 0.28F, 0.12F);
            head.yRot += 0.6F * AnimMath.pulse(t, 130F, 30F, 6F) - 0.6F * AnimMath.pulse(t, 130F, 52F, 6F);
            head.zRot += 0.35F * AnimMath.pulse(t, 190F, 100F, 7F);
            for (int i = 0; i < 4; i++) {
                abdomen[i].xRot += 0.09F + 0.05F * Mth.sin(t * 0.4F);
            }
        } else { // fore and hind wings beat in opposition; the body hangs still and tilts when it darts
            float w = t * 2F;
            wings(0.08F + 0.5F * Mth.sin(w), 0.08F - 0.5F * Mth.sin(w), 0.12F * Mth.cos(w), -0.12F * Mth.cos(w));
            float dart = Mth.sin(t * 0.11F) * AnimMath.pulse(t, 90F, 45F, 20F);
            thorax.y += 0.5F * Mth.sin(t * 0.26F) - 1F;
            thorax.zRot += 0.35F * dart;
            thorax.xRot += 0.1F;
            for (int i = 0; i < 4; i++) {
                abdomen[i].xRot += 0.05F * Mth.sin(t * 0.13F - 0.5F * i);
                abdomen[i].yRot += 0.09F * dart;
            }
            trail();
        }
        lAntenna.xRot += 0.1F * Mth.sin(t * 0.3F + 1F);
        rAntenna.xRot += 0.1F * Mth.sin(t * 0.3F - 1F);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        shiftX = 0D;
        shiftZ = 0D;
        if (entity instanceof EntityDragonfly dragonfly) {
            float landed = dragonfly.isLanded() ? 1F : 0F;
            animate(ageInTicks, landed, AnimMath.seed(dragonfly));
            Direction side = Direction.from3DDataValue(dragonfly.getLandedInteger());
            if (landed != 0F && side != Direction.DOWN) {
                thorax.xRot = rad(-90F);
                thorax.yRot = rad(side.toYRot());
                // An entity on a wall stays 0.14 blocks away from it, and the legs must touch.
                double scale = dragonfly.getDimensions(Pose.STANDING).width() / 2D;
                double reach = 0.14D / scale - 5.28D / 16D;
                shiftX = side.getStepX() * reach;
                shiftZ = -side.getStepZ() * reach;
            }
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        poseStack.pushPose();
        poseStack.translate(shiftX, 0D, shiftZ);
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        poseStack.popPose();
    }
}
