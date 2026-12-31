/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.item;

import com.skd.faunaplus.client.ArmorClientExtensions;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class ItemCape extends Item {

    private final ArmorMaterial material;

    public ItemCape(ArmorMaterial material, Item.Properties properties) {
        super(properties.humanoidArmor(material, ArmorType.CHESTPLATE));
        this.material = material;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(ArmorClientExtensions.extensionsFor(this.material));
    }

}
