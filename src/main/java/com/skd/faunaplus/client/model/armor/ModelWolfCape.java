/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client.model.armor;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.joml.Quaternionf;

/**
 * WolfCape - cybercat5555
 * Created using Tabula 5.1.0
 */
public class ModelWolfCape<T extends HumanoidRenderState> extends HumanoidModel<T> {

    public ModelPart wolfCapeMain;
    public ModelPart wolfCapeLower;
    public ModelPart wolfCapeArmL1;
    public ModelPart wolfCapeArmR1;
    public ModelPart wolfCapeTail01;
    public ModelPart wolfCapeTailSlope;
    public ModelPart wolfCapeTail02;
    public ModelPart wolfCapeTail03;
    public ModelPart wolfCapeArmL2;
    public ModelPart lClaw01;
    public ModelPart lClaw02;
    public ModelPart lClaw03;
    public ModelPart wolfCapeArmR2;
    public ModelPart rClaw01;
    public ModelPart rClaw02;
    public ModelPart rClaw03;
    public ModelPart baseCube;

    public ModelWolfCape(ModelPart root) {
        super(root);
        this.baseCube = body.getChild("baseCube");
        this.wolfCapeArmL1 = baseCube.getChild("wolfCapeArmL1");
        this.wolfCapeArmL2 = wolfCapeArmL1.getChild("wolfCapeArmL2");
        this.lClaw01 = wolfCapeArmL2.getChild("lClaw01");
        this.lClaw02 = wolfCapeArmL2.getChild("lClaw02");
        this.lClaw03 = wolfCapeArmL2.getChild("lClaw03");
        this.wolfCapeArmR1 = baseCube.getChild("wolfCapeArmR1");
        this.wolfCapeArmR2 = wolfCapeArmR1.getChild("wolfCapeArmR2");
        this.rClaw01 = wolfCapeArmR2.getChild("rClaw01");
        this.rClaw02 = wolfCapeArmR2.getChild("rClaw02");
        this.rClaw03 = wolfCapeArmR2.getChild("rClaw03");
        this.wolfCapeMain = baseCube.getChild("wolfCapeMain");
        this.wolfCapeLower = wolfCapeMain.getChild("wolfCapeLower");
        this.wolfCapeTail01 = wolfCapeLower.getChild("wolfCapeTail01");
        this.wolfCapeTail02 = wolfCapeTail01.getChild("wolfCapeTail02");
        this.wolfCapeTail03 = wolfCapeTail02.getChild("wolfCapeTail03");
        this.wolfCapeTailSlope = wolfCapeLower.getChild("wolfCapeTailSlope");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = HumanoidModel.createMesh(new CubeDeformation(0F), 0F);
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition baseCube = partdefinition.getChild("body").addOrReplaceChild("baseCube", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition wolfCapeArmL1 = baseCube.addOrReplaceChild("wolfCapeArmL1", CubeListBuilder.create().texOffs(97, 0).mirror().addBox(-1.5F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.0F, 0.0F, 2.4F, -0.0524F, -0.0698F, 0.1745F));
        PartDefinition wolfCapeArmL2 = wolfCapeArmL1.addOrReplaceChild("wolfCapeArmL2", CubeListBuilder.create().texOffs(97, 8).mirror().addBox(-1.5F, -0.8F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.5F, -4.9F, -0.1047F, 0.0F, 0.0F));
        PartDefinition lClaw01 = wolfCapeArmL2.addOrReplaceChild("lClaw01", CubeListBuilder.create().texOffs(109, 8).mirror().addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 1.8F, 0.0F, 0.1396F, 0.0F, 0.1047F));
        PartDefinition lClaw02 = wolfCapeArmL2.addOrReplaceChild("lClaw02", CubeListBuilder.create().texOffs(109, 8).mirror().addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, 0.1396F, 0.0F, 0.0F));
        PartDefinition lClaw03 = wolfCapeArmL2.addOrReplaceChild("lClaw03", CubeListBuilder.create().texOffs(109, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 1.8F, 0.0F, 0.1396F, 0.0F, -0.1047F));
        PartDefinition wolfCapeArmR1 = baseCube.addOrReplaceChild("wolfCapeArmR1", CubeListBuilder.create().texOffs(97, 0).addBox(-1.5F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 2.4F, -0.0524F, 0.0698F, -0.1745F));
        PartDefinition wolfCapeArmR2 = wolfCapeArmR1.addOrReplaceChild("wolfCapeArmR2", CubeListBuilder.create().texOffs(97, 8).addBox(-1.5F, -0.8F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -4.9F, -0.1047F, 0.0F, 0.0F));
        PartDefinition rClaw01 = wolfCapeArmR2.addOrReplaceChild("rClaw01", CubeListBuilder.create().texOffs(109, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.9F, 0.0F, 0.1396F, 0.0F, -0.1047F));
        PartDefinition rClaw02 = wolfCapeArmR2.addOrReplaceChild("rClaw02", CubeListBuilder.create().texOffs(109, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.9F, 0.0F, 0.1396F, 0.0F, 0.0F));
        PartDefinition rClaw03 = wolfCapeArmR2.addOrReplaceChild("rClaw03", CubeListBuilder.create().texOffs(109, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 1.9F, 0.0F, 0.1396F, 0.0F, 0.1047F));
        PartDefinition wolfCapeMain = baseCube.addOrReplaceChild("wolfCapeMain", CubeListBuilder.create().texOffs(71, 0).addBox(-4.5F, 0.0F, 1.6F, 9.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1047F, 0.0F, 0.0F));
        PartDefinition wolfCapeLower = wolfCapeMain.addOrReplaceChild("wolfCapeLower", CubeListBuilder.create().texOffs(71, 11).addBox(-4.0F, 0.0F, -0.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.8F, 2.1F, -0.0873F, 0.0F, 0.0F));
        PartDefinition wolfCapeTail01 = wolfCapeLower.addOrReplaceChild("wolfCapeTail01", CubeListBuilder.create().texOffs(107, 39).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.8F, 0.4F, 0.5236F, 0.0F, 0.0F));
        PartDefinition wolfCapeTail02 = wolfCapeTail01.addOrReplaceChild("wolfCapeTail02", CubeListBuilder.create().texOffs(107, 48).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.9F, 0.0F, 0.1222F, 0.0F, 0.0F));
        PartDefinition wolfCapeTail03 = wolfCapeTail02.addOrReplaceChild("wolfCapeTail03", CubeListBuilder.create().texOffs(97, 44).addBox(-1.0F, -1.4F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0524F, 0.0F, 0.0F));
        PartDefinition wolfCapeTailSlope = wolfCapeLower.addOrReplaceChild("wolfCapeTailSlope", CubeListBuilder.create().texOffs(110, 34).addBox(-1.5F, -3.0F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.3F, 0.9F, 0.2793F, 0.0F, 0.0F));
        PartDefinition bipedLeftArm = partdefinition.addOrReplaceChild("bipedLeftArm", CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.1F));
        PartDefinition bipedLeftLeg = partdefinition.addOrReplaceChild("bipedLeftLeg", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.9F, 12.0F, 0.1F));
        return LayerDefinition.create(meshdefinition, 128, 64);
    }

    @Override
    public void setupAnim(T state) {
        super.setupAnim(state);
        this.head.visible = false;
        this.hat.visible = false;
        this.body.visible = true;
        this.rightArm.visible = false;
        this.leftArm.visible = false;
        this.rightLeg.visible = false;
        this.leftLeg.visible = false;
        this.wolfCapeArmL1.visible = true;
        this.wolfCapeArmR1.visible = true;
        this.wolfCapeMain.visible = true;
        if (state instanceof AvatarRenderState avatar) {
            float angle = Math.min(6.0F + avatar.capeLean / 2.0F + avatar.capeFlap, 90.0F);
            this.body.y += 0.05F;
            this.body.z += 0.025F;
            this.body.rotateBy(new Quaternionf().rotateX(angle * (float) (Math.PI / 180.0)).rotateZ(avatar.capeLean2 / 2.0F * (float) (Math.PI / 180.0)));
        }
        // TODO(T3): the old 1.21.1 renderToBuffer drew two passes for players (cape main rotated by cloak physics, then shoulder straps unrotated); renderToBuffer is final now and the model gets a single submit, so all cape parts share the cloak rotation.
    }

}
