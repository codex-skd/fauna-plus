/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Registration helper. Must be used during the mod constructor, before registry events fire.
 */
public class Registrar<T> {

    private final String modid;
    private final ResourceKey<? extends Registry<T>> registryKey;
    private final IEventBus eventBus;
    private final Map<String, DeferredRegister<T>> deferredRegisters = new LinkedHashMap<>();
    private final Map<ResourceLocation, RegistrySupplier<?>> entries = new LinkedHashMap<>();

    public Registrar(String modid, ResourceKey<? extends Registry<T>> registryKey, IEventBus eventBus) {
        this.modid = modid;
        this.registryKey = registryKey;
        this.eventBus = eventBus;
    }

    public String getModId() {
        return modid;
    }

    private DeferredRegister<T> registerFor(String namespace) {
        return deferredRegisters.computeIfAbsent(namespace, ns -> {
            DeferredRegister<T> register = DeferredRegister.create(registryKey, ns);
            if (eventBus != null) {
                register.register(eventBus);
            }
            return register;
        });
    }

    public <I extends T> RegistrySupplier<I> register(ResourceLocation id, Supplier<? extends I> supplier) {
        DeferredHolder<T, ? extends I> holder = registerFor(id.getNamespace()).register(id.getPath(), supplier);
        RegistrySupplier<I> entry = new RegistrySupplier<>(holder::get, id);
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
