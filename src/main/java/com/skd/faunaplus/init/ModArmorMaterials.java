/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class ModArmorMaterials {

    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, FaunaPlus.MODID);

    private static final Map<ArmorItem.Type, Integer> CAPE_DEFENSE = Map.of(
            ArmorItem.Type.HELMET, 0,
            ArmorItem.Type.CHESTPLATE, 3,
            ArmorItem.Type.LEGGINGS, 0,
            ArmorItem.Type.BOOTS, 0
    );

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> WOLF_CAPE_CLASSIC = registerCape("wolf_cape_classic", () -> ModItems.WOLF_PELT_SNOWY);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> WOLF_CAPE_TIMBER = registerCape("wolf_cape_timber", () -> ModItems.WOLF_PELT_TIMBER);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> WOLF_CAPE_BLACK = registerCape("wolf_cape_black", () -> ModItems.WOLF_PELT_BLACK);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> WOLF_CAPE_ARCTIC = registerCape("wolf_cape_arctic", () -> ModItems.WOLF_PELT_ARCTIC);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> WOLF_CAPE_BROWN = registerCape("wolf_cape_brown", () -> ModItems.WOLF_PELT_BROWN);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> WOLF_CAPE_RED = registerCape("wolf_cape_red", () -> ModItems.WOLF_PELT_RED);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> BEAR_CAPE_BROWN = registerCape("bear_cape_brown", () -> ModItems.BEAR_SKIN_BROWN);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> BEAR_CAPE_BLACK = registerCape("bear_cape_black", () -> ModItems.BEAR_SKIN_BLACK);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> BEAR_CAPE_KERMODE = registerCape("bear_cape_kermode", () -> ModItems.BEAR_SKIN_KERMODE);

    private static DeferredHolder<ArmorMaterial, ArmorMaterial> registerCape(String id, Supplier<DeferredItem<Item>> repair) {
        return ARMOR_MATERIALS.register(id, () -> new ArmorMaterial(CAPE_DEFENSE, 15, SoundEvents.ARMOR_EQUIP_LEATHER,
                () -> Ingredient.of(repair.get().get()),
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, id))),
                0.0F, 0.0F));
    }

    public static void init(IEventBus bus) {
        ARMOR_MATERIALS.register(bus);
    }

}
