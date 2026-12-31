/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import com.mojang.serialization.Codec;
import com.skd.faunaplus.imdlib.IMDLib;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;

/**
 * Data component holders. Registration is eager on Fabric: the component is registered
 * through {@link Registry#register} on first init.
 */
public final class IMDDataComponents {

    private static DataComponentType<String> BUCKET_VARIANT;

    private IMDDataComponents() {
    }

    /** Creates and registers the data component. Call once from the mod constructor; never reads the value. */
    public static synchronized void init() {
        if (BUCKET_VARIANT == null) {
            String modid = IMDLib.getRegistries().map(RegistrarManager::getModId).orElse("fauna_plus");
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(modid, "bucket_variant");
            BUCKET_VARIANT = Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id, DataComponentType.<String>builder()
                    .persistent(Codec.STRING)
                    .networkSynchronized(ByteBufCodecs.STRING_UTF8)
                    .build());
        }
    }

    /** Returns the component type; only valid once registries are bound (after the mod constructor). */
    public static DataComponentType<String> bucketVariant() {
        init();
        return BUCKET_VARIANT;
    }
}
