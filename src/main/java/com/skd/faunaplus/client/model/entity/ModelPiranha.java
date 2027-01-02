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

public class ModelPiranha<T extends LivingEntity> extends ModelFishBase<T> {

    public ModelPiranha(ModelPart root) {
        super(root, true);
    }

    public void animate(float swing, float amount, float age, float pitch, float bite, float side, float seed) {
        float[] tg = fish(swing, amount, age, pitch, bite, side, 4F, 0.3F, 0.12F, 0.8F, seed);
        float t = tg[0];
        float chew = AnimMath.pulse(t, 130F, 50F, 12F); // quick chatter of teeth
        jaw.xRot += 0.2F * chew * Math.abs(Mth.sin(t * 0.9F));
        // tears the piece off
        body.yRot += 0.5F * Mth.sin(bite * 22F) * AnimMath.smooth((bite - 0.55F) / 0.1F) * AnimMath.smooth((1F - bite) / 0.3F);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = ageInTicks - entity.tickCount;
        float bite = 0F;
        float side = 0F;
        if (entity instanceof IFishVisuals visuals) {
            FishVisuals v = visuals.getFishVisuals();
            bite = v.getBite(partial);
            side = AnimMath.smooth(v.getStranded(partial));
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, headPitch, bite, side, AnimMath.seed(entity));
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.0F, -8.2F, 0.15F, 4.0F, 16.0F, 5.0F, new CubeDeformation(0.24F, -0.2F, 0.11F))
                .texOffs(66, 0).addBox(-4.0F, -5.7F, 0.15F, 8.0F, 11.0F, 5.0F, new CubeDeformation(0.0F, -0.04F, 0.15F))
                .texOffs(18, 0).addBox(-2.0F, -7.7F, 5.15F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.184F, 0.1F, 0.11F))
                .texOffs(92, 0).addBox(-4.0F, -5.7F, 5.15F, 8.0F, 11.0F, 4.0F, new CubeDeformation(-0.1F, -0.18F, 0.15F)),
                PartPose.offset(0.0F, 13.6F, -4.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(50, 27).addBox(-1.5F, -3.0F, -10.85F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.212F, 0.0F, 0.11F))
                .texOffs(0, 31).addBox(-2.5F, -2.5F, -10.85F, 5.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, -0.1F, 0.15F))
                .texOffs(34, 17).addBox(-2.0F, -5.4F, -7.85F, 4.0F, 8.0F, 4.0F, new CubeDeformation(-0.152F, 0.0F, 0.11F))
                .texOffs(0, 21).addBox(-3.5F, -4.4F, -7.85F, 7.0F, 6.0F, 4.0F, new CubeDeformation(-0.2F, -0.2F, 0.15F))
                .texOffs(34, 0).addBox(-2.0F, -6.8F, -3.85F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.128F, 0.2F, 0.11F))
                .texOffs(92, 15).addBox(-4.0F, -4.8F, -3.85F, 8.0F, 9.0F, 4.0F, new CubeDeformation(-0.2F, 0.19F, 0.15F))
                .texOffs(74, 40).addBox(-1.8F, 0.68F, -11.21F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.02F, -0.29F))
                .texOffs(78, 40).addBox(-0.94F, 0.68F, -11.21F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.02F, -0.29F))
                .texOffs(82, 40).addBox(-0.08F, 0.68F, -11.21F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.02F, -0.29F))
                .texOffs(86, 40).addBox(0.78F, 0.68F, -11.21F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.02F, -0.29F))
                .texOffs(120, 13).addBox(3.03F, -2.5F, -3.2F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.27F, 0.1F, 0.0F))
                .texOffs(120, 22).addBox(-4.03F, -2.5F, -3.2F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.27F, 0.1F, 0.0F))
                .texOffs(102, 36).addBox(2.72F, -2.6F, -7.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, 0.2F, 0.2F))
                .texOffs(90, 40).addBox(2.84F, -2.1F, -6.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F))
                .texOffs(0, 37).addBox(-3.72F, -2.6F, -7.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, 0.2F, 0.2F))
                .texOffs(94, 40).addBox(-3.84F, -2.1F, -6.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.15F, 0.15F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(44, 34).addBox(-2.0F, -0.38F, -7.6F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.2F, 0.18F, 0.0F))
                .texOffs(88, 28).addBox(-3.0F, -0.4F, -4.2F, 6.0F, 3.0F, 5.0F, new CubeDeformation(0.0F, 0.2F, -0.2F))
                .texOffs(22, 29).addBox(-1.5F, -1.1F, -6.8F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.2F, -0.35F, 0.2F))
                .texOffs(98, 40).addBox(-2.05F, -1.6F, -7.83F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.27F))
                .texOffs(102, 40).addBox(-1.03F, -1.6F, -7.83F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.27F))
                .texOffs(106, 40).addBox(-0.01F, -1.6F, -7.83F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.27F))
                .texOffs(110, 40).addBox(1.01F, -1.6F, -7.83F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.27F))
                .texOffs(122, 40).addBox(1.3F, -1.5F, -6.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.05F))
                .texOffs(0, 41).addBox(1.5F, -1.5F, -4.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.05F))
                .texOffs(4, 41).addBox(1.7F, -1.5F, -3.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.05F))
                .texOffs(8, 41).addBox(-2.3F, -1.5F, -6.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.05F))
                .texOffs(12, 41).addBox(-2.5F, -1.5F, -4.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.05F))
                .texOffs(16, 41).addBox(-2.7F, -1.5F, -3.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.05F)),
                PartPose.offset(0.0F, 2.2F, -4.4F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-2.0F, -6.6F, 0.15F, 4.0F, 13.0F, 4.0F, new CubeDeformation(-0.096F, 0.0F, 0.11F))
                .texOffs(66, 16).addBox(-3.5F, -4.6F, 0.15F, 7.0F, 9.0F, 4.0F, new CubeDeformation(-0.1F, 0.05F, 0.15F))
                .texOffs(116, 0).addBox(-1.5F, -5.1F, 4.15F, 3.0F, 10.0F, 3.0F, new CubeDeformation(-0.044F, -0.1F, 0.11F))
                .texOffs(50, 17).addBox(-2.5F, -3.6F, 4.15F, 5.0F, 7.0F, 3.0F, new CubeDeformation(0.1F, -0.07F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 9.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(22, 19).addBox(-1.0F, -3.0F, 0.15F, 2.0F, 6.0F, 3.0F, new CubeDeformation(-0.048F, 0.2F, 0.11F))
                .texOffs(62, 29).addBox(-1.5F, -2.0F, 0.15F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, 0.24F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(74, 29).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.172F, 0.2F, -0.04F))
                .texOffs(74, 35).addBox(-1.0F, -1.5F, 0.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.2F, 0.04F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, 3.0F));
        tail2.addOrReplaceChild("fluke", CubeListBuilder.create()
                .texOffs(120, 31).addBox(-0.5F, -2.5F, 0.1F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(88, 16).addBox(-0.5F, -4.0F, 1.3F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.1F))
                .texOffs(116, 13).addBox(-0.5F, -5.5F, 2.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(110, 28).addBox(-0.5F, -6.8F, 3.7F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.1F))
                .texOffs(40, 29).addBox(-0.5F, 0.8F, 3.7F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.1F))
                .texOffs(124, 31).addBox(-0.5F, -7.8F, 4.9F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.1F))
                .texOffs(114, 32).addBox(-0.5F, 2.8F, 4.9F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.1F))
                .texOffs(14, 37).addBox(-0.5F, -8.1F, 6.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.1F))
                .texOffs(118, 37).addBox(-0.5F, 5.1F, 6.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.1F)),
                PartPose.offset(0.0F, 0.0F, 1.6F));
        tail0.addOrReplaceChild("adipose", CubeListBuilder.create()
                .texOffs(114, 38).addBox(-0.5F, -1.2F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.0F))
                .texOffs(62, 40).addBox(-0.5F, -1.4F, 1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.0F))
                .texOffs(66, 40).addBox(-0.5F, 0.7F, 2.04F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, -0.04F)),
                PartPose.offset(0.0F, -5.0F, 5.0F));
        tail0.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(82, 35).addBox(-0.5F, -0.9F, 0.14F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.06F))
                .texOffs(80, 29).addBox(-0.5F, -0.9F, 1.3F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(110, 35).addBox(-0.5F, -0.6F, 2.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.1F))
                .texOffs(20, 36).addBox(-0.5F, -2.5F, 3.7F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(70, 36).addBox(-0.5F, -2.3F, 4.9F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.1F))
                .texOffs(6, 37).addBox(-0.5F, -2.5F, 6.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(70, 40).addBox(-0.5F, -3.82F, 7.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.18F, 0.1F)),
                PartPose.offset(0.0F, 6.4F, 0.0F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(24, 36).addBox(-0.5F, -3.1F, 0.15F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.15F))
                .texOffs(84, 29).addBox(-0.5F, -4.3F, 1.45F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F))
                .texOffs(116, 25).addBox(-0.5F, -4.9F, 2.75F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.15F))
                .texOffs(16, 31).addBox(-0.5F, -4.2F, 4.05F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.15F))
                .texOffs(28, 36).addBox(-0.5F, -3.2F, 5.35F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.15F))
                .texOffs(10, 37).addBox(-0.5F, -0.9F, 6.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F)),
                PartPose.offset(0.0F, -8.0F, 2.6F));
        body.addOrReplaceChild("lFin", CubeListBuilder.create()
                .texOffs(86, 36).addBox(0.2F, -0.5F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.2F, -0.39F, -0.2F))
                .texOffs(32, 36).addBox(1.05F, -0.5F, 0.1F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.35F, -0.1F))
                .texOffs(122, 37).addBox(2.85F, -0.5F, 0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.39F, 0.0F))
                .texOffs(20, 41).addBox(3.7F, -0.5F, 1.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.43F, 0.05F)),
                PartPose.offsetAndRotation(3.6F, 3.0F, 0.6F, 0.0F, -0.95F, 0.6F));
        body.addOrReplaceChild("rFin", CubeListBuilder.create()
                .texOffs(94, 36).addBox(-1.2F, -0.5F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.2F, -0.39F, -0.2F))
                .texOffs(60, 36).addBox(-3.05F, -0.5F, 0.1F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.35F, -0.1F))
                .texOffs(44, 40).addBox(-3.85F, -0.5F, 0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.39F, 0.0F))
                .texOffs(28, 41).addBox(-4.7F, -0.5F, 1.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.43F, 0.05F)),
                PartPose.offsetAndRotation(-3.6F, 3.0F, 0.6F, 0.0F, 0.95F, -0.6F));
        body.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(32, 40).addBox(0.1F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.35F, -0.1F))
                .texOffs(38, 40).addBox(1.2F, -0.5F, 0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.39F, -0.2F))
                .texOffs(24, 41).addBox(2.1F, -0.5F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(1.8F, 7.2F, 4.5F, 0.0F, -0.8F, 1.1F));
        body.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(50, 40).addBox(-1.1F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.35F, -0.1F))
                .texOffs(56, 40).addBox(-2.2F, -0.5F, 0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.39F, -0.2F))
                .texOffs(114, 41).addBox(-3.1F, -0.5F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(-1.8F, 7.2F, 4.5F, 0.0F, 0.8F, -1.1F));
        return LayerDefinition.create(mesh, 128, 64);
    }

}
