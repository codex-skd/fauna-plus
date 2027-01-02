/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.util.FishVisuals;
import com.skd.faunaplus.entity.util.IFishVisuals;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

public class ModelArapaima<T extends LivingEntity> extends ModelFishBase<T> {

    public ModelArapaima(ModelPart root) {
        super(root, true);
    }

    public void animate(float swing, float amount, float age, float pitch, float bite, float side, float seed) {
        float[] tg = fish(swing, amount, age, pitch, bite, side, 3.6F, 0.16F, 0.11F, 0.6F, seed);
        float t = tg[0];
        // every 23 s it tilts up and swallows air
        float up = AnimMath.pulse(t, 460F, 230F, 46F) * (1F - side) * (1F - AnimMath.smooth(bite * 10F));
        body.xRot -= 0.4F * up;
        head.xRot -= 0.16F * up;
        jaw.xRot += 0.5F * AnimMath.pulse(t, 460F, 236F, 12F) * (1F - side);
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
                .texOffs(36, 13).addBox(-2.0F, -3.2F, 0.15F, 4.0F, 7.0F, 4.0F, new CubeDeformation(-0.096F, 0.2F, 0.11F))
                .texOffs(0, 24).addBox(-3.5F, -2.2F, 0.15F, 7.0F, 5.0F, 4.0F, new CubeDeformation(-0.1F, 0.09F, 0.15F))
                .texOffs(36, 0).addBox(-2.0F, -3.8F, 4.15F, 4.0F, 8.0F, 5.0F, new CubeDeformation(-0.024F, 0.2F, 0.11F))
                .texOffs(96, 0).addBox(-3.5F, -2.8F, 4.15F, 7.0F, 6.0F, 5.0F, new CubeDeformation(0.06F, -0.06F, 0.15F))
                .texOffs(0, 0).addBox(-2.0F, -4.35F, 9.15F, 4.0F, 9.0F, 5.0F, new CubeDeformation(0.016F, -0.05F, 0.11F))
                .texOffs(68, 11).addBox(-3.5F, -2.85F, 9.15F, 7.0F, 6.0F, 5.0F, new CubeDeformation(0.1F, 0.115F, 0.15F)),
                PartPose.offset(0.0F, 14.0F, -14.0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(74, 39).addBox(-1.0F, -0.75F, -10.85F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.048F, -0.25F, 0.11F))
                .texOffs(108, 39).addBox(-1.5F, -0.25F, -10.85F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.2F, 0.025F, 0.15F))
                .texOffs(68, 32).addBox(-1.5F, -1.3F, -7.85F, 3.0F, 3.0F, 4.0F, new CubeDeformation(-0.1F, 0.1F, 0.11F))
                .texOffs(0, 33).addBox(-2.5F, -0.8F, -7.85F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, 0.12F, 0.15F))
                .texOffs(112, 22).addBox(-1.5F, -2.6F, -3.85F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.18F, -0.2F, 0.11F))
                .texOffs(40, 32).addBox(-3.0F, -1.6F, -3.85F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F, -0.04F, 0.15F))
                .texOffs(96, 32).addBox(2.45F, -1.6F, -3.3F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.25F, 0.0F, 0.1F))
                .texOffs(104, 32).addBox(-3.45F, -1.6F, -3.3F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.25F, 0.0F, 0.1F))
                .texOffs(98, 44).addBox(1.92F, -1.0F, -6.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.2F, 0.2F))
                .texOffs(102, 44).addBox(2.04F, -0.98F, -6.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.12F, -0.1F))
                .texOffs(118, 44).addBox(-2.92F, -1.0F, -6.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, 0.2F, 0.2F))
                .texOffs(122, 44).addBox(-3.04F, -0.98F, -6.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F, -0.12F, -0.1F)),
                PartPose.ZERO);
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2.0F, -0.1F, -10.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(-0.1F, 0.1F, 0.0F))
                .texOffs(0, 14).addBox(-1.5F, 0.7F, -8.82F, 3.0F, 1.0F, 9.0F, new CubeDeformation(-0.14F, -0.1F, -0.22F))
                .texOffs(68, 22).addBox(-1.5F, -0.75F, -9.3F, 3.0F, 1.0F, 9.0F, new CubeDeformation(-0.14F, -0.35F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 1.2F, -1.5F, -0.1F, 0.0F, 0.0F));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-2.0F, -4.35F, 0.15F, 4.0F, 9.0F, 5.0F, new CubeDeformation(-0.096F, -0.15F, 0.11F))
                .texOffs(92, 11).addBox(-3.5F, -2.85F, 0.15F, 7.0F, 6.0F, 5.0F, new CubeDeformation(-0.1F, 0.045F, 0.15F))
                .texOffs(54, 0).addBox(-1.5F, -3.9F, 5.15F, 3.0F, 8.0F, 4.0F, new CubeDeformation(0.18F, 0.1F, 0.11F))
                .texOffs(92, 22).addBox(-3.0F, -2.9F, 5.15F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.0F, -0.13F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 14.0F));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(54, 12).addBox(-1.5F, -3.45F, 0.15F, 3.0F, 7.0F, 4.0F, new CubeDeformation(-0.1F, 0.15F, 0.11F))
                .texOffs(22, 24).addBox(-2.5F, -2.45F, 0.15F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F, 0.055F, 0.15F))
                .texOffs(52, 23).addBox(-1.0F, -3.0F, 4.15F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.064F, 0.0F, 0.11F))
                .texOffs(82, 32).addBox(-2.0F, -2.0F, 4.15F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F, 0.1F, 0.15F)),
                PartPose.offset(0.0F, 0.0F, 9.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(60, 32).addBox(-0.5F, -2.5F, 0.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.228F, -0.1F, -0.04F))
                .texOffs(18, 33).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, 0.18F, 0.0F)),
                PartPose.offset(0.0F, 0.0F, 7.0F));
        tail2.addOrReplaceChild("fluke", CubeListBuilder.create()
                .texOffs(36, 33).addBox(-0.5F, -2.5F, 0.05F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.39F, 0.1F, 0.05F))
                .texOffs(112, 32).addBox(-0.5F, -3.0F, 1.15F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.05F))
                .texOffs(116, 32).addBox(-0.5F, -3.0F, 2.25F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.05F))
                .texOffs(36, 39).addBox(-0.5F, -2.0F, 3.35F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.05F)),
                PartPose.offset(0.0F, 0.0F, 2.6F));
        tail0.addOrReplaceChild("dorsal", CubeListBuilder.create()
                .texOffs(46, 44).addBox(-0.5F, -1.3F, -0.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, 0.1F, -0.15F))
                .texOffs(96, 39).addBox(-0.5F, -2.3F, 1.55F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.35F, 0.1F, -0.15F))
                .texOffs(12, 39).addBox(-0.5F, -2.8F, 3.25F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, 0.0F, -0.15F))
                .texOffs(18, 39).addBox(-0.5F, -3.0F, 4.95F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, 0.2F, -0.15F))
                .texOffs(24, 39).addBox(-0.5F, -2.4F, 6.65F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, 0.2F, -0.15F))
                .texOffs(30, 39).addBox(-0.5F, -2.3F, 8.35F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, 0.1F, -0.15F))
                .texOffs(68, 39).addBox(-0.5F, -1.5F, 10.05F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, -0.1F, -0.15F))
                .texOffs(102, 39).addBox(-0.5F, -0.7F, 11.75F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.43F, 0.1F, -0.15F)),
                PartPose.offset(0.0F, -4.0F, 6.0F));
        tail0.addOrReplaceChild("anal", CubeListBuilder.create()
                .texOffs(60, 40).addBox(-0.5F, -0.8F, -0.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, 0.0F, -0.15F))
                .texOffs(84, 39).addBox(-0.5F, -1.3F, 1.55F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.35F, 0.0F, -0.15F))
                .texOffs(120, 32).addBox(-0.5F, -1.4F, 3.25F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, -0.1F, -0.15F))
                .texOffs(30, 33).addBox(-0.5F, -1.2F, 4.95F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, 0.1F, -0.15F))
                .texOffs(120, 38).addBox(-0.5F, -1.9F, 6.65F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, 0.1F, -0.15F))
                .texOffs(0, 39).addBox(-0.5F, -2.6F, 8.35F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, 0.0F, -0.15F))
                .texOffs(6, 39).addBox(-0.5F, -2.8F, 10.05F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.35F, -0.2F, -0.15F))
                .texOffs(90, 39).addBox(-0.5F, -2.6F, 11.75F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.43F, 0.0F, -0.15F)),
                PartPose.offset(0.0F, 4.2F, 7.0F));
        tail0.addOrReplaceChild("lPelvic", CubeListBuilder.create()
                .texOffs(74, 44).addBox(0.15F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.35F, -0.1F))
                .texOffs(80, 44).addBox(1.35F, -0.5F, 0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.39F, -0.1F))
                .texOffs(4, 45).addBox(2.35F, -0.5F, 0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.43F, 0.1F)),
                PartPose.offsetAndRotation(2.0F, 3.6F, 2.0F, 0.0F, -1.0F, 0.9F));
        tail0.addOrReplaceChild("rPelvic", CubeListBuilder.create()
                .texOffs(86, 44).addBox(-1.15F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.35F, -0.1F))
                .texOffs(92, 44).addBox(-2.35F, -0.5F, 0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.39F, -0.1F))
                .texOffs(12, 45).addBox(-3.35F, -0.5F, 0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.43F, 0.1F)),
                PartPose.offsetAndRotation(-2.0F, 3.6F, 2.0F, 0.0F, 1.0F, -0.9F));
        body.addOrReplaceChild("lFin", CubeListBuilder.create()
                .texOffs(40, 40).addBox(-0.2F, -0.5F, -0.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.39F, -0.2F))
                .texOffs(50, 40).addBox(1.3F, -0.5F, 0.1F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.35F, -0.1F))
                .texOffs(52, 44).addBox(2.75F, -0.5F, 0.78F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F, -0.39F, 0.18F))
                .texOffs(0, 45).addBox(4.4F, -0.5F, 1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.43F, 0.2F)),
                PartPose.offsetAndRotation(2.9F, 2.6F, 1.5F, 0.0F, -0.9F, 0.7F));
        body.addOrReplaceChild("rFin", CubeListBuilder.create()
                .texOffs(108, 43).addBox(-1.8F, -0.5F, -0.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.39F, -0.2F))
                .texOffs(36, 44).addBox(-3.3F, -0.5F, 0.1F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.35F, -0.1F))
                .texOffs(60, 44).addBox(-4.75F, -0.5F, 0.78F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F, -0.39F, 0.18F))
                .texOffs(8, 45).addBox(-5.4F, -0.5F, 1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.43F, 0.2F)),
                PartPose.offsetAndRotation(-2.9F, 2.6F, 1.5F, 0.0F, 0.9F, -0.7F));
        return LayerDefinition.create(mesh, 128, 64);
    }

}
