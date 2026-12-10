/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.client;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.client.model.armor.ModelBearCape;
import com.skd.faunaplus.client.model.armor.ModelWolfCape;
import com.skd.faunaplus.init.ModArmorMaterials;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.eventbus.api.IEventBus;

public class ArmorClientExtensions {

    private static ModelWolfCape<LivingEntity> wolfCapeModel;
    private static ModelBearCape<LivingEntity> bearCapeModel;

    public static void init(IEventBus modBus) {
        // No-op on Forge: Forge 1.21.1 has no RegisterClientExtensionsEvent. The extensions are attached
        // through Item#initializeClient (see ItemCape) instead, so behaviour is kept identical.
    }

    public static IClientItemExtensions extensionsFor(Holder<ArmorMaterial> material) {
        if (material.value() == ModArmorMaterials.BEAR_CAPE_BROWN.get()
                || material.value() == ModArmorMaterials.BEAR_CAPE_BLACK.get()
                || material.value() == ModArmorMaterials.BEAR_CAPE_KERMODE.get()) {
            return bearExtensions();
        }
        return wolfExtensions();
    }

    public static IClientItemExtensions wolfExtensions() {
        return new IClientItemExtensions() {
            @Override
            @SuppressWarnings({"unchecked", "rawtypes"})
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                ModelWolfCape<LivingEntity> model = getWolfModel();
                ((HumanoidModel) original).copyPropertiesTo(model);
                applyVisibility(model);
                model.setupAnim(livingEntity, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
                return model;
            }
        };
    }

    public static IClientItemExtensions bearExtensions() {
        return new IClientItemExtensions() {
            @Override
            @SuppressWarnings({"unchecked", "rawtypes"})
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                ModelBearCape<LivingEntity> model = getBearModel();
                ((HumanoidModel) original).copyPropertiesTo(model);
                applyVisibility(model);
                model.setupAnim(livingEntity, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
                return model;
            }
        };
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
