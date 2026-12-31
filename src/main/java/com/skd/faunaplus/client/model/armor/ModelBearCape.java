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
 * BearCape - cybercat5555
 * Created using Tabula 7.0.1
 */
public class ModelBearCape<T extends HumanoidRenderState> extends HumanoidModel<T> {

    public ModelPart baseCube;
    public ModelPart bearCapeArmR1;
    public ModelPart bearCapeArmL1;
    public ModelPart bearCapeMain;
    public ModelPart bearCapeArmL2;
    public ModelPart lClaw01;
    public ModelPart lClaw02;
    public ModelPart lClaw03;
    public ModelPart bearCapeLower;
    public ModelPart bearCapeTatter;
    public ModelPart bearCapeArmR2;
    public ModelPart rClaw01;
    public ModelPart rClaw02;
    public ModelPart rClaw03;

    public ModelBearCape(ModelPart root) {
        super(root);
        this.baseCube = body.getChild("baseCube");
        this.bearCapeArmL1 = baseCube.getChild("bearCapeArmL1");
        this.bearCapeArmL2 = bearCapeArmL1.getChild("bearCapeArmL2");
        this.lClaw01 = bearCapeArmL2.getChild("lClaw01");
        this.lClaw02 = bearCapeArmL2.getChild("lClaw02");
        this.lClaw03 = bearCapeArmL2.getChild("lClaw03");
        this.bearCapeMain = baseCube.getChild("bearCapeMain");
        this.bearCapeLower = bearCapeMain.getChild("bearCapeLower");
        this.bearCapeTatter = bearCapeLower.getChild("bearCapeTatter");
        this.bearCapeArmR1 = baseCube.getChild("bearCapeArmR1");
        this.bearCapeArmR2 = bearCapeArmR1.getChild("bearCapeArmR2");
        this.rClaw01 = bearCapeArmR2.getChild("rClaw01");
        this.rClaw02 = bearCapeArmR2.getChild("rClaw02");
        this.rClaw03 = bearCapeArmR2.getChild("rClaw03");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = HumanoidModel.createMesh(new CubeDeformation(0F), 0F);
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition baseCube = partdefinition.getChild("body").addOrReplaceChild("baseCube", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition bearCapeArmL1 = baseCube.addOrReplaceChild("bearCapeArmL1", CubeListBuilder.create().texOffs(97, 0).mirror().addBox(-2.0F, -0.5F, -5.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.0F, 0.0F, 2.4F, -0.0524F, -0.0698F, 0.1745F));
        PartDefinition bearCapeArmL2 = bearCapeArmL1.addOrReplaceChild("bearCapeArmL2", CubeListBuilder.create().texOffs(97, 8).mirror().addBox(-2.0F, -0.8F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.5F, -4.9F, -0.1047F, 0.0F, 0.0F));
        PartDefinition lClaw01 = bearCapeArmL2.addOrReplaceChild("lClaw01", CubeListBuilder.create().texOffs(109, 8).mirror().addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4F, 2.4F, 0.0F, 0.1396F, 0.0F, 0.1047F));
        PartDefinition lClaw02 = bearCapeArmL2.addOrReplaceChild("lClaw02", CubeListBuilder.create().texOffs(109, 8).mirror().addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.1396F, 0.0F, 0.0F));
        PartDefinition lClaw03 = bearCapeArmL2.addOrReplaceChild("lClaw03", CubeListBuilder.create().texOffs(109, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4F, 2.4F, 0.0F, 0.1396F, 0.0F, -0.1047F));
        PartDefinition bearCapeMain = baseCube.addOrReplaceChild("bearCapeMain", CubeListBuilder.create().texOffs(71, 0).addBox(-5.0F, 0.0F, 1.6F, 10.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1047F, 0.0F, 0.0F));
        PartDefinition bearCapeLower = bearCapeMain.addOrReplaceChild("bearCapeLower", CubeListBuilder.create().texOffs(71, 11).addBox(-4.5F, 0.0F, -0.5F, 9.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.9F, 2.1F, -0.0873F, 0.0F, 0.0F));
        PartDefinition bearCapeTatter = bearCapeLower.addOrReplaceChild("bearCapeTatter", CubeListBuilder.create().texOffs(71, 21).addBox(-4.0F, 0.0F, -0.5F, 8.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.9F, 0.0F, 0.0873F, 0.0F, 0.0F));
        PartDefinition bearCapeArmR1 = baseCube.addOrReplaceChild("bearCapeArmR1", CubeListBuilder.create().texOffs(97, 0).addBox(-2.0F, -0.5F, -5.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 2.4F, -0.0524F, 0.0698F, -0.1745F));
        PartDefinition bearCapeArmR2 = bearCapeArmR1.addOrReplaceChild("bearCapeArmR2", CubeListBuilder.create().texOffs(97, 8).addBox(-2.0F, -0.8F, -0.5F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, -4.9F, -0.1047F, 0.0F, 0.0F));
        PartDefinition rClaw01 = bearCapeArmR2.addOrReplaceChild("rClaw01", CubeListBuilder.create().texOffs(109, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4F, 2.4F, 0.0F, 0.1396F, 0.0F, -0.1047F));
        PartDefinition rClaw02 = bearCapeArmR2.addOrReplaceChild("rClaw02", CubeListBuilder.create().texOffs(109, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.4F, 0.0F, 0.1396F, 0.0F, 0.0F));
        PartDefinition rClaw03 = bearCapeArmR2.addOrReplaceChild("rClaw03", CubeListBuilder.create().texOffs(109, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 2.4F, 0.0F, 0.1396F, 0.0F, 0.1047F));
        PartDefinition bipedLeftArm = partdefinition.addOrReplaceChild("bipedLeftArm", CubeListBuilder.create().texOffs(40, 16).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.1F));
        PartDefinition bipedLeftLeg = partdefinition.addOrReplaceChild("bipedLeftLeg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.9F, 12.0F, 0.0F));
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
        this.bearCapeArmL1.visible = true;
        this.bearCapeArmR1.visible = true;
        this.bearCapeMain.visible = true;
        if (state instanceof AvatarRenderState avatar) {
            float angle = Math.min(6.0F + avatar.capeLean / 2.0F + avatar.capeFlap, 90.0F);
            this.body.y += 0.05F;
            this.body.z += 0.025F;
            this.body.rotateBy(new Quaternionf().rotateX(angle * (float) (Math.PI / 180.0)).rotateZ(avatar.capeLean2 / 2.0F * (float) (Math.PI / 180.0)));
        }
        // TODO(T3): the old 1.21.1 renderToBuffer drew two passes for players (cape main rotated by cloak physics, then shoulder straps unrotated); renderToBuffer is final now and the model gets a single submit, so all cape parts share the cloak rotation.
    }

}
