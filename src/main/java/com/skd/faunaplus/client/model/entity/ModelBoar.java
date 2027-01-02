/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntityBoar;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelBoar<T extends LivingEntity> extends ModelHoofedBase<T> {

    private static final Gait BOAR = new Gait(Kind.BOAR, 1.35F, 1.4F, 0.58F, 0.6F, 0.35F, 0F, 1.2F, 0.36F, 0.1F, 0.4F, 0.05F, 0.25F, 1.5F, false);

    public ModelBoar(ModelPart root) {
        super(root, BOAR);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition animal = root.addOrReplaceChild("animal", CubeListBuilder.create(),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition body = animal.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(108, 30).addBox(-3.5F, -3.0F, -9.0F, 7.0F, 7.0F, 3.0F, new CubeDeformation(0.2F, 0.0F, 0.0F))
                .texOffs(62, 17).addBox(-2.5F, -4.5F, -9.0F, 5.0F, 10.0F, 3.0F, new CubeDeformation(-0.2F, -0.1F, -0.04F))
                .texOffs(28, 0).addBox(-4.5F, -4.8F, -7.2F, 9.0F, 10.0F, 8.0F, new CubeDeformation(0.0F, -0.2F, -0.2F))
                .texOffs(0, 0).addBox(-3.0F, -5.8F, -7.2F, 6.0F, 12.0F, 8.0F, new CubeDeformation(0.1F, 0.2F, -0.24F))
                .texOffs(66, 48).addBox(-1.0F, -5.9F, -9.4F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F, -0.1F, 0.0F))
                .texOffs(0, 49).addBox(-1.0F, -7.0F, -7.6F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F, -0.1F, 0.0F))
                .texOffs(8, 49).addBox(-1.0F, -7.4F, -5.8F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.04F, -0.1F, 0.0F))
                .texOffs(32, 49).addBox(-1.0F, -7.2F, -4.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.08F, -0.1F, 0.0F))
                .texOffs(74, 49).addBox(-1.0F, -6.6F, -2.2F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.2F, -0.1F, 0.0F)),
                PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition loin = body.addOrReplaceChild("loin", CubeListBuilder.create()
                .texOffs(28, 18).addBox(-4.0F, -3.4F, -0.2F, 8.0F, 8.0F, 6.0F, new CubeDeformation(-0.1F, 0.0F, 0.0F))
                .texOffs(62, 0).addBox(-2.5F, -4.9F, -0.2F, 5.0F, 11.0F, 6.0F, new CubeDeformation(0.0F, -0.1F, -0.04F)),
                PartPose.ZERO);
        PartDefinition rump = loin.addOrReplaceChild("rump", CubeListBuilder.create()
                .texOffs(16, 32).addBox(-3.5F, -2.3F, -0.4F, 7.0F, 6.0F, 4.0F, new CubeDeformation(0.0F, 0.1F, 0.2F))
                .texOffs(0, 20).addBox(-2.0F, -3.8F, -0.4F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.1F, 0.0F, 0.16F))
                .texOffs(16, 50).addBox(-2.5F, -1.1F, 3.2F, 5.0F, 3.0F, 2.0F, new CubeDeformation(0.1F, 0.1F, -0.2F))
                .texOffs(96, 41).addBox(-1.0F, -2.6F, 3.2F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.2F, 0.0F, -0.24F)),
                PartPose.offset(0.0F, 0.0F, 5.6F));
        rump.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(104, 41).addBox(-0.5F, 0.0F, -0.2F, 1.0F, 5.0F, 1.0F)
                .texOffs(104, 55).addBox(-1.0F, 4.7F, -0.7F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F, 0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -1.8F, 4.6F, 0.2F, 0.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-4.0F, -3.2F, -4.5F, 8.0F, 6.0F, 9.0F, new CubeDeformation(0.0F, -0.2F, -0.2F))
                .texOffs(84, 15).addBox(-3.0F, -2.8F, -5.0F, 6.0F, 5.0F, 10.0F, new CubeDeformation(0.2F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -0.4F, -7.6F, 1.36F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(78, 30).addBox(-3.5F, -2.1F, -4.0F, 7.0F, 3.0F, 8.0F, new CubeDeformation(0.0F, -0.1F, -0.1F)),
                PartPose.offset(0.0F, -2.4F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(56, 30).addBox(-3.0F, -3.6F, -4.2F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.16F, 0.0F, 0.2F))
                .texOffs(0, 33).addBox(-2.5F, -2.5F, -7.2F, 5.0F, 5.0F, 3.0F, new CubeDeformation(0.1F, 0.2F, 0.0F))
                .texOffs(32, 42).addBox(-2.0F, -1.9F, -9.9F, 4.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F, -0.2F, 0.1F))
                .texOffs(110, 50).addBox(-2.0F, -2.0F, -10.85F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.05F))
                .texOffs(0, 60).addBox(-1.3F, -0.5F, -11.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.35F))
                .texOffs(4, 60).addBox(0.3F, -0.5F, -11.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.35F))
                .texOffs(98, 50).addBox(-1.0F, -4.4F, -3.4F, 2.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F, 0.2F, 0.0F))
                .texOffs(82, 49).addBox(2.98F, 0.38F, -3.8F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.02F, -0.02F, 0.2F))
                .texOffs(90, 49).addBox(-3.98F, 0.38F, -3.8F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.02F, -0.02F, 0.2F))
                .texOffs(8, 60).addBox(2.75F, -1.8F, -3.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.05F))
                .texOffs(12, 60).addBox(-3.75F, -1.8F, -3.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, 0.0F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, -1.2F, -0.4F, -1.06F, 0.0F, 0.0F));
        head.addOrReplaceChild("headRod0", CubeListBuilder.create()
                .texOffs(52, 59).addBox(-0.5F, -2.0894F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0894F, -0.1F)),
                PartPose.offsetAndRotation(1.7F, 1.0F, -7.6F, 0.2145F, 0.0F, 0.5124F));
        head.addOrReplaceChild("headRod1", CubeListBuilder.create()
                .texOffs(56, 59).addBox(-0.5F, -2.0894F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0894F, -0.1F)),
                PartPose.offsetAndRotation(-1.7F, 1.0F, -7.6F, 0.2145F, 0.0F, -0.5124F));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(78, 41).addBox(-1.5F, -0.55F, -6.2F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F, -0.15F, 0.2F)),
                PartPose.offset(0.0F, 2.0F, -3.0F));
        jaw.addOrReplaceChild("jawRod0", CubeListBuilder.create()
                .texOffs(60, 59).addBox(-0.5F, -2.1512F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.1512F, 0.0F)),
                PartPose.offsetAndRotation(1.5F, 0.0F, -4.6F, 0.3043F, 0.0F, 0.7484F));
        jaw.addOrReplaceChild("jawRod1", CubeListBuilder.create()
                .texOffs(64, 59).addBox(-0.5F, -2.0774F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0774F, -0.1F)),
                PartPose.offsetAndRotation(2.8F, -1.4F, -5.2F, -0.2174F, 0.0F, 0.1107F));
        jaw.addOrReplaceChild("jawRod2", CubeListBuilder.create()
                .texOffs(104, 59).addBox(-0.5F, -2.1512F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.1512F, 0.0F)),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -4.6F, 0.3043F, 0.0F, -0.7484F));
        jaw.addOrReplaceChild("jawRod3", CubeListBuilder.create()
                .texOffs(108, 59).addBox(-0.5F, -2.0774F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.0774F, -0.1F)),
                PartPose.offsetAndRotation(-2.8F, -1.4F, -5.2F, -0.2174F, 0.0F, -0.1107F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(16, 60).addBox(0.01F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F, 0.22F, -0.14F))
                .texOffs(40, 59).addBox(0.7F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F, 0.2F, -0.1F))
                .texOffs(20, 60).addBox(2.475F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.075F, 0.172F, -0.1F))
                .texOffs(24, 60).addBox(1.2F, -0.5F, -0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.248F, 0.172F, -0.4F)),
                PartPose.offsetAndRotation(2.1F, -3.2F, -0.6F, 0.0F, -0.5F, -1.05F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(32, 60).addBox(-1.01F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F, 0.22F, -0.14F))
                .texOffs(46, 59).addBox(-2.7F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F, 0.2F, -0.1F))
                .texOffs(36, 60).addBox(-3.475F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.075F, 0.172F, -0.1F))
                .texOffs(68, 60).addBox(-2.2F, -0.5F, -0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.248F, 0.172F, -0.4F)),
                PartPose.offsetAndRotation(-2.1F, -3.2F, -0.6F, 0.0F, 0.5F, 1.05F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(28, 60).addBox(-0.52F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.1F, 0.15F)),
                PartPose.offset(3.0F, -1.3F, -3.45F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(72, 60).addBox(-0.48F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.1F, 0.15F)),
                PartPose.offset(-3.0F, -1.3F, -3.45F));
        PartDefinition lArm = animal.addOrReplaceChild("lArm", CubeListBuilder.create()
                .texOffs(0, 41).addBox(-1.5F, -2.4379F, -2.3908F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0295F, -0.231F, 0.0127F))
                .texOffs(40, 54).addBox(-1.0F, -0.1172F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1875F, 0.1034F, 0.21F))
                .texOffs(50, 54).addBox(-1.0F, 1.7586F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.0025F, 0.1034F, -0.2175F)),
                PartPose.offsetAndRotation(2.7F, 15.0127F, -5.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition lForeLeg = lArm.addOrReplaceChild("lForeLeg", CubeListBuilder.create()
                .texOffs(80, 55).addBox(-1.0F, -0.2448F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1925F, 0.1552F, -0.0975F)),
                PartPose.offsetAndRotation(0.0F, 3.531F, 0.0F, -0.16F, 0.0F, 0.0F));
        lForeLeg.addOrReplaceChild("lHoof", CubeListBuilder.create()
                .texOffs(120, 55).addBox(-1.0F, -0.15F, -1.2375F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F, 0.05F, 0.0925F))
                .texOffs(0, 55).addBox(-1.0F, 0.65F, -1.9275F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.045F, -0.15F, -0.1225F)),
                PartPose.offsetAndRotation(0.0F, 2.9793F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition lThigh = animal.addOrReplaceChild("lThigh", CubeListBuilder.create()
                .texOffs(38, 32).addBox(-1.5F, -2.0577F, -2.7815F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.248F, -0.0969F, 0.059F))
                .texOffs(46, 42).addBox(-1.5F, 1.5374F, -2.0475F, 3.0F, 2.0F, 4.0F, new CubeDeformation(-0.2175F, -0.0773F, 0.0425F)),
                PartPose.offsetAndRotation(2.4F, 13.0576F, 6.8F, -0.12F, 0.0F, 0.0F));
        PartDefinition lShin = lThigh.addOrReplaceChild("lShin", CubeListBuilder.create()
                .texOffs(46, 48).addBox(-1.02F, -0.4853F, -1.5475F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0725F, 0.1147F, -0.1225F)),
                PartPose.offsetAndRotation(0.0F, 3.1141F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition lCannon = lShin.addOrReplaceChild("lCannon", CubeListBuilder.create()
                .texOffs(120, 50).addBox(-1.0F, -0.3699F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1925F, 0.2301F, -0.0975F)),
                PartPose.offsetAndRotation(0.0F, 2.7681F, 0.2F, -0.56F, 0.0F, 0.0F));
        lCannon.addOrReplaceChild("lHindHoof", CubeListBuilder.create()
                .texOffs(112, 55).addBox(-1.0F, -0.15F, -1.2375F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F, 0.05F, 0.0925F))
                .texOffs(60, 54).addBox(-1.0F, 0.65F, -1.9275F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.045F, -0.15F, -0.1225F)),
                PartPose.offsetAndRotation(0.0F, 2.9988F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rArm = animal.addOrReplaceChild("rArm", CubeListBuilder.create()
                .texOffs(16, 42).addBox(-1.5F, -2.4379F, -2.3908F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0295F, -0.231F, 0.0127F))
                .texOffs(10, 55).addBox(-1.0F, -0.1172F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.1875F, 0.1034F, 0.21F))
                .texOffs(20, 55).addBox(-1.0F, 1.7586F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.0025F, 0.1034F, -0.2175F)),
                PartPose.offsetAndRotation(-2.7F, 15.0127F, -5.0F, 0.1F, 0.0F, 0.0F));
        PartDefinition rForeLeg = rArm.addOrReplaceChild("rForeLeg", CubeListBuilder.create()
                .texOffs(96, 55).addBox(-1.0F, -0.2448F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1925F, 0.1552F, -0.0975F)),
                PartPose.offsetAndRotation(0.0F, 3.531F, 0.0F, -0.16F, 0.0F, 0.0F));
        rForeLeg.addOrReplaceChild("rHoof", CubeListBuilder.create()
                .texOffs(120, 58).addBox(-1.0F, -0.15F, -1.2375F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F, 0.05F, 0.0925F))
                .texOffs(70, 55).addBox(-1.0F, 0.65F, -1.9275F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.045F, -0.15F, -0.1225F)),
                PartPose.offsetAndRotation(0.0F, 2.9793F, 0.0F, 0.06F, 0.0F, 0.0F));
        PartDefinition rThigh = animal.addOrReplaceChild("rThigh", CubeListBuilder.create()
                .texOffs(108, 40).addBox(-1.5F, -2.0577F, -2.7815F, 3.0F, 4.0F, 6.0F, new CubeDeformation(0.248F, -0.0969F, 0.059F))
                .texOffs(60, 42).addBox(-1.5F, 1.5374F, -2.0475F, 3.0F, 2.0F, 4.0F, new CubeDeformation(-0.2175F, -0.0773F, 0.0425F)),
                PartPose.offsetAndRotation(-2.4F, 13.0576F, 6.8F, -0.12F, 0.0F, 0.0F));
        PartDefinition rShin = rThigh.addOrReplaceChild("rShin", CubeListBuilder.create()
                .texOffs(56, 48).addBox(-0.98F, -0.4853F, -1.5475F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0725F, 0.1147F, -0.1225F)),
                PartPose.offsetAndRotation(0.0F, 3.1141F, 0.2F, 0.62F, 0.0F, 0.0F));
        PartDefinition rCannon = rShin.addOrReplaceChild("rCannon", CubeListBuilder.create()
                .texOffs(88, 55).addBox(-1.0F, -0.3699F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1925F, 0.2301F, -0.0975F)),
                PartPose.offsetAndRotation(0.0F, 2.7681F, 0.2F, -0.56F, 0.0F, 0.0F));
        rCannon.addOrReplaceChild("rHindHoof", CubeListBuilder.create()
                .texOffs(112, 58).addBox(-1.0F, -0.15F, -1.2375F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.05F, 0.05F, 0.0925F))
                .texOffs(30, 55).addBox(-1.0F, 0.65F, -1.9275F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.045F, -0.15F, -0.1225F)),
                PartPose.offsetAndRotation(0.0F, 2.9988F, 0.0F, 0.06F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float charge = 0F;
        float attack = 0F;
        if (entity instanceof EntityBoar boar) {
            charge = boar.getChargeVisuals().getCharge(partial);
            attack = boar.getChargeVisuals().getBlow(partial);
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, 0F, charge, attack, 0F, 0F, entity.isBaby(), AnimMath.seed(entity));
    }
}
