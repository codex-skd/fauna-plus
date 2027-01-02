/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityJellyfish;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

import java.util.ArrayList;
import java.util.List;

public class ModelJellyfish<T extends LivingEntity> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart bell;
    private final ModelPart[] flap = new ModelPart[8];
    private final ModelPart[][] mouth;
    private final ModelPart[][] thr;

    public ModelJellyfish(ModelPart root) {
        super(RenderType::entityTranslucentCull);
        this.root = root;
        this.bell = root.getChild("bell");
        for (int i = 0; i < 8; i++) {
            this.flap[i] = bell.getChild("flap" + i);
        }
        ModelPart inner = bell.getChild("inner");
        List<ModelPart[]> mouths = new ArrayList<>();
        for (int i = 0; ; i++) {
            String start = "mouth" + i + "0";
            if (!inner.hasChild(start)) {
                break;
            }
            List<ModelPart> joints = new ArrayList<>();
            ModelPart part = inner.getChild(start);
            joints.add(part);
            for (int j = 1; ; j++) {
                String next = "mouth" + i + j;
                if (!part.hasChild(next)) {
                    break;
                }
                part = part.getChild(next);
                joints.add(part);
            }
            mouths.add(joints.toArray(new ModelPart[0]));
        }
        this.mouth = mouths.toArray(new ModelPart[0][]);
        List<ModelPart[]> thrs = new ArrayList<>();
        for (int i = 0; ; i++) {
            String start = "thr" + i + "0";
            ModelPart owner = null;
            if (inner.hasChild(start)) {
                owner = inner;
            } else {
                for (ModelPart[] m : mouths) {
                    for (ModelPart part : m) {
                        if (part.hasChild(start)) {
                            owner = part;
                            break;
                        }
                    }
                    if (owner != null) {
                        break;
                    }
                }
            }
            if (owner == null) {
                break;
            }
            List<ModelPart> joints = new ArrayList<>();
            ModelPart part = owner.getChild(start);
            joints.add(part);
            for (int j = 1; ; j++) {
                String next = "thr" + i + j;
                if (!part.hasChild(next)) {
                    break;
                }
                part = part.getChild(next);
                joints.add(part);
            }
            thrs.add(joints.toArray(new ModelPart[0]));
        }
        this.thr = thrs.toArray(new ModelPart[0][]);
    }

    public static LayerDefinition createBarrelLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bell = root.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(92, 46).addBox(-3.0F, -8.74F, -2.0F, 6.0F, 2.0F, 4.0F, new CubeDeformation(-0.2373F, -0.18F, -0.0108F))
                .texOffs(32, 46).addBox(-2.0F, -8.74F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(-0.0108F, -0.22F, -0.2373F))
                .texOffs(52, 46).addBox(-2.5F, -8.74F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(-0.0688F, -0.14F, -0.0688F))
                .texOffs(32, 37).addBox(-4.5F, -7.02F, -3.5F, 9.0F, 2.0F, 7.0F, new CubeDeformation(0.0934F, -0.18F, -0.1927F))
                .texOffs(42, 26).addBox(-3.5F, -7.02F, -4.5F, 7.0F, 2.0F, 9.0F, new CubeDeformation(-0.1927F, -0.22F, 0.0934F))
                .texOffs(0, 37).addBox(-4.0F, -7.02F, -4.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0422F, -0.14F, 0.0422F))
                .texOffs(74, 36).addBox(-5.5F, -5.3F, -4.0F, 11.0F, 2.0F, 8.0F, new CubeDeformation(-0.032F, -0.18F, -0.063F))
                .texOffs(82, 13).addBox(-4.0F, -5.3F, -5.5F, 8.0F, 2.0F, 11.0F, new CubeDeformation(-0.063F, -0.22F, -0.032F))
                .texOffs(0, 14).addBox(-5.0F, -5.3F, -5.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(-0.1881F, -0.14F, -0.1881F))
                .texOffs(74, 26).addBox(-6.0F, -3.58F, -4.0F, 12.0F, 2.0F, 8.0F, new CubeDeformation(-0.1303F, -0.18F, 0.2262F))
                .texOffs(42, 0).addBox(-4.0F, -3.58F, -6.0F, 8.0F, 2.0F, 12.0F, new CubeDeformation(0.2262F, -0.22F, -0.1303F))
                .texOffs(40, 14).addBox(-5.0F, -3.58F, -5.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.1653F, -0.14F, 0.1653F))
                .texOffs(0, 26).addBox(-6.0F, -1.86F, -4.5F, 12.0F, 2.0F, 9.0F, new CubeDeformation(-0.0067F, -0.18F, -0.1848F))
                .texOffs(0, 0).addBox(-4.5F, -1.86F, -6.0F, 9.0F, 2.0F, 12.0F, new CubeDeformation(-0.1848F, -0.22F, -0.0067F))
                .texOffs(82, 0).addBox(-5.5F, -1.86F, -5.5F, 11.0F, 2.0F, 11.0F, new CubeDeformation(-0.2259F, -0.14F, -0.2259F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        bell.addOrReplaceChild("flap0", CubeListBuilder.create()
                .texOffs(76, 63).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(12, 70).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 5.76F, 0.12F, 0.0F, 0.0F));
        bell.addOrReplaceChild("flap1", CubeListBuilder.create()
                .texOffs(88, 63).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(20, 70).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(4.0729F, -0.2F, 4.0729F, 0.12F, 0.7854F, 0.0F));
        bell.addOrReplaceChild("flap2", CubeListBuilder.create()
                .texOffs(0, 64).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(28, 70).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(5.76F, -0.2F, 0.0F, 0.12F, 1.5708F, 0.0F));
        bell.addOrReplaceChild("flap3", CubeListBuilder.create()
                .texOffs(12, 64).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(36, 70).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(4.0729F, -0.2F, -4.0729F, 0.12F, 2.3562F, 0.0F));
        bell.addOrReplaceChild("flap4", CubeListBuilder.create()
                .texOffs(24, 64).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(44, 70).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, -5.76F, 0.12F, 3.1416F, 0.0F));
        bell.addOrReplaceChild("flap5", CubeListBuilder.create()
                .texOffs(36, 64).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(52, 70).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-4.0729F, -0.2F, -4.0729F, 0.12F, 3.927F, 0.0F));
        bell.addOrReplaceChild("flap6", CubeListBuilder.create()
                .texOffs(48, 64).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(60, 70).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-5.76F, -0.2F, 0.0F, 0.12F, 4.7124F, 0.0F));
        bell.addOrReplaceChild("flap7", CubeListBuilder.create()
                .texOffs(100, 64).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(96, 70).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-4.0729F, -0.2F, 4.0729F, 0.12F, 5.4978F, 0.0F));
        PartDefinition inner = bell.addOrReplaceChild("inner", CubeListBuilder.create()
                .texOffs(72, 46).addBox(-2.5F, -0.8F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(-0.1F, 0.2F, -0.1F)),
                PartPose.ZERO);
        PartDefinition mouth00 = inner.addOrReplaceChild("mouth00", CubeListBuilder.create()
                .texOffs(120, 13).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.02F, -0.15F, -0.02F))
                .texOffs(112, 64).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.19F, 0.116F))
                .texOffs(84, 53).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.116F, 0.19F, -0.1F)),
                PartPose.offsetAndRotation(0.8266F, 0.6F, 1.9956F, 0.34F, 0.3927F, 0.0F));
        PartDefinition mouth01 = mouth00.addOrReplaceChild("mouth01", CubeListBuilder.create()
                .texOffs(120, 19).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.127F, -0.15F, 0.127F))
                .texOffs(120, 64).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.11F, 0.19F, 0.2084F))
                .texOffs(32, 54).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2084F, 0.19F, 0.11F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        mouth01.addOrReplaceChild("mouth02", CubeListBuilder.create()
                .texOffs(120, 25).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.216F, -0.15F, -0.216F))
                .texOffs(116, 67).addBox(-1.0F, 0.69F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.12F, 0.19F, -0.0072F))
                .texOffs(64, 59).addBox(-0.5F, 1.09F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0072F, 0.19F, 0.12F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth10 = inner.addOrReplaceChild("mouth10", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.02F, -0.15F, -0.02F))
                .texOffs(76, 66).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.19F, 0.116F))
                .texOffs(40, 54).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.116F, 0.19F, -0.1F)),
                PartPose.offsetAndRotation(1.9956F, 0.6F, 0.8266F, 0.34F, 1.1781F, 0.0F));
        PartDefinition mouth11 = mouth10.addOrReplaceChild("mouth11", CubeListBuilder.create()
                .texOffs(112, 37).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.127F, -0.15F, 0.127F))
                .texOffs(84, 66).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.11F, 0.19F, 0.2084F))
                .texOffs(108, 55).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2084F, 0.19F, 0.11F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        mouth11.addOrReplaceChild("mouth12", CubeListBuilder.create()
                .texOffs(120, 37).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.216F, -0.15F, -0.216F))
                .texOffs(122, 67).addBox(-1.0F, 0.69F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.12F, 0.19F, -0.0072F))
                .texOffs(70, 59).addBox(-0.5F, 1.09F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0072F, 0.19F, 0.12F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth20 = inner.addOrReplaceChild("mouth20", CubeListBuilder.create()
                .texOffs(112, 43).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.02F, -0.15F, -0.02F))
                .texOffs(92, 66).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.19F, 0.116F))
                .texOffs(116, 55).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.116F, 0.19F, -0.1F)),
                PartPose.offsetAndRotation(1.9956F, 0.6F, -0.8266F, 0.34F, 1.9635F, 0.0F));
        PartDefinition mouth21 = mouth20.addOrReplaceChild("mouth21", CubeListBuilder.create()
                .texOffs(120, 43).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.127F, -0.15F, 0.127F))
                .texOffs(0, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.11F, 0.19F, 0.2084F))
                .texOffs(84, 58).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2084F, 0.19F, 0.11F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        mouth21.addOrReplaceChild("mouth22", CubeListBuilder.create()
                .texOffs(0, 47).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.216F, -0.15F, -0.216F))
                .texOffs(72, 69).addBox(-1.0F, 0.69F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.12F, 0.19F, -0.0072F))
                .texOffs(76, 59).addBox(-0.5F, 1.09F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0072F, 0.19F, 0.12F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth30 = inner.addOrReplaceChild("mouth30", CubeListBuilder.create()
                .texOffs(8, 47).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.02F, -0.15F, -0.02F))
                .texOffs(8, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.19F, 0.116F))
                .texOffs(92, 58).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.116F, 0.19F, -0.1F)),
                PartPose.offsetAndRotation(0.8266F, 0.6F, -1.9956F, 0.34F, 2.7489F, 0.0F));
        PartDefinition mouth31 = mouth30.addOrReplaceChild("mouth31", CubeListBuilder.create()
                .texOffs(16, 47).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.127F, -0.15F, 0.127F))
                .texOffs(16, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.11F, 0.19F, 0.2084F))
                .texOffs(100, 58).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2084F, 0.19F, 0.11F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        mouth31.addOrReplaceChild("mouth32", CubeListBuilder.create()
                .texOffs(24, 47).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.216F, -0.15F, -0.216F))
                .texOffs(78, 69).addBox(-1.0F, 0.69F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.12F, 0.19F, -0.0072F))
                .texOffs(108, 60).addBox(-0.5F, 1.09F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0072F, 0.19F, 0.12F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth40 = inner.addOrReplaceChild("mouth40", CubeListBuilder.create()
                .texOffs(112, 49).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.02F, -0.15F, -0.02F))
                .texOffs(24, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.19F, 0.116F))
                .texOffs(0, 59).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.116F, 0.19F, -0.1F)),
                PartPose.offsetAndRotation(-0.8266F, 0.6F, -1.9956F, 0.34F, 3.5343F, 0.0F));
        PartDefinition mouth41 = mouth40.addOrReplaceChild("mouth41", CubeListBuilder.create()
                .texOffs(120, 49).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.127F, -0.15F, 0.127F))
                .texOffs(32, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.11F, 0.19F, 0.2084F))
                .texOffs(8, 59).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2084F, 0.19F, 0.11F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        mouth41.addOrReplaceChild("mouth42", CubeListBuilder.create()
                .texOffs(92, 52).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.216F, -0.15F, -0.216F))
                .texOffs(84, 69).addBox(-1.0F, 0.69F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.12F, 0.19F, -0.0072F))
                .texOffs(114, 60).addBox(-0.5F, 1.09F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0072F, 0.19F, 0.12F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth50 = inner.addOrReplaceChild("mouth50", CubeListBuilder.create()
                .texOffs(100, 52).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.02F, -0.15F, -0.02F))
                .texOffs(40, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.19F, 0.116F))
                .texOffs(16, 59).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.116F, 0.19F, -0.1F)),
                PartPose.offsetAndRotation(-1.9956F, 0.6F, -0.8266F, 0.34F, 4.3197F, 0.0F));
        PartDefinition mouth51 = mouth50.addOrReplaceChild("mouth51", CubeListBuilder.create()
                .texOffs(0, 53).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.127F, -0.15F, 0.127F))
                .texOffs(48, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.11F, 0.19F, 0.2084F))
                .texOffs(24, 59).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2084F, 0.19F, 0.11F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        mouth51.addOrReplaceChild("mouth52", CubeListBuilder.create()
                .texOffs(8, 53).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.216F, -0.15F, -0.216F))
                .texOffs(90, 69).addBox(-1.0F, 0.69F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.12F, 0.19F, -0.0072F))
                .texOffs(120, 60).addBox(-0.5F, 1.09F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0072F, 0.19F, 0.12F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth60 = inner.addOrReplaceChild("mouth60", CubeListBuilder.create()
                .texOffs(16, 53).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.02F, -0.15F, -0.02F))
                .texOffs(56, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.19F, 0.116F))
                .texOffs(32, 59).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.116F, 0.19F, -0.1F)),
                PartPose.offsetAndRotation(-1.9956F, 0.6F, 0.8266F, 0.34F, 5.1051F, 0.0F));
        PartDefinition mouth61 = mouth60.addOrReplaceChild("mouth61", CubeListBuilder.create()
                .texOffs(24, 53).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.127F, -0.15F, 0.127F))
                .texOffs(64, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.11F, 0.19F, 0.2084F))
                .texOffs(40, 59).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2084F, 0.19F, 0.11F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        mouth61.addOrReplaceChild("mouth62", CubeListBuilder.create()
                .texOffs(52, 53).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.216F, -0.15F, -0.216F))
                .texOffs(0, 70).addBox(-1.0F, 0.69F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.12F, 0.19F, -0.0072F))
                .texOffs(64, 63).addBox(-0.5F, 1.09F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0072F, 0.19F, 0.12F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth70 = inner.addOrReplaceChild("mouth70", CubeListBuilder.create()
                .texOffs(60, 53).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.02F, -0.15F, -0.02F))
                .texOffs(100, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, 0.19F, 0.116F))
                .texOffs(48, 59).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.116F, 0.19F, -0.1F)),
                PartPose.offsetAndRotation(-0.8266F, 0.6F, 1.9956F, 0.34F, 5.8905F, 0.0F));
        PartDefinition mouth71 = mouth70.addOrReplaceChild("mouth71", CubeListBuilder.create()
                .texOffs(68, 53).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.127F, -0.15F, 0.127F))
                .texOffs(108, 67).addBox(-1.5F, 0.69F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.11F, 0.19F, 0.2084F))
                .texOffs(56, 59).addBox(-0.5F, 1.09F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.2084F, 0.19F, 0.11F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        mouth71.addOrReplaceChild("mouth72", CubeListBuilder.create()
                .texOffs(76, 53).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.216F, -0.15F, -0.216F))
                .texOffs(6, 70).addBox(-1.0F, 0.69F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.12F, 0.19F, -0.0072F))
                .texOffs(70, 63).addBox(-0.5F, 1.09F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0072F, 0.19F, 0.12F)),
                PartPose.offsetAndRotation(0.0F, 3.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition createCrownLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bell = root.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(72, 32).addBox(-4.0F, -3.8333F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(-0.0953F, 0.1267F, -0.1886F))
                .texOffs(86, 23).addBox(-3.0F, -3.8333F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(-0.1886F, 0.0867F, -0.0953F))
                .texOffs(44, 26).addBox(-3.5F, -3.8333F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(-0.0638F, 0.1667F, -0.0638F))
                .texOffs(86, 13).addBox(-6.0F, -2.5F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0148F, 0.1267F, -0.1693F))
                .texOffs(44, 13).addBox(-4.5F, -2.5F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(-0.1693F, 0.0867F, 0.0148F))
                .texOffs(0, 14).addBox(-5.5F, -2.5F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(-0.2069F, 0.1667F, -0.2069F))
                .texOffs(0, 26).addBox(-6.5F, -1.1667F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0709F, 0.1267F, 0.231F))
                .texOffs(0, 0).addBox(-4.5F, -1.1667F, -6.5F, 9.0F, 1.0F, 13.0F, new CubeDeformation(0.231F, 0.0867F, 0.0709F))
                .texOffs(44, 0).addBox(-6.0F, -1.1667F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(-0.2176F, 0.1667F, -0.2176F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        bell.addOrReplaceChild("flap0", CubeListBuilder.create()
                .texOffs(104, 48).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.2338F, 0.0F, -0.1F))
                .texOffs(16, 53).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1403F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 6.336F, 0.12F, 0.0F, 0.0F));
        bell.addOrReplaceChild("flap1", CubeListBuilder.create()
                .texOffs(116, 48).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.2338F, 0.0F, -0.1F))
                .texOffs(24, 53).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1403F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(4.4802F, -0.2F, 4.4802F, 0.12F, 0.7854F, 0.0F));
        bell.addOrReplaceChild("flap2", CubeListBuilder.create()
                .texOffs(36, 49).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.2338F, 0.0F, -0.1F))
                .texOffs(104, 54).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1403F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(6.336F, -0.2F, 0.0F, 0.12F, 1.5708F, 0.0F));
        bell.addOrReplaceChild("flap3", CubeListBuilder.create()
                .texOffs(48, 49).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.2338F, 0.0F, -0.1F))
                .texOffs(112, 54).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1403F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(4.4802F, -0.2F, -4.4802F, 0.12F, 2.3562F, 0.0F));
        bell.addOrReplaceChild("flap4", CubeListBuilder.create()
                .texOffs(60, 49).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.2338F, 0.0F, -0.1F))
                .texOffs(120, 54).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1403F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, -6.336F, 0.12F, 3.1416F, 0.0F));
        bell.addOrReplaceChild("flap5", CubeListBuilder.create()
                .texOffs(72, 49).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.2338F, 0.0F, -0.1F))
                .texOffs(16, 55).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1403F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-4.4802F, -0.2F, -4.4802F, 0.12F, 3.927F, 0.0F));
        bell.addOrReplaceChild("flap6", CubeListBuilder.create()
                .texOffs(84, 49).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.2338F, 0.0F, -0.1F))
                .texOffs(24, 55).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1403F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-6.336F, -0.2F, 0.0F, 0.12F, 4.7124F, 0.0F));
        bell.addOrReplaceChild("flap7", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.2338F, 0.0F, -0.1F))
                .texOffs(32, 55).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.1403F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-4.4802F, -0.2F, 4.4802F, 0.12F, 5.4978F, 0.0F));
        PartDefinition inner = bell.addOrReplaceChild("inner", CubeListBuilder.create()
                .texOffs(100, 32).addBox(-2.5F, -0.8F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.14F, 0.2F, 0.14F)),
                PartPose.ZERO);
        PartDefinition mouth00 = inner.addOrReplaceChild("mouth00", CubeListBuilder.create()
                .texOffs(120, 23).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.23F, -0.05F, -0.23F))
                .texOffs(44, 52).addBox(-1.0F, 0.41F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.09F, -0.016F))
                .texOffs(104, 44).addBox(-0.5F, 0.81F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.09F, 0.1F)),
                PartPose.offsetAndRotation(0.9093F, 0.6F, 2.1951F, 0.34F, 0.3927F, 0.0F));
        PartDefinition mouth01 = mouth00.addOrReplaceChild("mouth01", CubeListBuilder.create()
                .texOffs(120, 28).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1145F, -0.05F, -0.1145F))
                .texOffs(96, 49).addBox(-1.5F, 0.41F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.235F, -0.09F, 0.0566F))
                .texOffs(120, 33).addBox(-0.5F, 0.81F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0566F, -0.09F, -0.235F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr00 = mouth01.addOrReplaceChild("thr00", CubeListBuilder.create()
                .texOffs(16, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition thr01 = thr00.addOrReplaceChild("thr01", CubeListBuilder.create()
                .texOffs(20, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2875F, -0.2F, -0.2875F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        thr01.addOrReplaceChild("thr02", CubeListBuilder.create()
                .texOffs(24, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth10 = inner.addOrReplaceChild("mouth10", CubeListBuilder.create()
                .texOffs(44, 34).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.23F, -0.05F, -0.23F))
                .texOffs(50, 52).addBox(-1.0F, 0.41F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.09F, -0.016F))
                .texOffs(110, 44).addBox(-0.5F, 0.81F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.09F, 0.1F)),
                PartPose.offsetAndRotation(2.1951F, 0.6F, 0.9093F, 0.34F, 1.1781F, 0.0F));
        PartDefinition mouth11 = mouth10.addOrReplaceChild("mouth11", CubeListBuilder.create()
                .texOffs(52, 34).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1145F, -0.05F, -0.1145F))
                .texOffs(12, 50).addBox(-1.5F, 0.41F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.235F, -0.09F, 0.0566F))
                .texOffs(60, 34).addBox(-0.5F, 0.81F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0566F, -0.09F, -0.235F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr10 = mouth11.addOrReplaceChild("thr10", CubeListBuilder.create()
                .texOffs(28, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition thr11 = thr10.addOrReplaceChild("thr11", CubeListBuilder.create()
                .texOffs(32, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2875F, -0.2F, -0.2875F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        thr11.addOrReplaceChild("thr12", CubeListBuilder.create()
                .texOffs(36, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth20 = inner.addOrReplaceChild("mouth20", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.23F, -0.05F, -0.23F))
                .texOffs(56, 52).addBox(-1.0F, 0.41F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.09F, -0.016F))
                .texOffs(0, 46).addBox(-0.5F, 0.81F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.09F, 0.1F)),
                PartPose.offsetAndRotation(2.1951F, 0.6F, -0.9093F, 0.34F, 1.9635F, 0.0F));
        PartDefinition mouth21 = mouth20.addOrReplaceChild("mouth21", CubeListBuilder.create()
                .texOffs(8, 36).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1145F, -0.05F, -0.1145F))
                .texOffs(20, 50).addBox(-1.5F, 0.41F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.235F, -0.09F, 0.0566F))
                .texOffs(16, 36).addBox(-0.5F, 0.81F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0566F, -0.09F, -0.235F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr20 = mouth21.addOrReplaceChild("thr20", CubeListBuilder.create()
                .texOffs(120, 43).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition thr21 = thr20.addOrReplaceChild("thr21", CubeListBuilder.create()
                .texOffs(124, 43).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2875F, -0.2F, -0.2875F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        thr21.addOrReplaceChild("thr22", CubeListBuilder.create()
                .texOffs(40, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth30 = inner.addOrReplaceChild("mouth30", CubeListBuilder.create()
                .texOffs(24, 36).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.23F, -0.05F, -0.23F))
                .texOffs(62, 52).addBox(-1.0F, 0.41F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.09F, -0.016F))
                .texOffs(6, 46).addBox(-0.5F, 0.81F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.09F, 0.1F)),
                PartPose.offsetAndRotation(0.9093F, 0.6F, -2.1951F, 0.34F, 2.7489F, 0.0F));
        PartDefinition mouth31 = mouth30.addOrReplaceChild("mouth31", CubeListBuilder.create()
                .texOffs(32, 36).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1145F, -0.05F, -0.1145F))
                .texOffs(28, 50).addBox(-1.5F, 0.41F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.235F, -0.09F, 0.0566F))
                .texOffs(120, 38).addBox(-0.5F, 0.81F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0566F, -0.09F, -0.235F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr30 = mouth31.addOrReplaceChild("thr30", CubeListBuilder.create()
                .texOffs(44, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition thr31 = thr30.addOrReplaceChild("thr31", CubeListBuilder.create()
                .texOffs(48, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2875F, -0.2F, -0.2875F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        thr31.addOrReplaceChild("thr32", CubeListBuilder.create()
                .texOffs(52, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth40 = inner.addOrReplaceChild("mouth40", CubeListBuilder.create()
                .texOffs(40, 39).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.23F, -0.05F, -0.23F))
                .texOffs(68, 52).addBox(-1.0F, 0.41F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.09F, -0.016F))
                .texOffs(12, 46).addBox(-0.5F, 0.81F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.09F, 0.1F)),
                PartPose.offsetAndRotation(-0.9093F, 0.6F, -2.1951F, 0.34F, 3.5343F, 0.0F));
        PartDefinition mouth41 = mouth40.addOrReplaceChild("mouth41", CubeListBuilder.create()
                .texOffs(48, 39).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1145F, -0.05F, -0.1145F))
                .texOffs(104, 51).addBox(-1.5F, 0.41F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.235F, -0.09F, 0.0566F))
                .texOffs(56, 39).addBox(-0.5F, 0.81F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0566F, -0.09F, -0.235F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr40 = mouth41.addOrReplaceChild("thr40", CubeListBuilder.create()
                .texOffs(56, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition thr41 = thr40.addOrReplaceChild("thr41", CubeListBuilder.create()
                .texOffs(60, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2875F, -0.2F, -0.2875F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        thr41.addOrReplaceChild("thr42", CubeListBuilder.create()
                .texOffs(64, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth50 = inner.addOrReplaceChild("mouth50", CubeListBuilder.create()
                .texOffs(64, 39).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.23F, -0.05F, -0.23F))
                .texOffs(74, 52).addBox(-1.0F, 0.41F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.09F, -0.016F))
                .texOffs(18, 46).addBox(-0.5F, 0.81F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.09F, 0.1F)),
                PartPose.offsetAndRotation(-2.1951F, 0.6F, -0.9093F, 0.34F, 4.3197F, 0.0F));
        PartDefinition mouth51 = mouth50.addOrReplaceChild("mouth51", CubeListBuilder.create()
                .texOffs(72, 39).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1145F, -0.05F, -0.1145F))
                .texOffs(112, 51).addBox(-1.5F, 0.41F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.235F, -0.09F, 0.0566F))
                .texOffs(80, 39).addBox(-0.5F, 0.81F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0566F, -0.09F, -0.235F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr50 = mouth51.addOrReplaceChild("thr50", CubeListBuilder.create()
                .texOffs(68, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition thr51 = thr50.addOrReplaceChild("thr51", CubeListBuilder.create()
                .texOffs(72, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2875F, -0.2F, -0.2875F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        thr51.addOrReplaceChild("thr52", CubeListBuilder.create()
                .texOffs(76, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth60 = inner.addOrReplaceChild("mouth60", CubeListBuilder.create()
                .texOffs(88, 39).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.23F, -0.05F, -0.23F))
                .texOffs(80, 52).addBox(-1.0F, 0.41F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.09F, -0.016F))
                .texOffs(24, 46).addBox(-0.5F, 0.81F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.09F, 0.1F)),
                PartPose.offsetAndRotation(-2.1951F, 0.6F, 0.9093F, 0.34F, 5.1051F, 0.0F));
        PartDefinition mouth61 = mouth60.addOrReplaceChild("mouth61", CubeListBuilder.create()
                .texOffs(96, 39).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1145F, -0.05F, -0.1145F))
                .texOffs(120, 51).addBox(-1.5F, 0.41F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.235F, -0.09F, 0.0566F))
                .texOffs(104, 39).addBox(-0.5F, 0.81F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0566F, -0.09F, -0.235F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr60 = mouth61.addOrReplaceChild("thr60", CubeListBuilder.create()
                .texOffs(80, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition thr61 = thr60.addOrReplaceChild("thr61", CubeListBuilder.create()
                .texOffs(84, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2875F, -0.2F, -0.2875F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        thr61.addOrReplaceChild("thr62", CubeListBuilder.create()
                .texOffs(88, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth70 = inner.addOrReplaceChild("mouth70", CubeListBuilder.create()
                .texOffs(112, 39).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.23F, -0.05F, -0.23F))
                .texOffs(86, 52).addBox(-1.0F, 0.41F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.1F, -0.09F, -0.016F))
                .texOffs(30, 46).addBox(-0.5F, 0.81F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.016F, -0.09F, 0.1F)),
                PartPose.offsetAndRotation(-0.9093F, 0.6F, 2.1951F, 0.34F, 5.8905F, 0.0F));
        PartDefinition mouth71 = mouth70.addOrReplaceChild("mouth71", CubeListBuilder.create()
                .texOffs(0, 41).addBox(-1.0F, -0.05F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1145F, -0.05F, -0.1145F))
                .texOffs(36, 52).addBox(-1.5F, 0.41F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.235F, -0.09F, 0.0566F))
                .texOffs(8, 41).addBox(-0.5F, 0.81F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0566F, -0.09F, -0.235F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr70 = mouth71.addOrReplaceChild("thr70", CubeListBuilder.create()
                .texOffs(92, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        PartDefinition thr71 = thr70.addOrReplaceChild("thr71", CubeListBuilder.create()
                .texOffs(96, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2875F, -0.2F, -0.2875F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        thr71.addOrReplaceChild("thr72", CubeListBuilder.create()
                .texOffs(100, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        bell.addOrReplaceChild("wart0", CubeListBuilder.create()
                .texOffs(92, 52).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -3.6F, 2.2F, -0.3F, 0.0F, 0.0F));
        bell.addOrReplaceChild("wart1", CubeListBuilder.create()
                .texOffs(96, 52).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(1.9053F, -3.6F, 1.1F, -0.3F, 1.0472F, 0.0F));
        bell.addOrReplaceChild("wart2", CubeListBuilder.create()
                .texOffs(100, 52).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(1.9053F, -3.6F, -1.1F, -0.3F, 2.0944F, 0.0F));
        bell.addOrReplaceChild("wart3", CubeListBuilder.create()
                .texOffs(0, 53).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -3.6F, -2.2F, -0.3F, 3.1416F, 0.0F));
        bell.addOrReplaceChild("wart4", CubeListBuilder.create()
                .texOffs(4, 53).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(-1.9053F, -3.6F, -1.1F, -0.3F, 4.1888F, 0.0F));
        bell.addOrReplaceChild("wart5", CubeListBuilder.create()
                .texOffs(8, 53).addBox(-0.5F, -1.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(-1.9053F, -3.6F, 1.1F, -0.3F, 5.236F, 0.0F));
        bell.addOrReplaceChild("wart6", CubeListBuilder.create()
                .texOffs(12, 53).addBox(-0.5F, -2.4F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 6.2832F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createJapaneseSeaNettleLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bell = root.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(108, 15).addBox(-3.0F, -6.25F, -2.0F, 6.0F, 2.0F, 4.0F, new CubeDeformation(-0.2199F, -0.29F, 0.0017F))
                .texOffs(108, 0).addBox(-2.0F, -6.25F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0017F, -0.33F, -0.2199F))
                .texOffs(108, 8).addBox(-2.5F, -6.25F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(-0.0535F, -0.25F, -0.0535F))
                .texOffs(34, 23).addBox(-4.5F, -4.75F, -3.0F, 9.0F, 2.0F, 6.0F, new CubeDeformation(-0.0047F, -0.29F, 0.2366F))
                .texOffs(38, 12).addBox(-3.0F, -4.75F, -4.5F, 6.0F, 2.0F, 9.0F, new CubeDeformation(0.2366F, -0.33F, -0.0047F))
                .texOffs(68, 22).addBox(-4.0F, -4.75F, -4.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(-0.0441F, -0.25F, -0.0441F))
                .texOffs(0, 23).addBox(-5.0F, -3.25F, -3.5F, 10.0F, 2.0F, 7.0F, new CubeDeformation(0.1842F, -0.29F, 0.2326F))
                .texOffs(38, 0).addBox(-3.5F, -3.25F, -5.0F, 7.0F, 2.0F, 10.0F, new CubeDeformation(0.2326F, -0.33F, 0.1842F))
                .texOffs(72, 0).addBox(-4.5F, -3.25F, -4.5F, 9.0F, 2.0F, 9.0F, new CubeDeformation(0.0621F, -0.25F, 0.0621F))
                .texOffs(0, 13).addBox(-5.5F, -1.75F, -4.0F, 11.0F, 2.0F, 8.0F, new CubeDeformation(-0.1109F, -0.29F, -0.1199F))
                .texOffs(0, 0).addBox(-4.0F, -1.75F, -5.5F, 8.0F, 2.0F, 11.0F, new CubeDeformation(-0.1199F, -0.33F, -0.1109F))
                .texOffs(72, 11).addBox(-4.5F, -1.75F, -4.5F, 9.0F, 2.0F, 9.0F, new CubeDeformation(0.2424F, -0.25F, 0.2424F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        bell.addOrReplaceChild("flap0", CubeListBuilder.create()
                .texOffs(78, 53).addBox(-2.0F, 0.0F, -0.6F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.2368F, 0.0F, -0.1F))
                .texOffs(0, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1579F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 5.184F, 0.12F, 0.0F, 0.0F));
        bell.addOrReplaceChild("flap1", CubeListBuilder.create()
                .texOffs(0, 54).addBox(-2.0F, 0.0F, -0.6F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.2368F, 0.0F, -0.1F))
                .texOffs(8, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1579F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(3.6656F, -0.2F, 3.6656F, 0.12F, 0.7854F, 0.0F));
        bell.addOrReplaceChild("flap2", CubeListBuilder.create()
                .texOffs(10, 54).addBox(-2.0F, 0.0F, -0.6F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.2368F, 0.0F, -0.1F))
                .texOffs(16, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1579F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(5.184F, -0.2F, 0.0F, 0.12F, 1.5708F, 0.0F));
        bell.addOrReplaceChild("flap3", CubeListBuilder.create()
                .texOffs(20, 54).addBox(-2.0F, 0.0F, -0.6F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.2368F, 0.0F, -0.1F))
                .texOffs(24, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1579F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(3.6656F, -0.2F, -3.6656F, 0.12F, 2.3562F, 0.0F));
        bell.addOrReplaceChild("flap4", CubeListBuilder.create()
                .texOffs(104, 54).addBox(-2.0F, 0.0F, -0.6F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.2368F, 0.0F, -0.1F))
                .texOffs(32, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1579F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, -5.184F, 0.12F, 3.1416F, 0.0F));
        bell.addOrReplaceChild("flap5", CubeListBuilder.create()
                .texOffs(114, 54).addBox(-2.0F, 0.0F, -0.6F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.2368F, 0.0F, -0.1F))
                .texOffs(40, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1579F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-3.6656F, -0.2F, -3.6656F, 0.12F, 3.927F, 0.0F));
        bell.addOrReplaceChild("flap6", CubeListBuilder.create()
                .texOffs(88, 55).addBox(-2.0F, 0.0F, -0.6F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.2368F, 0.0F, -0.1F))
                .texOffs(48, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1579F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-5.184F, -0.2F, 0.0F, 0.12F, 4.7124F, 0.0F));
        bell.addOrReplaceChild("flap7", CubeListBuilder.create()
                .texOffs(78, 56).addBox(-2.0F, 0.0F, -0.6F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.2368F, 0.0F, -0.1F))
                .texOffs(56, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1579F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-3.6656F, -0.2F, 3.6656F, 0.12F, 5.4978F, 0.0F));
        PartDefinition inner = bell.addOrReplaceChild("inner", CubeListBuilder.create(),
                PartPose.ZERO);
        PartDefinition mouth00 = inner.addOrReplaceChild("mouth00", CubeListBuilder.create()
                .texOffs(30, 49).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.25F))
                .texOffs(108, 21).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(0.9192F, -0.8F, 0.9192F, 0.1F, 0.7854F, 0.0F));
        PartDefinition mouth01 = mouth00.addOrReplaceChild("mouth01", CubeListBuilder.create()
                .texOffs(62, 49).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.24F, 0.1F, -0.25F))
                .texOffs(12, 44).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.24F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth02 = mouth01.addOrReplaceChild("mouth02", CubeListBuilder.create()
                .texOffs(68, 49).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.08F, 0.1F, -0.25F))
                .texOffs(18, 44).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth03 = mouth02.addOrReplaceChild("mouth03", CubeListBuilder.create()
                .texOffs(74, 49).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.08F, 0.1F, -0.25F))
                .texOffs(24, 44).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.08F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth04 = mouth03.addOrReplaceChild("mouth04", CubeListBuilder.create()
                .texOffs(80, 49).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.24F, 0.1F, -0.25F))
                .texOffs(64, 44).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.24F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        mouth04.addOrReplaceChild("mouth05", CubeListBuilder.create()
                .texOffs(124, 45).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.25F))
                .texOffs(124, 49).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth10 = inner.addOrReplaceChild("mouth10", CubeListBuilder.create()
                .texOffs(38, 49).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.25F))
                .texOffs(116, 21).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(0.9192F, -0.8F, -0.9192F, 0.1F, 2.3562F, 0.0F));
        PartDefinition mouth11 = mouth10.addOrReplaceChild("mouth11", CubeListBuilder.create()
                .texOffs(86, 49).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.24F, 0.1F, -0.25F))
                .texOffs(70, 44).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.24F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth12 = mouth11.addOrReplaceChild("mouth12", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.08F, 0.1F, -0.25F))
                .texOffs(76, 44).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth13 = mouth12.addOrReplaceChild("mouth13", CubeListBuilder.create()
                .texOffs(6, 50).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.08F, 0.1F, -0.25F))
                .texOffs(82, 44).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.08F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth14 = mouth13.addOrReplaceChild("mouth14", CubeListBuilder.create()
                .texOffs(106, 50).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.24F, 0.1F, -0.25F))
                .texOffs(88, 44).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.24F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        mouth14.addOrReplaceChild("mouth15", CubeListBuilder.create()
                .texOffs(54, 53).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.25F))
                .texOffs(58, 53).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth20 = inner.addOrReplaceChild("mouth20", CubeListBuilder.create()
                .texOffs(46, 49).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.25F))
                .texOffs(100, 22).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.29F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(-0.9192F, -0.8F, -0.9192F, 0.1F, 3.927F, 0.0F));
        PartDefinition mouth21 = mouth20.addOrReplaceChild("mouth21", CubeListBuilder.create()
                .texOffs(112, 50).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.24F, 0.1F, -0.25F))
                .texOffs(106, 45).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.24F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth22 = mouth21.addOrReplaceChild("mouth22", CubeListBuilder.create()
                .texOffs(118, 50).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.08F, 0.1F, -0.25F))
                .texOffs(112, 45).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth23 = mouth22.addOrReplaceChild("mouth23", CubeListBuilder.create()
                .texOffs(92, 51).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.08F, 0.1F, -0.25F))
                .texOffs(118, 45).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.08F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth24 = mouth23.addOrReplaceChild("mouth24", CubeListBuilder.create()
                .texOffs(98, 51).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.24F, 0.1F, -0.25F))
                .texOffs(94, 46).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.24F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        mouth24.addOrReplaceChild("mouth25", CubeListBuilder.create()
                .texOffs(62, 53).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.25F))
                .texOffs(66, 53).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth30 = inner.addOrReplaceChild("mouth30", CubeListBuilder.create()
                .texOffs(54, 49).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F, 0.1F, -0.25F))
                .texOffs(108, 27).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.29F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(-0.9192F, -0.8F, 0.9192F, 0.1F, 5.4978F, 0.0F));
        PartDefinition mouth31 = mouth30.addOrReplaceChild("mouth31", CubeListBuilder.create()
                .texOffs(30, 53).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.24F, 0.1F, -0.25F))
                .texOffs(100, 46).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.24F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth32 = mouth31.addOrReplaceChild("mouth32", CubeListBuilder.create()
                .texOffs(36, 53).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.08F, 0.1F, -0.25F))
                .texOffs(12, 49).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.08F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth33 = mouth32.addOrReplaceChild("mouth33", CubeListBuilder.create()
                .texOffs(42, 53).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.08F, 0.1F, -0.25F))
                .texOffs(18, 49).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.08F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth34 = mouth33.addOrReplaceChild("mouth34", CubeListBuilder.create()
                .texOffs(48, 53).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.24F, 0.1F, -0.25F))
                .texOffs(24, 49).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.24F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        mouth34.addOrReplaceChild("mouth35", CubeListBuilder.create()
                .texOffs(70, 53).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.1F, 0.1F, -0.25F))
                .texOffs(74, 53).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition thr00 = inner.addOrReplaceChild("thr00", CubeListBuilder.create()
                .texOffs(124, 21).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(0.9481F, 1.0F, 4.7666F, 0.06F, 0.1963F, 0.0F));
        PartDefinition thr01 = thr00.addOrReplaceChild("thr01", CubeListBuilder.create()
                .texOffs(64, 23).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr02 = thr01.addOrReplaceChild("thr02", CubeListBuilder.create()
                .texOffs(116, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr03 = thr02.addOrReplaceChild("thr03", CubeListBuilder.create()
                .texOffs(120, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr03.addOrReplaceChild("thr04", CubeListBuilder.create()
                .texOffs(124, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr10 = inner.addOrReplaceChild("thr10", CubeListBuilder.create()
                .texOffs(124, 33).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(2.7001F, 1.0F, 4.0409F, 0.06F, 0.589F, 0.0F));
        PartDefinition thr11 = thr10.addOrReplaceChild("thr11", CubeListBuilder.create()
                .texOffs(100, 34).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr12 = thr11.addOrReplaceChild("thr12", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr13 = thr12.addOrReplaceChild("thr13", CubeListBuilder.create()
                .texOffs(62, 35).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr13.addOrReplaceChild("thr14", CubeListBuilder.create()
                .texOffs(32, 37).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr20 = inner.addOrReplaceChild("thr20", CubeListBuilder.create()
                .texOffs(36, 37).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(4.0409F, 1.0F, 2.7001F, 0.06F, 0.9817F, 0.0F));
        PartDefinition thr21 = thr20.addOrReplaceChild("thr21", CubeListBuilder.create()
                .texOffs(40, 37).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr22 = thr21.addOrReplaceChild("thr22", CubeListBuilder.create()
                .texOffs(44, 37).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr23 = thr22.addOrReplaceChild("thr23", CubeListBuilder.create()
                .texOffs(48, 37).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr23.addOrReplaceChild("thr24", CubeListBuilder.create()
                .texOffs(52, 37).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr30 = inner.addOrReplaceChild("thr30", CubeListBuilder.create()
                .texOffs(56, 37).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(4.7666F, 1.0F, 0.9481F, 0.06F, 1.3744F, 0.0F));
        PartDefinition thr31 = thr30.addOrReplaceChild("thr31", CubeListBuilder.create()
                .texOffs(0, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr32 = thr31.addOrReplaceChild("thr32", CubeListBuilder.create()
                .texOffs(4, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr33 = thr32.addOrReplaceChild("thr33", CubeListBuilder.create()
                .texOffs(8, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr33.addOrReplaceChild("thr34", CubeListBuilder.create()
                .texOffs(12, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr40 = inner.addOrReplaceChild("thr40", CubeListBuilder.create()
                .texOffs(16, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(4.7666F, 1.0F, -0.9481F, 0.06F, 1.7671F, 0.0F));
        PartDefinition thr41 = thr40.addOrReplaceChild("thr41", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr42 = thr41.addOrReplaceChild("thr42", CubeListBuilder.create()
                .texOffs(24, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr43 = thr42.addOrReplaceChild("thr43", CubeListBuilder.create()
                .texOffs(28, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr43.addOrReplaceChild("thr44", CubeListBuilder.create()
                .texOffs(66, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr50 = inner.addOrReplaceChild("thr50", CubeListBuilder.create()
                .texOffs(70, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(4.0409F, 1.0F, -2.7001F, 0.06F, 2.1598F, 0.0F));
        PartDefinition thr51 = thr50.addOrReplaceChild("thr51", CubeListBuilder.create()
                .texOffs(74, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr52 = thr51.addOrReplaceChild("thr52", CubeListBuilder.create()
                .texOffs(78, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr53 = thr52.addOrReplaceChild("thr53", CubeListBuilder.create()
                .texOffs(82, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr53.addOrReplaceChild("thr54", CubeListBuilder.create()
                .texOffs(86, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr60 = inner.addOrReplaceChild("thr60", CubeListBuilder.create()
                .texOffs(90, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(2.7001F, 1.0F, -4.0409F, 0.06F, 2.5525F, 0.0F));
        PartDefinition thr61 = thr60.addOrReplaceChild("thr61", CubeListBuilder.create()
                .texOffs(94, 38).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr62 = thr61.addOrReplaceChild("thr62", CubeListBuilder.create()
                .texOffs(108, 39).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr63 = thr62.addOrReplaceChild("thr63", CubeListBuilder.create()
                .texOffs(112, 39).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr63.addOrReplaceChild("thr64", CubeListBuilder.create()
                .texOffs(116, 39).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr70 = inner.addOrReplaceChild("thr70", CubeListBuilder.create()
                .texOffs(120, 39).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(0.9481F, 1.0F, -4.7666F, 0.06F, 2.9452F, 0.0F));
        PartDefinition thr71 = thr70.addOrReplaceChild("thr71", CubeListBuilder.create()
                .texOffs(124, 39).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr72 = thr71.addOrReplaceChild("thr72", CubeListBuilder.create()
                .texOffs(98, 40).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr73 = thr72.addOrReplaceChild("thr73", CubeListBuilder.create()
                .texOffs(102, 40).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr73.addOrReplaceChild("thr74", CubeListBuilder.create()
                .texOffs(60, 41).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr80 = inner.addOrReplaceChild("thr80", CubeListBuilder.create()
                .texOffs(32, 43).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(-0.9481F, 1.0F, -4.7666F, 0.06F, 3.3379F, 0.0F));
        PartDefinition thr81 = thr80.addOrReplaceChild("thr81", CubeListBuilder.create()
                .texOffs(36, 43).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr82 = thr81.addOrReplaceChild("thr82", CubeListBuilder.create()
                .texOffs(40, 43).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr83 = thr82.addOrReplaceChild("thr83", CubeListBuilder.create()
                .texOffs(44, 43).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr83.addOrReplaceChild("thr84", CubeListBuilder.create()
                .texOffs(48, 43).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr90 = inner.addOrReplaceChild("thr90", CubeListBuilder.create()
                .texOffs(52, 43).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(-2.7001F, 1.0F, -4.0409F, 0.06F, 3.7306F, 0.0F));
        PartDefinition thr91 = thr90.addOrReplaceChild("thr91", CubeListBuilder.create()
                .texOffs(56, 43).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr92 = thr91.addOrReplaceChild("thr92", CubeListBuilder.create()
                .texOffs(0, 44).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr93 = thr92.addOrReplaceChild("thr93", CubeListBuilder.create()
                .texOffs(4, 44).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr93.addOrReplaceChild("thr94", CubeListBuilder.create()
                .texOffs(8, 44).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr100 = inner.addOrReplaceChild("thr100", CubeListBuilder.create()
                .texOffs(100, 28).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(-4.0409F, 1.0F, -2.7001F, 0.06F, 4.1233F, 0.0F));
        PartDefinition thr101 = thr100.addOrReplaceChild("thr101", CubeListBuilder.create()
                .texOffs(104, 28).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr102 = thr101.addOrReplaceChild("thr102", CubeListBuilder.create()
                .texOffs(64, 29).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr103 = thr102.addOrReplaceChild("thr103", CubeListBuilder.create()
                .texOffs(34, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr103.addOrReplaceChild("thr104", CubeListBuilder.create()
                .texOffs(38, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr110 = inner.addOrReplaceChild("thr110", CubeListBuilder.create()
                .texOffs(42, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(-4.7666F, 1.0F, -0.9481F, 0.06F, 4.516F, 0.0F));
        PartDefinition thr111 = thr110.addOrReplaceChild("thr111", CubeListBuilder.create()
                .texOffs(46, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr112 = thr111.addOrReplaceChild("thr112", CubeListBuilder.create()
                .texOffs(50, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr113 = thr112.addOrReplaceChild("thr113", CubeListBuilder.create()
                .texOffs(54, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr113.addOrReplaceChild("thr114", CubeListBuilder.create()
                .texOffs(58, 31).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr120 = inner.addOrReplaceChild("thr120", CubeListBuilder.create()
                .texOffs(0, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(-4.7666F, 1.0F, 0.9481F, 0.06F, 4.9087F, 0.0F));
        PartDefinition thr121 = thr120.addOrReplaceChild("thr121", CubeListBuilder.create()
                .texOffs(4, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr122 = thr121.addOrReplaceChild("thr122", CubeListBuilder.create()
                .texOffs(8, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr123 = thr122.addOrReplaceChild("thr123", CubeListBuilder.create()
                .texOffs(12, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr123.addOrReplaceChild("thr124", CubeListBuilder.create()
                .texOffs(16, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr130 = inner.addOrReplaceChild("thr130", CubeListBuilder.create()
                .texOffs(20, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(-4.0409F, 1.0F, 2.7001F, 0.06F, 5.3014F, 0.0F));
        PartDefinition thr131 = thr130.addOrReplaceChild("thr131", CubeListBuilder.create()
                .texOffs(24, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr132 = thr131.addOrReplaceChild("thr132", CubeListBuilder.create()
                .texOffs(28, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr133 = thr132.addOrReplaceChild("thr133", CubeListBuilder.create()
                .texOffs(68, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr133.addOrReplaceChild("thr134", CubeListBuilder.create()
                .texOffs(72, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr140 = inner.addOrReplaceChild("thr140", CubeListBuilder.create()
                .texOffs(76, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(-2.7001F, 1.0F, 4.0409F, 0.06F, 5.6941F, 0.0F));
        PartDefinition thr141 = thr140.addOrReplaceChild("thr141", CubeListBuilder.create()
                .texOffs(80, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr142 = thr141.addOrReplaceChild("thr142", CubeListBuilder.create()
                .texOffs(84, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr143 = thr142.addOrReplaceChild("thr143", CubeListBuilder.create()
                .texOffs(88, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr143.addOrReplaceChild("thr144", CubeListBuilder.create()
                .texOffs(92, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr150 = inner.addOrReplaceChild("thr150", CubeListBuilder.create()
                .texOffs(96, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.25F, 0.0F, -0.25F)),
                PartPose.offsetAndRotation(-0.9481F, 1.0F, 4.7666F, 0.06F, 6.0868F, 0.0F));
        PartDefinition thr151 = thr150.addOrReplaceChild("thr151", CubeListBuilder.create()
                .texOffs(108, 33).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3087F, 0.0F, -0.3087F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr152 = thr151.addOrReplaceChild("thr152", CubeListBuilder.create()
                .texOffs(112, 33).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3675F, 0.0F, -0.3675F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        PartDefinition thr153 = thr152.addOrReplaceChild("thr153", CubeListBuilder.create()
                .texOffs(116, 33).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.4263F, 0.0F, -0.4263F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        thr153.addOrReplaceChild("thr154", CubeListBuilder.create()
                .texOffs(120, 33).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.485F, 0.0F, -0.485F)),
                PartPose.offset(0.0F, 4.6F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createMoonLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bell = root.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(0, 41).addBox(-4.5F, -3.1667F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(-0.0037F, -0.0067F, 0.2374F))
                .texOffs(52, 40).addBox(-3.0F, -3.1667F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.2374F, -0.0467F, -0.0037F))
                .texOffs(82, 40).addBox(-4.0F, -3.1667F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(-0.0432F, 0.0333F, -0.0432F))
                .texOffs(52, 29).addBox(-7.0F, -2.1F, -5.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(-0.0738F, -0.0067F, -0.0131F))
                .texOffs(52, 0).addBox(-5.0F, -2.1F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(-0.0131F, -0.0467F, -0.0738F))
                .texOffs(0, 16).addBox(-6.0F, -2.1F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.095F, 0.0333F, 0.095F))
                .texOffs(0, 29).addBox(-7.5F, -1.0333F, -5.5F, 15.0F, 1.0F, 11.0F, new CubeDeformation(0.0665F, -0.0067F, -0.0521F))
                .texOffs(0, 0).addBox(-5.5F, -1.0333F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(-0.0521F, -0.0467F, 0.0665F))
                .texOffs(52, 15).addBox(-6.5F, -1.0333F, -6.5F, 13.0F, 1.0F, 13.0F, new CubeDeformation(0.1585F, 0.0333F, 0.1585F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        bell.addOrReplaceChild("flap0", CubeListBuilder.create()
                .texOffs(62, 50).addBox(-3.0F, 0.15F, -0.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.148F, 0.15F, -0.1F))
                .texOffs(118, 52).addBox(-2.0F, 1.0F, -0.65F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1112F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 7.296F, 0.12F, 0.0F, 0.0F));
        bell.addOrReplaceChild("flap1", CubeListBuilder.create()
                .texOffs(0, 52).addBox(-3.0F, 0.15F, -0.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.148F, 0.15F, -0.1F))
                .texOffs(42, 53).addBox(-2.0F, 1.0F, -0.65F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1112F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(5.1591F, -0.2F, 5.1591F, 0.12F, 0.7854F, 0.0F));
        bell.addOrReplaceChild("flap2", CubeListBuilder.create()
                .texOffs(14, 52).addBox(-3.0F, 0.15F, -0.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.148F, 0.15F, -0.1F))
                .texOffs(52, 53).addBox(-2.0F, 1.0F, -0.65F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1112F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(7.296F, -0.2F, 0.0F, 0.12F, 1.5708F, 0.0F));
        bell.addOrReplaceChild("flap3", CubeListBuilder.create()
                .texOffs(62, 52).addBox(-3.0F, 0.15F, -0.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.148F, 0.15F, -0.1F))
                .texOffs(0, 54).addBox(-2.0F, 1.0F, -0.65F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1112F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(5.1591F, -0.2F, -5.1591F, 0.12F, 2.3562F, 0.0F));
        bell.addOrReplaceChild("flap4", CubeListBuilder.create()
                .texOffs(76, 52).addBox(-3.0F, 0.15F, -0.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.148F, 0.15F, -0.1F))
                .texOffs(10, 54).addBox(-2.0F, 1.0F, -0.65F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1112F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, -7.296F, 0.12F, 3.1416F, 0.0F));
        bell.addOrReplaceChild("flap5", CubeListBuilder.create()
                .texOffs(90, 52).addBox(-3.0F, 0.15F, -0.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.148F, 0.15F, -0.1F))
                .texOffs(62, 54).addBox(-2.0F, 1.0F, -0.65F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1112F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-5.1591F, -0.2F, -5.1591F, 0.12F, 3.927F, 0.0F));
        bell.addOrReplaceChild("flap6", CubeListBuilder.create()
                .texOffs(104, 52).addBox(-3.0F, 0.15F, -0.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.148F, 0.15F, -0.1F))
                .texOffs(72, 54).addBox(-2.0F, 1.0F, -0.65F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1112F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-7.296F, -0.2F, 0.0F, 0.12F, 4.7124F, 0.0F));
        bell.addOrReplaceChild("flap7", CubeListBuilder.create()
                .texOffs(28, 53).addBox(-3.0F, 0.15F, -0.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.148F, 0.15F, -0.1F))
                .texOffs(82, 54).addBox(-2.0F, 1.0F, -0.65F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.1112F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-5.1591F, -0.2F, 5.1591F, 0.12F, 5.4978F, 0.0F));
        PartDefinition inner = bell.addOrReplaceChild("inner", CubeListBuilder.create(),
                PartPose.ZERO);
        inner.addOrReplaceChild("gonad0", CubeListBuilder.create()
                .texOffs(20, 54).addBox(-1.5F, -0.25F, 0.45F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.24F, -0.25F, -0.15F))
                .texOffs(44, 49).addBox(-1.45F, -0.25F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.29F, -0.1F))
                .texOffs(82, 49).addBox(0.45F, -0.25F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.29F, -0.1F)),
                PartPose.offsetAndRotation(1.8385F, -3.45F, 1.8385F, 0.0F, 0.7854F, 0.0F));
        PartDefinition mouth00 = inner.addOrReplaceChild("mouth00", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.15F)),
                PartPose.offsetAndRotation(0.8485F, -0.6F, 0.8485F, 0.3F, 0.7854F, 0.0F));
        PartDefinition mouth01 = mouth00.addOrReplaceChild("mouth01", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.025F, 0.0F, -0.2375F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        mouth01.addOrReplaceChild("mouth02", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.0F, -0.325F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.1F, 0.0F, 0.0F));
        inner.addOrReplaceChild("gonad1", CubeListBuilder.create()
                .texOffs(92, 54).addBox(-1.5F, -0.25F, 0.45F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.24F, -0.25F, -0.15F))
                .texOffs(88, 49).addBox(-1.45F, -0.25F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.29F, -0.1F))
                .texOffs(94, 49).addBox(0.45F, -0.25F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.29F, -0.1F)),
                PartPose.offsetAndRotation(1.8385F, -3.45F, -1.8385F, 0.0F, 2.3562F, 0.0F));
        PartDefinition mouth10 = inner.addOrReplaceChild("mouth10", CubeListBuilder.create()
                .texOffs(114, 4).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.15F)),
                PartPose.offsetAndRotation(0.8485F, -0.6F, -0.8485F, 0.3F, 2.3562F, 0.0F));
        PartDefinition mouth11 = mouth10.addOrReplaceChild("mouth11", CubeListBuilder.create()
                .texOffs(118, 4).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.025F, 0.0F, -0.2375F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        mouth11.addOrReplaceChild("mouth12", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.0F, -0.325F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.1F, 0.0F, 0.0F));
        inner.addOrReplaceChild("gonad2", CubeListBuilder.create()
                .texOffs(100, 54).addBox(-1.5F, -0.25F, 0.45F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.24F, -0.25F, -0.15F))
                .texOffs(100, 49).addBox(-1.45F, -0.25F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.29F, -0.1F))
                .texOffs(106, 49).addBox(0.45F, -0.25F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.29F, -0.1F)),
                PartPose.offsetAndRotation(-1.8385F, -3.45F, -1.8385F, 0.0F, 3.927F, 0.0F));
        PartDefinition mouth20 = inner.addOrReplaceChild("mouth20", CubeListBuilder.create()
                .texOffs(114, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.15F)),
                PartPose.offsetAndRotation(-0.8485F, -0.6F, -0.8485F, 0.3F, 3.927F, 0.0F));
        PartDefinition mouth21 = mouth20.addOrReplaceChild("mouth21", CubeListBuilder.create()
                .texOffs(118, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.025F, 0.0F, -0.2375F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        mouth21.addOrReplaceChild("mouth22", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.0F, -0.325F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.1F, 0.0F, 0.0F));
        inner.addOrReplaceChild("gonad3", CubeListBuilder.create()
                .texOffs(108, 54).addBox(-1.5F, -0.25F, 0.45F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.24F, -0.25F, -0.15F))
                .texOffs(50, 50).addBox(-1.45F, -0.25F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.29F, -0.1F))
                .texOffs(56, 50).addBox(0.45F, -0.25F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F, -0.29F, -0.1F)),
                PartPose.offsetAndRotation(-1.8385F, -3.45F, 1.8385F, 0.0F, 5.4978F, 0.0F));
        PartDefinition mouth30 = inner.addOrReplaceChild("mouth30", CubeListBuilder.create()
                .texOffs(114, 12).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.2F, 0.0F, -0.15F)),
                PartPose.offsetAndRotation(-0.8485F, -0.6F, 0.8485F, 0.3F, 5.4978F, 0.0F));
        PartDefinition mouth31 = mouth30.addOrReplaceChild("mouth31", CubeListBuilder.create()
                .texOffs(118, 12).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.025F, 0.0F, -0.2375F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.2F, 0.0F, 0.0F));
        mouth31.addOrReplaceChild("mouth32", CubeListBuilder.create()
                .texOffs(122, 12).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.0F, -0.325F)),
                PartPose.offsetAndRotation(0.0F, 2.6F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition thr00 = inner.addOrReplaceChild("thr00", CubeListBuilder.create()
                .texOffs(114, 16).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(0.0F, 0.8F, 6.84F, 0.12F, 0.0F, 0.0F));
        thr00.addOrReplaceChild("thr01", CubeListBuilder.create()
                .texOffs(118, 16).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr10 = inner.addOrReplaceChild("thr10", CubeListBuilder.create()
                .texOffs(34, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(1.7703F, 0.8F, 6.6069F, 0.12F, 0.2618F, 0.0F));
        thr10.addOrReplaceChild("thr11", CubeListBuilder.create()
                .texOffs(38, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr20 = inner.addOrReplaceChild("thr20", CubeListBuilder.create()
                .texOffs(42, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(3.42F, 0.8F, 5.9236F, 0.12F, 0.5236F, 0.0F));
        thr20.addOrReplaceChild("thr21", CubeListBuilder.create()
                .texOffs(46, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr30 = inner.addOrReplaceChild("thr30", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(4.8366F, 0.8F, 4.8366F, 0.12F, 0.7854F, 0.0F));
        thr30.addOrReplaceChild("thr31", CubeListBuilder.create()
                .texOffs(4, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr40 = inner.addOrReplaceChild("thr40", CubeListBuilder.create()
                .texOffs(8, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(5.9236F, 0.8F, 3.42F, 0.12F, 1.0472F, 0.0F));
        thr40.addOrReplaceChild("thr41", CubeListBuilder.create()
                .texOffs(12, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr50 = inner.addOrReplaceChild("thr50", CubeListBuilder.create()
                .texOffs(16, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(6.6069F, 0.8F, 1.7703F, 0.12F, 1.309F, 0.0F));
        thr50.addOrReplaceChild("thr51", CubeListBuilder.create()
                .texOffs(20, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr60 = inner.addOrReplaceChild("thr60", CubeListBuilder.create()
                .texOffs(24, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(6.84F, 0.8F, 0.0F, 0.12F, 1.5708F, 0.0F));
        thr60.addOrReplaceChild("thr61", CubeListBuilder.create()
                .texOffs(114, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr70 = inner.addOrReplaceChild("thr70", CubeListBuilder.create()
                .texOffs(118, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(6.6069F, 0.8F, -1.7703F, 0.12F, 1.8326F, 0.0F));
        thr70.addOrReplaceChild("thr71", CubeListBuilder.create()
                .texOffs(122, 48).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr80 = inner.addOrReplaceChild("thr80", CubeListBuilder.create()
                .texOffs(28, 49).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(5.9236F, 0.8F, -3.42F, 0.12F, 2.0944F, 0.0F));
        thr80.addOrReplaceChild("thr81", CubeListBuilder.create()
                .texOffs(32, 49).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr90 = inner.addOrReplaceChild("thr90", CubeListBuilder.create()
                .texOffs(36, 49).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(4.8366F, 0.8F, -4.8366F, 0.12F, 2.3562F, 0.0F));
        thr90.addOrReplaceChild("thr91", CubeListBuilder.create()
                .texOffs(40, 49).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr100 = inner.addOrReplaceChild("thr100", CubeListBuilder.create()
                .texOffs(122, 16).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(3.42F, 0.8F, -5.9236F, 0.12F, 2.618F, 0.0F));
        thr100.addOrReplaceChild("thr101", CubeListBuilder.create()
                .texOffs(114, 20).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr110 = inner.addOrReplaceChild("thr110", CubeListBuilder.create()
                .texOffs(118, 20).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(1.7703F, 0.8F, -6.6069F, 0.12F, 2.8798F, 0.0F));
        thr110.addOrReplaceChild("thr111", CubeListBuilder.create()
                .texOffs(122, 20).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr120 = inner.addOrReplaceChild("thr120", CubeListBuilder.create()
                .texOffs(114, 24).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(0.0F, 0.8F, -6.84F, 0.12F, 3.1416F, 0.0F));
        thr120.addOrReplaceChild("thr121", CubeListBuilder.create()
                .texOffs(118, 24).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr130 = inner.addOrReplaceChild("thr130", CubeListBuilder.create()
                .texOffs(122, 24).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-1.7703F, 0.8F, -6.6069F, 0.12F, 3.4034F, 0.0F));
        thr130.addOrReplaceChild("thr131", CubeListBuilder.create()
                .texOffs(114, 28).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr140 = inner.addOrReplaceChild("thr140", CubeListBuilder.create()
                .texOffs(118, 28).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-3.42F, 0.8F, -5.9236F, 0.12F, 3.6652F, 0.0F));
        thr140.addOrReplaceChild("thr141", CubeListBuilder.create()
                .texOffs(122, 28).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr150 = inner.addOrReplaceChild("thr150", CubeListBuilder.create()
                .texOffs(114, 32).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-4.8366F, 0.8F, -4.8366F, 0.12F, 3.927F, 0.0F));
        thr150.addOrReplaceChild("thr151", CubeListBuilder.create()
                .texOffs(118, 32).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr160 = inner.addOrReplaceChild("thr160", CubeListBuilder.create()
                .texOffs(122, 32).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-5.9236F, 0.8F, -3.42F, 0.12F, 4.1888F, 0.0F));
        thr160.addOrReplaceChild("thr161", CubeListBuilder.create()
                .texOffs(114, 36).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr170 = inner.addOrReplaceChild("thr170", CubeListBuilder.create()
                .texOffs(118, 36).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-6.6069F, 0.8F, -1.7703F, 0.12F, 4.4506F, 0.0F));
        thr170.addOrReplaceChild("thr171", CubeListBuilder.create()
                .texOffs(122, 36).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr180 = inner.addOrReplaceChild("thr180", CubeListBuilder.create()
                .texOffs(114, 40).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-6.84F, 0.8F, 0.0F, 0.12F, 4.7124F, 0.0F));
        thr180.addOrReplaceChild("thr181", CubeListBuilder.create()
                .texOffs(118, 40).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr190 = inner.addOrReplaceChild("thr190", CubeListBuilder.create()
                .texOffs(122, 40).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-6.6069F, 0.8F, 1.7703F, 0.12F, 4.9742F, 0.0F));
        thr190.addOrReplaceChild("thr191", CubeListBuilder.create()
                .texOffs(30, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr200 = inner.addOrReplaceChild("thr200", CubeListBuilder.create()
                .texOffs(42, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-5.9236F, 0.8F, 3.42F, 0.12F, 5.236F, 0.0F));
        thr200.addOrReplaceChild("thr201", CubeListBuilder.create()
                .texOffs(46, 41).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr210 = inner.addOrReplaceChild("thr210", CubeListBuilder.create()
                .texOffs(114, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-4.8366F, 0.8F, 4.8366F, 0.12F, 5.4978F, 0.0F));
        thr210.addOrReplaceChild("thr211", CubeListBuilder.create()
                .texOffs(118, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr220 = inner.addOrReplaceChild("thr220", CubeListBuilder.create()
                .texOffs(122, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-3.42F, 0.8F, 5.9236F, 0.12F, 5.7596F, 0.0F));
        thr220.addOrReplaceChild("thr221", CubeListBuilder.create()
                .texOffs(30, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        PartDefinition thr230 = inner.addOrReplaceChild("thr230", CubeListBuilder.create()
                .texOffs(34, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F, -0.2F, -0.3F)),
                PartPose.offsetAndRotation(-1.7703F, 0.8F, 6.6069F, 0.12F, 6.0214F, 0.0F));
        thr230.addOrReplaceChild("thr231", CubeListBuilder.create()
                .texOffs(38, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F, -0.2F, -0.35F)),
                PartPose.offset(0.0F, 2.2F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createPurpleStripedLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bell = root.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(30, 36).addBox(-3.0F, -6.6F, -2.0F, 6.0F, 2.0F, 4.0F, new CubeDeformation(0.089F, -0.24F, 0.2241F))
                .texOffs(0, 35).addBox(-2.0F, -6.6F, -3.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.2241F, -0.28F, 0.089F))
                .texOffs(70, 35).addBox(-2.5F, -6.6F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.2183F, -0.2F, 0.2183F))
                .texOffs(0, 26).addBox(-5.0F, -5.0F, -3.5F, 10.0F, 2.0F, 7.0F, new CubeDeformation(-0.0052F, -0.24F, 0.0963F))
                .texOffs(0, 14).addBox(-3.5F, -5.0F, -5.0F, 7.0F, 2.0F, 10.0F, new CubeDeformation(0.0963F, -0.28F, -0.0052F))
                .texOffs(34, 25).addBox(-4.5F, -5.0F, -4.5F, 9.0F, 2.0F, 9.0F, new CubeDeformation(-0.1046F, -0.2F, -0.1046F))
                .texOffs(70, 25).addBox(-6.0F, -3.4F, -4.0F, 12.0F, 2.0F, 8.0F, new CubeDeformation(-0.2398F, -0.24F, 0.1474F))
                .texOffs(42, 0).addBox(-4.0F, -3.4F, -6.0F, 8.0F, 2.0F, 12.0F, new CubeDeformation(0.1474F, -0.28F, -0.2398F))
                .texOffs(82, 13).addBox(-5.0F, -3.4F, -5.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.069F, -0.2F, 0.069F))
                .texOffs(34, 14).addBox(-6.0F, -1.8F, -4.5F, 12.0F, 2.0F, 9.0F, new CubeDeformation(-0.0122F, -0.24F, -0.1888F))
                .texOffs(0, 0).addBox(-4.5F, -1.8F, -6.0F, 9.0F, 2.0F, 12.0F, new CubeDeformation(-0.1888F, -0.28F, -0.0122F))
                .texOffs(82, 0).addBox(-5.5F, -1.8F, -5.5F, 11.0F, 2.0F, 11.0F, new CubeDeformation(-0.2307F, -0.2F, -0.2307F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        bell.addOrReplaceChild("flap0", CubeListBuilder.create()
                .texOffs(20, 56).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(104, 58).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 5.76F, 0.12F, 0.0F, 0.0F));
        bell.addOrReplaceChild("flap1", CubeListBuilder.create()
                .texOffs(32, 56).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(20, 59).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(4.0729F, -0.2F, 4.0729F, 0.12F, 0.7854F, 0.0F));
        bell.addOrReplaceChild("flap2", CubeListBuilder.create()
                .texOffs(44, 56).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(28, 59).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(5.76F, -0.2F, 0.0F, 0.12F, 1.5708F, 0.0F));
        bell.addOrReplaceChild("flap3", CubeListBuilder.create()
                .texOffs(56, 56).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(36, 59).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(4.0729F, -0.2F, -4.0729F, 0.12F, 2.3562F, 0.0F));
        bell.addOrReplaceChild("flap4", CubeListBuilder.create()
                .texOffs(68, 56).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(44, 59).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, -5.76F, 0.12F, 3.1416F, 0.0F));
        bell.addOrReplaceChild("flap5", CubeListBuilder.create()
                .texOffs(80, 56).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(52, 59).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-4.0729F, -0.2F, -4.0729F, 0.12F, 3.927F, 0.0F));
        bell.addOrReplaceChild("flap6", CubeListBuilder.create()
                .texOffs(92, 56).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(60, 59).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-5.76F, -0.2F, 0.0F, 0.12F, 4.7124F, 0.0F));
        bell.addOrReplaceChild("flap7", CubeListBuilder.create()
                .texOffs(112, 57).addBox(-2.5F, 0.0F, -0.6F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.0147F, 0.0F, -0.1F))
                .texOffs(68, 59).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.0088F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-4.0729F, -0.2F, 4.0729F, 0.12F, 5.4978F, 0.0F));
        PartDefinition inner = bell.addOrReplaceChild("inner", CubeListBuilder.create(),
                PartPose.ZERO);
        PartDefinition mouth00 = inner.addOrReplaceChild("mouth00", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-2.0F, 0.1F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.25F))
                .texOffs(110, 25).addBox(-0.5F, 0.1F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.9192F, -0.8F, 0.9192F, 0.1F, 0.7854F, 0.0F));
        PartDefinition mouth01 = mouth00.addOrReplaceChild("mouth01", CubeListBuilder.create()
                .texOffs(0, 52).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, 0.1F, -0.25F))
                .texOffs(120, 25).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth02 = mouth01.addOrReplaceChild("mouth02", CubeListBuilder.create()
                .texOffs(8, 52).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.25F))
                .texOffs(120, 31).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth03 = mouth02.addOrReplaceChild("mouth03", CubeListBuilder.create()
                .texOffs(64, 52).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, 0.1F, -0.25F))
                .texOffs(20, 42).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth04 = mouth03.addOrReplaceChild("mouth04", CubeListBuilder.create()
                .texOffs(70, 52).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.25F))
                .texOffs(26, 42).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        mouth04.addOrReplaceChild("mouth05", CubeListBuilder.create()
                .texOffs(100, 52).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.25F, 0.1F, -0.25F))
                .texOffs(104, 54).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, 0.25F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth10 = inner.addOrReplaceChild("mouth10", CubeListBuilder.create()
                .texOffs(10, 48).addBox(-2.0F, 0.1F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.25F))
                .texOffs(110, 32).addBox(-0.5F, 0.1F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.9192F, -0.8F, -0.9192F, 0.1F, 2.3562F, 0.0F));
        PartDefinition mouth11 = mouth10.addOrReplaceChild("mouth11", CubeListBuilder.create()
                .texOffs(16, 52).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, 0.1F, -0.25F))
                .texOffs(100, 35).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth12 = mouth11.addOrReplaceChild("mouth12", CubeListBuilder.create()
                .texOffs(24, 52).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.25F))
                .texOffs(50, 36).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth13 = mouth12.addOrReplaceChild("mouth13", CubeListBuilder.create()
                .texOffs(76, 52).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, 0.1F, -0.25F))
                .texOffs(32, 42).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth14 = mouth13.addOrReplaceChild("mouth14", CubeListBuilder.create()
                .texOffs(82, 52).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.25F))
                .texOffs(38, 42).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        mouth14.addOrReplaceChild("mouth15", CubeListBuilder.create()
                .texOffs(108, 54).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.25F, 0.1F, -0.25F))
                .texOffs(0, 56).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, 0.25F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth20 = inner.addOrReplaceChild("mouth20", CubeListBuilder.create()
                .texOffs(116, 49).addBox(-2.0F, 0.1F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.25F))
                .texOffs(20, 35).addBox(-0.5F, 0.1F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.29F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(-0.9192F, -0.8F, -0.9192F, 0.1F, 3.927F, 0.0F));
        PartDefinition mouth21 = mouth20.addOrReplaceChild("mouth21", CubeListBuilder.create()
                .texOffs(32, 52).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, 0.1F, -0.25F))
                .texOffs(58, 36).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth22 = mouth21.addOrReplaceChild("mouth22", CubeListBuilder.create()
                .texOffs(40, 52).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.25F))
                .texOffs(120, 37).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth23 = mouth22.addOrReplaceChild("mouth23", CubeListBuilder.create()
                .texOffs(88, 52).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, 0.1F, -0.25F))
                .texOffs(44, 42).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth24 = mouth23.addOrReplaceChild("mouth24", CubeListBuilder.create()
                .texOffs(94, 52).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.25F))
                .texOffs(50, 42).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        mouth24.addOrReplaceChild("mouth25", CubeListBuilder.create()
                .texOffs(4, 56).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.25F, 0.1F, -0.25F))
                .texOffs(8, 56).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, 0.25F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth30 = inner.addOrReplaceChild("mouth30", CubeListBuilder.create()
                .texOffs(104, 50).addBox(-2.0F, 0.1F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, 0.1F, -0.25F))
                .texOffs(90, 35).addBox(-0.5F, 0.1F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.29F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(-0.9192F, -0.8F, 0.9192F, 0.1F, 5.4978F, 0.0F));
        PartDefinition mouth31 = mouth30.addOrReplaceChild("mouth31", CubeListBuilder.create()
                .texOffs(48, 52).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.05F, 0.1F, -0.25F))
                .texOffs(108, 39).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth32 = mouth31.addOrReplaceChild("mouth32", CubeListBuilder.create()
                .texOffs(56, 52).addBox(-1.5F, 0.1F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F, 0.1F, -0.25F))
                .texOffs(100, 41).addBox(-0.5F, 0.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.25F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth33 = mouth32.addOrReplaceChild("mouth33", CubeListBuilder.create()
                .texOffs(114, 53).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, 0.1F, -0.25F))
                .texOffs(56, 42).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition mouth34 = mouth33.addOrReplaceChild("mouth34", CubeListBuilder.create()
                .texOffs(120, 53).addBox(-1.0F, 0.1F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.05F, 0.1F, -0.25F))
                .texOffs(62, 42).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.25F, -0.2F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        mouth34.addOrReplaceChild("mouth35", CubeListBuilder.create()
                .texOffs(12, 56).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.25F, 0.1F, -0.25F))
                .texOffs(16, 56).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, 0.25F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.5F, 0.0F));
        PartDefinition thr00 = inner.addOrReplaceChild("thr00", CubeListBuilder.create()
                .texOffs(116, 39).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.25F)),
                PartPose.offsetAndRotation(2.0665F, 1.0F, 4.9889F, 0.06F, 0.3927F, 0.0F));
        PartDefinition thr01 = thr00.addOrReplaceChild("thr01", CubeListBuilder.create()
                .texOffs(68, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3087F, 0.2F, -0.3087F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr02 = thr01.addOrReplaceChild("thr02", CubeListBuilder.create()
                .texOffs(72, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3675F, 0.2F, -0.3675F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr03 = thr02.addOrReplaceChild("thr03", CubeListBuilder.create()
                .texOffs(76, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4263F, 0.2F, -0.4263F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        thr03.addOrReplaceChild("thr04", CubeListBuilder.create()
                .texOffs(80, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.485F, 0.2F, -0.485F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr10 = inner.addOrReplaceChild("thr10", CubeListBuilder.create()
                .texOffs(84, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.25F)),
                PartPose.offsetAndRotation(4.9889F, 1.0F, 2.0665F, 0.06F, 1.1781F, 0.0F));
        PartDefinition thr11 = thr10.addOrReplaceChild("thr11", CubeListBuilder.create()
                .texOffs(88, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3087F, 0.2F, -0.3087F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr12 = thr11.addOrReplaceChild("thr12", CubeListBuilder.create()
                .texOffs(92, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3675F, 0.2F, -0.3675F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr13 = thr12.addOrReplaceChild("thr13", CubeListBuilder.create()
                .texOffs(96, 42).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4263F, 0.2F, -0.4263F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        thr13.addOrReplaceChild("thr14", CubeListBuilder.create()
                .texOffs(0, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.485F, 0.2F, -0.485F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr20 = inner.addOrReplaceChild("thr20", CubeListBuilder.create()
                .texOffs(4, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.25F)),
                PartPose.offsetAndRotation(4.9889F, 1.0F, -2.0665F, 0.06F, 1.9635F, 0.0F));
        PartDefinition thr21 = thr20.addOrReplaceChild("thr21", CubeListBuilder.create()
                .texOffs(8, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3087F, 0.2F, -0.3087F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr22 = thr21.addOrReplaceChild("thr22", CubeListBuilder.create()
                .texOffs(12, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3675F, 0.2F, -0.3675F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr23 = thr22.addOrReplaceChild("thr23", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4263F, 0.2F, -0.4263F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        thr23.addOrReplaceChild("thr24", CubeListBuilder.create()
                .texOffs(120, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.485F, 0.2F, -0.485F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr30 = inner.addOrReplaceChild("thr30", CubeListBuilder.create()
                .texOffs(124, 43).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.25F)),
                PartPose.offsetAndRotation(2.0665F, 1.0F, -4.9889F, 0.06F, 2.7489F, 0.0F));
        PartDefinition thr31 = thr30.addOrReplaceChild("thr31", CubeListBuilder.create()
                .texOffs(116, 44).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3087F, 0.2F, -0.3087F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr32 = thr31.addOrReplaceChild("thr32", CubeListBuilder.create()
                .texOffs(108, 45).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3675F, 0.2F, -0.3675F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr33 = thr32.addOrReplaceChild("thr33", CubeListBuilder.create()
                .texOffs(112, 45).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4263F, 0.2F, -0.4263F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        thr33.addOrReplaceChild("thr34", CubeListBuilder.create()
                .texOffs(20, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.485F, 0.2F, -0.485F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr40 = inner.addOrReplaceChild("thr40", CubeListBuilder.create()
                .texOffs(24, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.25F)),
                PartPose.offsetAndRotation(-2.0665F, 1.0F, -4.9889F, 0.06F, 3.5343F, 0.0F));
        PartDefinition thr41 = thr40.addOrReplaceChild("thr41", CubeListBuilder.create()
                .texOffs(28, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3087F, 0.2F, -0.3087F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr42 = thr41.addOrReplaceChild("thr42", CubeListBuilder.create()
                .texOffs(32, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3675F, 0.2F, -0.3675F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr43 = thr42.addOrReplaceChild("thr43", CubeListBuilder.create()
                .texOffs(36, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4263F, 0.2F, -0.4263F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        thr43.addOrReplaceChild("thr44", CubeListBuilder.create()
                .texOffs(40, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.485F, 0.2F, -0.485F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr50 = inner.addOrReplaceChild("thr50", CubeListBuilder.create()
                .texOffs(44, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.25F)),
                PartPose.offsetAndRotation(-4.9889F, 1.0F, -2.0665F, 0.06F, 4.3197F, 0.0F));
        PartDefinition thr51 = thr50.addOrReplaceChild("thr51", CubeListBuilder.create()
                .texOffs(48, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3087F, 0.2F, -0.3087F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr52 = thr51.addOrReplaceChild("thr52", CubeListBuilder.create()
                .texOffs(52, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3675F, 0.2F, -0.3675F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr53 = thr52.addOrReplaceChild("thr53", CubeListBuilder.create()
                .texOffs(56, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4263F, 0.2F, -0.4263F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        thr53.addOrReplaceChild("thr54", CubeListBuilder.create()
                .texOffs(60, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.485F, 0.2F, -0.485F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr60 = inner.addOrReplaceChild("thr60", CubeListBuilder.create()
                .texOffs(64, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.25F)),
                PartPose.offsetAndRotation(-4.9889F, 1.0F, 2.0665F, 0.06F, 5.1051F, 0.0F));
        PartDefinition thr61 = thr60.addOrReplaceChild("thr61", CubeListBuilder.create()
                .texOffs(68, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3087F, 0.2F, -0.3087F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr62 = thr61.addOrReplaceChild("thr62", CubeListBuilder.create()
                .texOffs(72, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3675F, 0.2F, -0.3675F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr63 = thr62.addOrReplaceChild("thr63", CubeListBuilder.create()
                .texOffs(76, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4263F, 0.2F, -0.4263F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        thr63.addOrReplaceChild("thr64", CubeListBuilder.create()
                .texOffs(80, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.485F, 0.2F, -0.485F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr70 = inner.addOrReplaceChild("thr70", CubeListBuilder.create()
                .texOffs(84, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, 0.2F, -0.25F)),
                PartPose.offsetAndRotation(-2.0665F, 1.0F, 4.9889F, 0.06F, 5.8905F, 0.0F));
        PartDefinition thr71 = thr70.addOrReplaceChild("thr71", CubeListBuilder.create()
                .texOffs(88, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3087F, 0.2F, -0.3087F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr72 = thr71.addOrReplaceChild("thr72", CubeListBuilder.create()
                .texOffs(92, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3675F, 0.2F, -0.3675F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        PartDefinition thr73 = thr72.addOrReplaceChild("thr73", CubeListBuilder.create()
                .texOffs(96, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.4263F, 0.2F, -0.4263F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        thr73.addOrReplaceChild("thr74", CubeListBuilder.create()
                .texOffs(100, 47).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.485F, 0.2F, -0.485F)),
                PartPose.offset(0.0F, 4.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition createWhiteSpottedLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bell = root.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(92, 19).addBox(-4.0F, -5.1667F, -3.0F, 8.0F, 2.0F, 6.0F, new CubeDeformation(0.023F, -0.2067F, -0.1034F))
                .texOffs(96, 0).addBox(-3.0F, -5.1667F, -4.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(-0.1034F, -0.2467F, 0.023F))
                .texOffs(96, 10).addBox(-3.5F, -5.1667F, -3.5F, 7.0F, 2.0F, 7.0F, new CubeDeformation(0.0403F, -0.1667F, 0.0403F))
                .texOffs(0, 29).addBox(-6.0F, -3.5F, -4.5F, 12.0F, 2.0F, 9.0F, new CubeDeformation(0.1971F, -0.2067F, -0.0381F))
                .texOffs(48, 14).addBox(-4.5F, -3.5F, -6.0F, 9.0F, 2.0F, 12.0F, new CubeDeformation(-0.0381F, -0.2467F, 0.1971F))
                .texOffs(0, 16).addBox(-5.5F, -3.5F, -5.5F, 11.0F, 2.0F, 11.0F, new CubeDeformation(-0.0465F, -0.1667F, -0.0465F))
                .texOffs(44, 28).addBox(-7.0F, -1.8333F, -5.0F, 14.0F, 2.0F, 10.0F, new CubeDeformation(-0.23F, -0.2067F, -0.1256F))
                .texOffs(0, 0).addBox(-5.0F, -1.8333F, -7.0F, 10.0F, 2.0F, 14.0F, new CubeDeformation(-0.1256F, -0.2467F, -0.23F))
                .texOffs(48, 0).addBox(-6.0F, -1.8333F, -6.0F, 12.0F, 2.0F, 12.0F, new CubeDeformation(-0.0424F, -0.1667F, -0.0424F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        bell.addOrReplaceChild("flap0", CubeListBuilder.create()
                .texOffs(86, 49).addBox(-3.0F, 0.0F, -0.6F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.1833F, 0.0F, -0.1F))
                .texOffs(54, 56).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.19F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, 6.528F, 0.12F, 0.0F, 0.0F));
        bell.addOrReplaceChild("flap1", CubeListBuilder.create()
                .texOffs(114, 49).addBox(-3.0F, 0.0F, -0.6F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.1833F, 0.0F, -0.1F))
                .texOffs(62, 56).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.19F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(4.616F, -0.2F, 4.616F, 0.12F, 0.7854F, 0.0F));
        bell.addOrReplaceChild("flap2", CubeListBuilder.create()
                .texOffs(0, 50).addBox(-3.0F, 0.0F, -0.6F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.1833F, 0.0F, -0.1F))
                .texOffs(70, 56).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.19F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(6.528F, -0.2F, 0.0F, 0.12F, 1.5708F, 0.0F));
        bell.addOrReplaceChild("flap3", CubeListBuilder.create()
                .texOffs(14, 50).addBox(-3.0F, 0.0F, -0.6F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.1833F, 0.0F, -0.1F))
                .texOffs(96, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.19F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(4.616F, -0.2F, -4.616F, 0.12F, 2.3562F, 0.0F));
        bell.addOrReplaceChild("flap4", CubeListBuilder.create()
                .texOffs(100, 51).addBox(-3.0F, 0.0F, -0.6F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.1833F, 0.0F, -0.1F))
                .texOffs(104, 57).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.19F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -0.2F, -6.528F, 0.12F, 3.1416F, 0.0F));
        bell.addOrReplaceChild("flap5", CubeListBuilder.create()
                .texOffs(86, 52).addBox(-3.0F, 0.0F, -0.6F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.1833F, 0.0F, -0.1F))
                .texOffs(54, 58).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.19F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-4.616F, -0.2F, -4.616F, 0.12F, 3.927F, 0.0F));
        bell.addOrReplaceChild("flap6", CubeListBuilder.create()
                .texOffs(114, 52).addBox(-3.0F, 0.0F, -0.6F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.1833F, 0.0F, -0.1F))
                .texOffs(62, 58).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.19F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-6.528F, -0.2F, 0.0F, 0.12F, 4.7124F, 0.0F));
        bell.addOrReplaceChild("flap7", CubeListBuilder.create()
                .texOffs(0, 53).addBox(-3.0F, 0.0F, -0.6F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.1833F, 0.0F, -0.1F))
                .texOffs(70, 58).addBox(-1.5F, 1.7F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.19F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(-4.616F, -0.2F, 4.616F, 0.12F, 5.4978F, 0.0F));
        PartDefinition inner = bell.addOrReplaceChild("inner", CubeListBuilder.create()
                .texOffs(92, 27).addBox(-2.5F, -0.8F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.22F, 0.2F, 0.22F)),
                PartPose.ZERO);
        PartDefinition mouth00 = inner.addOrReplaceChild("mouth00", CubeListBuilder.create()
                .texOffs(120, 19).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F, -0.15F, -0.16F))
                .texOffs(78, 53).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.16F, 0.028F))
                .texOffs(28, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.028F, -0.16F, 0.2F)),
                PartPose.offsetAndRotation(0.9368F, 0.6F, 2.2617F, 0.34F, 0.3927F, 0.0F));
        PartDefinition mouth01 = mouth00.addOrReplaceChild("mouth01", CubeListBuilder.create()
                .texOffs(120, 24).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.034F, -0.15F, -0.034F))
                .texOffs(14, 53).addBox(-1.5F, 0.34F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.12F, -0.16F, 0.1072F))
                .texOffs(112, 27).addBox(-0.5F, 0.74F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1072F, -0.16F, -0.12F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth02 = mouth01.addOrReplaceChild("mouth02", CubeListBuilder.create()
                .texOffs(88, 45).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.172F, -0.15F, 0.172F))
                .texOffs(100, 54).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.04F, -0.16F, -0.0776F))
                .texOffs(34, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0776F, -0.16F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr00 = mouth02.addOrReplaceChild("thr00", CubeListBuilder.create()
                .texOffs(124, 39).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.2F, 0.0F, 0.0F));
        thr00.addOrReplaceChild("thr01", CubeListBuilder.create()
                .texOffs(88, 40).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth10 = inner.addOrReplaceChild("mouth10", CubeListBuilder.create()
                .texOffs(120, 29).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F, -0.15F, -0.16F))
                .texOffs(106, 54).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.16F, 0.028F))
                .texOffs(40, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.028F, -0.16F, 0.2F)),
                PartPose.offsetAndRotation(2.2617F, 0.6F, 0.9368F, 0.34F, 1.1781F, 0.0F));
        PartDefinition mouth11 = mouth10.addOrReplaceChild("mouth11", CubeListBuilder.create()
                .texOffs(112, 32).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.034F, -0.15F, -0.034F))
                .texOffs(22, 53).addBox(-1.5F, 0.34F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.12F, -0.16F, 0.1072F))
                .texOffs(92, 34).addBox(-0.5F, 0.74F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1072F, -0.16F, -0.12F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth12 = mouth11.addOrReplaceChild("mouth12", CubeListBuilder.create()
                .texOffs(58, 49).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.172F, -0.15F, 0.172F))
                .texOffs(84, 55).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.04F, -0.16F, -0.0776F))
                .texOffs(46, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0776F, -0.16F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr10 = mouth12.addOrReplaceChild("thr10", CubeListBuilder.create()
                .texOffs(92, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.2F, 0.0F, 0.0F));
        thr10.addOrReplaceChild("thr11", CubeListBuilder.create()
                .texOffs(96, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth20 = inner.addOrReplaceChild("mouth20", CubeListBuilder.create()
                .texOffs(100, 34).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F, -0.15F, -0.16F))
                .texOffs(90, 55).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.16F, 0.028F))
                .texOffs(52, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.028F, -0.16F, 0.2F)),
                PartPose.offsetAndRotation(2.2617F, 0.6F, -0.9368F, 0.34F, 1.9635F, 0.0F));
        PartDefinition mouth21 = mouth20.addOrReplaceChild("mouth21", CubeListBuilder.create()
                .texOffs(120, 34).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.034F, -0.15F, -0.034F))
                .texOffs(30, 53).addBox(-1.5F, 0.34F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.12F, -0.16F, 0.1072F))
                .texOffs(108, 37).addBox(-0.5F, 0.74F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1072F, -0.16F, -0.12F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth22 = mouth21.addOrReplaceChild("mouth22", CubeListBuilder.create()
                .texOffs(62, 49).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.172F, -0.15F, 0.172F))
                .texOffs(112, 55).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.04F, -0.16F, -0.0776F))
                .texOffs(58, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0776F, -0.16F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr20 = mouth22.addOrReplaceChild("thr20", CubeListBuilder.create()
                .texOffs(100, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.2F, 0.0F, 0.0F));
        thr20.addOrReplaceChild("thr21", CubeListBuilder.create()
                .texOffs(104, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth30 = inner.addOrReplaceChild("mouth30", CubeListBuilder.create()
                .texOffs(92, 39).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F, -0.15F, -0.16F))
                .texOffs(118, 55).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.16F, 0.028F))
                .texOffs(64, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.028F, -0.16F, 0.2F)),
                PartPose.offsetAndRotation(0.9368F, 0.6F, -2.2617F, 0.34F, 2.7489F, 0.0F));
        PartDefinition mouth31 = mouth30.addOrReplaceChild("mouth31", CubeListBuilder.create()
                .texOffs(100, 39).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.034F, -0.15F, -0.034F))
                .texOffs(38, 53).addBox(-1.5F, 0.34F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.12F, -0.16F, 0.1072F))
                .texOffs(116, 39).addBox(-0.5F, 0.74F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1072F, -0.16F, -0.12F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth32 = mouth31.addOrReplaceChild("mouth32", CubeListBuilder.create()
                .texOffs(66, 49).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.172F, -0.15F, 0.172F))
                .texOffs(0, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.04F, -0.16F, -0.0776F))
                .texOffs(70, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0776F, -0.16F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr30 = mouth32.addOrReplaceChild("thr30", CubeListBuilder.create()
                .texOffs(116, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.2F, 0.0F, 0.0F));
        thr30.addOrReplaceChild("thr31", CubeListBuilder.create()
                .texOffs(120, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth40 = inner.addOrReplaceChild("mouth40", CubeListBuilder.create()
                .texOffs(0, 40).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F, -0.15F, -0.16F))
                .texOffs(6, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.16F, 0.028F))
                .texOffs(76, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.028F, -0.16F, 0.2F)),
                PartPose.offsetAndRotation(-0.9368F, 0.6F, -2.2617F, 0.34F, 3.5343F, 0.0F));
        PartDefinition mouth41 = mouth40.addOrReplaceChild("mouth41", CubeListBuilder.create()
                .texOffs(8, 40).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.034F, -0.15F, -0.034F))
                .texOffs(46, 53).addBox(-1.5F, 0.34F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.12F, -0.16F, 0.1072F))
                .texOffs(16, 40).addBox(-0.5F, 0.74F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1072F, -0.16F, -0.12F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth42 = mouth41.addOrReplaceChild("mouth42", CubeListBuilder.create()
                .texOffs(70, 49).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.172F, -0.15F, 0.172F))
                .texOffs(12, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.04F, -0.16F, -0.0776F))
                .texOffs(82, 45).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0776F, -0.16F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr40 = mouth42.addOrReplaceChild("thr40", CubeListBuilder.create()
                .texOffs(124, 44).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.2F, 0.0F, 0.0F));
        thr40.addOrReplaceChild("thr41", CubeListBuilder.create()
                .texOffs(0, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth50 = inner.addOrReplaceChild("mouth50", CubeListBuilder.create()
                .texOffs(24, 40).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F, -0.15F, -0.16F))
                .texOffs(18, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.16F, 0.028F))
                .texOffs(108, 47).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.028F, -0.16F, 0.2F)),
                PartPose.offsetAndRotation(-2.2617F, 0.6F, -0.9368F, 0.34F, 4.3197F, 0.0F));
        PartDefinition mouth51 = mouth50.addOrReplaceChild("mouth51", CubeListBuilder.create()
                .texOffs(32, 40).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.034F, -0.15F, -0.034F))
                .texOffs(54, 53).addBox(-1.5F, 0.34F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.12F, -0.16F, 0.1072F))
                .texOffs(40, 40).addBox(-0.5F, 0.74F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1072F, -0.16F, -0.12F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth52 = mouth51.addOrReplaceChild("mouth52", CubeListBuilder.create()
                .texOffs(74, 49).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.172F, -0.15F, 0.172F))
                .texOffs(24, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.04F, -0.16F, -0.0776F))
                .texOffs(28, 49).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0776F, -0.16F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr50 = mouth52.addOrReplaceChild("thr50", CubeListBuilder.create()
                .texOffs(4, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.2F, 0.0F, 0.0F));
        thr50.addOrReplaceChild("thr51", CubeListBuilder.create()
                .texOffs(8, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth60 = inner.addOrReplaceChild("mouth60", CubeListBuilder.create()
                .texOffs(48, 40).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F, -0.15F, -0.16F))
                .texOffs(30, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.16F, 0.028F))
                .texOffs(34, 49).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.028F, -0.16F, 0.2F)),
                PartPose.offsetAndRotation(-2.2617F, 0.6F, 0.9368F, 0.34F, 5.1051F, 0.0F));
        PartDefinition mouth61 = mouth60.addOrReplaceChild("mouth61", CubeListBuilder.create()
                .texOffs(56, 40).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.034F, -0.15F, -0.034F))
                .texOffs(62, 53).addBox(-1.5F, 0.34F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.12F, -0.16F, 0.1072F))
                .texOffs(64, 40).addBox(-0.5F, 0.74F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1072F, -0.16F, -0.12F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth62 = mouth61.addOrReplaceChild("mouth62", CubeListBuilder.create()
                .texOffs(78, 49).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.172F, -0.15F, 0.172F))
                .texOffs(36, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.04F, -0.16F, -0.0776F))
                .texOffs(40, 49).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0776F, -0.16F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr60 = mouth62.addOrReplaceChild("thr60", CubeListBuilder.create()
                .texOffs(12, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.2F, 0.0F, 0.0F));
        thr60.addOrReplaceChild("thr61", CubeListBuilder.create()
                .texOffs(16, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        PartDefinition mouth70 = inner.addOrReplaceChild("mouth70", CubeListBuilder.create()
                .texOffs(72, 40).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.16F, -0.15F, -0.16F))
                .texOffs(42, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.2F, -0.16F, 0.028F))
                .texOffs(46, 49).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.028F, -0.16F, 0.2F)),
                PartPose.offsetAndRotation(-0.9368F, 0.6F, 2.2617F, 0.34F, 5.8905F, 0.0F));
        PartDefinition mouth71 = mouth70.addOrReplaceChild("mouth71", CubeListBuilder.create()
                .texOffs(80, 40).addBox(-1.0F, -0.15F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.034F, -0.15F, -0.034F))
                .texOffs(70, 53).addBox(-1.5F, 0.34F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.12F, -0.16F, 0.1072F))
                .texOffs(108, 42).addBox(-0.5F, 0.74F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.1072F, -0.16F, -0.12F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition mouth72 = mouth71.addOrReplaceChild("mouth72", CubeListBuilder.create()
                .texOffs(82, 49).addBox(-0.5F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.172F, -0.15F, 0.172F))
                .texOffs(48, 56).addBox(-1.0F, 0.34F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.04F, -0.16F, -0.0776F))
                .texOffs(52, 49).addBox(-0.5F, 0.74F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.0776F, -0.16F, -0.04F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.14F, 0.3F, 0.0F));
        PartDefinition thr70 = mouth72.addOrReplaceChild("thr70", CubeListBuilder.create()
                .texOffs(20, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.25F, -0.2F, -0.25F)),
                PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, -0.2F, 0.0F, 0.0F));
        thr70.addOrReplaceChild("thr71", CubeListBuilder.create()
                .texOffs(24, 45).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.325F, -0.2F, -0.325F)),
                PartPose.offset(0.0F, 3.2F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    private static float squeeze(float p) {
        // 0 open, 1 closed, over one cycle of jellyRotation / 2 pi: closes just before the push that the entity gives at .375.
        float u = Mth.positiveModulo(p - 0.26F, 1F);
        return u < 0.16F ? AnimMath.smooth(u / 0.16F) : 1F - AnimMath.smooth((u - 0.16F) / 0.62F);
    }

    public void animate(float age, float phase, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        bell.y += 0.8F - 1.6F * squeeze(phase - 0.06F);
        for (int i = 0; i < 8; i++) {
            flap[i].xRot += 0.2F - 0.85F * squeeze(phase);
        }
        // mouth{i}_{j} and thr{i}_{j}: they follow, later towards the tip
        for (int i = 0; i < mouth.length; i++) {
            for (int j = 0; j < mouth[i].length; j++) {
                ModelPart part = mouth[i][j];
                part.xRot += 0.13F * (0.55F * squeeze(phase - 0.1F - 0.09F * j) - 0.2F) + 0.05F * Mth.sin(t * 0.1F + i * 1.3F - j);
                part.zRot += 0.05F * Mth.sin(t * 0.08F + i * 2.1F - j * 0.8F);
            }
        }
        for (int i = 0; i < thr.length; i++) {
            for (int j = 0; j < thr[i].length; j++) {
                ModelPart part = thr[i][j];
                part.xRot += 0.26F * (0.55F * squeeze(phase - 0.1F - 0.09F * j) - 0.2F) + 0.05F * Mth.sin(t * 0.1F + i * 1.3F - j);
                part.zRot += 0.05F * Mth.sin(t * 0.08F + i * 2.1F - j * 0.8F);
            }
        }
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = ageInTicks - entity.tickCount;
        float phase = 0F;
        if (entity instanceof EntityJellyfish) {
            EntityJellyfish jelly = (EntityJellyfish) entity;
            phase = Mth.lerp(partial, jelly.prevJellyRotation, jelly.jellyRotation) / (2F * Mth.PI);
        }
        animate(ageInTicks, phase, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
