/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.client;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.client.model.armor.ModelBearCape;
import com.skd.faunaplus.client.model.armor.ModelWolfCape;
import com.skd.faunaplus.init.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

public class ArmorClientExtensions {

    private static ModelWolfCape<HumanoidRenderState> wolfCapeModel;
    private static ModelBearCape<HumanoidRenderState> bearCapeModel;

    public static void init(IEventBus modBus) {
        modBus.addListener(ArmorClientExtensions::registerExtensions);
    }

    private static void registerExtensions(RegisterClientExtensionsEvent event) {
        IClientItemExtensions wolf = new IClientItemExtensions() {
            @Override
            public Model getHumanoidArmorModel(ItemStack itemStack, EquipmentClientInfo.LayerType layerType, Model original) {
                // Pose and per-slot visibility are applied by the model's setupAnim(renderState); property copying from
                // the original humanoid model is done by IClientItemExtensions#getGenericArmorModel.
                // TODO(T3): per-entity animation via IClientItemExtensions#setupModelAnimations is not invoked by the
                // 26.1.2 equipment render pipeline, so the cape relies on the render-state-driven pose in setupAnim.
                return getWolfModel();
            }
        };
        IClientItemExtensions bear = new IClientItemExtensions() {
            @Override
            public Model getHumanoidArmorModel(ItemStack itemStack, EquipmentClientInfo.LayerType layerType, Model original) {
                // Pose and per-slot visibility are applied by the model's setupAnim(renderState); property copying from
                // the original humanoid model is done by IClientItemExtensions#getGenericArmorModel.
                // TODO(T3): per-entity animation via IClientItemExtensions#setupModelAnimations is not invoked by the
                // 26.1.2 equipment render pipeline, so the cape relies on the render-state-driven pose in setupAnim.
                return getBearModel();
            }
        };
        event.registerItem(wolf,
                ModItems.WOLF_CAPE_CLASSIC.get(),
                ModItems.WOLF_CAPE_TIMBER.get(),
                ModItems.WOLF_CAPE_BLACK.get(),
                ModItems.WOLF_CAPE_ARCTIC.get(),
                ModItems.WOLF_CAPE_BROWN.get(),
                ModItems.WOLF_CAPE_RED.get());
        event.registerItem(bear,
                ModItems.BEAR_CAPE_BROWN.get(),
                ModItems.BEAR_CAPE_BLACK.get(),
                ModItems.BEAR_CAPE_KERMODE.get());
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
