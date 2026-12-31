/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.item;

import com.skd.faunaplus.client.ArmorClientExtensions;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class ItemCape extends ArmorItem {

    private final Holder<ArmorMaterial> capeMaterial;

    public ItemCape(Holder<ArmorMaterial> material, Properties properties) {
        super(material, ArmorItem.Type.CHESTPLATE, properties);
        this.capeMaterial = material;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(ArmorClientExtensions.extensionsFor(this.capeMaterial));
    }

}
