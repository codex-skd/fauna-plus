/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.util.FishVisuals;
import com.skd.faunaplus.entity.util.IFishVisuals;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelFlyingFish<T extends LivingEntity> extends ModelFishBase<T> {

    private static final float[][] TUCK = {
            {-2.0875F, -1.3843F, 0.5586F},
            {-2.0875F, 1.3843F, -0.5586F}
    };

    private final ModelPart[] wings = new ModelPart[2];
    private final ModelPart[] wingTips = new ModelPart[2];

    public ModelFlyingFish(ModelPart root) {
        super(root, false);
        String[] sides = {"l", "r"};
        for (int side = 0; side < 2; side++) {
            wings[side] = body.getChild(sides[side] + "Wing");
            wingTips[side] = wings[side].getChild(sides[side] + "WingTip");
        }
    }

    /** air: 0..1, eased when it leaves the water. The model is built with the wings spread. */
    public void animate(float swing, float amount, float age, float pitch, float air, float side, float seed) {
        float[] tg = fish(swing, amount, age, pitch, 0F, side, 2.7F, 0.3F, 0.1F, 0F, seed);
        float t = tg[0];
        float fold = 1F - air;
        for (int sideIndex = 0; sideIndex < 2; sideIndex++) {
            float s = sideIndex == 0 ? 1F : -1F;
            ModelPart w = wings[sideIndex];
            ModelPart tip = wingTips[sideIndex];
            w.xRot += TUCK[sideIndex][0] * fold;
            w.yRot += TUCK[sideIndex][1] * fold;
            w.zRot += TUCK[sideIndex][2] * fold;
            w.xRot -= 0.08F * air;
            w.yRot -= s * 0.12F * air;
            w.zRot += s * (-(0.24F + 0.06F * Mth.sin(t * 0.8F)) * air + 0.05F * Mth.sin(t * 0.22F) * fold);
            tip.yRot -= s * (0.04F * fold + 0.1F * air);
            tip.zRot += s * (0.12F + 0.08F * Mth.sin(t * 0.8F - 1F)) * air; // trembling glide
            ModelPart pelvic = pelvicFins[sideIndex];
            pelvic.yRot -= s * 1.2F * fold;
            pelvic.zRot -= s * 0.2F * air;
        }
        fluke.yRot += 0.25F * Mth.sin(t * 1.2F) * air; // the lower lobe keeps sculling the surface
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = ageInTicks - entity.tickCount;
        float air = 0F;
        float side = 0F;
        if (entity instanceof IFishVisuals visuals) {
            FishVisuals v = visuals.getFishVisuals();
            air = AnimMath.smooth(v.getAirborne(partial));
            side = AnimMath.smooth(v.getStranded(partial));
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, headPitch, air, side, AnimMath.seed(entity));
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5F, -3.0F, 0.15F, 3.0F, 6.0F, 5.0F, new CubeDeformation(-0.044F, 0.0F, 0.11F))
                .texOffs(46, 0).addBox(-2.5F, -2.0F, 0.15F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.1F, 0.1F, 0.15F))
                .texOffs(16, 0).addBox(-1.5F, -2.95F, 5.15F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.012F, 0.15F, 0.11F))
                .texOffs(66, 0).addBox(-2.5F, -1.95F, 5.15F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.2F, 0.205F, 0.15F)),
                PartPose.offset(0.0F, 14.0F, -8.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(118, 22).addBox(-1.0F, -1.15F, -6.85F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.216F, 0.05F, 0.11F))
                .texOffs(96, 27).addBox(-1.5F, -0.65F, -6.85F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, 0.235F, 0.15F))
                .texOffs(116, 0).addBox(-1.0F, -2.22F, -3.85F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.232F, 0.18F, 0.11F))
                .texOffs(46, 9).addBox(-2.0F, -1.7F, -3.85F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.2F, 0.04F, 0.15F))
                .texOffs(8, 24).addBox(1.65F, -1.2F, -2.2F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, 0.2F, 0.0F))
                .texOffs(14, 24).addBox(-2.65F, -1.2F, -2.2F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, 0.2F, 0.0F))
                .texOffs(10, 29).addBox(1.64F, -1.6F, -3.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.32F, 0.0F, 0.0F))
                .texOffs(86, 32).addBox(1.74F, -1.1F, -2.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.1F, 0.1F))
                .texOffs(16, 29).addBox(-2.64F, -1.6F, -3.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.32F, 0.0F, 0.0F))
                .texOffs(90, 32).addBox(-2.74F, -1.1F, -2.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.1F, 0.1F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(108, 27).addBox(-1.0F, -0.28F, -5.6F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.2F, -0.02F, 0.0F))
                .texOffs(92, 22).addBox(-2.0F, -0.5F, -2.8F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.2F)),
                PartPose.offset(0.0F, 0.7F, -1.6F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.5F, -2.95F, 0.15F, 3.0F, 6.0F, 4.0F, new CubeDeformation(-0.1F, -0.05F, 0.11F))
                .texOffs(98, 0).addBox(-2.5F, -1.95F, 0.15F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F, 0.065F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 10.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-1.0F, -2.5F, 0.15F, 2.0F, 5.0F, 4.0F, new CubeDeformation(0.176F, 0.0F, 0.11F))
                .texOffs(98, 8).addBox(-2.0F, -2.0F, 0.15F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.1F, -0.25F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 4.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(114, 8).addBox(-1.0F, -2.0F, 0.15F, 2.0F, 4.0F, 4.0F, new CubeDeformation(-0.16F, -0.2F, 0.11F))
                .texOffs(64, 16).addBox(-1.5F, -1.5F, 0.15F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F, -0.24F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 4.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(0, 24).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.004F, 0.2F, -0.04F))
                .texOffs(64, 23).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F, -0.16F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, 4.0F));
        tail3.addOrReplaceChild("fluke", CubeListBuilder.create()
                .texOffs(104, 31).addBox(-0.5F, -1.5F, 0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.1F))
                .texOffs(94, 9).addBox(-0.5F, -2.9F, 1.3F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(20, 24).addBox(-0.5F, -4.2F, 2.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.1F))
                .texOffs(24, 24).addBox(-0.5F, 0.8F, 2.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.1F))
                .texOffs(108, 31).addBox(-0.5F, -5.2F, 3.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.1F))
                .texOffs(120, 16).addBox(-0.5F, 2.2F, 3.7F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.1F))
                .texOffs(42, 32).addBox(-0.5F, -5.9F, 4.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(92, 27).addBox(-0.5F, 4.7F, 4.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.1F))
                .texOffs(112, 31).addBox(-0.5F, 7.0F, 6.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.1F)),
                PartPose.offset(0.0F, 0.0F, 2.6F));
        tail1.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(22, 29).addBox(-0.5F, -2.1F, 0.05F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.05F))
                .texOffs(74, 23).addBox(-0.5F, -3.0F, 1.15F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.05F))
                .texOffs(96, 31).addBox(-0.5F, -2.3F, 2.25F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.05F))
                .texOffs(100, 31).addBox(-0.5F, -1.3F, 3.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.05F))
                .texOffs(38, 32).addBox(-0.5F, -0.5F, 4.45F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.05F)),
                PartPose.offset(0.0F, -2.5F, 0.6F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(26, 32).addBox(-0.5F, -0.6F, 0.05F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.05F))
                .texOffs(88, 28).addBox(-0.5F, -0.8F, 1.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.05F))
                .texOffs(30, 32).addBox(-0.5F, -1.3F, 2.25F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.05F))
                .texOffs(34, 32).addBox(-0.5F, -1.6F, 3.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.05F)),
                PartPose.offset(0.0F, 2.5F, 1.4F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(118, 27).addBox(-0.2F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.39F, 0.0F))
                .texOffs(106, 22).addBox(1.35F, -0.5F, 0.1F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F, -0.35F, -0.2F))
                .texOffs(28, 28).addBox(2.95F, -0.5F, 0.9F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.39F, 0.1F))
                .texOffs(116, 31).addBox(4.85F, -0.5F, 1.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(1.8F, 1.8F, 1.4F, 0.0F, -0.1F, 0.25F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(58, 28).addBox(-1.8F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.39F, 0.0F))
                .texOffs(40, 23).addBox(-3.35F, -0.5F, 0.1F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F, -0.35F, -0.2F))
                .texOffs(68, 28).addBox(-4.95F, -0.5F, 0.9F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.39F, 0.1F))
                .texOffs(122, 31).addBox(-5.85F, -0.5F, 1.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(-1.8F, 1.8F, 1.4F, 0.0F, 0.1F, -0.25F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(38, 28).addBox(-0.1F, -0.5F, 0.06F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.38F, 0.06F))
                .texOffs(28, 23).addBox(1.7F, -0.5F, 0.456F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, -0.3F, 0.106F))
                .texOffs(78, 16).addBox(3.5F, -0.5F, 0.774F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.38F, 0.074F))
                .texOffs(62, 9).addBox(5.3F, -0.5F, 0.936F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, -0.3F, -0.114F))
                .texOffs(78, 9).addBox(7.1F, -0.5F, 1.442F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, -0.38F, 0.042F))
                .texOffs(46, 32).addBox(0.02F, -0.5F, -0.4F, 9.0F, 1.0F, 1.0F, new CubeDeformation(-0.02F, -0.15F, -0.1F)),
                PartPose.offset(2.3F, -2.2F, 1.0F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(0, 11).addBox(-0.1F, -0.5F, 1.714F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, -0.3F, -0.036F))
                .texOffs(92, 16).addBox(1.7F, -0.5F, 2.33F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.38F, 0.23F))
                .texOffs(106, 16).addBox(3.5F, -0.5F, 2.212F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.3F, -0.238F))
                .texOffs(48, 28).addBox(5.3F, -0.5F, 2.86F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.38F, 0.06F))
                .texOffs(0, 33).addBox(0.22F, -0.5F, 1.15F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.18F, -0.19F, -0.15F)),
                PartPose.offset(9.0F, 0.0F, 0.0F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(78, 28).addBox(-1.9F, -0.5F, 0.06F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.38F, 0.06F))
                .texOffs(52, 23).addBox(-3.7F, -0.5F, 0.456F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, -0.3F, 0.106F))
                .texOffs(0, 18).addBox(-5.5F, -0.5F, 0.774F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.38F, 0.074F))
                .texOffs(16, 11).addBox(-7.3F, -0.5F, 0.936F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, -0.3F, -0.114F))
                .texOffs(32, 16).addBox(-9.1F, -0.5F, 1.442F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, -0.38F, 0.042F))
                .texOffs(66, 32).addBox(-9.02F, -0.5F, -0.4F, 9.0F, 1.0F, 1.0F, new CubeDeformation(-0.02F, -0.15F, -0.1F)),
                PartPose.offset(-2.3F, -2.2F, 1.0F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(48, 16).addBox(-1.9F, -0.5F, 1.714F, 2.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F, -0.3F, -0.036F))
                .texOffs(14, 18).addBox(-3.7F, -0.5F, 2.33F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.38F, 0.23F))
                .texOffs(78, 22).addBox(-5.5F, -0.5F, 2.212F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.3F, -0.238F))
                .texOffs(0, 29).addBox(-7.3F, -0.5F, 2.86F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.38F, 0.06F))
                .texOffs(46, 34).addBox(-7.22F, -0.5F, 1.15F, 7.0F, 1.0F, 1.0F, new CubeDeformation(0.18F, -0.19F, -0.15F)),
                PartPose.offset(-9.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

}
