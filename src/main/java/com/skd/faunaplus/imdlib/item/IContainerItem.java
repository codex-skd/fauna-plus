/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.20.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.item;

import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.interfaces.IContainable;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.imdlib.entity.interfaces.IVariantTypes;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.imdlib.util.registry.IMDDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public interface IContainerItem<T extends Mob & IContainable> {

    ITooltipFunction VARIANT_TOOLTIP = (container, stack, world, tooltip) -> {
        String id = getVariantIfPresent(stack);
        if (!id.isEmpty()) {
            Optional<IVariant> variant = container.getVariantForName(id);
            if (variant.isPresent()) {
                tooltip.add(Component.translatable("entity." + container.getModId() + "." + container.getEntityName().toLowerCase() + ".type." + variant.get().getName()).withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY));
            }
        }
    };

    static String getVariantIfPresent(ItemStack stack) {
        return IMDDataComponents.getVariant(stack);
    }

    static void setVariant(ItemStack stack, String variant) {
        IMDDataComponents.setVariant(stack, variant);
    }

    @SuppressWarnings("unchecked")
    default <A extends Item & IContainerItem<T>> void addPropertyOverrides(A item) {
        ItemProperties.register(item, new ResourceLocation(item.getContainer().getModId(), "variant"), (stack, world, entity, i) -> {
            String variant = IContainerItem.getVariantIfPresent(stack);
            if (!variant.isEmpty()) {
                Optional<IVariant> variantO = item.getContainer().getVariantForName(variant);
                return variantO.isPresent() ? item.getContainer().getVariantIndex(variantO.get()) + 1 : 0;
            }
            return 0;
        });
    }

    EntityTypeContainer<T> getContainer();

    default EntityType<T> getEntityType() {
        return getContainer().getEntityType();
    }

    default void placeEntity(ServerLevel worldIn, ItemStack stack, BlockPos pos) {
        // 1.20.1 has no appendDefaultStackConfig: the variant/custom data is applied manually after the
        // entity spawns, mirroring the vanilla MobBucketItem flow (spawn, then loadFromBucketTag).
        Entity spawned = this.getEntityType().spawn(worldIn, stack, null, pos, MobSpawnType.BUCKET, true, false);
        if (spawned != null) {
            spawned.setCustomName(stack.getHoverName());
            if (spawned instanceof IContainable containerEntity) {
                containerEntity.setFromContainer(true);
                containerEntity.readFromContainer(stack);
            }
            String variant = getVariantIfPresent(stack);
            if (!variant.isEmpty() && spawned instanceof IVariantTypes<?>) {
                ((IVariantTypes<?>) spawned).setType(variant);
            }
            CompoundTag customTag = IMDDataComponents.getCustomData(stack);
            if (!customTag.isEmpty() && spawned instanceof IContainable) {
                ((IContainable) spawned).readFromContainerTag(customTag);
            }
            CompoundTag entityTag = stack.hasTag() ? stack.getTag().getCompound(IMDDataComponents.BUCKET_ENTITY_DATA_TAG) : new CompoundTag();
            if (!entityTag.isEmpty()) {
                spawned.load(entityTag);
            }
        }
    }

    @FunctionalInterface
    interface ITooltipFunction {
        void addInformation(EntityTypeContainerContainable<? extends Mob, ?> container, ItemStack stack, @Nullable Level worldIn, List<Component> tooltip);
    }
}
