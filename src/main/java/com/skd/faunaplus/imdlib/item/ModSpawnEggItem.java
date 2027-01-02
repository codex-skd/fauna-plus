/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.item;

import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.Optional;

public class ModSpawnEggItem extends SpawnEggItem {

    protected static final DefaultDispenseItemBehavior EGG_DISPENSE_ACTION = new DefaultDispenseItemBehavior() {
        @Override
        protected ItemStack execute(BlockSource source, ItemStack stack) {
            Direction direction = source.state().getValue(DispenserBlock.FACING);
            EntityType<?> entitytype = ((SpawnEggItem) stack.getItem()).getType(stack);
            entitytype.spawn(source.level(), stack, null, source.pos().relative(direction), MobSpawnType.DISPENSER, direction != Direction.UP, false);
            stack.shrink(1);
            return stack;
        }
    };
    public final String name;
    private final EntityType<?> type;
    private final String modid;

    public ModSpawnEggItem(EntityTypeContainer<?> container) {
        super(container.getEntityType(), container.getDefinition().getEggSolidColor(), container.getDefinition().getEggSpotColor(), new Properties());
        this.type = container.getEntityType();
        this.modid = container.getModId();
        this.name = container.getEntityName().toLowerCase();
        DispenserBlock.registerBehavior(this, EGG_DISPENSE_ACTION);
    }

    @Override
    public String getDescriptionId(ItemStack stack) {
        if (type != null) {
            Optional<ResourceKey<EntityType<?>>> typeRL = IMDLib.getRegistry(Registries.ENTITY_TYPE).getKey(this.type);
            if (typeRL.isPresent()) {
                ResourceLocation eh = ResourceLocation.parse(typeRL.get().location().getPath());
                return "entity." + modid + "." + eh.getPath();
            }
        }
        return "item." + modid + ".emptyegg";
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable("misc." + modid + ".eggorder", Component.translatable(this.getDescriptionId(stack)));
    }

    @Override
    public EntityType<?> getType(ItemStack stack) {
        return this.type;
    }

    @Override
    public boolean spawnsEntity(ItemStack stack, EntityType<?> type) {
        return type == this.type;
    }
}
