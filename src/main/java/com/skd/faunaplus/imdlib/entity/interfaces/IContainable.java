/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.interfaces;

import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.imdlib.item.IContainerItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Prediction;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.TypedEntityData;

public interface IContainable {

    Mob getImplementation();

    EntityTypeContainerContainable<?, ?> getContainableContainer();

    default void setContainerData(ItemStack container) {
        Mob entity = this.getImplementation();
        if (entity.hasCustomName()) {
            container.set(DataComponents.CUSTOM_NAME, entity.getCustomName());
        }
        CompoundTag customTag = new CompoundTag();
        this.writeFromContainerToEntity(customTag);
        if (this instanceof IVariantTypes<?> variantEntity) {
            String variant = variantEntity.getVariantNameOrEmpty();
            if (!variant.isEmpty()) {
                customTag.putString("VariantId", variant);
                IContainerItem.setVariant(container, variant);
            }
        }
        CustomData.set(DataComponents.CUSTOM_DATA, container, customTag);
        // NOTE(port): 26.1.2 saves entities through ValueOutput and stores them as TypedEntityData (DataComponents.ENTITY_DATA), not CustomData.
        TagValueOutput output = TagValueOutput.createWithoutContext(ProblemReporter.DISCARDING);
        if (entity.saveAsPassenger(output)) {
            container.set(DataComponents.ENTITY_DATA, TypedEntityData.of(entity.getType(), output.buildResult()));
        }
    }

    default void writeFromContainerToEntity(CompoundTag compound) {
        compound.putBoolean("FromBucket", this.isFromContainer());
    }

    default void readFromContainerToEntity(CompoundTag compound) {
        this.setFromContainer(compound.getBooleanOr("FromBucket", false));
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
                player.drop(itemstack1, false, Prediction.SERVER_ONLY);
            }
            this.getImplementation().discard();
            return true;
        }
        return false;
    }

    default void onPickupSuccess(Player player, InteractionHand hand, ItemStack stack) {
    }
}
