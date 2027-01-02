/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.util.FishVisuals;
import com.skd.faunaplus.entity.util.IFishVisuals;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class ModelBarracuda<T extends LivingEntity> extends ModelFishBase<T> {

    public ModelBarracuda(ModelPart root) {
        super(root, true);
    }

    public void animate(float swing, float amount, float age, float pitch, float bite, float side, float seed) {
        float[] tg = fish(swing, amount, age, pitch, bite, side, 3F, 0.14F, 0.1F, 0.75F, seed);
        float t = tg[0];
        float go = tg[1];
        // shows its fangs while it hangs still
        jaw.xRot += 0.16F * AnimMath.pulse(t, 170F, 60F, 18F) * (1F - go);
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
                .texOffs(90, 0).addBox(-1.5F, -3.0F, 0.15F, 3.0F, 6.0F, 7.0F, new CubeDeformation(0.068F, 0.2F, 0.11F))
                .texOffs(48, 25).addBox(-3.0F, -2.0F, 0.15F, 6.0F, 4.0F, 7.0F, new CubeDeformation(-0.2F, 0.24F, 0.15F))
                .texOffs(0, 0).addBox(-1.5F, -3.95F, 7.15F, 3.0F, 8.0F, 8.0F, new CubeDeformation(0.18F, -0.25F, 0.11F))
                .texOffs(62, 0).addBox(-3.0F, -2.45F, 7.15F, 6.0F, 5.0F, 8.0F, new CubeDeformation(0.0F, 0.125F, 0.15F))
                .texOffs(22, 0).addBox(-1.5F, -4.0F, 15.15F, 3.0F, 8.0F, 7.0F, new CubeDeformation(0.14F, -0.1F, 0.11F))
                .texOffs(62, 13).addBox(-3.0F, -2.5F, 15.15F, 6.0F, 5.0F, 7.0F, new CubeDeformation(-0.04F, 0.23F, 0.15F)),
                PartPose.offset(0.0F, 14.0F, -18.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(56, 36).addBox(-0.5F, -0.94F, -13.85F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.116F, 0.06F, 0.11F))
                .texOffs(44, 36).addBox(-1.0F, -0.9F, -13.85F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.1F, -0.08F, 0.15F))
                .texOffs(94, 35).addBox(-1.0F, -1.55F, -9.85F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.048F, 0.05F, 0.11F))
                .texOffs(108, 35).addBox(-1.5F, -1.05F, -9.85F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.2F, 0.235F, 0.15F))
                .texOffs(32, 27).addBox(-1.5F, -2.4F, -4.85F, 3.0F, 4.0F, 5.0F, new CubeDeformation(-0.212F, 0.0F, 0.11F))
                .texOffs(74, 35).addBox(-2.5F, -1.9F, -4.85F, 5.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F, -0.1F, 0.15F))
                .texOffs(48, 45).addBox(0.2F, 0.25F, -13.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.2F))
                .texOffs(52, 45).addBox(0.38F, 0.0F, -11.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.1F, -0.2F))
                .texOffs(56, 45).addBox(0.56F, 0.15F, -10.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.05F, -0.2F))
                .texOffs(60, 45).addBox(0.74F, -0.05F, -8.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.2F))
                .texOffs(118, 7).addBox(1.75F, -1.6F, -3.2F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, 0.0F))
                .texOffs(64, 45).addBox(-1.2F, 0.25F, -13.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.15F, -0.2F))
                .texOffs(68, 45).addBox(-1.38F, 0.0F, -11.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.1F, -0.2F))
                .texOffs(94, 45).addBox(-1.56F, 0.15F, -10.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.05F, -0.2F))
                .texOffs(98, 45).addBox(-1.74F, -0.05F, -8.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.2F))
                .texOffs(118, 14).addBox(-2.75F, -1.6F, -3.2F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, 0.0F))
                .texOffs(68, 41).addBox(1.22F, -1.7F, -6.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.05F, -0.05F))
                .texOffs(102, 45).addBox(1.34F, -1.2F, -6.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.05F, 0.05F))
                .texOffs(108, 41).addBox(-2.22F, -1.7F, -6.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F, -0.05F, -0.05F))
                .texOffs(106, 45).addBox(-2.34F, -1.2F, -6.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.05F, 0.05F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1.5F, -0.23F, -12.4F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, 0.13F, 0.0F))
                .texOffs(74, 25).addBox(-1.5F, -0.55F, -7.6F, 3.0F, 2.0F, 8.0F, new CubeDeformation(0.2F, -0.15F, 0.0F))
                .texOffs(88, 13).addBox(-1.0F, -0.9F, -11.6F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F, -0.35F, 0.0F))
                .texOffs(36, 45).addBox(0.35F, -2.25F, -12.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.2F))
                .texOffs(110, 45).addBox(0.41F, -1.35F, -10.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.05F, -0.2F))
                .texOffs(114, 45).addBox(0.47F, -1.5F, -8.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.2F))
                .texOffs(118, 45).addBox(0.53F, -1.3F, -6.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.1F, -0.2F))
                .texOffs(122, 45).addBox(0.59F, -1.4F, -5.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.2F))
                .texOffs(40, 45).addBox(-1.35F, -2.25F, -12.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.25F, -0.15F, -0.2F))
                .texOffs(0, 46).addBox(-1.41F, -1.35F, -10.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.05F, -0.2F))
                .texOffs(4, 46).addBox(-1.47F, -1.5F, -8.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.2F))
                .texOffs(8, 46).addBox(-1.53F, -1.3F, -6.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.1F, -0.2F))
                .texOffs(12, 46).addBox(-1.59F, -1.4F, -5.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.9F, -3.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-1.5F, -3.5F, 0.15F, 3.0F, 7.0F, 7.0F, new CubeDeformation(0.068F, 0.2F, 0.11F))
                .texOffs(22, 15).addBox(-3.0F, -2.5F, 0.15F, 6.0F, 5.0F, 7.0F, new CubeDeformation(-0.2F, 0.09F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 22.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-1.5F, -3.0F, 0.15F, 3.0F, 6.0F, 6.0F, new CubeDeformation(-0.212F, 0.1F, 0.11F))
                .texOffs(96, 25).addBox(-2.5F, -2.0F, 0.15F, 5.0F, 4.0F, 6.0F, new CubeDeformation(-0.2F, 0.17F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(18, 27).addBox(-1.0F, -2.5F, 0.15F, 2.0F, 5.0F, 5.0F, new CubeDeformation(-0.048F, -0.2F, 0.11F))
                .texOffs(0, 28).addBox(-1.5F, -1.5F, 0.15F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.2F, 0.11F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 6.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.5F, -1.5F, 0.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.116F, 0.06F, -0.04F))
                .texOffs(32, 36).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.1F, 0.12F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        tail3.addOrReplaceChild("fluke", CubeListBuilder.create()
                .texOffs(20, 37).addBox(-0.5F, -2.0F, 0.15F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.15F))
                .texOffs(118, 21).addBox(-0.5F, -3.0F, 1.45F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.15F))
                .texOffs(24, 37).addBox(-0.5F, -4.7F, 2.75F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F))
                .texOffs(28, 37).addBox(-0.5F, 0.7F, 2.75F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F))
                .texOffs(124, 37).addBox(-0.5F, -6.2F, 4.05F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.15F))
                .texOffs(44, 41).addBox(-0.5F, 2.2F, 4.05F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.15F))
                .texOffs(12, 42).addBox(-0.5F, -7.1F, 5.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F))
                .texOffs(16, 42).addBox(-0.5F, 4.1F, 5.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F))
                .texOffs(28, 45).addBox(-0.5F, -7.8F, 6.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.15F))
                .texOffs(32, 45).addBox(-0.5F, 5.8F, 6.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 3.6F));
        tail1.addOrReplaceChild("dorsalRear", CubeListBuilder.create()
                .texOffs(4, 42).addBox(-0.5F, -2.3F, 0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F))
                .texOffs(70, 36).addBox(-0.5F, -3.4F, 1.45F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.15F))
                .texOffs(16, 37).addBox(-0.5F, -3.0F, 2.75F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.15F))
                .texOffs(8, 42).addBox(-0.5F, -2.0F, 4.05F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, 0.15F))
                .texOffs(24, 45).addBox(-0.5F, -0.35F, 5.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.05F, 0.15F)),
                PartPose.offset(0.0F, -3.1F, 1.0F));
        tail1.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(114, 41).addBox(-0.5F, -0.8F, 0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.15F))
                .texOffs(124, 27).addBox(-0.5F, -0.7F, 1.45F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F))
                .texOffs(118, 41).addBox(-0.5F, -0.6F, 2.75F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.15F))
                .texOffs(86, 43).addBox(-0.5F, -1.4F, 4.05F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.15F))
                .texOffs(90, 43).addBox(-0.5F, -1.7F, 5.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.15F)),
                PartPose.offset(0.0F, 3.1F, 1.5F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(124, 32).addBox(-0.5F, -3.3F, 0.15F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.1F, 0.15F))
                .texOffs(124, 21).addBox(-0.5F, -4.1F, 1.45F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.15F))
                .texOffs(66, 36).addBox(-0.5F, -3.1F, 2.75F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.15F))
                .texOffs(0, 42).addBox(-0.5F, -2.3F, 4.05F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.15F))
                .texOffs(20, 45).addBox(-0.5F, -1.3F, 5.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, 0.15F)),
                PartPose.offset(0.0F, -3.7F, 11.0F));
        body.addOrReplaceChild("lFin", CubeListBuilder.create()
                .texOffs(36, 42).addBox(0.2F, -0.5F, 0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, -0.39F, 0.2F))
                .texOffs(48, 41).addBox(1.1F, -0.5F, 0.1F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.35F, -0.2F))
                .texOffs(20, 42).addBox(2.6F, -0.5F, 0.88F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.39F, -0.02F))
                .texOffs(16, 46).addBox(4.2F, -0.5F, 1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.43F, 0.1F)),
                PartPose.offsetAndRotation(2.6F, 1.4F, 5.0F, 0.0F, -0.95F, 0.5F));
        body.addOrReplaceChild("rFin", CubeListBuilder.create()
                .texOffs(122, 42).addBox(-1.2F, -0.5F, 0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, -0.39F, 0.2F))
                .texOffs(58, 41).addBox(-3.1F, -0.5F, 0.1F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.35F, -0.2F))
                .texOffs(28, 42).addBox(-4.6F, -0.5F, 0.88F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.39F, -0.02F))
                .texOffs(72, 46).addBox(-5.2F, -0.5F, 1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.43F, 0.1F)),
                PartPose.offsetAndRotation(-2.6F, 1.4F, 5.0F, 0.0F, 0.95F, -0.5F));
        body.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(94, 42).addBox(0.1F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.35F, -0.1F))
                .texOffs(100, 42).addBox(1.2F, -0.5F, 0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.39F, -0.15F))
                .texOffs(44, 46).addBox(2.1F, -0.5F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(1.6F, 3.2F, 14.0F, 0.0F, -0.9F, 1.0F));
        body.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(74, 43).addBox(-1.1F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.35F, -0.1F))
                .texOffs(80, 43).addBox(-2.2F, -0.5F, 0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, -0.39F, -0.15F))
                .texOffs(76, 46).addBox(-3.1F, -0.5F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, -0.43F, 0.0F)),
                PartPose.offsetAndRotation(-1.6F, 3.2F, 14.0F, 0.0F, 0.9F, -1.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

}
