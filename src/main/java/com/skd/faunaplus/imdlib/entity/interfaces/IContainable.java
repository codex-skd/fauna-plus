package com.skd.faunaplus.imdlib.entity.interfaces;

import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public interface IContainable {

    Mob getImplementation();

    EntityTypeContainerContainable<?, ?> getContainableContainer();

    default void setContainerData(ItemStack container) {
        if (this.getImplementation().hasCustomName()) {
            container.set(DataComponents.CUSTOM_NAME, this.getImplementation().getCustomName());
        }
    }

    default void writeFromContainerToEntity(CompoundTag compound) {
        compound.putBoolean("FromBucket", this.isFromContainer());
    }

    default void readFromContainerToEntity(CompoundTag compound) {
        this.setFromContainer(compound.getBoolean("FromBucket"));
    }

    default ItemStack getContainerItem() {
        return new ItemStack(getContainableContainer().getContainerItem());
    }

    default Item getEmptyContainerItem() {
        return getContainableContainer().getEmptyContainerItem();
    }

    default void registerFromContainerKey(SynchedEntityData.Builder builder) {
        builder.define(getContainableContainer().getFromContainerDataKey(), false);
    }

    default boolean isFromContainer() {
        return this.getImplementation().getEntityData().get(getContainableContainer().getFromContainerDataKey());
    }

    default void setFromContainer(boolean fromContainer) {
        this.getImplementation().getEntityData().set(getContainableContainer().getFromContainerDataKey(), fromContainer);
    }

    default void readFromContainer(ItemStack stack) {
    }

    default void readFromContainerTag(CompoundTag tag) {
    }

    default boolean processContainerInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.getItem() == getEmptyContainerItem() && this.getImplementation().isAlive()) {
            itemstack.shrink(1);
            ItemStack itemstack1 = this.getContainerItem();
            this.setContainerData(itemstack1);
            this.onPickupSuccess(player, hand, itemstack1);
            if (itemstack.isEmpty()) {
                player.setItemInHand(hand, itemstack1);
            } else if (!player.getInventory().add(itemstack1)) {
                player.drop(itemstack1, false);
            }
            this.getImplementation().discard();
            return true;
        }
        return false;
    }

    default void onPickupSuccess(Player player, InteractionHand hand, ItemStack stack) {
    }
}
