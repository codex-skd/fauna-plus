/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.item;

import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.imdlib.util.HeadType;
import com.skd.faunaplus.imdlib.util.registry.CreativeTabRegistry;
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
        super(block, type.getPlacementType(), id, variant, prop);
        this.type = type;
    }

    @Override
    public String getDescriptionId() {
        return "block" + "." + type.getMod() + "." + this.type.getName() + "_" + this.id;
    }
}
