/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.entity.EntitySongbird;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class ModelSongbirdSmall<T extends LivingEntity> extends ModelBirdBase<T> {

    private static final Gait SONGBIRD_SMALL = new Gait(Family.SONGBIRD, 1.8F, 2.5F, 0.5F, 0.8F, 0F, 0F, 1.05F, 0.6F, 0.5F, 2.3F, 1F, 1F);

    public ModelSongbirdSmall(ModelPart root) {
        super(root, SONGBIRD_SMALL);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(14, 8).addBox(-1.5F, -1.9F, -2.996F, 3.0F, 4.0F, 1.0F, new CubeDeformation(-0.248F, 0.106F, 0.164F))
                .texOffs(0, 13).addBox(-2.0F, -1.4F, -2.996F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.052F, -0.194F, 0.204F))
                .texOffs(0, 0).addBox(-2.0F, -2.5F, -2.204F, 4.0F, 5.0F, 3.0F, new CubeDeformation(-0.218F, 0.2F, 0.1F))
                .texOffs(28, 0).addBox(-2.5F, -2.0F, -2.204F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.2F, -0.218F, 0.06F))
                .texOffs(42, 7).addBox(-1.5F, -2.3F, 0.536F, 3.0F, 4.0F, 2.0F, new CubeDeformation(-0.086F, 0.16F, -0.104F))
                .texOffs(52, 7).addBox(-2.0F, -1.8F, 0.536F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.214F, -0.14F, -0.144F))
                .texOffs(22, 8).addBox(-0.5F, -2.1F, 1.944F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.158F, -0.096F, -0.232F))
                .texOffs(44, 17).addBox(-1.5F, -1.1F, 1.944F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.042F, 0.104F, -0.272F)),
                PartPose.offsetAndRotation(0.0F, 17.7272F, 0.0F, -0.42F, 0.0F, 0.0F));
        PartDefinition neck0 = body.addOrReplaceChild("neck0", CubeListBuilder.create()
                .texOffs(0, 8).addBox(-2.0F, -1.2F, -1.5F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.11F, -0.04F, -0.164F))
                .texOffs(28, 7).addBox(-1.5F, -1.2F, -2.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(-0.11F, 0.0F, -0.164F)),
                PartPose.offsetAndRotation(0.0F, -1.08F, -2.176F, 0.67F, 0.0F, 0.0F));
        PartDefinition head = neck0.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-2.0F, -3.4F, -2.5263F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.15F, 0.1F, 0.193F))
                .texOffs(14, 0).addBox(-1.5F, -4.0F, -2.5263F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.15F, 0.0F, -0.207F))
                .texOffs(56, 12).addBox(-1.5F, -3.5F, -3.2693F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.15F, -0.1F, -0.05F))
                .texOffs(38, 24).addBox(1.71F, -2.7F, -2.079F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, 0.125F, 0.125F))
                .texOffs(60, 25).addBox(1.81F, -3.0438F, -2.4227F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.2188F, -0.2188F))
                .texOffs(18, 26).addBox(-2.71F, -2.7F, -2.079F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.44F, 0.125F, 0.125F))
                .texOffs(22, 26).addBox(-2.81F, -3.0438F, -2.4227F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.46F, -0.2188F, -0.2188F))
                .texOffs(0, 21).addBox(-0.5F, -2.0F, -4.3693F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.1F, 0.0F, -0.25F))
                .texOffs(26, 26).addBox(-0.5F, -1.92F, -4.6193F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.17F, -0.17F, 0.0F))
                .texOffs(44, 20).addBox(-1.0F, -2.1F, -4.4193F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F, 0.15F, -0.15F))
                .texOffs(30, 26).addBox(-0.5F, -2.0F, -4.6693F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F, -0.04F, 0.1F)),
                PartPose.offsetAndRotation(0.0F, -0.7F, 0.0F, -0.23F, 0.0F, 0.0F));
        head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(60, 23).addBox(-0.5F, -0.25F, -0.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.02F, -0.25F, 0.15F))
                .texOffs(52, 20).addBox(-0.5F, -0.05F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.18F, -0.1F, -0.25F)),
                PartPose.offset(0.0F, -1.0F, -2.9193F));
        PartDefinition crest = head.addOrReplaceChild("crest", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -3.8F, -1.2F, 0.1F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest0", CubeListBuilder.create()
                .texOffs(58, 20).addBox(-1.0F, -1.68F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.25F, 0.08F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, -0.4F, -0.5F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest1", CubeListBuilder.create()
                .texOffs(24, 17).addBox(-1.0F, -2.455F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.03F, -0.145F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, 0.4F, -0.7F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest2", CubeListBuilder.create()
                .texOffs(30, 17).addBox(-1.0F, -2.73F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.19F, 0.13F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, 1.2F, -0.9F, 0.0F, 0.0F));
        crest.addOrReplaceChild("crest3", CubeListBuilder.create()
                .texOffs(52, 12).addBox(-0.5F, -3.505F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.09F, -0.095F, -0.05F)),
                PartPose.offsetAndRotation(0.0F, 0.1F, 2.0F, -1.1F, 0.0F, 0.0F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(42, 26).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.225F, 0.225F)),
                PartPose.offset(1.85F, -2.2F, -1.579F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(12, 28).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.37F, 0.225F, 0.225F)),
                PartPose.offset(-1.85F, -2.2F, -1.579F));
        PartDefinition lLeg = body.addOrReplaceChild("lLeg", CubeListBuilder.create()
                .texOffs(10, 13).addBox(-1.0F, -0.81F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.045F, 0.054F))
                .texOffs(38, 26).addBox(-0.5F, 0.9725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.112F, 0.0225F, 0.214F)),
                PartPose.offsetAndRotation(1.08F, 1.62F, 0.5F, 0.92F, 0.0F, 0.0F));
        PartDefinition lShank = lLeg.addOrReplaceChild("lShank", CubeListBuilder.create()
                .texOffs(36, 17).addBox(-0.5F, -0.3F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, -0.75F, 0.0F, 0.0F));
        PartDefinition lFoot = lShank.addOrReplaceChild("lFoot", CubeListBuilder.create()
                .texOffs(34, 26).addBox(-0.5F, -0.3F, 0.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.285F, -0.34F, 0.025F)),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.25F, 0.0F, 0.0F));
        lFoot.addOrReplaceChild("lToeA", CubeListBuilder.create()
                .texOffs(6, 21).addBox(-0.5F, -0.32F, -1.753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.26F, 0.053F))
                .texOffs(46, 26).addBox(-0.5F, -0.31F, -2.474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.31F, -0.206F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        lFoot.addOrReplaceChild("lToeB", CubeListBuilder.create()
                .texOffs(12, 21).addBox(-0.5F, -0.3F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.2F, 0.2F))
                .texOffs(50, 26).addBox(-0.5F, -0.27F, -2.768F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.27F, -0.206F)),
                PartPose.ZERO);
        lFoot.addOrReplaceChild("lToeC", CubeListBuilder.create()
                .texOffs(18, 21).addBox(-0.5F, -0.32F, -1.753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.3F, 0.053F))
                .texOffs(54, 26).addBox(-0.5F, -0.31F, -2.474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.35F, -0.206F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition rLeg = body.addOrReplaceChild("rLeg", CubeListBuilder.create()
                .texOffs(34, 13).addBox(-1.0F, -0.81F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F, 0.045F, 0.054F))
                .texOffs(8, 28).addBox(-0.5F, 0.9725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.112F, 0.0225F, 0.214F)),
                PartPose.offsetAndRotation(-1.08F, 1.62F, 0.5F, 0.92F, 0.0F, 0.0F));
        PartDefinition rShank = rLeg.addOrReplaceChild("rShank", CubeListBuilder.create()
                .texOffs(40, 17).addBox(-0.5F, -0.3F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F, 0.0F, -0.2F)),
                PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, -0.75F, 0.0F, 0.0F));
        PartDefinition rFoot = rShank.addOrReplaceChild("rFoot", CubeListBuilder.create()
                .texOffs(4, 28).addBox(-0.5F, -0.3F, 0.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.285F, -0.34F, 0.025F)),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 0.25F, 0.0F, 0.0F));
        rFoot.addOrReplaceChild("rToeA", CubeListBuilder.create()
                .texOffs(30, 21).addBox(-0.5F, -0.32F, -1.753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.26F, 0.053F))
                .texOffs(16, 28).addBox(-0.5F, -0.31F, -2.474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.31F, -0.206F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, 0.48F, 0.0F));
        rFoot.addOrReplaceChild("rToeB", CubeListBuilder.create()
                .texOffs(36, 21).addBox(-0.5F, -0.3F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.2F, 0.2F))
                .texOffs(20, 28).addBox(-0.5F, -0.27F, -2.768F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.27F, -0.206F)),
                PartPose.ZERO);
        rFoot.addOrReplaceChild("rToeC", CubeListBuilder.create()
                .texOffs(42, 23).addBox(-0.5F, -0.32F, -1.753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.245F, -0.3F, 0.053F))
                .texOffs(24, 28).addBox(-0.5F, -0.31F, -2.474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.347F, -0.35F, -0.206F)),
                PartPose.offsetAndRotation(0.0F, 0.02F, 0.0F, 0.0F, -0.48F, 0.0F));
        PartDefinition lWing = body.addOrReplaceChild("lWing", CubeListBuilder.create()
                .texOffs(6, 24).addBox(-0.306F, -0.5F, -0.5675F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F, 0.05F, 0.2425F))
                .texOffs(14, 24).addBox(-0.176F, -0.5F, 0.715F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.176F, -0.1F, 0.175F))
                .texOffs(0, 27).addBox(0.172F, -0.54F, 1.7818F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.122F, -0.3F, 0.1618F))
                .texOffs(58, 27).addBox(1.496F, -0.49F, 1.824F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.102F, -0.3F, 0.204F)),
                PartPose.offsetAndRotation(2.6F, -1.188F, -1.92F, -1.4128F, -1.507F, -0.3218F));
        lWing.addOrReplaceChild("lWingTip", CubeListBuilder.create()
                .texOffs(6, 26).addBox(-0.1248F, -0.5F, -0.527F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0752F, -0.05F, 0.175F))
                .texOffs(18, 13).addBox(-0.092F, -0.54F, 0.586F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.092F, -0.34F, 0.1F))
                .texOffs(26, 13).addBox(0.804F, -0.5F, 0.061F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.092F, -0.34F, -0.02F))
                .texOffs(24, 21).addBox(1.7F, -0.54F, -0.364F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.092F, -0.34F, -0.04F)),
                PartPose.offsetAndRotation(2.688F, 0.0F, 0.0F, 0.4813F, -1.4572F, 2.6779F));
        PartDefinition rWing = body.addOrReplaceChild("rWing", CubeListBuilder.create()
                .texOffs(22, 24).addBox(-2.694F, -0.5F, -0.5675F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F, 0.05F, 0.2425F))
                .texOffs(30, 24).addBox(-2.824F, -0.5F, 0.715F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.176F, -0.1F, 0.175F))
                .texOffs(28, 28).addBox(-1.172F, -0.54F, 1.7818F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.122F, -0.3F, 0.1618F))
                .texOffs(32, 28).addBox(-2.496F, -0.49F, 1.824F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.102F, -0.3F, 0.204F)),
                PartPose.offsetAndRotation(-2.6F, -1.188F, -1.92F, -1.4128F, 1.507F, 0.3218F));
        rWing.addOrReplaceChild("rWingTip", CubeListBuilder.create()
                .texOffs(12, 26).addBox(-1.8752F, -0.5F, -0.527F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0752F, -0.05F, 0.175F))
                .texOffs(42, 13).addBox(-0.908F, -0.54F, 0.586F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.092F, -0.34F, 0.1F))
                .texOffs(56, 16).addBox(-1.804F, -0.5F, 0.061F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.092F, -0.34F, -0.02F))
                .texOffs(48, 23).addBox(-2.7F, -0.54F, -0.364F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.092F, -0.34F, -0.04F)),
                PartPose.offsetAndRotation(-2.688F, 0.0F, 0.0F, -0.4408F, 1.4572F, 2.6779F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -0.9F, 3.2F, 0.52F, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(54, 23).addBox(-0.5F, -0.5F, 0.242F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.38F, 0.242F))
                .texOffs(36, 28).addBox(-0.5F, -0.5F, 2.367F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.084F, -0.42F, -0.017F)),
                PartPose.offsetAndRotation(-0.85F, 0.24F, 0.0F, 0.0F, 0.1F, 0.0F));
        tail.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 17).addBox(-0.5F, -0.5F, -0.051F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.15F, -0.38F, -0.051F))
                .texOffs(40, 28).addBox(-0.5F, -0.5F, 2.8615F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.084F, -0.42F, 0.0635F)),
                PartPose.offsetAndRotation(-0.425F, 0.08F, 0.0F, 0.0F, 0.05F, 0.0F));
        tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(8, 17).addBox(-0.5F, -0.5F, 0.156F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.11F, -0.38F, 0.156F))
                .texOffs(44, 28).addBox(-0.5F, -0.5F, 3.356F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.084F, -0.42F, 0.144F)),
                PartPose.ZERO);
        tail.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(16, 17).addBox(-0.5F, -0.5F, -0.051F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.15F, -0.38F, -0.051F))
                .texOffs(48, 28).addBox(-0.5F, -0.5F, 2.8615F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.084F, -0.42F, 0.0635F)),
                PartPose.offsetAndRotation(0.425F, 0.16F, 0.0F, 0.0F, -0.05F, 0.0F));
        tail.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(0, 24).addBox(-0.5F, -0.5F, 0.242F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.15F, -0.38F, 0.242F))
                .texOffs(52, 28).addBox(-0.5F, -0.5F, 2.367F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.084F, -0.42F, -0.017F)),
                PartPose.offsetAndRotation(0.85F, 0.32F, 0.0F, 0.0F, -0.1F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float partial = Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F);
        float air = 0F;
        float cocked = 0F;
        if (entity instanceof EntitySongbird bird) {
            air = bird.getAirPose().get(partial);
            cocked = bird.getVariantNameOrEmpty().equals("small_3") ? 1F : 0F;
        }
        animate(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, air, 0F, 0F, 0F, 0F, 0F, 0F, 0F, 0F, this.attackTime, 0F, cocked, AnimMath.seed(entity));
    }
}
