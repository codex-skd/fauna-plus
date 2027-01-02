/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.EntityOctopus;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ModelOctopus<T extends EntityOctopus> extends ModelBAP<T> {

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart mantle;
    private final ModelPart lEye;
    private final ModelPart rEye;
    private final ModelPart siphon;
    private final ModelPart[][] lArm = new ModelPart[4][5];
    private final ModelPart[][] rArm = new ModelPart[4][5];
    private final ModelPart[] lWeb = new ModelPart[4];
    private final ModelPart[] rWeb = new ModelPart[4];
    private float partialTick;

    public ModelOctopus(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.mantle = head.getChild("mantle");
        this.lEye = head.getChild("lEye");
        this.rEye = head.getChild("rEye");
        this.siphon = head.getChild("siphon");
        for (int i = 0; i < 4; i++) {
            this.lArm[i][0] = head.getChild("lArm" + i + "0");
            this.rArm[i][0] = head.getChild("rArm" + i + "0");
            for (int j = 1; j < 5; j++) {
                this.lArm[i][j] = lArm[i][j - 1].getChild("lArm" + i + j);
                this.rArm[i][j] = rArm[i][j - 1].getChild("rArm" + i + j);
            }
            this.lWeb[i] = head.getChild("lWeb" + i);
            this.rWeb[i] = head.getChild("rWeb" + i);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-2.5F, -5.2F, -2.6F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.1F, 0.2F, 0.2F))
                .texOffs(96, 0).addBox(-3.0F, -4.2F, -2.0F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.2F, -0.2F, 0.2F))
                .texOffs(44, 0).addBox(-3.5F, 0.6F, -3.5F, 7.0F, 2.0F, 7.0F, new CubeDeformation(-0.1F, 0.2F, -0.1F))
                .texOffs(94, 46).addBox(-1.0F, 2.4F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.2F, 0.0F, 0.2F)),
                PartPose.offset(0.0F, 18.2949F, 0.0F));
        head.addOrReplaceChild("mantle", CubeListBuilder.create()
                .texOffs(44, 9).addBox(-2.0F, -2.8F, -2.5F, 4.0F, 3.0F, 5.0F, new CubeDeformation(-0.08F, 0.16F, 0.2F))
                .texOffs(26, 26).addBox(-3.0F, -2.8F, -1.5F, 6.0F, 3.0F, 3.0F, new CubeDeformation(0.0F, 0.2F, 0.228F))
                .texOffs(0, 0).addBox(-2.5F, -7.9F, -3.5F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.06F, 0.1F, -0.1F))
                .texOffs(72, 0).addBox(-4.0F, -7.9F, -2.0F, 8.0F, 5.0F, 4.0F, new CubeDeformation(0.0F, 0.06F, 0.176F))
                .texOffs(110, 16).addBox(-2.0F, -9.9F, -2.5F, 4.0F, 2.0F, 5.0F, new CubeDeformation(0.048F, 0.06F, 0.2F))
                .texOffs(44, 36).addBox(-3.0F, -9.9F, -1.5F, 6.0F, 2.0F, 3.0F, new CubeDeformation(0.2F, 0.1F, 0.228F))
                .texOffs(30, 43).addBox(-1.0F, -10.9F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.216F, 0.06F, 0.16F))
                .texOffs(82, 46).addBox(-2.0F, -10.9F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F, 0.1F, 0.088F))
                .texOffs(108, 46).addBox(-3.2F, -4.9F, -3.9F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, -0.4F))
                .texOffs(110, 49).addBox(-2.7F, -4.4F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.4F))
                .texOffs(114, 46).addBox(0.0F, -5.8F, -3.9F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, -0.4F))
                .texOffs(114, 49).addBox(0.5F, -5.3F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.4F))
                .texOffs(120, 46).addBox(-2.0F, -7.6F, -3.9F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, -0.4F))
                .texOffs(118, 49).addBox(-1.5F, -7.1F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.4F))
                .texOffs(30, 47).addBox(1.2F, -8.0F, -3.9F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, -0.4F))
                .texOffs(122, 49).addBox(1.7F, -7.5F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.4F))
                .texOffs(0, 48).addBox(-0.8F, -10.0F, -3.2F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.1F, -0.4F))
                .texOffs(18, 50).addBox(-0.3F, -9.5F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.4F))
                .texOffs(6, 48).addBox(-3.0F, -10.06F, -3.2F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F, -0.14F, -0.4F))
                .texOffs(22, 50).addBox(-2.5F, -9.6F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F, -0.15F, -0.4F))
                .texOffs(40, 46).addBox(3.58F, -7.55F, -2.35F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.44F, -0.15F, -0.15F))
                .texOffs(26, 50).addBox(3.67F, -7.05F, -1.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, -0.15F, -0.15F))
                .texOffs(46, 46).addBox(3.58F, -5.15F, 0.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.44F, -0.15F, -0.15F))
                .texOffs(30, 50).addBox(3.67F, -4.65F, 0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, -0.15F, -0.15F))
                .texOffs(52, 46).addBox(3.58F, -9.15F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.44F, -0.15F, -0.15F))
                .texOffs(40, 50).addBox(3.67F, -8.65F, 0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, -0.15F, -0.15F))
                .texOffs(58, 46).addBox(-4.58F, -7.55F, -2.35F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.44F, -0.15F, -0.15F))
                .texOffs(44, 50).addBox(-4.67F, -7.05F, -1.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, -0.15F, -0.15F))
                .texOffs(64, 46).addBox(-4.58F, -5.15F, 0.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.44F, -0.15F, -0.15F))
                .texOffs(48, 50).addBox(-4.67F, -4.65F, 0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, -0.15F, -0.15F))
                .texOffs(70, 46).addBox(-4.58F, -9.15F, 0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.44F, -0.15F, -0.15F))
                .texOffs(52, 50).addBox(-4.67F, -8.65F, 0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.45F, -0.15F, -0.15F)),
                PartPose.offsetAndRotation(0.0F, -3.4F, 1.4F, -1.62F, 0.0F, 0.0F));
        head.addOrReplaceChild("lEye", CubeListBuilder.create()
                .texOffs(116, 23).addBox(-1.0F, -2.4F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.2F, 0.0F, 0.0F))
                .texOffs(0, 44).addBox(0.7F, -2.1F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(102, 46).addBox(0.85F, -1.6F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(2.2F, -4.4F, -0.8F, 0.0F, 0.0F, 0.28F));
        PartDefinition lArm00 = head.addOrReplaceChild("lArm00", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.225F))
                .texOffs(72, 36).addBox(-1.0F, 0.35F, -1.875F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.04F, 0.15F, -0.35F))
                .texOffs(36, 47).addBox(-0.5F, 2.2F, 0.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.8971F, 1.6F, -2.0088F, 1.3F, 2.7216F, 0.0F));
        PartDefinition lArm01 = lArm00.addOrReplaceChild("lArm01", CubeListBuilder.create()
                .texOffs(36, 11).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2375F, 0.0F, 0.0519F))
                .texOffs(78, 36).addBox(-1.0F, 0.35F, -1.6519F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.208F, 0.15F, -0.35F))
                .texOffs(18, 48).addBox(-0.5F, 2.2F, 0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.02F, 0.0F, 0.13F));
        PartDefinition lArm02 = lArm01.addOrReplaceChild("lArm02", CubeListBuilder.create()
                .texOffs(12, 12).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.025F, 0.0F, -0.1713F))
                .texOffs(56, 41).addBox(-0.5F, 0.35F, -1.4287F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.124F, 0.15F, -0.35F))
                .texOffs(22, 48).addBox(-0.5F, 2.2F, 0.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.1F, 0.0F, 0.13F));
        PartDefinition lArm03 = lArm02.addOrReplaceChild("lArm03", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2125F, 0.0F, 0.1056F))
                .texOffs(60, 41).addBox(-0.5F, 0.35F, -1.2056F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.044F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.14F, 0.0F, 0.13F));
        lArm03.addOrReplaceChild("lArm04", CubeListBuilder.create()
                .texOffs(4, 27).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.0F, -0.1175F))
                .texOffs(64, 41).addBox(-0.5F, 0.35F, -0.9825F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.212F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.5F, 0.0F, 0.13F));
        head.addOrReplaceChild("lWeb0", CubeListBuilder.create()
                .texOffs(44, 24).addBox(-2.0F, -0.5F, 1.2F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.14F, 3.1016F, 0.0F));
        PartDefinition lArm10 = head.addOrReplaceChild("lArm10", CubeListBuilder.create()
                .texOffs(116, 8).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.225F))
                .texOffs(84, 36).addBox(-1.0F, 0.35F, -1.875F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.04F, 0.15F, -0.35F))
                .texOffs(26, 48).addBox(-0.5F, 2.2F, 0.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(2.0341F, 1.6F, -0.838F, 1.3F, 1.9616F, 0.0F));
        PartDefinition lArm11 = lArm10.addOrReplaceChild("lArm11", CubeListBuilder.create()
                .texOffs(44, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2375F, 0.0F, 0.0519F))
                .texOffs(90, 36).addBox(-1.0F, 0.35F, -1.6519F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.208F, 0.15F, -0.35F))
                .texOffs(36, 49).addBox(-0.5F, 2.2F, 0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.02F, 0.0F, -0.13F));
        PartDefinition lArm12 = lArm11.addOrReplaceChild("lArm12", CubeListBuilder.create()
                .texOffs(52, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.025F, 0.0F, -0.1713F))
                .texOffs(68, 41).addBox(-0.5F, 0.35F, -1.4287F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.124F, 0.15F, -0.35F))
                .texOffs(82, 49).addBox(-0.5F, 2.2F, 0.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.1F, 0.0F, -0.13F));
        PartDefinition lArm13 = lArm12.addOrReplaceChild("lArm13", CubeListBuilder.create()
                .texOffs(8, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2125F, 0.0F, 0.1056F))
                .texOffs(72, 41).addBox(-0.5F, 0.35F, -1.2056F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.044F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.14F, 0.0F, -0.13F));
        lArm13.addOrReplaceChild("lArm14", CubeListBuilder.create()
                .texOffs(12, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.0F, -0.1175F))
                .texOffs(76, 41).addBox(-0.5F, 0.35F, -0.9825F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.212F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.5F, 0.0F, -0.13F));
        head.addOrReplaceChild("lWeb1", CubeListBuilder.create()
                .texOffs(62, 24).addBox(-2.0F, -0.5F, 1.2F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.14F, 2.3416F, 0.0F));
        PartDefinition lArm20 = head.addOrReplaceChild("lArm20", CubeListBuilder.create()
                .texOffs(62, 9).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.225F))
                .texOffs(96, 36).addBox(-1.0F, 0.35F, -1.875F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.04F, 0.15F, -0.35F))
                .texOffs(86, 49).addBox(-0.5F, 2.2F, 0.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(2.0518F, 1.6F, 0.7939F, 1.3F, 1.2016F, 0.0F));
        PartDefinition lArm21 = lArm20.addOrReplaceChild("lArm21", CubeListBuilder.create()
                .texOffs(60, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2375F, 0.0F, 0.0519F))
                .texOffs(102, 36).addBox(-1.0F, 0.35F, -1.6519F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.208F, 0.15F, -0.35F))
                .texOffs(90, 49).addBox(-0.5F, 2.2F, 0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.02F, 0.0F, 0.13F));
        PartDefinition lArm22 = lArm21.addOrReplaceChild("lArm22", CubeListBuilder.create()
                .texOffs(68, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.025F, 0.0F, -0.1713F))
                .texOffs(80, 41).addBox(-0.5F, 0.35F, -1.4287F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.124F, 0.15F, -0.35F))
                .texOffs(94, 49).addBox(-0.5F, 2.2F, 0.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.1F, 0.0F, 0.13F));
        PartDefinition lArm23 = lArm22.addOrReplaceChild("lArm23", CubeListBuilder.create()
                .texOffs(16, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2125F, 0.0F, 0.1056F))
                .texOffs(84, 41).addBox(-0.5F, 0.35F, -1.2056F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.044F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.14F, 0.0F, 0.13F));
        lArm23.addOrReplaceChild("lArm24", CubeListBuilder.create()
                .texOffs(20, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.0F, -0.1175F))
                .texOffs(88, 41).addBox(-0.5F, 0.35F, -0.9825F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.212F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.5F, 0.0F, 0.13F));
        head.addOrReplaceChild("lWeb2", CubeListBuilder.create()
                .texOffs(80, 24).addBox(-2.0F, -0.5F, 1.2F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.14F, 1.5816F, 0.0F));
        PartDefinition lArm30 = head.addOrReplaceChild("lArm30", CubeListBuilder.create()
                .texOffs(74, 9).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.225F))
                .texOffs(108, 36).addBox(-1.0F, 0.35F, -1.875F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.04F, 0.15F, -0.35F))
                .texOffs(98, 49).addBox(-0.5F, 2.2F, 0.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.9402F, 1.6F, 1.989F, 1.3F, 0.4416F, 0.0F));
        PartDefinition lArm31 = lArm30.addOrReplaceChild("lArm31", CubeListBuilder.create()
                .texOffs(76, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2375F, 0.0F, 0.0519F))
                .texOffs(8, 38).addBox(-1.0F, 0.35F, -1.6519F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.208F, 0.15F, -0.35F))
                .texOffs(102, 49).addBox(-0.5F, 2.2F, 0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.02F, 0.0F, -0.13F));
        PartDefinition lArm32 = lArm31.addOrReplaceChild("lArm32", CubeListBuilder.create()
                .texOffs(84, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.025F, 0.0F, -0.1713F))
                .texOffs(92, 41).addBox(-0.5F, 0.35F, -1.4287F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.124F, 0.15F, -0.35F))
                .texOffs(106, 49).addBox(-0.5F, 2.2F, 0.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.1F, 0.0F, -0.13F));
        PartDefinition lArm33 = lArm32.addOrReplaceChild("lArm33", CubeListBuilder.create()
                .texOffs(24, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2125F, 0.0F, 0.1056F))
                .texOffs(96, 41).addBox(-0.5F, 0.35F, -1.2056F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.044F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.14F, 0.0F, -0.13F));
        lArm33.addOrReplaceChild("lArm34", CubeListBuilder.create()
                .texOffs(28, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.0F, -0.1175F))
                .texOffs(100, 41).addBox(-0.5F, 0.35F, -0.9825F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.212F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.5F, 0.0F, -0.13F));
        head.addOrReplaceChild("lWeb3", CubeListBuilder.create()
                .texOffs(8, 26).addBox(-2.0F, -0.5F, 1.2F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.14F, 0.8216F, 0.0F));
        head.addOrReplaceChild("rEye", CubeListBuilder.create()
                .texOffs(116, 29).addBox(-1.0F, -2.4F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.2F, 0.0F, 0.0F))
                .texOffs(76, 46).addBox(-1.7F, -2.1F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F, -0.1F, 0.1F))
                .texOffs(12, 48).addBox(-1.85F, -1.6F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F, -0.2F, -0.1F)),
                PartPose.offsetAndRotation(-2.2F, -4.4F, -0.8F, 0.0F, 0.0F, -0.28F));
        PartDefinition rArm00 = head.addOrReplaceChild("rArm00", CubeListBuilder.create()
                .texOffs(86, 9).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.225F))
                .texOffs(14, 38).addBox(-1.0F, 0.35F, -1.875F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.04F, 0.15F, -0.35F))
                .texOffs(56, 50).addBox(-0.5F, 2.2F, 0.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(-0.8971F, 1.6F, -2.0088F, 1.3F, 3.5616F, 0.0F));
        PartDefinition rArm01 = rArm00.addOrReplaceChild("rArm01", CubeListBuilder.create()
                .texOffs(92, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2375F, 0.0F, 0.0519F))
                .texOffs(20, 38).addBox(-1.0F, 0.35F, -1.6519F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.208F, 0.15F, -0.35F))
                .texOffs(60, 50).addBox(-0.5F, 2.2F, 0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.02F, 0.0F, 0.13F));
        PartDefinition rArm02 = rArm01.addOrReplaceChild("rArm02", CubeListBuilder.create()
                .texOffs(100, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.025F, 0.0F, -0.1713F))
                .texOffs(104, 41).addBox(-0.5F, 0.35F, -1.4287F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.124F, 0.15F, -0.35F))
                .texOffs(64, 50).addBox(-0.5F, 2.2F, 0.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.1F, 0.0F, 0.13F));
        PartDefinition rArm03 = rArm02.addOrReplaceChild("rArm03", CubeListBuilder.create()
                .texOffs(32, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2125F, 0.0F, 0.1056F))
                .texOffs(108, 41).addBox(-0.5F, 0.35F, -1.2056F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.044F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.14F, 0.0F, 0.13F));
        rArm03.addOrReplaceChild("rArm04", CubeListBuilder.create()
                .texOffs(36, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.0F, -0.1175F))
                .texOffs(112, 41).addBox(-0.5F, 0.35F, -0.9825F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.212F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.5F, 0.0F, 0.13F));
        head.addOrReplaceChild("rWeb0", CubeListBuilder.create()
                .texOffs(44, 30).addBox(-2.0F, -0.5F, 1.2F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.14F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.14F, 3.1816F, 0.0F));
        PartDefinition rArm10 = head.addOrReplaceChild("rArm10", CubeListBuilder.create()
                .texOffs(98, 9).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.225F))
                .texOffs(26, 38).addBox(-1.0F, 0.35F, -1.875F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.04F, 0.15F, -0.35F))
                .texOffs(68, 50).addBox(-0.5F, 2.2F, 0.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(-2.0341F, 1.6F, -0.838F, 1.3F, 4.3216F, 0.0F));
        PartDefinition rArm11 = rArm10.addOrReplaceChild("rArm11", CubeListBuilder.create()
                .texOffs(36, 18).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2375F, 0.0F, 0.0519F))
                .texOffs(32, 38).addBox(-1.0F, 0.35F, -1.6519F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.208F, 0.15F, -0.35F))
                .texOffs(72, 50).addBox(-0.5F, 2.2F, 0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.02F, 0.0F, -0.13F));
        PartDefinition rArm12 = rArm11.addOrReplaceChild("rArm12", CubeListBuilder.create()
                .texOffs(12, 19).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.025F, 0.0F, -0.1713F))
                .texOffs(116, 41).addBox(-0.5F, 0.35F, -1.4287F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.124F, 0.15F, -0.35F))
                .texOffs(76, 50).addBox(-0.5F, 2.2F, 0.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.1F, 0.0F, -0.13F));
        PartDefinition rArm13 = rArm12.addOrReplaceChild("rArm13", CubeListBuilder.create()
                .texOffs(40, 32).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2125F, 0.0F, 0.1056F))
                .texOffs(120, 41).addBox(-0.5F, 0.35F, -1.2056F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.044F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.14F, 0.0F, -0.13F));
        rArm13.addOrReplaceChild("rArm14", CubeListBuilder.create()
                .texOffs(0, 33).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.0F, -0.1175F))
                .texOffs(124, 41).addBox(-0.5F, 0.35F, -0.9825F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.212F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.5F, 0.0F, -0.13F));
        head.addOrReplaceChild("rWeb1", CubeListBuilder.create()
                .texOffs(62, 30).addBox(-2.0F, -0.5F, 1.2F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.14F, 3.9416F, 0.0F));
        PartDefinition rArm20 = head.addOrReplaceChild("rArm20", CubeListBuilder.create()
                .texOffs(24, 11).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.225F))
                .texOffs(38, 38).addBox(-1.0F, 0.35F, -1.875F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.04F, 0.15F, -0.35F))
                .texOffs(0, 51).addBox(-0.5F, 2.2F, 0.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(-2.0518F, 1.6F, 0.7939F, 1.3F, 5.0816F, 0.0F));
        PartDefinition rArm21 = rArm20.addOrReplaceChild("rArm21", CubeListBuilder.create()
                .texOffs(20, 19).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2375F, 0.0F, 0.0519F))
                .texOffs(0, 39).addBox(-1.0F, 0.35F, -1.6519F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.208F, 0.15F, -0.35F))
                .texOffs(4, 51).addBox(-0.5F, 2.2F, 0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.02F, 0.0F, 0.13F));
        PartDefinition rArm22 = rArm21.addOrReplaceChild("rArm22", CubeListBuilder.create()
                .texOffs(28, 19).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.025F, 0.0F, -0.1713F))
                .texOffs(6, 43).addBox(-0.5F, 0.35F, -1.4287F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.124F, 0.15F, -0.35F))
                .texOffs(8, 51).addBox(-0.5F, 2.2F, 0.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.1F, 0.0F, 0.13F));
        PartDefinition rArm23 = rArm22.addOrReplaceChild("rArm23", CubeListBuilder.create()
                .texOffs(4, 33).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2125F, 0.0F, 0.1056F))
                .texOffs(10, 43).addBox(-0.5F, 0.35F, -1.2056F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.044F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.14F, 0.0F, 0.13F));
        rArm23.addOrReplaceChild("rArm24", CubeListBuilder.create()
                .texOffs(116, 35).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.0F, -0.1175F))
                .texOffs(14, 43).addBox(-0.5F, 0.35F, -0.9825F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.212F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.5F, 0.0F, 0.13F));
        head.addOrReplaceChild("rWeb2", CubeListBuilder.create()
                .texOffs(80, 30).addBox(-2.0F, -0.5F, 1.2F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.14F, 4.7016F, 0.0F));
        PartDefinition rArm30 = head.addOrReplaceChild("rArm30", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F, 0.0F, -0.225F))
                .texOffs(44, 41).addBox(-1.0F, 0.35F, -1.875F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.04F, 0.15F, -0.35F))
                .texOffs(12, 51).addBox(-0.5F, 2.2F, 0.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(-0.9402F, 1.6F, 1.989F, 1.3F, 5.8416F, 0.0F));
        PartDefinition rArm31 = rArm30.addOrReplaceChild("rArm31", CubeListBuilder.create()
                .texOffs(0, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.2375F, 0.0F, 0.0519F))
                .texOffs(50, 41).addBox(-1.0F, 0.35F, -1.6519F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.208F, 0.15F, -0.35F))
                .texOffs(34, 51).addBox(-0.5F, 2.2F, 0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.02F, 0.0F, -0.13F));
        PartDefinition rArm32 = rArm31.addOrReplaceChild("rArm32", CubeListBuilder.create()
                .texOffs(108, 23).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.025F, 0.0F, -0.1713F))
                .texOffs(18, 43).addBox(-0.5F, 0.35F, -1.4287F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.124F, 0.15F, -0.35F))
                .texOffs(80, 51).addBox(-0.5F, 2.2F, 0.43F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F, 0.2F, -0.4F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.1F, 0.0F, -0.13F));
        PartDefinition rArm33 = rArm32.addOrReplaceChild("rArm33", CubeListBuilder.create()
                .texOffs(120, 35).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.2125F, 0.0F, 0.1056F))
                .texOffs(22, 43).addBox(-0.5F, 0.35F, -1.2056F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.044F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.14F, 0.0F, -0.13F));
        rArm33.addOrReplaceChild("rArm34", CubeListBuilder.create()
                .texOffs(124, 35).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.05F, 0.0F, -0.1175F))
                .texOffs(26, 43).addBox(-0.5F, 0.35F, -0.9825F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.212F, 0.15F, -0.35F)),
                PartPose.offsetAndRotation(0.0F, 4.6F, 0.0F, 0.5F, 0.0F, -0.13F));
        head.addOrReplaceChild("rWeb3", CubeListBuilder.create()
                .texOffs(98, 30).addBox(-2.0F, -0.5F, 1.2F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F, -0.1F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.7F, 0.0F, 0.14F, 5.4616F, 0.0F));
        head.addOrReplaceChild("siphon", CubeListBuilder.create()
                .texOffs(62, 36).addBox(-1.0F, -1.0F, -0.6F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F, -0.2F, -0.2F)),
                PartPose.offsetAndRotation(2.4F, -0.6F, 1.8F, 0.5F, 0.7F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    public void animate(float swing, float amount, float age, float yaw, float pitch, float swim, float open, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float land = 1F - swim;
        float go = AnimMath.smooth(amount * 5F) * land;
        float still = land * (1F - go);
        float p = swing * 0.9F;
        float breath = Mth.sin(t * 0.14F);
        // body
        head.y += (0.3F * breath - (1.7F - 0.4F * Mth.sin(2F * p)) * go) * land + (13.5F - head.y) * swim;
        head.xRot += 0.1F * go;
        head.yRot += Math.max(-0.6F, Math.min(0.6F, yaw / 57.3F)) * 0.4F * still;
        mantle.xRot += 0.06F * breath - 0.12F * go;
        mantle.xRot += (-0.08F + 0.1F * open - mantle.xRot) * swim;
        siphon.yRot += 0.2F * breath;
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart eye = side == 0 ? lEye : rEye;
            eye.yRot += (0.4F * AnimMath.pulse(t, 170F, 60F + 6F * s, 14F) - 0.3F * AnimMath.pulse(t, 170F, 130F + 5F * s, 14F)) * still;
            eye.zRot *= 1F - 0.5F * swim;
            ModelPart[][] arms = side == 0 ? lArm : rArm;
            ModelPart[] webs = side == 0 ? lWeb : rWeb;
            for (int i = 0; i < 4; i++) {
                ModelPart[] a = arms[i];
                // resting: tips curl one after another
                for (int j = 2; j < 5; j++) {
                    a[j].zRot += (0.1F + 0.12F * (j - 2)) * Mth.sin(t * 0.06F + i * 1.7F + s - j * 0.7F) * still;
                }
                a[4].xRot += 0.35F * AnimMath.pulse(t, 160F, 20F + 36F * i + 9F * s, 16F) * still;
                // walking: each arm reaches, grips and pulls
                float k = p + i * Mth.PI / 2F + (s > 0F ? 0F : Mth.PI);
                float up = Math.max(0F, Mth.sin(k)) * go;
                a[0].yRot += s * (i < 2 ? 0.34F : -0.34F) * Mth.cos(k) * go;
                a[0].xRot += 0.3F * up;
                a[1].xRot -= 0.4F * up;
                a[3].xRot += 0.5F * up;
                a[4].xRot += 0.4F * up;
                // swimming: the arms trail behind the head
                a[0].xRot += (0.14F + 0.75F * open - a[0].xRot) * swim;
                for (int j = 1; j < 5; j++) {
                    a[j].xRot += (-0.04F - 0.14F * open + 0.07F * Mth.sin(t * 0.15F - j + i * 0.8F) - a[j].xRot) * swim;
                    a[j].zRot += (0.05F * Mth.sin(t * 0.11F - j + i * 1.9F) - a[j].zRot) * swim;
                }
                ModelPart w = webs[i];
                w.xRot += (-1.38F + 0.72F * open - w.xRot) * swim;
            }
        }
    }

    @Override
    public void prepareMobModel(T entity, float limbSwing, float limbSwingAmount, float partialTick) {
        this.partialTick = partialTick;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float age = entity.tickCount + partialTick;
        float open = ageInTicks / (Mth.PI / 4F);
        float swim = AnimMath.smooth(entity.getSwimAmount(partialTick));
        animate(limbSwing, limbSwingAmount, age, netHeadYaw, headPitch, swim, open, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
