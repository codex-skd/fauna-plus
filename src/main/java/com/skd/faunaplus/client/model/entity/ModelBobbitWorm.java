/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityBobbitWorm;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelBobbitWorm<T extends LivingEntity> extends ModelBAP<T> {

    private static final int N = 10;

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart[] seg = new ModelPart[N];
    private final ModelPart[][] lFoot = new ModelPart[N][2];
    private final ModelPart[][] rFoot = new ModelPart[N][2];
    private final ModelPart[] lJaw = new ModelPart[2];
    private final ModelPart[] rJaw = new ModelPart[2];
    private final ModelPart[] feel = new ModelPart[5];
    private final ModelPart[] feelTip = new ModelPart[5];

    public ModelBobbitWorm(ModelPart root) {
        this.root = root;
        this.seg[0] = root.getChild("seg0");
        for (int i = 1; i < N; i++) {
            this.seg[i] = seg[i - 1].getChild("seg" + i);
        }
        this.head = seg[0].getChild("head");
        for (int i = 0; i < N; i++) {
            this.lFoot[i][0] = seg[i].getChild("lFoot" + i + "0");
            this.lFoot[i][1] = seg[i].getChild("lFoot" + i + "1");
            this.rFoot[i][0] = seg[i].getChild("rFoot" + i + "0");
            this.rFoot[i][1] = seg[i].getChild("rFoot" + i + "1");
        }
        this.lJaw[0] = head.getChild("lJaw0");
        this.lJaw[1] = head.getChild("lJaw1");
        this.rJaw[0] = head.getChild("rJaw0");
        this.rJaw[1] = head.getChild("rJaw1");
        for (int i = 0; i < 5; i++) {
            this.feel[i] = head.getChild("feel" + i);
            this.feelTip[i] = feel[i].getChild("feelTip" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition seg0 = root.addOrReplaceChild("seg0", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.5F, -1.5F, 0.1F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.15F, 0.051F, 0.1F))
                .texOffs(72, 8).addBox(-2.5F, -1.0F, 0.5F, 5.0F, 2.0F, 4.0F, new CubeDeformation(-0.15F, -0.049F, 0.2F))
                .texOffs(108, 14).addBox(-1.5F, 1.051F, 0.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 21.6F, -14.0F));
        seg0.addOrReplaceChild("lFoot00", CubeListBuilder.create()
                .texOffs(54, 31).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(58, 32).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.15F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg0.addOrReplaceChild("lFoot01", CubeListBuilder.create()
                .texOffs(62, 32).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(66, 32).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.15F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg0.addOrReplaceChild("rFoot00", CubeListBuilder.create()
                .texOffs(48, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(52, 37).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.15F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg0.addOrReplaceChild("rFoot01", CubeListBuilder.create()
                .texOffs(68, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(72, 37).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.15F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg1 = seg0.addOrReplaceChild("seg1", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.0F, -1.5F, 0.1F, 4.0F, 3.0F, 5.0F, new CubeDeformation(-0.2F, 0.15F, 0.1F))
                .texOffs(90, 8).addBox(-2.5F, -1.0F, 0.5F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, 0.2F))
                .texOffs(16, 15).addBox(-1.5F, 1.15F, 0.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, -0.2F))
                .texOffs(110, 20).addBox(-2.5F, -2.0F, 1.35F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.1F, -0.25F, -0.25F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg1.addOrReplaceChild("lFoot10", CubeListBuilder.create()
                .texOffs(54, 33).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(58, 34).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.3F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg1.addOrReplaceChild("lFoot11", CubeListBuilder.create()
                .texOffs(62, 34).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(66, 34).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.3F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg1.addOrReplaceChild("rFoot10", CubeListBuilder.create()
                .texOffs(76, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(80, 37).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.3F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg1.addOrReplaceChild("rFoot11", CubeListBuilder.create()
                .texOffs(84, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(88, 37).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.3F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-2.0F, -1.5F, 0.1F, 4.0F, 3.0F, 5.0F, new CubeDeformation(-0.24F, 0.11F, 0.1F))
                .texOffs(108, 8).addBox(-2.5F, -1.0F, 0.5F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, 0.2F))
                .texOffs(32, 15).addBox(-1.5F, 1.15F, 0.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg2.addOrReplaceChild("lFoot20", CubeListBuilder.create()
                .texOffs(16, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(20, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.3F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg2.addOrReplaceChild("lFoot21", CubeListBuilder.create()
                .texOffs(24, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(28, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.3F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg2.addOrReplaceChild("rFoot20", CubeListBuilder.create()
                .texOffs(92, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(96, 37).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.3F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg2.addOrReplaceChild("rFoot21", CubeListBuilder.create()
                .texOffs(100, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(104, 37).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.3F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-2.0F, -1.5F, 0.1F, 4.0F, 3.0F, 5.0F, new CubeDeformation(-0.28F, 0.07F, 0.1F))
                .texOffs(72, 14).addBox(-2.5F, -1.0F, 0.5F, 5.0F, 2.0F, 4.0F, new CubeDeformation(0.0F, 0.05F, 0.2F))
                .texOffs(48, 15).addBox(-1.5F, 1.15F, 0.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg3.addOrReplaceChild("lFoot30", CubeListBuilder.create()
                .texOffs(32, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(36, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.3F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg3.addOrReplaceChild("lFoot31", CubeListBuilder.create()
                .texOffs(40, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(44, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.3F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg3.addOrReplaceChild("rFoot30", CubeListBuilder.create()
                .texOffs(108, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(112, 37).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.3F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg3.addOrReplaceChild("rFoot31", CubeListBuilder.create()
                .texOffs(116, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(120, 37).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.3F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-1.5F, -1.5F, 0.1F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.1625F, 0.0192F, 0.1F))
                .texOffs(90, 14).addBox(-2.5F, -1.0F, 0.5F, 5.0F, 2.0F, 4.0F, new CubeDeformation(-0.1375F, -0.0407F, 0.2F))
                .texOffs(0, 16).addBox(-1.5F, 1.0593F, 0.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(-0.1375F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg4.addOrReplaceChild("lFoot40", CubeListBuilder.create()
                .texOffs(48, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(52, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.1625F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg4.addOrReplaceChild("lFoot41", CubeListBuilder.create()
                .texOffs(70, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(74, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.1625F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg4.addOrReplaceChild("rFoot40", CubeListBuilder.create()
                .texOffs(124, 37).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(0, 38).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.1625F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg4.addOrReplaceChild("rFoot41", CubeListBuilder.create()
                .texOffs(4, 38).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(8, 38).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.1625F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-1.5F, -1.5F, 0.1F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.025F, -0.0315F, 0.1F))
                .texOffs(64, 20).addBox(-2.0F, -1.0F, 0.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.225F, -0.1315F, 0.2F))
                .texOffs(16, 21).addBox(-1.0F, 0.9685F, 0.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.225F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg5.addOrReplaceChild("lFoot50", CubeListBuilder.create()
                .texOffs(78, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(82, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.025F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg5.addOrReplaceChild("lFoot51", CubeListBuilder.create()
                .texOffs(86, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(90, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(2.025F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg5.addOrReplaceChild("rFoot50", CubeListBuilder.create()
                .texOffs(12, 38).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(56, 38).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.025F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg5.addOrReplaceChild("rFoot51", CubeListBuilder.create()
                .texOffs(60, 38).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(64, 38).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-2.025F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg6 = seg5.addOrReplaceChild("seg6", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5F, -1.5F, 0.1F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.1125F, -0.1222F, 0.1F))
                .texOffs(80, 20).addBox(-2.0F, -1.0F, 0.5F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0875F, -0.2222F, 0.2F))
                .texOffs(30, 21).addBox(-1.0F, 0.8778F, 0.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0875F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg6.addOrReplaceChild("lFoot60", CubeListBuilder.create()
                .texOffs(94, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(98, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(1.8875F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg6.addOrReplaceChild("lFoot61", CubeListBuilder.create()
                .texOffs(102, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(106, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(1.8875F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg6.addOrReplaceChild("rFoot60", CubeListBuilder.create()
                .texOffs(16, 39).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(20, 39).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-1.8875F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg6.addOrReplaceChild("rFoot61", CubeListBuilder.create()
                .texOffs(24, 39).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(28, 39).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-1.8875F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg7 = seg6.addOrReplaceChild("seg7", CubeListBuilder.create()
                .texOffs(0, 8).addBox(-1.5F, -1.5F, 0.1F, 3.0F, 3.0F, 5.0F, new CubeDeformation(-0.25F, -0.213F, 0.1F))
                .texOffs(86, 26).addBox(-2.0F, -0.5F, 0.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.05F, 0.187F, 0.2F))
                .texOffs(44, 21).addBox(-1.0F, 0.787F, 0.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg7.addOrReplaceChild("lFoot70", CubeListBuilder.create()
                .texOffs(110, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(114, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(1.75F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg7.addOrReplaceChild("lFoot71", CubeListBuilder.create()
                .texOffs(118, 35).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(122, 35).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(1.75F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg7.addOrReplaceChild("rFoot70", CubeListBuilder.create()
                .texOffs(32, 39).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(36, 39).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-1.75F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg7.addOrReplaceChild("rFoot71", CubeListBuilder.create()
                .texOffs(40, 39).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(44, 39).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-1.75F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg8 = seg7.addOrReplaceChild("seg8", CubeListBuilder.create()
                .texOffs(44, 8).addBox(-1.0F, -1.0F, 0.1F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.1125F, 0.1963F, 0.1F))
                .texOffs(102, 26).addBox(-2.0F, -0.5F, 0.5F, 4.0F, 1.0F, 4.0F, new CubeDeformation(-0.1875F, 0.0963F, 0.2F))
                .texOffs(0, 22).addBox(-1.0F, 0.6963F, 0.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.1875F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg8.addOrReplaceChild("lFoot80", CubeListBuilder.create()
                .texOffs(0, 36).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(4, 36).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(1.6125F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg8.addOrReplaceChild("lFoot81", CubeListBuilder.create()
                .texOffs(8, 36).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(12, 36).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(1.6125F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg8.addOrReplaceChild("rFoot80", CubeListBuilder.create()
                .texOffs(48, 39).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(52, 39).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-1.6125F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg8.addOrReplaceChild("rFoot81", CubeListBuilder.create()
                .texOffs(68, 39).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(72, 39).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-1.6125F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        PartDefinition seg9 = seg8.addOrReplaceChild("seg9", CubeListBuilder.create()
                .texOffs(58, 8).addBox(-1.0F, -1.0F, 0.1F, 2.0F, 2.0F, 5.0F, new CubeDeformation(-0.025F, 0.1055F, 0.1F))
                .texOffs(14, 27).addBox(-1.5F, -0.5F, 0.5F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.175F, 0.0055F, 0.2F))
                .texOffs(58, 26).addBox(-0.5F, 0.6055F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.175F, -0.2F, -0.2F)),
                PartPose.offset(0.0F, 0.0F, 5.0F));
        seg9.addOrReplaceChild("lFoot90", CubeListBuilder.create()
                .texOffs(56, 36).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(60, 36).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(1.475F, 0.5F, 1.3F, 0.0F, 0.0F, 0.25F));
        seg9.addOrReplaceChild("lFoot91", CubeListBuilder.create()
                .texOffs(64, 36).addBox(0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(16, 37).addBox(1.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(1.475F, 0.5F, 3.8F, 0.0F, 0.0F, 0.25F));
        seg9.addOrReplaceChild("rFoot90", CubeListBuilder.create()
                .texOffs(76, 39).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(80, 39).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-1.475F, 0.5F, 1.3F, 0.0F, 0.0F, -0.25F));
        seg9.addOrReplaceChild("rFoot91", CubeListBuilder.create()
                .texOffs(84, 39).addBox(-1.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F, -0.1F, 0.0F))
                .texOffs(88, 39).addBox(-2.2F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, -0.4F, -0.1F)),
                PartPose.offsetAndRotation(-1.475F, 0.5F, 3.8F, 0.0F, 0.0F, -0.25F));
        seg9.addOrReplaceChild("tailL", CubeListBuilder.create()
                .texOffs(0, 32).addBox(-0.5F, -0.5F, 0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.25F, 0.2F)),
                PartPose.offsetAndRotation(0.6F, 0.0F, 5.0F, 0.0F, 0.3F, 0.0F));
        seg9.addOrReplaceChild("tailR", CubeListBuilder.create()
                .texOffs(8, 32).addBox(-0.5F, -0.5F, 0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F, -0.25F, 0.2F)),
                PartPose.offsetAndRotation(-0.6F, 0.0F, 5.0F, 0.0F, -0.3F, 0.0F));
        PartDefinition head = seg0.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(96, 20).addBox(-2.0F, -1.6F, -2.8F, 4.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F, -0.1F, 0.2F))
                .texOffs(70, 26).addBox(-2.5F, -1.05F, -2.6F, 5.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F, -0.15F, -0.2F))
                .texOffs(16, 32).addBox(-1.5F, -1.0F, -3.55F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F, 0.0F, -0.25F))
                .texOffs(54, 27).addBox(1.45F, -1.95F, -2.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.15F))
                .texOffs(54, 29).addBox(-2.45F, -1.95F, -2.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.15F)),
                PartPose.offset(0.0F, -0.1F, 0.2F));
        PartDefinition lJaw0 = head.addOrReplaceChild("lJaw0", CubeListBuilder.create()
                .texOffs(16, 8).addBox(-0.5F, -0.5F, -5.45F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, 0.1F, -0.05F))
                .texOffs(28, 37).addBox(-1.35F, -0.5F, -2.04F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F))
                .texOffs(32, 37).addBox(-1.35F, -0.5F, -3.34F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F))
                .texOffs(36, 37).addBox(-1.35F, -0.5F, -4.64F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(1.4F, 0.0F, -2.8F, 0.0F, -1.05F, 0.0F));
        lJaw0.addOrReplaceChild("lHook0", CubeListBuilder.create()
                .texOffs(110, 31).addBox(-0.5F, -0.5F, -2.785F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F, 0.004F, 0.185F))
                .texOffs(20, 37).addBox(-0.5F, -0.5F, -3.92F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F, -0.14F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -5.2F, 0.0F, 1.0F, 0.0F));
        PartDefinition lJaw1 = head.addOrReplaceChild("lJaw1", CubeListBuilder.create()
                .texOffs(118, 26).addBox(-0.5F, -0.52F, -3.47F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, -0.12F, -0.07F))
                .texOffs(40, 37).addBox(-1.15F, -0.5F, -1.34F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F))
                .texOffs(44, 37).addBox(-1.15F, -0.5F, -2.64F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(1.4F, 0.9F, -2.8F, 0.0F, -1.05F, 0.0F));
        lJaw1.addOrReplaceChild("lHook1", CubeListBuilder.create()
                .texOffs(24, 32).addBox(-0.5F, -0.52F, -1.735F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.164F, -0.184F, 0.135F))
                .texOffs(24, 37).addBox(-0.5F, -0.5F, -2.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.26F, -0.26F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.2F, 0.0F, 1.0F, 0.0F));
        PartDefinition rJaw0 = head.addOrReplaceChild("rJaw0", CubeListBuilder.create()
                .texOffs(30, 8).addBox(-0.5F, -0.5F, -5.45F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.1F, 0.1F, -0.05F))
                .texOffs(100, 39).addBox(0.35F, -0.5F, -2.04F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F))
                .texOffs(104, 39).addBox(0.35F, -0.5F, -3.34F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F))
                .texOffs(108, 39).addBox(0.35F, -0.5F, -4.64F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(-1.4F, 0.0F, -2.8F, 0.0F, 1.05F, 0.0F));
        rJaw0.addOrReplaceChild("rHook0", CubeListBuilder.create()
                .texOffs(118, 31).addBox(-0.5F, -0.5F, -2.785F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F, 0.004F, 0.185F))
                .texOffs(92, 39).addBox(-0.5F, -0.5F, -3.92F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F, -0.14F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -5.2F, 0.0F, -1.0F, 0.0F));
        PartDefinition rJaw1 = head.addOrReplaceChild("rJaw1", CubeListBuilder.create()
                .texOffs(28, 27).addBox(-0.5F, -0.52F, -3.47F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F, -0.12F, -0.07F))
                .texOffs(112, 39).addBox(0.15F, -0.5F, -1.34F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F))
                .texOffs(116, 39).addBox(0.15F, -0.5F, -2.64F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F, -0.2F, -0.15F)),
                PartPose.offsetAndRotation(-1.4F, 0.9F, -2.8F, 0.0F, 1.05F, 0.0F));
        rJaw1.addOrReplaceChild("rHook1", CubeListBuilder.create()
                .texOffs(30, 32).addBox(-0.5F, -0.52F, -1.735F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.164F, -0.184F, 0.135F))
                .texOffs(96, 39).addBox(-0.5F, -0.5F, -2.82F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.26F, -0.26F, 0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.2F, 0.0F, -1.0F, 0.0F));
        PartDefinition feel0 = head.addOrReplaceChild("feel0", CubeListBuilder.create()
                .texOffs(38, 27).addBox(-0.5F, -0.5F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(-1.6F, -1.4F, -1.6F, -0.71F, 0.84F, 0.0F));
        feel0.addOrReplaceChild("feelTip0", CubeListBuilder.create()
                .texOffs(70, 31).addBox(-0.495F, -0.495F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.275F, -0.275F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition feel1 = head.addOrReplaceChild("feel1", CubeListBuilder.create()
                .texOffs(46, 27).addBox(-0.5F, -0.5F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(-0.8F, -1.4F, -1.6F, -0.83F, 0.42F, 0.0F));
        feel1.addOrReplaceChild("feelTip1", CubeListBuilder.create()
                .texOffs(78, 31).addBox(-0.495F, -0.495F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.275F, -0.275F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition feel2 = head.addOrReplaceChild("feel2", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-0.5F, -0.5F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -1.4F, -1.6F, -0.95F, 0.0F, 0.0F));
        feel2.addOrReplaceChild("feelTip2", CubeListBuilder.create()
                .texOffs(86, 31).addBox(-0.495F, -0.495F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.275F, -0.275F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition feel3 = head.addOrReplaceChild("feel3", CubeListBuilder.create()
                .texOffs(38, 31).addBox(-0.5F, -0.5F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(0.8F, -1.4F, -1.6F, -0.83F, -0.42F, 0.0F));
        feel3.addOrReplaceChild("feelTip3", CubeListBuilder.create()
                .texOffs(94, 31).addBox(-0.495F, -0.495F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.275F, -0.275F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.3F, 0.0F, 0.0F));
        PartDefinition feel4 = head.addOrReplaceChild("feel4", CubeListBuilder.create()
                .texOffs(46, 31).addBox(-0.5F, -0.5F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, 0.1F)),
                PartPose.offsetAndRotation(1.6F, -1.4F, -1.6F, -0.71F, -0.84F, 0.0F));
        feel4.addOrReplaceChild("feelTip4", CubeListBuilder.create()
                .texOffs(102, 31).addBox(-0.495F, -0.495F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.275F, -0.275F, 0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.3F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, float buried, float attack, float held, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float out = 1F - buried;
        float w = t * 0.12F;
        // free: the bend travels backwards and the feet follow it
        for (int i = 0; i < N; i++) {
            seg[i].yRot += (0.12F + 0.03F * i) * Mth.sin(w - i * 0.8F) * out;
            for (int side = 0; side < 2; side++) {
                float s = side == 0 ? 1F : -1F;
                ModelPart[][] feet = side == 0 ? lFoot : rFoot;
                for (int j = 0; j < 2; j++) {
                    float a = 2F * w - (i + j * 0.5F) * 0.9F + (s > 0F ? 0F : Mth.PI);
                    feet[i][j].yRot += 0.35F * Mth.sin(a) * (out + 0.35F * buried);
                    feet[i][j].zRot -= s * 0.2F * Math.max(0F, Mth.cos(a)) * out;
                }
            }
        }
        head.yRot -= 0.16F * Mth.sin(w) * out;
        // in the burrow: only the front rises from the sand
        ModelPart n = seg[0];
        n.y += (12.5F + 0.3F * Mth.sin(t * 0.06F) - n.y) * buried;
        n.z += (-3F - n.z) * buried;
        n.xRot += (-1.05F + 0.05F * Mth.sin(t * 0.06F)) * buried;
        n.yRot += 0.08F * Mth.sin(t * 0.045F) * buried;
        seg[1].xRot -= 0.4F * buried;
        seg[2].xRot -= 0.1F * buried;
        head.xRot += 0.75F * buried;
        // the bite: wide open, shut at once, held, open again
        float shut = attack > 0F ? AnimMath.smooth((20F - attack) / 2F) * AnimMath.smooth(attack / 5F) : 0F;
        float jerk = shut * buried;
        n.y += (-3F * shut + 2.5F * held) * buried;
        n.z -= 2.5F * jerk;
        head.xRot -= 0.2F * jerk;
        head.zRot += 0.25F * Mth.sin(t * 0.8F) * held;
        float wide = 0.35F * buried + 0.15F * (attack >= 20F ? 1F : 0F);
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart[] jaws = side == 0 ? lJaw : rJaw;
            for (int j = 0; j < 2; j++) {
                jaws[j].yRot += -s * (wide + 0.05F * Mth.sin(t * 0.1F + j + s)) * (1F - shut) + s * 0.75F * shut;
            }
        }
        for (int i = 0; i < 5; i++) {
            feel[i].xRot += 0.16F * Mth.sin(t * 0.13F + i * 1.3F);
            feel[i].yRot += 0.1F * Mth.sin(t * 0.09F + i * 2.1F);
            feelTip[i].xRot += 0.2F * Mth.sin(t * 0.13F + i * 1.3F - 0.7F);
        }
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float buried = 0F;
        float held = 0F;
        float attack = 0F;
        float partial = ageInTicks - entity.tickCount;
        if (entity instanceof EntityBobbitWorm) {
            EntityBobbitWorm worm = (EntityBobbitWorm) entity;
            buried = AnimMath.smooth(worm.getBuriedAmount(partial));
            held = AnimMath.smooth(worm.getHeldAmount(partial));
            int s = worm.getAttackState();
            attack = s >= 19 ? 20F : s > 0 ? (s + 1 - partial) * 20F / 19F : 0F;
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, buried, attack, held, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
