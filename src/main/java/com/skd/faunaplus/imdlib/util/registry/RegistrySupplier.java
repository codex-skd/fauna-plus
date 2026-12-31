/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public class RegistrySupplier<T> {

    private final Supplier<? extends T> getter;
    private final ResourceLocation id;

    public RegistrySupplier(Supplier<? extends T> getter, ResourceLocation id) {
        this.getter = getter;
        this.id = id;
    }

    public T get() {
        return getter.get();
    }

    public T getOrNull() {
        try {
            return getter.get();
        } catch (RuntimeException e) {
            return null;
        }
    }

    public ResourceLocation getId() {
        return id;
    }

    public Supplier<T> asSupplier() {
        return this::get;
    }
}
