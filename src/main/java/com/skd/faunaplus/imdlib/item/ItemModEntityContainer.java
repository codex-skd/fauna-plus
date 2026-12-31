/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.item;

import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.interfaces.IContainable;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.imdlib.util.registry.CreativeTabRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.BiFunction;

public class ItemModEntityContainer<T extends Mob & IContainable> extends Item implements IContainerItem<T> {

    protected final EntityTypeContainerContainable<T, ItemModEntityContainer<T>> typeContainer;
    protected final ITooltipFunction tooltip;

    public ItemModEntityContainer(EntityTypeContainerContainable<T, ItemModEntityContainer<T>> typeContainer, CreativeTabRegistry.TabSupplier group) {
        this(typeContainer, IContainerItem.VARIANT_TOOLTIP, group);
    }

    public ItemModEntityContainer(EntityTypeContainerContainable<T, ItemModEntityContainer<T>> typeContainer, ITooltipFunction tooltip, CreativeTabRegistry.TabSupplier group) {
        super(new Item.Properties().stacksTo(1));
        this.typeContainer = typeContainer;
        this.tooltip = tooltip;
        CreativeTabRegistry.registerItem(group, this);
    }

    public ItemModEntityContainer(EntityTypeContainerContainable<T, ItemModEntityContainer<T>> typeContainer, CreativeModeTab group) {
        this(typeContainer, IContainerItem.VARIANT_TOOLTIP, group);
    }

    public ItemModEntityContainer(EntityTypeContainerContainable<T, ItemModEntityContainer<T>> typeContainer, ITooltipFunction tooltip, CreativeModeTab group) {
        super(new Item.Properties().stacksTo(1));
        this.typeContainer = typeContainer;
        this.tooltip = tooltip;
        CreativeTabRegistry.registerItem(group, this);
    }

    public static <T extends Mob & IContainable> BiFunction<EntityTypeContainerContainable<T, ItemModEntityContainer<T>>, ITooltipFunction, ItemModEntityContainer<T>> get(CreativeModeTab group) {
        return (container, tooltip) -> new ItemModEntityContainer<>(container, tooltip, group);
    }

    public static <T extends Mob & IContainable> BiFunction<EntityTypeContainerContainable<T, ItemModEntityContainer<T>>, ITooltipFunction, ItemModEntityContainer<T>> get(CreativeTabRegistry.TabSupplier group) {
        return (container, tooltip) -> new ItemModEntityContainer<>(container, tooltip, group);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level worldIn, Player playerIn, InteractionHand handIn) {
        if (!worldIn.isClientSide) {
            ItemStack itemstack = playerIn.getItemInHand(handIn);
            BlockHitResult raytraceresult = getPlayerPOVHitResult(worldIn, playerIn, ClipContext.Fluid.NONE);
            if (raytraceresult.getType() != BlockHitResult.Type.BLOCK) {
                return new InteractionResultHolder<>(InteractionResult.PASS, itemstack);
            }
            BlockPos blockpos = raytraceresult.getBlockPos();
            if (worldIn instanceof ServerLevel) {
                this.placeEntity((ServerLevel) worldIn, playerIn.getItemInHand(handIn), blockpos.relative(raytraceresult.getDirection()));
            }
            if (!playerIn.isCreative()) {
                playerIn.setItemSlot(handIn == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND, new ItemStack(this.typeContainer.getEmptyContainerItem()));
            }
            return new InteractionResultHolder<>(InteractionResult.SUCCESS, itemstack);
        }
        return super.use(worldIn, playerIn, handIn);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> list, TooltipFlag tooltipFlag) {
        if (list != null) {
            // NOTE(port): Item.TooltipContext has no level accessor in 1.21.1; the tooltip functions do not use it.
            this.tooltip.addInformation(this.typeContainer, stack, null, list);
        }
    }

    @Override
    public EntityTypeContainer<T> getContainer() {
        return typeContainer;
    }
}
