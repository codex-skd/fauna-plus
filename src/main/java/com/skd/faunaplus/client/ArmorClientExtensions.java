/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.client.model.armor.ModelBearCape;
import com.skd.faunaplus.client.model.armor.ModelWolfCape;
import com.skd.faunaplus.init.ModArmorMaterials;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraft.world.entity.EquipmentSlot;

public class ArmorClientExtensions {

    private static ModelWolfCape<HumanoidRenderState> wolfCapeModel;
    private static ModelBearCape<HumanoidRenderState> bearCapeModel;

    public static void init(BusGroup modBus) {
        // No-op on Forge: client item extensions are attached through Item#initializeClient (see ItemCape),
        // as Forge has no RegisterClientExtensionsEvent.
    }

    public static IClientItemExtensions extensionsFor(ArmorMaterial material) {
        if (material == ModArmorMaterials.BEAR_CAPE_BROWN || material == ModArmorMaterials.BEAR_CAPE_BLACK
                || material == ModArmorMaterials.BEAR_CAPE_KERMODE) {
            return bearExtensions();
        }
        return wolfExtensions();
    }

    public static IClientItemExtensions wolfExtensions() {
        return new IClientItemExtensions() {
            @Override
            public Model getGenericArmorModel(HumanoidRenderState renderState, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                // Pose and per-slot visibility are applied by the model's setupAnim(renderState); the caller copies
                // no properties, matching the render-state-driven equipment pipeline used on NeoForge.
                return getWolfModel();
            }
        };
    }

    public static IClientItemExtensions bearExtensions() {
        return new IClientItemExtensions() {
            @Override
            public Model getGenericArmorModel(HumanoidRenderState renderState, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                // Pose and per-slot visibility are applied by the model's setupAnim(renderState); the caller copies
                // no properties, matching the render-state-driven equipment pipeline used on NeoForge.
                return getBearModel();
            }
        };
    }

    private static ModelWolfCape<HumanoidRenderState> getWolfModel() {
        if (wolfCapeModel == null) {
            wolfCapeModel = new ModelWolfCape<>(bakeLayer("wolf_cape"));
        }
        return wolfCapeModel;
    }

    private static ModelBearCape<HumanoidRenderState> getBearModel() {
        if (bearCapeModel == null) {
            bearCapeModel = new ModelBearCape<>(bakeLayer("bear_cape"));
        }
        return bearCapeModel;
    }

    private static ModelPart bakeLayer(String name) {
        return Minecraft.getInstance().getEntityModels().bakeLayer(new ModelLayerLocation(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, name), "main"));
    }

}
