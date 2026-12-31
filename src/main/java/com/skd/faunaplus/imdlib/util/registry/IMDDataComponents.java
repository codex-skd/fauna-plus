/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import com.mojang.serialization.Codec;
import com.skd.faunaplus.imdlib.IMDLib;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Data component holders. Registration must be triggered during the mod constructor, before registry events fire.
 */
public final class IMDDataComponents {

    private static DeferredHolder<DataComponentType<?>, DataComponentType<String>> BUCKET_VARIANT;

    private IMDDataComponents() {
    }

    /** Creates and registers the data component holder. Call once from the mod constructor; never reads the value. */
    public static synchronized void init() {
        if (BUCKET_VARIANT == null) {
            String modid = IMDLib.getRegistries().map(RegistrarManager::getModId).orElse("fauna_plus");
            DeferredRegister<DataComponentType<?>> register = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, modid);
            BUCKET_VARIANT = register.register("bucket_variant", () -> DataComponentType.<String>builder()
                    .persistent(Codec.STRING)
                    .networkSynchronized(ByteBufCodecs.STRING_UTF8)
                    .build());
            register.register(ModLoadingContext.get().getActiveContainer().getEventBus());
        }
    }

    /** Returns the component type; only valid once registries are bound (after the mod constructor). */
    public static DataComponentType<String> bucketVariant() {
        init();
        return BUCKET_VARIANT.get();
    }
}
