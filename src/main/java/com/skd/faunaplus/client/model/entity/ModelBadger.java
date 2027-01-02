/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityBadger;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelBadger<T extends LivingEntity> extends ModelFurredBase<T> {

    private static final Gait BADGER = new Gait(Family.BADGER, 1.3F, 1.5F, 0.5F, 0.7F, 0.3F, 1F, true, 0.12F, 0.05F, 0.2F, 1F);

    public ModelBadger(ModelPart root) {
        super(root, BADGER);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition animal = root.addOrReplaceChild("animal", CubeListBuilder.create(),
                PartPose.ZERO);
        PartDefinition body = animal.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(48, 38).addBox(-4.5F, -0.5F, -8.8F, 9.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, -0.1F, 0.16F))
                .texOffs(84, 27).addBox(-3.0F, -2.0F, -8.8F, 6.0F, 8.0F, 3.0F, new CubeDeformation(-0.1F, 0.0F, 0.2F))
                .texOffs(60, 0).addBox(-5.5F, -1.5F, -6.0F, 11.0F, 7.0F, 7.0F, new CubeDeformation(0.0F, -0.1F, -0.04F))
                .texOffs(0, 0).addBox(-4.0F, -3.0F, -6.0F, 8.0F, 10.0F, 7.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F))
                .texOffs(118, 37).addBox(4.7F, 3.25F, -7.2F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.1F, 0.25F, -0.2F))
                .texOffs(90, 38).addBox(-5.7F, 3.25F, -7.2F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.1F, 0.25F, -0.2F))
                .texOffs(118, 45).addBox(4.7F, 3.25F, -3.2F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.1F, 0.25F, -0.2F))
                .texOffs(48, 46).addBox(-5.7F, 3.25F, -3.2F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.1F, 0.25F, -0.2F))
                .texOffs(58, 46).addBox(4.7F, 3.25F, 0.8F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.1F, 0.25F, -0.2F))
                .texOffs(68, 46).addBox(-5.7F, 3.25F, 0.8F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.1F, 0.25F, -0.2F))
                .texOffs(114, 53).addBox(4.7F, 3.25F, 5.1F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.1F, 0.25F, 0.1F))
                .texOffs(12, 54).addBox(-5.7F, 3.25F, 5.1F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.1F, 0.25F, 0.1F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(84, 14).addBox(-6.0F, -1.6F, 0.6F, 12.0F, 7.0F, 6.0F, new CubeDeformation(-0.1F, 0.2F, 0.16F))
                .texOffs(30, 0).addBox(-4.5F, -3.6F, 0.6F, 9.0F, 11.0F, 6.0F, new CubeDeformation(-0.2F, -0.2F, 0.2F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(30, 17).addBox(-5.5F, -1.6F, -0.5F, 11.0F, 7.0F, 4.0F, new CubeDeformation(0.0F, -0.2F, 0.06F))
                .texOffs(60, 14).addBox(-4.0F, -3.1F, -0.5F, 8.0F, 10.0F, 4.0F, new CubeDeformation(-0.1F, -0.1F, 0.1F))
                .texOffs(42, 54).addBox(-4.0F, 0.1F, 3.0F, 8.0F, 4.0F, 2.0F, new CubeDeformation(0.0F, -0.1F, -0.24F))
                .texOffs(34, 38).addBox(-2.5F, -1.38F, 3.0F, 5.0F, 7.0F, 2.0F, new CubeDeformation(-0.1F, -0.02F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 6.8F));
        PartDefinition tail = rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 61).addBox(-2.0F, -0.55F, -1.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F, -0.05F, -0.1F))
                .texOffs(90, 53).addBox(-1.5F, -0.55F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.2F, -0.25F, -0.1F)),
                PartPose.offsetAndRotation(0.0F, -0.6F, 4.6F, 1.05F, 0.0F, 0.0F));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(12, 66).addBox(-2.0F, -0.55F, -1.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F, -0.05F, 0.0F))
                .texOffs(102, 53).addBox(-1.5F, -0.55F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F, -0.25F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.1F, 0.0F, 0.0F));
        tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(118, 60).addBox(-1.5F, -0.65F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, -0.15F, 0.0F))
                .texOffs(118, 64).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F, 0.15F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.05F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(0, 17).addBox(-4.0F, -3.2F, -3.5F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.2F, -0.2F, 0.2F))
                .texOffs(96, 0).addBox(-3.5F, -2.8F, -4.5F, 7.0F, 5.0F, 9.0F, new CubeDeformation(-0.1F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 1.4F, -7.8F, 1.42F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(30, 28).addBox(-3.5F, -2.1F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(0.1F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -2.4F, 0.0F, -0.06F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(102, 27).addBox(-3.5F, -2.5F, -4.2F, 7.0F, 5.0F, 5.0F, new CubeDeformation(-0.14F, 0.1F, 0.0F))
                .texOffs(96, 46).addBox(-2.5F, -1.8F, -6.6F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.1F, 0.2F, -0.2F))
                .texOffs(92, 60).addBox(-2.0F, -1.2F, -9.1F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.2F, 0.0F, 0.1F))
                .texOffs(48, 66).addBox(-1.0F, -1.6F, -9.7F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.2F, 0.0F))
                .texOffs(20, 54).addBox(-4.0F, -0.8F, -2.42F, 8.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F, 0.2F, 0.18F))
                .texOffs(80, 69).addBox(2.1F, -1.05F, -5.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.05F, -0.05F))
                .texOffs(84, 69).addBox(-3.1F, -1.05F, -5.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.05F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, -1.2F, -0.4F, -1.14F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(78, 46).addBox(-1.5F, -0.15F, -5.6F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.15F, 0.0F)),
                PartPose.offset(0.0F, 1.7F, -3.0F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(54, 66).addBox(-1.0F, -1.38F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.05F, 0.0F))
                .texOffs(72, 69).addBox(-0.5F, -1.95F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.05F, -0.04F))
                .texOffs(88, 69).addBox(-0.5F, -1.108F, -1.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.07F, -0.4F)),
                PartPose.offsetAndRotation(3.0F, -2.0F, -0.4F, 0.0F, -0.2F, 0.6F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(108, 66).addBox(-1.0F, -1.38F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, -0.05F, 0.0F))
                .texOffs(76, 69).addBox(-0.5F, -1.95F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.05F, -0.04F))
                .texOffs(28, 71).addBox(-0.5F, -1.108F, -1.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, 0.07F, -0.4F)),
                PartPose.offsetAndRotation(-3.0F, -2.0F, -0.4F, 0.0F, 0.2F, -0.6F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(24, 71).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.05F, 0.05F)),
                PartPose.offset(2.3F, -0.55F, -5.15F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(96, 71).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.05F, 0.05F)),
                PartPose.offset(-2.3F, -0.55F, -5.15F));
        PartDefinition lArm = animal.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(102, 37).addBox(-2.0F, -1.73F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F, 0.09F, 0.232F))
                .texOffs(18, 47).addBox(-2.0F, -1.37F, -1.428F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.088F, -0.25F, 0.228F)),
                PartPose.offsetAndRotation(4.0F, 17.0197F, -5.0F, 0.1F, 0.08F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-1.5F, -0.65F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.048F, -0.25F, 0.192F)),
                PartPose.offsetAndRotation(0.0F, 2.94F, 0.0F, -0.16F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(38, 60).addBox(-2.0F, 0.15F, -3.2488F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, 0.15F, -0.16F))
                .texOffs(108, 69).addBox(-1.85F, 0.2925F, -3.3388F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(84, 66).addBox(-1.85F, 0.423F, -5.2388F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(0, 70).addBox(-0.95F, 0.2925F, -3.6888F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(90, 66).addBox(-0.95F, 0.423F, -5.5888F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(4, 70).addBox(-0.05F, 0.2925F, -3.6888F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(96, 66).addBox(-0.05F, 0.423F, -5.5888F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(8, 70).addBox(0.85F, 0.2925F, -3.3388F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(102, 66).addBox(0.85F, 0.423F, -5.2388F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 2.76F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition lThigh = animal.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(58, 28).addBox(-2.0F, -2.08F, -2.4244F, 4.0F, 5.0F, 5.0F, new CubeDeformation(-0.0344F, 0.02F, 0.2216F))
                .texOffs(72, 38).addBox(-2.5F, -1.51F, -1.8866F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.232F, -0.25F, 0.079F)),
                PartPose.offsetAndRotation(4.0F, 17.4102F, 6.6F, -0.14F, -0.08F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(0, 55).addBox(-1.5F, -0.53F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0876F, -0.03F, 0.2388F)),
                PartPose.offsetAndRotation(0.0F, 2.52F, 0.2F, 0.42F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(24, 66).addBox(-1.5F, -0.66F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.1392F, -0.16F, 0.012F)),
                PartPose.offsetAndRotation(0.0F, 2.52F, 0.2F, -0.28F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(20, 60).addBox(-2.0F, 0.15F, -3.364F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, 0.15F, 0.2F))
                .texOffs(92, 69).addBox(-1.85F, 0.2925F, -3.814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(60, 66).addBox(-1.85F, 0.423F, -5.714F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(96, 69).addBox(-0.95F, 0.2925F, -4.164F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(66, 66).addBox(-0.95F, 0.423F, -6.064F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(100, 69).addBox(-0.05F, 0.2925F, -4.164F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(72, 66).addBox(-0.05F, 0.423F, -6.064F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(104, 69).addBox(0.85F, 0.2925F, -3.814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(78, 66).addBox(0.85F, 0.423F, -5.714F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F)),
                PartPose.offset(0.0F, 0.4F, 0.0F));
        PartDefinition rArm = animal.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(18, 38).addBox(-2.0F, -1.73F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(-0.2F, 0.09F, 0.232F))
                .texOffs(32, 47).addBox(-2.0F, -1.37F, -1.428F, 4.0F, 4.0F, 3.0F, new CubeDeformation(0.088F, -0.25F, 0.228F)),
                PartPose.offsetAndRotation(-4.0F, 17.0197F, -5.0F, 0.1F, -0.08F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(78, 53).addBox(-1.5F, -0.65F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.048F, -0.25F, 0.192F)),
                PartPose.offsetAndRotation(0.0F, 2.94F, 0.0F, -0.16F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(74, 60).addBox(-2.0F, 0.15F, -3.2488F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, 0.15F, -0.16F))
                .texOffs(80, 71).addBox(-1.85F, 0.2925F, -3.3388F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(48, 69).addBox(-1.85F, 0.423F, -5.2388F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(84, 71).addBox(-0.95F, 0.2925F, -3.6888F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(54, 69).addBox(-0.95F, 0.423F, -5.5888F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(88, 71).addBox(-0.05F, 0.2925F, -3.6888F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(60, 69).addBox(-0.05F, 0.423F, -5.5888F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(92, 71).addBox(0.85F, 0.2925F, -3.3388F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(66, 69).addBox(0.85F, 0.423F, -5.2388F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 2.76F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rThigh = animal.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-2.0F, -2.08F, -2.4244F, 4.0F, 5.0F, 5.0F, new CubeDeformation(-0.0344F, 0.02F, 0.2216F))
                .texOffs(0, 40).addBox(-2.5F, -1.51F, -1.8866F, 5.0F, 4.0F, 4.0F, new CubeDeformation(-0.232F, -0.25F, 0.079F)),
                PartPose.offsetAndRotation(-4.0F, 17.4102F, 6.6F, -0.14F, 0.08F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(106, 60).addBox(-1.5F, -0.53F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0876F, -0.03F, 0.2388F)),
                PartPose.offsetAndRotation(0.0F, 2.52F, 0.2F, 0.42F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(36, 66).addBox(-1.5F, -0.66F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.1392F, -0.16F, 0.012F)),
                PartPose.offsetAndRotation(0.0F, 2.52F, 0.2F, -0.28F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(56, 60).addBox(-2.0F, 0.15F, -3.364F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F, 0.15F, 0.2F))
                .texOffs(32, 71).addBox(-1.85F, 0.2925F, -3.814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(0, 67).addBox(-1.85F, 0.423F, -5.714F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(36, 71).addBox(-0.95F, 0.2925F, -4.164F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(6, 67).addBox(-0.95F, 0.423F, -6.064F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(40, 71).addBox(-0.05F, 0.2925F, -4.164F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(114, 68).addBox(-0.05F, 0.423F, -6.064F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F))
                .texOffs(44, 71).addBox(0.85F, 0.2925F, -3.814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.11F, -0.0325F, 0.1F))
                .texOffs(120, 68).addBox(0.85F, 0.423F, -5.714F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.32F, -0.292F, 0.1F)),
                PartPose.offset(0.0F, 0.4F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float dig = 0F;
        if (entity instanceof EntityBadger badger) {
            dig = badger.getDigPose().get(partial);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, 0F, 0F,
                0F, 0F, 0F, 0F, 0F, 0F, dig, AnimMath.seed(entity));
    }
}
