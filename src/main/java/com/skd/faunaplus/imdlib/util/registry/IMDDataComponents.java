/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.20.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

/**
 * Data component holders. 1.20.1 has no data components: the bucket variant and the
 * custom entity data are stored in plain ItemStack NBT instead. Shared tag keys are
 * defined here so item and entity code agree on the layout.
 */
public final class IMDDataComponents {

    /** Stack tag key holding the variant id of a container item. */
    public static final String BUCKET_VARIANT_TAG = "BucketVariant";
    /** Stack tag key holding custom per-container entity data. */
    public static final String CUSTOM_ENTITY_DATA_TAG = "CustomEntityData";
    /** Stack tag key holding the full saved entity NBT of a container item. */
    public static final String BUCKET_ENTITY_DATA_TAG = "BucketEntityData";

    private IMDDataComponents() {
    }

    /** Kept for API parity; nothing to register on 1.20.1. */
    public static synchronized void init() {
    }

    /** Reads the variant id stored on the stack, or an empty string if absent. */
    public static String getVariant(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null ? tag.getString(BUCKET_VARIANT_TAG) : "";
    }

    /** Stores the variant id on the stack. */
    public static void setVariant(ItemStack stack, String variant) {
        stack.getOrCreateTag().putString(BUCKET_VARIANT_TAG, variant);
    }

    /** Reads the custom entity data tag of a container item stack (never null). */
    public static CompoundTag getCustomData(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null ? tag.getCompound(CUSTOM_ENTITY_DATA_TAG) : new CompoundTag();
    }

    /** Writes the custom entity data tag to a container item stack. */
    public static void setCustomData(ItemStack stack, CompoundTag data) {
        stack.getOrCreateTag().put(CUSTOM_ENTITY_DATA_TAG, data);
    }
}
