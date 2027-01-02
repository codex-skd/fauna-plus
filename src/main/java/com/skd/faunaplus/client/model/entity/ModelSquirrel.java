/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntitySquirrel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelSquirrel<T extends LivingEntity> extends ModelFurredBase<T> {

    private static final Gait SQUIRREL = new Gait(Family.SQUIRREL, 1.5F, 2F, 0.5F, 0.08F, 0.25F, 2.2F, true, 0.5F, 0.1F, 0F, 1F);

    public ModelSquirrel(ModelPart root) {
        super(root, SQUIRREL);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition animal = root.addOrReplaceChild("animal", CubeListBuilder.create(),
                PartPose.ZERO);
        PartDefinition body = animal.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(14, 20).addBox(-2.0F, -1.8F, -5.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.1F, 0.2F, -0.2F))
                .texOffs(32, 12).addBox(-1.0F, -2.82F, -5.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.1F, 0.18F, -0.24F))
                .texOffs(64, 0).addBox(-2.5F, -3.4F, -2.7F, 5.0F, 6.0F, 4.0F, new CubeDeformation(0.1F, -0.2F, -0.1F))
                .texOffs(16, 0).addBox(-1.5F, -4.4F, -2.7F, 3.0F, 8.0F, 4.0F, new CubeDeformation(0.1F, -0.2F, -0.14F)),
                PartPose.offset(0.0F, 18.0F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-3.0F, -4.05F, 0.6F, 6.0F, 7.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, -0.2F))
                .texOffs(0, 0).addBox(-2.0F, -5.05F, 0.6F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, -0.24F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-3.0F, -3.6F, -0.5F, 6.0F, 7.0F, 3.0F, new CubeDeformation(-0.1F, 0.0F, 0.1F))
                .texOffs(30, 0).addBox(-2.0F, -4.6F, -0.5F, 4.0F, 9.0F, 3.0F, new CubeDeformation(-0.1F, 0.0F, 0.06F))
                .texOffs(10, 26).addBox(-2.0F, -1.7F, 2.3F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F, 0.1F, 0.1F))
                .texOffs(76, 19).addBox(-1.0F, -2.72F, 2.3F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.04F, 0.08F, 0.06F)),
                PartPose.offset(0.0F, 0.0F, 4.6F));
        PartDefinition tail = rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 21).addBox(-1.5F, -0.45F, -1.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(-0.04F, 0.05F, -0.1F))
                .texOffs(66, 19).addBox(-1.0F, -0.45F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F, -0.15F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.2F, 3.0F, 2.3F, 0.0F, 0.0F));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(110, 18).addBox(-2.0F, -0.25F, -1.5F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.0F, 0.25F, -0.2F))
                .texOffs(0, 13).addBox(-1.5F, -0.25F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 3.2F, 0.0F, 0.62F, 0.0F, 0.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(112, 10).addBox(-2.5F, -0.55F, -1.5F, 5.0F, 5.0F, 3.0F, new CubeDeformation(-0.1F, -0.05F, 0.0F))
                .texOffs(44, 11).addBox(-2.0F, -0.05F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.1F, 0.25F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(94, 18).addBox(-2.5F, -0.25F, -1.5F, 5.0F, 4.0F, 3.0F, new CubeDeformation(-0.14F, 0.25F, 0.0F))
                .texOffs(16, 12).addBox(-2.0F, -0.25F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(-0.14F, 0.05F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.5F, 0.0F, 0.0F));
        tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(82, 19).addBox(-2.0F, -0.65F, -1.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F, -0.15F, 0.0F))
                .texOffs(28, 20).addBox(-1.5F, -0.15F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, 0.15F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, -0.95F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(64, 10).addBox(-2.0F, -2.2F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F, -0.2F, -0.2F))
                .texOffs(80, 10).addBox(-1.0F, -1.8F, -2.5F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -1.4F, -4.0F, 0.95F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(94, 25).addBox(-1.5F, -1.3F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, 0.1F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -1.4F, 0.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(94, 10).addBox(-2.5F, -2.4F, -2.7F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, 0.2F, 0.1F))
                .texOffs(52, 26).addBox(-2.0F, -3.1F, -2.1F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.1F, -0.1F, -0.1F))
                .texOffs(118, 25).addBox(-2.0F, -2.1F, -3.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F))
                .texOffs(86, 30).addBox(-1.0F, -0.6F, -4.2F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.1F, 0.1F))
                .texOffs(124, 30).addBox(-0.5F, -1.0F, -4.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.1F, -0.2F))
                .texOffs(66, 26).addBox(-2.5F, -0.5F, -2.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, 0.1F, 0.2F))
                .texOffs(0, 31).addBox(1.85F, -1.3F, -1.98F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.18F))
                .texOffs(4, 31).addBox(-2.85F, -1.3F, -1.98F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.2F, 0.18F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, -0.4F, -0.67F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(62, 30).addBox(-1.0F, -0.25F, -1.95F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, -0.05F, 0.05F))
                .texOffs(8, 31).addBox(-0.5F, -0.85F, -2.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.15F, -0.35F)),
                PartPose.offset(0.0F, 1.2F, -2.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(112, 30).addBox(-1.0F, -0.6833F, -0.55F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.0167F, 0.05F))
                .texOffs(12, 31).addBox(-0.5F, -1.35F, -0.53F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.203F, -0.0167F, -0.05F))
                .texOffs(16, 31).addBox(-0.5F, -2.0167F, -0.51F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, -0.0167F, -0.15F))
                .texOffs(20, 31).addBox(-0.5F, -1.1F, -1.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.032F, 0.1F, -0.4F))
                .texOffs(104, 30).addBox(-0.5F, -3.4F, -0.45F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.1F, -0.25F)),
                PartPose.offsetAndRotation(1.5F, -2.5F, 0.2F, 0.06F, -0.28F, 0.18F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(118, 30).addBox(-1.0F, -0.6833F, -0.55F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F, -0.0167F, 0.05F))
                .texOffs(32, 31).addBox(-0.5F, -1.35F, -0.53F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.203F, -0.0167F, -0.05F))
                .texOffs(36, 31).addBox(-0.5F, -2.0167F, -0.51F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F, -0.0167F, -0.15F))
                .texOffs(40, 31).addBox(-0.5F, -1.1F, -1.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.032F, 0.1F, -0.4F))
                .texOffs(108, 30).addBox(-0.5F, -3.4F, -0.45F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F, -0.1F, -0.25F)),
                PartPose.offsetAndRotation(-1.5F, -2.5F, 0.2F, 0.06F, 0.28F, -0.18F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.2F, -0.2F)),
                PartPose.offset(2.05F, -0.8F, -1.5F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(52, 30).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.2F, -0.2F)),
                PartPose.offset(-2.05F, -0.8F, -1.5F));
        PartDefinition lArm = animal.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(20, 26).addBox(-1.0F, -1.2F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, 0.0F, 0.0F)),
                PartPose.offsetAndRotation(1.9F, 19.5302F, -3.0F, 0.2F, 0.0F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(6, 27).addBox(-0.5F, -0.4F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, -0.5F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(92, 30).addBox(-0.5F, -0.1F, -1.55F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.05F))
                .texOffs(28, 31).addBox(-0.5F, 0.0F, -2.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.3F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.2F, 0.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition lThigh = animal.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-1.0F, -2.6F, -2.9F, 2.0F, 5.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, -0.1F))
                .texOffs(42, 19).addBox(-1.0F, -1.5F, -2.4F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.2F, 0.1F, -0.2F)),
                PartPose.offsetAndRotation(2.6F, 19.3848F, 4.2F, -0.1F, 0.0F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(28, 26).addBox(-1.0F, -0.8F, -1.2F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 1.8F, 1.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(82, 25).addBox(-1.0F, 0.0F, -3.1F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.24F, 0.0F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.8F, 0.2F, -0.2F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(70, 30).addBox(-1.0F, 0.005F, -1.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F, -0.045F, -0.2F))
                .texOffs(24, 31).addBox(-0.5F, 0.1F, -1.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.3F, -0.25F)),
                PartPose.offset(0.0F, 0.0F, -3.0F));
        PartDefinition rArm = animal.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(36, 26).addBox(-1.0F, -1.2F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, 0.0F, 0.0F)),
                PartPose.offsetAndRotation(-1.9F, 19.5302F, -3.0F, 0.2F, 0.0F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(58, 30).addBox(-0.5F, -0.4F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.6F, 0.0F, -0.5F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(98, 30).addBox(-0.5F, -0.1F, -1.55F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, -0.1F, 0.05F))
                .texOffs(48, 31).addBox(-0.5F, 0.0F, -2.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F, -0.3F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.2F, 0.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition rThigh = animal.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1.0F, -2.6F, -2.9F, 2.0F, 5.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, -0.1F))
                .texOffs(54, 19).addBox(-1.0F, -1.5F, -2.4F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.2F, 0.1F, -0.2F)),
                PartPose.offsetAndRotation(-2.6F, 19.3848F, 4.2F, -0.1F, 0.0F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(44, 26).addBox(-1.0F, -0.8F, -1.2F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 1.8F, 1.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(106, 25).addBox(-1.0F, 0.0F, -3.1F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.24F, 0.0F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, 1.8F, 0.2F, -0.2F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(78, 30).addBox(-1.0F, 0.005F, -1.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F, -0.045F, -0.2F))
                .texOffs(44, 31).addBox(-0.5F, 0.1F, -1.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.3F, -0.25F)),
                PartPose.offset(0.0F, 0.0F, -3.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float climb = 0F;
        if (entity instanceof EntitySquirrel squirrel) {
            climb = squirrel.getClimbPose().get(partial);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, 0F, 0F,
                climb, 0F, 0F, 0F, 0F, 0F, 0F, AnimMath.seed(entity));
    }
}
