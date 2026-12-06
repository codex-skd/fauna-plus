/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.item;

import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.Optional;

public class ModSpawnEggItem extends SpawnEggItem {

    protected static final DefaultDispenseItemBehavior EGG_DISPENSE_ACTION = new DefaultDispenseItemBehavior() {
        @Override
        protected ItemStack execute(BlockSource source, ItemStack stack) {
            Direction direction = source.state().getValue(DispenserBlock.FACING);
            EntityType<?> entitytype = SpawnEggItem.getType(stack);
            entitytype.spawn(source.level(), stack, null, source.pos().relative(direction), EntitySpawnReason.DISPENSER, direction != Direction.UP, false);
            stack.shrink(1);
            return stack;
        }
    };
    public final String name;
    private final EntityType<?> type;
    private final String modid;

    public ModSpawnEggItem(EntityTypeContainer<?> container) {
        super(withId(container, new Item.Properties().spawnEgg(container.getEntityType())));
        this.type = container.getEntityType();
        this.modid = container.getModId();
        this.name = container.getEntityName().toLowerCase();
        DispenserBlock.registerBehavior(this, EGG_DISPENSE_ACTION);
    }

    // Spawn egg item ids follow the vanilla convention "<entity>_spawn_egg", matching EntityRegistrarHandler registration.
    private static Item.Properties withId(EntityTypeContainer<?> container, Item.Properties prop) {
        return prop.setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(container.getModId(), container.getEntityName().toLowerCase() + "_spawn_egg")));
    }

    // TODO(T4): spawn egg client colors (1.21.1 constructor colors were dropped in 26.1.2; colors now live in client model/render state)
    // NOTE(port): Item#getDescriptionId is final in 26.1.2, so the translation key is resolved manually here.
    private String getEggDescriptionId() {
        if (type != null) {
            Optional<ResourceKey<EntityType<?>>> typeRL = IMDLib.getRegistry(Registries.ENTITY_TYPE).getKey(this.type);
            if (typeRL.isPresent()) {
                return "entity." + modid + "." + typeRL.get().identifier().getPath();
            }
        }
        return "item." + modid + ".emptyegg";
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable("misc." + modid + ".eggorder", Component.translatable(this.getEggDescriptionId()));
    }
}
