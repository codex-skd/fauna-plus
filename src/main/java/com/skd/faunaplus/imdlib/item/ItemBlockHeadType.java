/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.item;

import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.imdlib.util.HeadType;
import com.skd.faunaplus.imdlib.util.registry.CreativeTabRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ItemBlockHeadType extends ItemBlockSkull {

    private final HeadType type;

    public ItemBlockHeadType(Block block, HeadType type, String id, IVariant variant, CreativeTabRegistry.TabSupplier group) {
        this(block, type, id, variant, new Item.Properties());
        CreativeTabRegistry.registerItem(group, this);
    }

    public ItemBlockHeadType(Block block, HeadType type, String id, IVariant variant, CreativeModeTab group) {
        this(block, type, id, variant, new Item.Properties());
        CreativeTabRegistry.registerItem(group, this);
    }

    public ItemBlockHeadType(Block block, HeadType type, String id, IVariant variant, Item.Properties prop) {
        super(block, type.getPlacementType(), id, variant, withDescription(type, id, withId(type, id, prop)));
        this.type = type;
    }

    private static Item.Properties withId(HeadType type, String id, Item.Properties prop) {
        return prop.setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(type.getMod(), type.getName() + "_" + id)));
    }

    private static Item.Properties withDescription(HeadType type, String id, Item.Properties prop) {
        return prop.overrideDescription("block" + "." + type.getMod() + "." + type.getName() + "_" + id);
    }
}
