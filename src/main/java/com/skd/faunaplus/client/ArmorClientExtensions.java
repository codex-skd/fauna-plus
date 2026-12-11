/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 26.3 in Fauna Plus. */
package com.skd.faunaplus.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.client.model.armor.ModelBearCape;
import com.skd.faunaplus.client.model.armor.ModelWolfCape;
import com.skd.faunaplus.init.ModItems;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.client.resources.model.EquipmentClientInfo;

/**
 * Fabric replacement for the NeoForge {@code IClientItemExtensions#getHumanoidArmorModel} hook:
 * the capes are rendered through Fabric's {@link ArmorRenderer} for the chest slot, using the
 * same baked models as the NeoForge version and vanilla's {@link EquipmentLayerRenderer} for
 * the equipment asset texture (with dyeable/glint handling), matching the vanilla pipeline.
 */
public class ArmorClientExtensions {

    private static ModelWolfCape<HumanoidRenderState> wolfCapeModel;
    private static ModelBearCape<HumanoidRenderState> bearCapeModel;

    public static void init() {
        // NOTE(port): the Factory API receives the renderer context, which provides the vanilla
        // equipment layer renderer used to resolve each cape's equipment asset texture.
        ArmorRenderer.Factory wolfFactory = context -> {
            EquipmentLayerRenderer equipment = context.getEquipmentRenderer();
            return (poseStack, submitNodeCollector, stack, humanoidRenderState, slot, light, contextModel) ->
                    submitCape(equipment, poseStack, submitNodeCollector, stack, humanoidRenderState, slot, light, getWolfModel());
        };
        ArmorRenderer.Factory bearFactory = context -> {
            EquipmentLayerRenderer equipment = context.getEquipmentRenderer();
            return (poseStack, submitNodeCollector, stack, humanoidRenderState, slot, light, contextModel) ->
                    submitCape(equipment, poseStack, submitNodeCollector, stack, humanoidRenderState, slot, light, getBearModel());
        };
        ArmorRenderer.register(wolfFactory,
                ModItems.WOLF_CAPE_CLASSIC.get(),
                ModItems.WOLF_CAPE_TIMBER.get(),
                ModItems.WOLF_CAPE_BLACK.get(),
                ModItems.WOLF_CAPE_ARCTIC.get(),
                ModItems.WOLF_CAPE_BROWN.get(),
                ModItems.WOLF_CAPE_RED.get());
        ArmorRenderer.register(bearFactory,
                ModItems.BEAR_CAPE_BROWN.get(),
                ModItems.BEAR_CAPE_BLACK.get(),
                ModItems.BEAR_CAPE_KERMODE.get());
    }

    private static void submitCape(EquipmentLayerRenderer equipment, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
            ItemStack stack, HumanoidRenderState state, EquipmentSlot slot, int light, Model<HumanoidRenderState> model) {
        if (slot != EquipmentSlot.CHEST) {
            return;
        }
        Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable == null || equippable.assetId().isEmpty()) {
            return;
        }
        // NOTE(port): Pose and per-slot visibility are applied by the model's setupAnim(renderState),
        // matching the behaviour of the NeoForge IClientItemExtensions#getHumanoidArmorModel hook.
        model.setupAnim(state);
        equipment.renderLayers(EquipmentClientInfo.LayerType.HUMANOID, equippable.assetId().get(),
                model, state, stack, poseStack, submitNodeCollector, light, OverlayTexture.NO_OVERLAY);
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
        return net.minecraft.client.Minecraft.getInstance().getEntityModels().bakeLayer(new ModelLayerLocation(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, name), "main"));
    }

}
