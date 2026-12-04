/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;

// TODO(T3): resources - each material needs an equipment asset json (data/<ns>/equipment_asset/<id>.json)
// and an item repair tag json (data/fauna_plus/tags/item/repairs_cape_<id>.json).
public class ModArmorMaterials {

    private static final Map<ArmorType, Integer> CAPE_DEFENSE = Map.of(
            ArmorType.HELMET, 0,
            ArmorType.CHESTPLATE, 3,
            ArmorType.LEGGINGS, 0,
            ArmorType.BOOTS, 0
    );

    public static final ArmorMaterial WOLF_CAPE_CLASSIC = registerCape("wolf_cape_classic");
    public static final ArmorMaterial WOLF_CAPE_TIMBER = registerCape("wolf_cape_timber");
    public static final ArmorMaterial WOLF_CAPE_BLACK = registerCape("wolf_cape_black");
    public static final ArmorMaterial WOLF_CAPE_ARCTIC = registerCape("wolf_cape_arctic");
    public static final ArmorMaterial WOLF_CAPE_BROWN = registerCape("wolf_cape_brown");
    public static final ArmorMaterial WOLF_CAPE_RED = registerCape("wolf_cape_red");
    public static final ArmorMaterial BEAR_CAPE_BROWN = registerCape("bear_cape_brown");
    public static final ArmorMaterial BEAR_CAPE_BLACK = registerCape("bear_cape_black");
    public static final ArmorMaterial BEAR_CAPE_KERMODE = registerCape("bear_cape_kermode");

    private static ArmorMaterial registerCape(String id) {
        return new ArmorMaterial(5, CAPE_DEFENSE, 15, SoundEvents.ARMOR_EQUIP_LEATHER,
                0.0F, 0.0F,
                TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FaunaPlus.MODID, "repairs_cape_" + id)),
                ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(FaunaPlus.MODID, id)));
    }

}
