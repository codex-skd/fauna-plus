/* Original Fauna Plus model and animations. */
package com.skd.faunaplus.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.skd.faunaplus.client.model.abstracts.ModelBAP;
import com.skd.faunaplus.entity.util.abstracts.EntityBAPSquid;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public abstract class ModelLargeSquid<T extends Entity> extends ModelBAP<T> {

    private static final float[] CAGE = {0.12F, 0.5F, 0.6F, 0.5F};

    protected final ModelPart root;
    private final ModelPart mantle;
    private final ModelPart siphon;
    private final ModelPart lFin;
    private final ModelPart rFin;
    private final ModelPart lFinTip;
    private final ModelPart rFinTip;
    private final ModelPart lClub;
    private final ModelPart rClub;
    private final ModelPart[] lTent;
    private final ModelPart[] rTent;
    private final ModelPart[][] arm = new ModelPart[8][5];
    private float partialTick;

    protected ModelLargeSquid(ModelPart root, int tentacleJoints) {
        this.root = root;
        ModelPart head = root.getChild("head");
        this.mantle = head.getChild("mantle");
        this.siphon = mantle.getChild("siphon");
        this.lFin = mantle.getChild("lFin");
        this.lFinTip = lFin.getChild("lFinTip");
        this.rFin = mantle.getChild("rFin");
        this.rFinTip = rFin.getChild("rFinTip");
        for (int i = 0; i < 8; i++) {
            this.arm[i][0] = head.getChild("arm" + i + "0");
            for (int j = 1; j < 5; j++) {
                this.arm[i][j] = arm[i][j - 1].getChild("arm" + i + j);
            }
        }
        this.lTent = new ModelPart[tentacleJoints];
        this.rTent = new ModelPart[tentacleJoints];
        for (int j = 0; j < tentacleJoints; j++) {
            if (j == 0) {
                this.lTent[j] = head.getChild("lTent0");
                this.rTent[j] = head.getChild("rTent0");
            } else {
                this.lTent[j] = lTent[j - 1].getChild("lTent" + j);
                this.rTent[j] = rTent[j - 1].getChild("rTent" + j);
            }
        }
        this.lClub = lTent[tentacleJoints - 1].getChild("lClub");
        this.rClub = rTent[tentacleJoints - 1].getChild("rClub");
    }

    public void animate(float age, float open, float held, float seed) {
        root.getAllParts().forEach(ModelPart::resetPose);

        float t = age + seed;
        float w = t * 0.16F;
        for (int side = 0; side < 2; side++) {
            float s = side == 0 ? 1F : -1F;
            ModelPart fin = side == 0 ? lFin : rFin;
            ModelPart finTip = side == 0 ? lFinTip : rFinTip;
            ModelPart[] tent = side == 0 ? lTent : rTent;
            ModelPart club = side == 0 ? lClub : rClub;
            fin.yRot += s * 0.3F * Mth.sin(w); // the fins ripple from the root to the edge
            finTip.yRot += s * 0.42F * Mth.sin(w - 0.9F);
            for (int j = 0; j < tent.length; j++) {
                // tentacles trail; with prey, they fold in zigzag
                float f = j == 0 ? -0.2F : (j % 2 != 0 ? 0.62F : -0.55F);
                tent[j].xRot += 0.06F * Mth.sin(t * 0.08F - 0.7F * j + s) + f * held;
                tent[j].zRot += 0.05F * Mth.sin(t * 0.07F - 0.6F * j) * (1F - held);
            }
            club.xRot += 0.1F * Mth.sin(t * 0.08F - 5F) - 0.4F * held;
        }
        mantle.xRot += 0.03F * Mth.sin(t * 0.08F);
        siphon.xRot -= 0.25F * open;
        float grip = held * (0.85F + 0.15F * Mth.sin(t * 0.35F));
        for (int i = 0; i < 8; i++) {
            arm[i][0].xRot += -0.06F + 0.3F * open * (1F - held) + 0.95F * grip;
            arm[i][0].zRot += 0.04F * Mth.sin(t * 0.09F + i * 2F);
            for (int j = 1; j < 5; j++) {
                // a cage: out at the base, in at the tips
                arm[i][j].xRot += (-0.05F * open + 0.06F * Mth.sin(t * 0.09F - 0.8F * j + i)) * (1F - 0.5F * held) - CAGE[j - 1] * grip;
                arm[i][j].zRot += 0.05F * Mth.sin(t * 0.08F - 0.7F * j + i * 2F);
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
        float held = 0F;
        if (entity instanceof EntityBAPSquid) {
            held = AnimMath.smooth(((EntityBAPSquid) entity).getHeldAmount(partialTick));
        }
        animate(age, open, held, AnimMath.seed(entity));
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
