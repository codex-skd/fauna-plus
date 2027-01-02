/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityNautilus;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelNautilus<T extends LivingEntity> extends ModelBAP<T> {

    private static final int NT = 23;
    private static final float CY = 15.5F;
    private static final float CZ = 2.5F;

    private final ModelPart root;
    private final ModelPart shell;
    private final ModelPart head;
    private final ModelPart hood;
    private final ModelPart siphon;
    private final ModelPart[] tentA = new ModelPart[NT];
    private final ModelPart[] tentC = new ModelPart[NT];

    public ModelNautilus(ModelPart root) {
        this.root = root;
        this.shell = root.getChild("shell");
        this.head = shell.getChild("head");
        this.hood = head.getChild("hood");
        this.siphon = head.getChild("siphon");
        for (int k = 0; k < NT; k++) {
            this.tentA[k] = head.getChild("t" + k + "0");
            this.tentC[k] = tentA[k].getChild("t" + k + "1");
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition shell = root.addOrReplaceChild("shell", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5F, 13.6185F, -4.5F, 5.0F, 2.0F, 14.0F, new CubeDeformation(-0.2F, -0.1985F, 0.1475F))
                .texOffs(38, 0).addBox(-2.5F, 15.3815F, -4.5F, 5.0F, 2.0F, 14.0F, new CubeDeformation(-0.2F, -0.1985F, 0.1475F))
                .texOffs(76, 0).addBox(-2.5F, 11.9455F, -4.0F, 5.0F, 2.0F, 13.0F, new CubeDeformation(-0.2F, -0.2485F, 0.2321F))
                .texOffs(76, 15).addBox(-2.5F, 17.0545F, -4.0F, 5.0F, 2.0F, 13.0F, new CubeDeformation(-0.2F, -0.2485F, 0.2321F))
                .texOffs(72, 30).addBox(-2.5F, 10.9198F, -3.5F, 5.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F, 0.1942F, -0.0745F))
                .texOffs(0, 43).addBox(-2.5F, 19.0802F, -3.5F, 5.0F, 1.0F, 12.0F, new CubeDeformation(-0.2F, 0.1942F, -0.0745F))
                .texOffs(98, 43).addBox(-2.5F, 9.65F, -2.5F, 5.0F, 1.0F, 10.0F, new CubeDeformation(-0.2F, 0.0755F, -0.2255F))
                .texOffs(98, 54).addBox(-2.5F, 20.35F, -2.5F, 5.0F, 1.0F, 10.0F, new CubeDeformation(-0.2F, 0.0755F, -0.2255F))
                .texOffs(54, 75).addBox(-2.5F, 8.6712F, -1.0F, 5.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, -0.0967F, -0.154F))
                .texOffs(78, 82).addBox(-2.5F, 21.3288F, -1.0F, 5.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, -0.0967F, -0.154F))
                .texOffs(58, 95).addBox(-2.5F, 8.0602F, 1.0F, 5.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2923F, 0.2231F))
                .texOffs(0, 96).addBox(-2.5F, 21.9398F, 1.0F, 5.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2923F, 0.2231F))
                .texOffs(0, 16).addBox(-3.5F, 13.6266F, -3.5F, 7.0F, 2.0F, 12.0F, new CubeDeformation(-0.2F, -0.1266F, 0.1369F))
                .texOffs(38, 16).addBox(-3.5F, 15.3734F, -3.5F, 7.0F, 2.0F, 12.0F, new CubeDeformation(-0.2F, -0.1266F, 0.1369F))
                .texOffs(0, 30).addBox(-3.5F, 11.9506F, -3.0F, 7.0F, 2.0F, 11.0F, new CubeDeformation(-0.2F, -0.1974F, 0.1397F))
                .texOffs(36, 30).addBox(-3.5F, 17.0494F, -3.0F, 7.0F, 2.0F, 11.0F, new CubeDeformation(-0.2F, -0.1974F, 0.1397F))
                .texOffs(0, 56).addBox(-3.5F, 10.9812F, -2.0F, 7.0F, 1.0F, 9.0F, new CubeDeformation(-0.2F, 0.1668F, 0.1856F))
                .texOffs(32, 56).addBox(-3.5F, 19.0188F, -2.0F, 7.0F, 1.0F, 9.0F, new CubeDeformation(-0.2F, 0.1668F, 0.1856F))
                .texOffs(84, 74).addBox(-3.5F, 9.8373F, -1.0F, 7.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, -0.023F, -0.148F))
                .texOffs(0, 75).addBox(-3.5F, 20.1627F, -1.0F, 7.0F, 1.0F, 7.0F, new CubeDeformation(-0.2F, -0.023F, -0.148F))
                .texOffs(108, 94).addBox(-3.5F, 9.1117F, 1.0F, 7.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2514F, 0.2467F))
                .texOffs(38, 95).addBox(-3.5F, 20.8883F, 1.0F, 7.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2514F, 0.2467F))
                .texOffs(64, 43).addBox(-4.0F, 13.6592F, -2.0F, 8.0F, 2.0F, 9.0F, new CubeDeformation(0.0F, -0.1992F, 0.2271F))
                .texOffs(64, 54).addBox(-4.0F, 15.3408F, -2.0F, 8.0F, 2.0F, 9.0F, new CubeDeformation(0.0F, -0.1992F, 0.2271F))
                .texOffs(84, 65).addBox(-4.0F, 12.6365F, -1.5F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F, 0.2218F, 0.1569F))
                .texOffs(0, 66).addBox(-4.0F, 17.3635F, -1.5F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F, 0.2218F, 0.1569F))
                .texOffs(0, 83).addBox(-4.0F, 11.3788F, -0.5F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.0358F, 0.0854F))
                .texOffs(28, 83).addBox(-4.0F, 18.6212F, -0.5F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F, 0.0358F, 0.0854F))
                .texOffs(86, 94).addBox(-4.0F, 10.558F, 1.0F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.2149F, 0.1417F))
                .texOffs(16, 95).addBox(-4.0F, 19.402F, 1.0F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F, -0.2549F, 0.1417F))
                .texOffs(56, 83).addBox(-3.0F, 9.9F, -3.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, 0.2F, 0.0F))
                .texOffs(28, 75).addBox(-3.5F, 11.1F, -4.92F, 7.0F, 2.0F, 6.0F, new CubeDeformation(0.2F, 0.2F, -0.02F))
                .texOffs(34, 43).addBox(-4.0F, 12.9F, -5.9F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.2F, 0.0F, 0.0F))
                .texOffs(32, 66).addBox(-3.5F, 18.46F, -5.3F, 7.0F, 2.0F, 7.0F, new CubeDeformation(0.2F, -0.24F, -0.2F))
                .texOffs(102, 88).addBox(-3.0F, 20.3F, -3.3F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, 0.06F, 0.0F))
                .texOffs(112, 74).addBox(-3.5F, 13.1F, -6.4F, 7.0F, 7.0F, 1.0F, new CubeDeformation(-0.1F, 0.0F, -0.3F)),
                PartPose.ZERO);
        PartDefinition head = shell.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(64, 65).addBox(-3.0F, -2.8F, -2.6F, 6.0F, 6.0F, 4.0F, new CubeDeformation(-0.2F, -0.2F, 0.0F)),
                PartPose.offset(0.0F, 16.3F, -5.5F));
        head.addOrReplaceChild("hood", CubeListBuilder.create()
                .texOffs(102, 82).addBox(-3.0F, -0.8F, -4.4F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.1F, 0.2F, 0.2F))
                .texOffs(56, 89).addBox(-2.5F, -1.6F, -3.8F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.24F, 0.0F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, -2.8F, 0.6F, 0.24F, 0.0F, 0.0F));
        head.addOrReplaceChild("lEye", CubeListBuilder.create()
                .texOffs(0, 90).addBox(-0.2F, -1.5F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, -0.1F, -0.1F))
                .texOffs(48, 107).addBox(0.35F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, -0.1F))
                .texOffs(52, 107).addBox(0.32F, 0.33F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.42F, 0.03F, -0.3F)),
                PartPose.offset(2.8F, -0.6F, -0.6F));
        head.addOrReplaceChild("rEye", CubeListBuilder.create()
                .texOffs(8, 90).addBox(-0.8F, -1.5F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, -0.1F, -0.1F))
                .texOffs(56, 107).addBox(-1.35F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F, -0.1F, -0.1F))
                .texOffs(60, 107).addBox(-1.38F, 0.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.42F, 0.05F, -0.3F)),
                PartPose.offset(-2.8F, -0.6F, -0.6F));
        PartDefinition t00 = head.addOrReplaceChild("t00", CubeListBuilder.create()
                .texOffs(74, 95).addBox(-0.5F, -0.5F, -2.45F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, -0.15F)),
                PartPose.offsetAndRotation(-2.2F, -1.4F, -2.4F, -0.34F, 0.42F, 0.0F));
        t00.addOrReplaceChild("t01", CubeListBuilder.create()
                .texOffs(82, 98).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, 0.16F, -0.12F, 0.0F));
        PartDefinition t10 = head.addOrReplaceChild("t10", CubeListBuilder.create()
                .texOffs(120, 102).addBox(-0.5F, -0.5F, -2.66F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, 0.06F)),
                PartPose.offsetAndRotation(-1.32F, -1.4F, -2.4F, -0.34F, 0.252F, 0.0F));
        t10.addOrReplaceChild("t11", CubeListBuilder.create()
                .texOffs(16, 103).addBox(-0.5F, -0.5F, -2.71F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, 0.01F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.72F, 0.16F, -0.072F, 0.0F));
        PartDefinition t20 = head.addOrReplaceChild("t20", CubeListBuilder.create()
                .texOffs(46, 90).addBox(-0.5F, -0.5F, -3.37F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.125F, -0.125F, -0.23F)),
                PartPose.offsetAndRotation(-0.44F, -1.4F, -2.4F, -0.34F, 0.084F, 0.0F));
        t20.addOrReplaceChild("t21", CubeListBuilder.create()
                .texOffs(64, 103).addBox(-0.5F, -0.5F, -2.92F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, 0.22F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.14F, 0.16F, -0.024F, 0.0F));
        PartDefinition t30 = head.addOrReplaceChild("t30", CubeListBuilder.create()
                .texOffs(72, 103).addBox(-0.5F, -0.5F, -2.57F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, -0.03F)),
                PartPose.offsetAndRotation(0.44F, -1.4F, -2.4F, -0.34F, -0.084F, 0.0F));
        t30.addOrReplaceChild("t31", CubeListBuilder.create()
                .texOffs(0, 104).addBox(-0.5F, -0.5F, -2.62F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, -0.08F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.54F, 0.16F, 0.024F, 0.0F));
        PartDefinition t40 = head.addOrReplaceChild("t40", CubeListBuilder.create()
                .texOffs(8, 104).addBox(-0.5F, -0.5F, -2.66F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, 0.06F)),
                PartPose.offsetAndRotation(1.32F, -1.4F, -2.4F, -0.34F, -0.252F, 0.0F));
        t40.addOrReplaceChild("t41", CubeListBuilder.create()
                .texOffs(80, 106).addBox(-0.5F, -0.5F, -2.71F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, 0.01F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.72F, 0.16F, 0.072F, 0.0F));
        PartDefinition t50 = head.addOrReplaceChild("t50", CubeListBuilder.create()
                .texOffs(88, 106).addBox(-0.5F, -0.5F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, 0.15F)),
                PartPose.offsetAndRotation(2.2F, -1.4F, -2.4F, -0.34F, -0.42F, 0.0F));
        t50.addOrReplaceChild("t51", CubeListBuilder.create()
                .texOffs(96, 106).addBox(-0.5F, -0.5F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.9F, 0.16F, 0.12F, 0.0F));
        PartDefinition t60 = head.addOrReplaceChild("t60", CubeListBuilder.create()
                .texOffs(104, 106).addBox(-0.5F, -0.52F, -2.45F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(-2.4F, 0.1F, -2.4F, -0.08F, 0.42F, 0.0F));
        t60.addOrReplaceChild("t61", CubeListBuilder.create()
                .texOffs(112, 106).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.164F, -0.164F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, 0.1F, -0.12F, 0.0F));
        PartDefinition t70 = head.addOrReplaceChild("t70", CubeListBuilder.create()
                .texOffs(120, 106).addBox(-0.5F, -0.5F, -2.65F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.14F, 0.05F)),
                PartPose.offsetAndRotation(-1.6F, 0.1F, -2.4F, -0.08F, 0.28F, 0.0F));
        t70.addOrReplaceChild("t71", CubeListBuilder.create()
                .texOffs(16, 107).addBox(-0.5F, -0.5F, -2.7F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.164F, -0.164F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.7F, 0.1F, -0.08F, 0.0F));
        PartDefinition t80 = head.addOrReplaceChild("t80", CubeListBuilder.create()
                .texOffs(76, 90).addBox(-0.5F, -0.5F, -3.35F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, -0.1F, -0.25F)),
                PartPose.offsetAndRotation(-0.8F, 0.1F, -2.4F, -0.08F, 0.14F, 0.0F));
        t80.addOrReplaceChild("t81", CubeListBuilder.create()
                .texOffs(24, 107).addBox(-0.5F, -0.5F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.164F, -0.164F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.1F, 0.1F, -0.04F, 0.0F));
        PartDefinition t90 = head.addOrReplaceChild("t90", CubeListBuilder.create()
                .texOffs(32, 107).addBox(-0.5F, -0.48F, -2.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, -2.4F, -0.08F, 0.0F, 0.0F));
        t90.addOrReplaceChild("t91", CubeListBuilder.create()
                .texOffs(40, 107).addBox(-0.5F, -0.5F, -2.65F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.164F, -0.164F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.6F, 0.1F, 0.0F, 0.0F));
        PartDefinition t100 = head.addOrReplaceChild("t100", CubeListBuilder.create()
                .texOffs(90, 98).addBox(-0.5F, -0.48F, -2.7F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.16F, 0.1F)),
                PartPose.offsetAndRotation(0.8F, 0.1F, -2.4F, -0.08F, -0.14F, 0.0F));
        t100.addOrReplaceChild("t101", CubeListBuilder.create()
                .texOffs(98, 98).addBox(-0.5F, -0.5F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.164F, -0.164F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, 0.1F, 0.04F, 0.0F));
        PartDefinition t110 = head.addOrReplaceChild("t110", CubeListBuilder.create()
                .texOffs(106, 98).addBox(-0.5F, -0.5F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.1F, 0.2F)),
                PartPose.offsetAndRotation(1.6F, 0.1F, -2.4F, -0.08F, -0.28F, 0.0F));
        t110.addOrReplaceChild("t111", CubeListBuilder.create()
                .texOffs(114, 98).addBox(-0.5F, -0.5F, -2.85F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.164F, -0.164F, 0.15F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.1F, 0.08F, 0.0F));
        PartDefinition t120 = head.addOrReplaceChild("t120", CubeListBuilder.create()
                .texOffs(16, 99).addBox(-0.5F, -0.52F, -2.45F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F, -0.16F, -0.15F)),
                PartPose.offsetAndRotation(2.4F, 0.1F, -2.4F, -0.08F, -0.42F, 0.0F));
        t120.addOrReplaceChild("t121", CubeListBuilder.create()
                .texOffs(24, 99).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.164F, -0.164F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, 0.1F, 0.12F, 0.0F));
        PartDefinition t130 = head.addOrReplaceChild("t130", CubeListBuilder.create()
                .texOffs(32, 99).addBox(-0.5F, -0.5F, -2.45F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, -0.15F)),
                PartPose.offsetAndRotation(-2.2F, 1.5F, -2.4F, 0.18F, 0.42F, 0.0F));
        t130.addOrReplaceChild("t131", CubeListBuilder.create()
                .texOffs(40, 99).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, 0.04F, -0.12F, 0.0F));
        PartDefinition t140 = head.addOrReplaceChild("t140", CubeListBuilder.create()
                .texOffs(48, 99).addBox(-0.5F, -0.5F, -2.66F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, 0.06F)),
                PartPose.offsetAndRotation(-1.32F, 1.5F, -2.4F, 0.18F, 0.252F, 0.0F));
        t140.addOrReplaceChild("t141", CubeListBuilder.create()
                .texOffs(56, 99).addBox(-0.5F, -0.5F, -2.71F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, 0.01F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.72F, 0.04F, -0.072F, 0.0F));
        PartDefinition t150 = head.addOrReplaceChild("t150", CubeListBuilder.create()
                .texOffs(26, 90).addBox(-0.5F, -0.5F, -3.37F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.125F, -0.125F, -0.23F)),
                PartPose.offsetAndRotation(-0.44F, 1.5F, -2.4F, 0.18F, 0.084F, 0.0F));
        t150.addOrReplaceChild("t151", CubeListBuilder.create()
                .texOffs(64, 99).addBox(-0.5F, -0.5F, -2.92F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, 0.22F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.14F, 0.04F, -0.024F, 0.0F));
        PartDefinition t160 = head.addOrReplaceChild("t160", CubeListBuilder.create()
                .texOffs(72, 99).addBox(-0.5F, -0.5F, -2.57F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, -0.03F)),
                PartPose.offsetAndRotation(0.44F, 1.5F, -2.4F, 0.18F, -0.084F, 0.0F));
        t160.addOrReplaceChild("t161", CubeListBuilder.create()
                .texOffs(0, 100).addBox(-0.5F, -0.5F, -2.62F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, -0.08F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.54F, 0.04F, 0.024F, 0.0F));
        PartDefinition t170 = head.addOrReplaceChild("t170", CubeListBuilder.create()
                .texOffs(8, 100).addBox(-0.5F, -0.5F, -2.66F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, 0.06F)),
                PartPose.offsetAndRotation(1.32F, 1.5F, -2.4F, 0.18F, -0.252F, 0.0F));
        t170.addOrReplaceChild("t171", CubeListBuilder.create()
                .texOffs(80, 102).addBox(-0.5F, -0.5F, -2.71F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, 0.01F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.72F, 0.04F, 0.072F, 0.0F));
        PartDefinition t180 = head.addOrReplaceChild("t180", CubeListBuilder.create()
                .texOffs(88, 102).addBox(-0.5F, -0.5F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.125F, -0.125F, 0.15F)),
                PartPose.offsetAndRotation(2.2F, 1.5F, -2.4F, 0.18F, -0.42F, 0.0F));
        t180.addOrReplaceChild("t181", CubeListBuilder.create()
                .texOffs(96, 102).addBox(-0.5F, -0.5F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.185F, -0.185F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.9F, 0.04F, 0.12F, 0.0F));
        PartDefinition t190 = head.addOrReplaceChild("t190", CubeListBuilder.create()
                .texOffs(104, 102).addBox(-0.5F, -0.5F, -2.45F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.15F, -0.15F)),
                PartPose.offsetAndRotation(-1.5F, 2.6F, -2.4F, 0.44F, 0.42F, 0.0F));
        t190.addOrReplaceChild("t191", CubeListBuilder.create()
                .texOffs(112, 102).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.206F, -0.206F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, -0.02F, -0.12F, 0.0F));
        PartDefinition t200 = head.addOrReplaceChild("t200", CubeListBuilder.create()
                .texOffs(24, 103).addBox(-0.5F, -0.5F, -2.7F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.15F, 0.1F)),
                PartPose.offsetAndRotation(-0.5F, 2.6F, -2.4F, 0.44F, 0.14F, 0.0F));
        t200.addOrReplaceChild("t201", CubeListBuilder.create()
                .texOffs(32, 103).addBox(-0.5F, -0.5F, -2.75F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.206F, -0.206F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.8F, -0.02F, -0.04F, 0.0F));
        PartDefinition t210 = head.addOrReplaceChild("t210", CubeListBuilder.create()
                .texOffs(36, 90).addBox(-0.5F, -0.5F, -3.35F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F, -0.15F, -0.25F)),
                PartPose.offsetAndRotation(0.5F, 2.6F, -2.4F, 0.44F, -0.14F, 0.0F));
        t210.addOrReplaceChild("t211", CubeListBuilder.create()
                .texOffs(40, 103).addBox(-0.5F, -0.5F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.206F, -0.206F, 0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.1F, -0.02F, 0.04F, 0.0F));
        PartDefinition t220 = head.addOrReplaceChild("t220", CubeListBuilder.create()
                .texOffs(48, 103).addBox(-0.5F, -0.5F, -2.45F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F, -0.15F, -0.15F)),
                PartPose.offsetAndRotation(1.5F, 2.6F, -2.4F, 0.44F, -0.42F, 0.0F));
        t220.addOrReplaceChild("t221", CubeListBuilder.create()
                .texOffs(56, 103).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.206F, -0.206F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, -0.02F, 0.12F, 0.0F));
        head.addOrReplaceChild("siphon", CubeListBuilder.create()
                .texOffs(16, 90).addBox(-1.0F, -1.0F, -2.6F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F, -0.2F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 3.0F, -1.6F, 0.35F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, float hide, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float out = 1F - hide;
        float go = AnimMath.smooth(amount * 5F);
        // two puffs of the siphon, each tips the shell back
        float puff = Math.max(AnimMath.pulse(t, 60F, 12F, 10F), AnimMath.pulse(t, 60F, 42F, 10F));
        float rock = (0.05F + 0.05F * go) * Mth.sin(t * 0.2094F - 1F);
        ModelPart b = shell;
        b.xRot += rock; // turns about the centre of the coil, not about the ground
        b.y += 0.7F * Mth.sin(t * 0.05F) + CY * (1F - Mth.cos(rock)) + CZ * Mth.sin(rock);
        b.z += CZ * (1F - Mth.cos(rock)) - CY * Mth.sin(rock);
        siphon.xRot -= 0.25F * puff * out;
        siphon.z += 2F * hide;
        head.z += 1.4F * hide;
        hood.z -= 2.4F * hide;
        hood.xRot += 0.05F * Mth.sin(t * 0.1F) * out + 1.2F * hide;
        for (int k = 0; k < NT; k++) {
            ModelPart a = tentA[k];
            ModelPart c = tentC[k];
            a.xRot += 0.1F * Mth.sin(t * 0.07F + k * 1.7F) - 0.12F * go;
            a.yRot += 0.1F * Mth.sin(t * 0.06F + k * 2.3F);
            c.xRot += 0.2F * Mth.sin(t * 0.11F + k * 1.7F - 0.8F);
            // straight and short, to fit behind the hood
            a.xRot *= 1F - 0.7F * hide;
            a.yRot *= 1F - 0.7F * hide;
            c.xRot *= 1F - 0.7F * hide;
            c.yRot *= 1F - 0.7F * hide;
            a.z += 4.2F * hide;
            c.z += 2.5F * hide;
        }
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float hide = 0F;
        float partial = ageInTicks - entity.tickCount;
        if (entity instanceof EntityNautilus) {
            hide = AnimMath.smooth(((EntityNautilus) entity).getHideAmount(partial));
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, hide, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
