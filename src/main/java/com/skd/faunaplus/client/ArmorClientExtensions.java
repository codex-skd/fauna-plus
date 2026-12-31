/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.client.model.armor.ModelBearCape;
import com.skd.faunaplus.client.model.armor.ModelWolfCape;
import com.skd.faunaplus.init.ModItems;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/**
 * Fabric replacement for the NeoForge {@code IClientItemExtensions#getHumanoidArmorModel} hook:
 * the capes are rendered through Fabric's {@link ArmorRenderer} for the chest slot, using the
 * same baked models as the NeoForge version and the cape's armor texture.
 */
public class ArmorClientExtensions {

    private static ModelWolfCape<LivingEntity> wolfCapeModel;
    private static ModelBearCape<LivingEntity> bearCapeModel;

    public static void init() {
        ArmorRenderer.register((matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
            if (slot != EquipmentSlot.CHEST) {
                return;
            }
            ModelWolfCape<LivingEntity> model = getWolfModel();
            renderCape(matrices, vertexConsumers, stack, entity, light, contextModel, model);
        },
                ModItems.WOLF_CAPE_CLASSIC.get(),
                ModItems.WOLF_CAPE_TIMBER.get(),
                ModItems.WOLF_CAPE_BLACK.get(),
                ModItems.WOLF_CAPE_ARCTIC.get(),
                ModItems.WOLF_CAPE_BROWN.get(),
                ModItems.WOLF_CAPE_RED.get());
        ArmorRenderer.register((matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
            if (slot != EquipmentSlot.CHEST) {
                return;
            }
            ModelBearCape<LivingEntity> model = getBearModel();
            renderCape(matrices, vertexConsumers, stack, entity, light, contextModel, model);
        },
                ModItems.BEAR_CAPE_BROWN.get(),
                ModItems.BEAR_CAPE_BLACK.get(),
                ModItems.BEAR_CAPE_KERMODE.get());
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <M extends HumanoidModel<LivingEntity>> void renderCape(PoseStack matrices, MultiBufferSource vertexConsumers,
            ItemStack stack, LivingEntity entity, int light, HumanoidModel<LivingEntity> contextModel, M model) {
        ((HumanoidModel) contextModel).copyPropertiesTo(model);
        applyVisibility(model);
        model.setupAnim(entity, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
        ArmorRenderer.renderPart(matrices, vertexConsumers, light, stack, model, capeTexture(stack));
    }

    private static ResourceLocation capeTexture(ItemStack stack) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return ResourceLocation.fromNamespaceAndPath(id.getNamespace(), "textures/models/armor/" + id.getPath() + "_layer_1.png");
    }

    @SuppressWarnings("unchecked")
    private static void applyVisibility(HumanoidModel<?> model) {
        HumanoidModel<LivingEntity> m = (HumanoidModel<LivingEntity>) model;
        m.head.visible = false;
        m.hat.visible = false;
        m.body.visible = true;
        m.rightArm.visible = false;
        m.leftArm.visible = false;
        m.rightLeg.visible = false;
        m.leftLeg.visible = false;
    }

    private static ModelWolfCape<LivingEntity> getWolfModel() {
        if (wolfCapeModel == null) {
            wolfCapeModel = new ModelWolfCape<>(bakeLayer("wolf_cape"));
        }
        return wolfCapeModel;
    }

    private static ModelBearCape<LivingEntity> getBearModel() {
        if (bearCapeModel == null) {
            bearCapeModel = new ModelBearCape<>(bakeLayer("bear_cape"));
        }
        return bearCapeModel;
    }

    private static ModelPart bakeLayer(String name) {
        return Minecraft.getInstance().getEntityModels().bakeLayer(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, name), "main"));
    }

}
