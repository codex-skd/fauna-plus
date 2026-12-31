/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class ModArmorMaterials {

    private static final Map<String, ArmorMaterial> INSTANCES = new java.util.HashMap<>();
    private static final Map<String, Supplier<Item>> REPAIRS = new java.util.HashMap<>();

    private static final Map<ArmorItem.Type, Integer> CAPE_DEFENSE = Map.of(
            ArmorItem.Type.HELMET, 0,
            ArmorItem.Type.CHESTPLATE, 3,
            ArmorItem.Type.LEGGINGS, 0,
            ArmorItem.Type.BOOTS, 0
    );

    public static final Holder<ArmorMaterial> WOLF_CAPE_CLASSIC = registerCape("wolf_cape_classic", () -> ModItems.WOLF_PELT_SNOWY.get());
    public static final Holder<ArmorMaterial> WOLF_CAPE_TIMBER = registerCape("wolf_cape_timber", () -> ModItems.WOLF_PELT_TIMBER.get());
    public static final Holder<ArmorMaterial> WOLF_CAPE_BLACK = registerCape("wolf_cape_black", () -> ModItems.WOLF_PELT_BLACK.get());
    public static final Holder<ArmorMaterial> WOLF_CAPE_ARCTIC = registerCape("wolf_cape_arctic", () -> ModItems.WOLF_PELT_ARCTIC.get());
    public static final Holder<ArmorMaterial> WOLF_CAPE_BROWN = registerCape("wolf_cape_brown", () -> ModItems.WOLF_PELT_BROWN.get());
    public static final Holder<ArmorMaterial> WOLF_CAPE_RED = registerCape("wolf_cape_red", () -> ModItems.WOLF_PELT_RED.get());
    public static final Holder<ArmorMaterial> BEAR_CAPE_BROWN = registerCape("bear_cape_brown", () -> ModItems.BEAR_SKIN_BROWN.get());
    public static final Holder<ArmorMaterial> BEAR_CAPE_BLACK = registerCape("bear_cape_black", () -> ModItems.BEAR_SKIN_BLACK.get());
    public static final Holder<ArmorMaterial> BEAR_CAPE_KERMODE = registerCape("bear_cape_kermode", () -> ModItems.BEAR_SKIN_KERMODE.get());

    private static Holder<ArmorMaterial> registerCape(String id, Supplier<Item> repair) {
        REPAIRS.put(id, repair);
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, id);
        ArmorMaterial material = INSTANCES.computeIfAbsent(id, key -> Registry.register(BuiltInRegistries.ARMOR_MATERIAL, location,
                new ArmorMaterial(CAPE_DEFENSE, 15, SoundEvents.ARMOR_EQUIP_LEATHER,
                        () -> Ingredient.of(REPAIRS.get(key).get()),
                        List.of(new ArmorMaterial.Layer(location)),
                        0.0F, 0.0F)));
        return BuiltInRegistries.ARMOR_MATERIAL.wrapAsHolder(material);
    }

    public static void init() {
        // Ensures the class is loaded (and its armor materials registered) at mod init time.
    }

}
