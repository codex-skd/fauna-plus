/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.block.head;

import com.skd.faunaplus.client.model.abstracts.ModelBAPHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class ModelCoyoteHead<T extends Entity> extends ModelBAPHead<T> {

    public ModelPart chest;

    public ModelCoyoteHead(ModelPart root) {
        super(false);
        this.chest = root.getChild("chest");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition chest = root.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-2.0F, -2.4F, -3.8F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.55F, -0.2F, -1.2F)),
                PartPose.ZERO);
        PartDefinition neck = chest.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-2.0F, -4.3066F, -2.5F, 4.0F, 6.0F, 5.0F, new CubeDeformation(-0.0327F, -0.7066F, -0.2478F))
                .texOffs(36, 0).addBox(-1.0F, -3.8867F, -3.0F, 2.0F, 5.0F, 6.0F, new CubeDeformation(0.1673F, -0.6867F, 0.0522F))
                .texOffs(102, 16).addBox(-1.5F, -3.6664F, -2.8386F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.044F, -1.0744F, 0.076F))
                .texOffs(116, 26).addBox(-1.0F, -1.44F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.5F, 0.0F, 0.0F))
                .texOffs(74, 9).addBox(1.4673F, -2.4967F, -1.572F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.068F, -0.0487F, 0.156F))
                .texOffs(18, 11).addBox(-2.4673F, -2.4967F, -1.572F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.068F, -0.0487F, 0.156F)),
                PartPose.offsetAndRotation(0.0F, 1.008F, -2.2F, 0.96F, 0.0F, 0.0F));
        PartDefinition neckUpper = neck.addOrReplaceChild("neckUpper", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5F, -2.396F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.2487F, 0.196F, -0.079F)),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.1F, 0.0F, 0.0F));
        PartDefinition head = neckUpper.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.0F, -2.3053F, -2.9922F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2133F, -0.0157F, 0.0606F))
                .texOffs(74, 22).addBox(-2.0F, -2.7133F, -2.1106F, 4.0F, 1.0F, 3.0F, new CubeDeformation(-0.2446F, -0.0421F, 0.0264F))
                .texOffs(38, 17).addBox(-1.5F, -1.5F, -4.2054F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.1027F, -0.0499F, -0.2368F))
                .texOffs(112, 15).addBox(-1.0F, -0.8092F, -7.2661F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.046F, -0.1223F, 0.2133F))
                .texOffs(74, 26).addBox(-0.5F, -1.1869F, -5.2634F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0724F, -0.1184F, 0.1706F))
                .texOffs(6, 27).addBox(-0.5F, -0.8816F, -7.903F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1869F, 0.0342F, -0.1184F))
                .texOffs(10, 27).addBox(0.0342F, 0.9119F, -7.5214F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.271F, -0.0039F, -0.271F))
                .texOffs(14, 27).addBox(1.2935F, -1.3014F, -3.5528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0039F, -0.1566F, -0.3855F))
                .texOffs(18, 27).addBox(1.1027F, -1.3014F, -3.6291F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3092F, -0.1966F, -0.3855F))
                .texOffs(22, 27).addBox(1.7133F, -1.3014F, -3.1512F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3855F, -0.1966F, -0.1384F))
                .texOffs(38, 27).addBox(-1.0342F, 0.9119F, -7.5214F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.271F, -0.0039F, -0.271F))
                .texOffs(42, 27).addBox(-2.2935F, -1.3014F, -3.5528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0039F, -0.1566F, -0.3855F))
                .texOffs(46, 27).addBox(-2.1027F, -1.3014F, -3.6291F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3092F, -0.1966F, -0.3855F))
                .texOffs(50, 27).addBox(-2.7133F, -1.3014F, -3.1512F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3855F, -0.1966F, -0.1384F)),
                PartPose.offsetAndRotation(0.0F, -1.792F, -0.4F, -0.58F, 0.0F, 0.0F));
        head.addOrReplaceChild("lCheek", CubeListBuilder.create()
                .texOffs(110, 21).addBox(-0.5F, -1.3168F, -0.5421F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0342F, -0.0957F, 0.2211F)),
                PartPose.offsetAndRotation(2.0606F, 0.1526F, -1.0685F, 0.0F, 0.35F, 0.0F));
        head.addOrReplaceChild("rCheek", CubeListBuilder.create()
                .texOffs(38, 22).addBox(-0.5F, -1.3168F, -0.5421F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0342F, -0.0957F, 0.2211F)),
                PartPose.offsetAndRotation(-2.0606F, 0.1526F, -1.0685F, 0.0F, -0.35F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(70, 16).addBox(-0.5F, -0.1566F, -4.637F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.225F, -0.0039F, 0.2475F))
                .texOffs(54, 27).addBox(-0.1184F, -0.8253F, -4.9647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3092F, -0.1384F, -0.3092F))
                .texOffs(58, 27).addBox(-0.8816F, -0.8253F, -4.9647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3092F, -0.1384F, -0.3092F)),
                PartPose.offset(0.0F, 0.9922F, -2.2896F));
        head.addOrReplaceChild("lEar", CubeListBuilder.create()
                .texOffs(104, 26).addBox(-1.0F, -0.9579F, -0.5382F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.183F, 0.1869F, -0.0802F))
                .texOffs(110, 26).addBox(-1.0F, -2.1027F, -0.5229F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1246F, 0.1869F, -0.1566F))
                .texOffs(62, 27).addBox(-0.5F, -3.2475F, -0.5076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0268F, 0.1869F, -0.2329F))
                .texOffs(86, 26).addBox(-0.5F, -2.0303F, -0.9961F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1625F, 0.0303F, -0.4237F)),
                PartPose.offsetAndRotation(1.5264F, -2.2896F, -0.1526F, 0.06F, -0.28F, 0.16F));
        head.addOrReplaceChild("rEar", CubeListBuilder.create()
                .texOffs(122, 26).addBox(-1.0F, -0.9579F, -0.5382F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.183F, 0.1869F, -0.0802F))
                .texOffs(0, 27).addBox(-1.0F, -2.1027F, -0.5229F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1246F, 0.1869F, -0.1566F))
                .texOffs(4, 29).addBox(-0.5F, -3.2475F, -0.5076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0268F, 0.1869F, -0.2329F))
                .texOffs(90, 26).addBox(-0.5F, -2.0303F, -0.9961F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.1625F, 0.0303F, -0.4237F)),
                PartPose.offsetAndRotation(-1.5264F, -2.2896F, -0.1526F, 0.06F, 0.28F, -0.16F));
        head.addOrReplaceChild("lLid", CubeListBuilder.create()
                .texOffs(0, 29).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1348F, -0.0566F, -0.123F)),
                PartPose.offset(1.6626F, -0.8014F, -2.5666F));
        head.addOrReplaceChild("rLid", CubeListBuilder.create()
                .texOffs(48, 29).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1348F, -0.0566F, -0.123F)),
                PartPose.offset(-1.6626F, -0.8014F, -2.5666F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart basePart() {
        return chest;
    }

    @Override
    public float wallOffsetX() {
        return 4F;
    }

    @Override
    public float globalOffsetY() {
        // Lift the head out of the floor; the wall offset cancels it so its height on the wall does not move.
        return 3.8F;
    }

    @Override
    public float wallOffsetY() {
        return -3.8F;
    }
}
