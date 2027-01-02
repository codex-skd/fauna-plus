/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityFeralWolf;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelFeralWolf<T extends LivingEntity> extends ModelFurredBase<T> {

    private static final Gait FERAL_WOLF = new Gait(Family.DOG, 1F, 1.5F, 0.5F, 0.55F, 0.25F, 2F, false, 1.05F, 0.4F, -0.3F, 1F);

    public ModelFeralWolf(ModelPart root) {
        super(root, FERAL_WOLF);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition animal = root.addOrReplaceChild("animal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition body = animal.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(86, 36).addBox(-3.5F, -1.0F, -9.8F, 7.0F, 5.0F, 3.0F, new CubeDeformation(0.065F, 0.2F, 0.2F))
                .texOffs(98, 15).addBox(-2.5F, -2.5F, -9.8F, 5.0F, 8.0F, 3.0F, new CubeDeformation(-0.135F, -0.1F, 0.16F))
                .texOffs(28, 0).addBox(-4.5F, -1.85F, -7.4F, 9.0F, 7.0F, 8.0F, new CubeDeformation(-0.13F, 0.05F, -0.2F))
                .texOffs(0, 0).addBox(-3.0F, -3.35F, -7.4F, 6.0F, 10.0F, 8.0F, new CubeDeformation(0.17F, -0.25F, -0.24F))
                .texOffs(42, 52).addBox(-2.5F, -4.2F, -8.5F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.03F, -0.1F, 0.1F))
                .texOffs(58, 52).addBox(-2.5F, -3.9F, -5.5F, 5.0F, 2.0F, 3.0F, new CubeDeformation(-0.24F, -0.1F, 0.1F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(70, 15).addBox(-4.0F, -1.5F, 0.0F, 8.0F, 5.0F, 6.0F, new CubeDeformation(-0.09F, -0.1F, -0.04F))
                .texOffs(28, 15).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 7.0F, 6.0F, new CubeDeformation(0.21F, 0.1F, 0.0F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(38, 28).addBox(-4.0F, -1.05F, -0.7F, 8.0F, 4.0F, 5.0F, new CubeDeformation(-0.13F, 0.25F, -0.14F))
                .texOffs(50, 15).addBox(-2.5F, -2.55F, -0.7F, 5.0F, 7.0F, 5.0F, new CubeDeformation(0.17F, -0.05F, -0.1F))
                .texOffs(24, 57).addBox(-3.0F, -0.2F, 3.4F, 6.0F, 2.0F, 2.0F, new CubeDeformation(-0.24F, 0.0F, -0.24F))
                .texOffs(118, 47).addBox(-1.5F, -1.2F, 3.4F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.06F, 0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 6.0F));
        PartDefinition tail = rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(122, 53).addBox(-1.0F, -0.45F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.16F, 0.05F, 0.2F))
                .texOffs(92, 51).addBox(-0.5F, -0.45F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.2F, -0.15F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -1.2F, 4.4F, 0.62F, 0.0F, 0.0F));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(48, 45).addBox(-1.5F, -0.55F, -1.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(0.2F, -0.05F, 0.2F))
                .texOffs(58, 45).addBox(-1.0F, -0.05F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, 0.25F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 3.2F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(82, 44).addBox(-2.0F, -0.25F, -1.5F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.2F, 0.25F, -0.2F))
                .texOffs(58, 37).addBox(-1.5F, -0.25F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.2F, 0.05F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.14F, 0.0F, 0.0F));
        tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(60, 57).addBox(-1.0F, -0.55F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, -0.05F, 0.1F))
                .texOffs(66, 57).addBox(-0.5F, -0.05F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.1F, 0.25F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 3.6F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-3.0F, -5.2F, -3.5F, 6.0F, 8.0F, 7.0F, new CubeDeformation(0.105F, -0.2F, -0.1F))
                .texOffs(88, 0).addBox(-2.5F, -4.8F, -4.0F, 5.0F, 7.0F, 8.0F, new CubeDeformation(-0.195F, -0.2F, 0.2F))
                .texOffs(0, 29).addBox(-2.5F, -3.8F, -4.6F, 5.0F, 7.0F, 2.0F, new CubeDeformation(-0.24F, -0.2F, -0.2F))
                .texOffs(50, 57).addBox(-1.5F, 2.0F, -4.8F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F, 0.0F, -0.2F))
                .texOffs(114, 0).addBox(2.605F, -3.6F, -2.6F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.1F, -0.2F, -0.2F))
                .texOffs(114, 11).addBox(-3.605F, -3.6F, -2.6F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.1F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, -8.0F, 0.86F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(86, 26).addBox(-3.0F, -3.4F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(-0.24F, 0.2F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -4.4F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(16, 28).addBox(-3.0F, -2.9F, -3.8F, 6.0F, 5.0F, 5.0F, new CubeDeformation(-0.1F, 0.1F, 0.2F))
                .texOffs(24, 52).addBox(-2.5F, -3.4F, -2.8F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F, 0.1F, 0.0F))
                .texOffs(106, 47).addBox(-2.0F, -2.0F, -5.2F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(106, 40).addBox(-1.5F, -0.75F, -9.2F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.1F, 0.15F, 0.2F))
                .texOffs(40, 57).addBox(-1.0F, -1.4F, -6.96F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.1F, 0.0F, -0.08F))
                .texOffs(72, 60).addBox(-1.0F, -1.0F, -9.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.2F, 0.0F))
                .texOffs(78, 60).addBox(0.55F, 1.35F, -9.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.15F, -0.2F))
                .texOffs(82, 60).addBox(1.87F, -1.55F, -4.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.13F, -0.05F, -0.35F))
                .texOffs(86, 60).addBox(1.6F, -1.55F, -4.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.09F, -0.35F))
                .texOffs(90, 60).addBox(2.4F, -1.55F, -3.98F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.09F, -0.02F))
                .texOffs(0, 61).addBox(-1.55F, 1.35F, -9.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.15F, -0.2F))
                .texOffs(4, 61).addBox(-2.87F, -1.55F, -4.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.13F, -0.05F, -0.35F))
                .texOffs(8, 61).addBox(-2.6F, -1.55F, -4.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.09F, -0.35F))
                .texOffs(12, 61).addBox(-3.4F, -1.55F, -3.98F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.09F, -0.02F)),
                PartPose.offsetAndRotation(0.0F, -2.8F, -0.4F, -0.56F, 0.0F, 0.0F));
        head.addOrReplaceChild("lCheek", CubeListBuilder.create()
                .texOffs(0, 46).addBox(-0.5F, -1.6F, -0.9F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(2.7F, 0.2F, -1.4F, 0.0F, 0.35F, 0.0F));
        head.addOrReplaceChild("rCheek", CubeListBuilder.create()
                .texOffs(16, 46).addBox(-0.5F, -1.6F, -0.9F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, 0.0F, 0.1F)),
                PartPose.offsetAndRotation(-2.7F, 0.2F, -1.4F, 0.0F, -0.35F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(38, 37).addBox(-1.5F, -0.05F, -6.1F, 3.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, 0.15F, -0.1F))
                .texOffs(16, 61).addBox(0.35F, -0.92F, -5.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.02F, -0.25F))
                .texOffs(20, 61).addBox(-1.35F, -0.92F, -5.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F, -0.02F, -0.25F)),
                PartPose.offset(0.0F, 1.3F, -3.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(72, 57).addBox(-1.5F, -1.4833F, -0.55F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.2167F, 0.05F))
                .texOffs(96, 58).addBox(-1.0F, -2.75F, -0.53F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.073F, -0.2167F, -0.05F))
                .texOffs(120, 58).addBox(-0.5F, -4.0167F, -0.51F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.08F, -0.2167F, -0.15F))
                .texOffs(102, 58).addBox(-1.0F, -2.14F, -1.15F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.188F, 0.14F, -0.4F)),
                PartPose.offsetAndRotation(2.0F, -3.0F, -0.2F, 0.06F, -0.28F, 0.16F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-1.5F, -1.4833F, -0.55F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.05F, -0.2167F, 0.05F))
                .texOffs(108, 58).addBox(-1.0F, -2.75F, -0.53F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.073F, -0.2167F, -0.05F))
                .texOffs(124, 58).addBox(-0.5F, -4.0167F, -0.51F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.08F, -0.2167F, -0.15F))
                .texOffs(114, 58).addBox(-1.0F, -2.14F, -1.15F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.188F, 0.14F, -0.4F)),
                PartPose.offsetAndRotation(-2.0F, -3.0F, -0.2F, 0.06F, 0.28F, -0.16F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(56, 61).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.025F, 0.05F, 0.025F)),
                PartPose.offset(2.225F, -1.05F, -3.425F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(114, 61).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.025F, 0.05F, 0.025F)),
                PartPose.offset(-2.225F, -1.05F, -3.425F));
        PartDefinition lArm = animal.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(114, 22).addBox(-1.5F, -4.1883F, -1.9034F, 3.0F, 5.0F, 4.0F, new CubeDeformation(-0.1476F, -0.2159F, 0.2218F))
                .texOffs(96, 44).addBox(-1.0F, -0.411F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.15F, -0.0138F, 0.156F))
                .texOffs(76, 51).addBox(-1.0F, 2.9655F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.034F, -0.0138F, 0.242F)),
                PartPose.offsetAndRotation(2.875F, 9.8228F, -5.6F, 0.1F, 0.0F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(10, 38).addBox(-1.0F, -0.4207F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.218F, -0.0207F, -0.126F)),
                PartPose.offsetAndRotation(0.0F, 6.3559F, 0.0F, -0.16F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(88, 57).addBox(-1.0F, -0.15F, -1.23F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.08F, 0.05F, 0.058F))
                .texOffs(12, 53).addBox(-1.5F, 0.7F, -1.7576F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.212F, -0.2F, 0.2002F))
                .texOffs(40, 61).addBox(-1.144F, 1.38F, -2.662F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, 0.08F, -0.086F))
                .texOffs(44, 61).addBox(-1.144F, 1.6F, -3.276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1909F, -0.2F, -0.2F))
                .texOffs(48, 61).addBox(0.144F, 1.38F, -2.662F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, 0.08F, -0.086F))
                .texOffs(52, 61).addBox(0.144F, 1.6F, -3.276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1909F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 5.3628F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition lThigh = animal.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(0, 18).addBox(-1.5F, -3.0908F, -2.3068F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.0456F, -0.0037F, 0.2048F))
                .texOffs(26, 38).addBox(-1.04F, 2.4951F, -2.046F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.202F, -0.0472F, -0.022F)),
                PartPose.offsetAndRotation(2.645F, 8.1664F, 7.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(72, 37).addBox(-1.0F, -0.5577F, -1.546F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.058F, 0.0423F, -0.166F)),
                PartPose.offsetAndRotation(0.0F, 4.9031F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(68, 45).addBox(-1.0F, -0.3761F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.218F, 0.2239F, -0.126F)),
                PartPose.offsetAndRotation(0.0F, 4.3583F, 0.2F, -0.56F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(80, 57).addBox(-1.0F, -0.15F, -1.23F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.08F, 0.05F, 0.058F))
                .texOffs(0, 53).addBox(-1.5F, 0.7F, -1.7576F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.212F, -0.2F, 0.2002F))
                .texOffs(24, 61).addBox(-1.144F, 1.38F, -2.662F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, 0.08F, -0.086F))
                .texOffs(28, 61).addBox(-1.144F, 1.6F, -3.276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1909F, -0.2F, -0.2F))
                .texOffs(32, 61).addBox(0.144F, 1.38F, -2.662F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, 0.08F, -0.086F))
                .texOffs(36, 61).addBox(0.144F, 1.6F, -3.276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1909F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 4.7215F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rArm = animal.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(110, 31).addBox(-1.5F, -4.1883F, -1.9034F, 3.0F, 5.0F, 4.0F, new CubeDeformation(-0.1476F, -0.2159F, 0.2218F))
                .texOffs(38, 45).addBox(-1.0F, -0.411F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.15F, -0.0138F, 0.156F))
                .texOffs(84, 51).addBox(-1.0F, 2.9655F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.034F, -0.0138F, 0.242F)),
                PartPose.offsetAndRotation(-2.875F, 9.8228F, -5.6F, 0.1F, 0.0F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(18, 38).addBox(-1.0F, -0.4207F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(-0.218F, -0.0207F, -0.126F)),
                PartPose.offsetAndRotation(0.0F, 6.3559F, 0.0F, -0.16F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(16, 58).addBox(-1.0F, -0.15F, -1.23F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.08F, 0.05F, 0.058F))
                .texOffs(110, 53).addBox(-1.5F, 0.7F, -1.7576F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.212F, -0.2F, 0.2002F))
                .texOffs(98, 61).addBox(-1.144F, 1.38F, -2.662F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, 0.08F, -0.086F))
                .texOffs(102, 61).addBox(-1.144F, 1.6F, -3.276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1909F, -0.2F, -0.2F))
                .texOffs(106, 61).addBox(0.144F, 1.38F, -2.662F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, 0.08F, -0.086F))
                .texOffs(110, 61).addBox(0.144F, 1.6F, -3.276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1909F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 5.3628F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rThigh = animal.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(70, 26).addBox(-1.5F, -3.0908F, -2.3068F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.0456F, -0.0037F, 0.2048F))
                .texOffs(26, 45).addBox(-0.96F, 2.4951F, -2.046F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.202F, -0.0472F, -0.022F)),
                PartPose.offsetAndRotation(-2.645F, 8.1664F, 7.0F, -0.12F, 0.0F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-1.0F, -0.5577F, -1.546F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.058F, 0.0423F, -0.166F)),
                PartPose.offsetAndRotation(0.0F, 4.9031F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(8, 46).addBox(-1.0F, -0.3761F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.218F, 0.2239F, -0.126F)),
                PartPose.offsetAndRotation(0.0F, 4.3583F, 0.2F, -0.56F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(8, 58).addBox(-1.0F, -0.15F, -1.23F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.08F, 0.05F, 0.058F))
                .texOffs(98, 53).addBox(-1.5F, 0.7F, -1.7576F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.212F, -0.2F, 0.2002F))
                .texOffs(60, 61).addBox(-1.144F, 1.38F, -2.662F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, 0.08F, -0.086F))
                .texOffs(64, 61).addBox(-1.144F, 1.6F, -3.276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1909F, -0.2F, -0.2F))
                .texOffs(68, 61).addBox(0.144F, 1.38F, -2.662F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.044F, 0.08F, -0.086F))
                .texOffs(94, 61).addBox(0.144F, 1.6F, -3.276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1909F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 4.7215F, 0.0F, 0.06F, 0.0F, 0.0F));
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
        if (entity instanceof EntityFeralWolf wolf) {
            sit = wolf.getSitPose().get(partial);
            // A badly hurt pet tucks its tail without putting it through its belly.
            tail = Math.max(-0.5F, wolf.getTailRotation());
            tame = wolf.isTame() ? 1F : 0F;
            attack = wolf.getChargeVisuals().getBlow(partial);
            snarl = wolf.getChargeVisuals().getCharge(partial);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, 0F, 0F,
                0F, sit, tail, tame, snarl, attack, 0F, AnimMath.seed(entity));
    }
}
