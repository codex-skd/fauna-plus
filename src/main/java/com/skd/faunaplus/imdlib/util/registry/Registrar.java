/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.20.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Registration helper. On Fabric there is no DeferredRegister: entries are registered eagerly
 * through {@link Registry#register} as soon as {@link #register(ResourceLocation, Supplier)} is called.
 */
public class Registrar<T> {

    private final String modid;
    private final ResourceKey<? extends Registry<T>> registryKey;
    private final Map<ResourceLocation, RegistrySupplier<?>> entries = new LinkedHashMap<>();

    public Registrar(String modid, ResourceKey<? extends Registry<T>> registryKey) {
        this.modid = modid;
        this.registryKey = registryKey;
    }

    public String getModId() {
        return modid;
    }

    @SuppressWarnings("unchecked")
    private Registry<T> registry() {
        Registry<?> registry = BuiltInRegistries.REGISTRY.get(registryKey.location());
        if (registry == null) {
            throw new IllegalStateException("Unknown registry " + registryKey.location());
        }
        return (Registry<T>) registry;
    }

    public <I extends T> RegistrySupplier<I> register(ResourceLocation id, Supplier<? extends I> supplier) {
        I value = supplier.get();
        Registry.register(registry(), id, value);
        RegistrySupplier<I> entry = new RegistrySupplier<>(() -> value, id);
        entries.put(id, entry);
        return entry;
    }

    public boolean contains(ResourceLocation id) {
        return entries.containsKey(id);
    }

    @SuppressWarnings("unchecked")
    public Optional<ResourceKey<T>> getKey(T value) {
        for (Map.Entry<ResourceLocation, RegistrySupplier<?>> entry : entries.entrySet()) {
            if (entry.getValue().getOrNull() == value) {
                return Optional.of(ResourceKey.create((ResourceKey<Registry<T>>) registryKey, entry.getKey()));
            }
        }
        return Optional.empty();
    }

    @SuppressWarnings("unchecked")
    public T get(ResourceLocation id) {
        RegistrySupplier<?> entry = entries.get(id);
        return entry == null ? null : (T) entry.get();
    }
}
