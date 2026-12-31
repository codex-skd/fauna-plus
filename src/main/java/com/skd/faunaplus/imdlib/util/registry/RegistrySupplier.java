/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public class RegistrySupplier<T> {

    private final Supplier<? extends T> getter;
    private final Identifier id;

    public RegistrySupplier(Supplier<? extends T> getter, Identifier id) {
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

    public Identifier getId() {
        return id;
    }

    public Supplier<T> asSupplier() {
        return this::get;
    }
}
