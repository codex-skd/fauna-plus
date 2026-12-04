/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

public class ItemCape extends Item {

    public ItemCape(ArmorMaterial material, Item.Properties properties) {
        super(properties.humanoidArmor(material, ArmorType.CHESTPLATE));
    }

}
