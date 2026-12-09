/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Forge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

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
    private final BusGroup eventBus;
    private final Map<String, DeferredRegister<T>> deferredRegisters = new LinkedHashMap<>();
    private final Map<Identifier, RegistrySupplier<?>> entries = new LinkedHashMap<>();

    public Registrar(String modid, ResourceKey<? extends Registry<T>> registryKey, BusGroup eventBus) {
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

    public <I extends T> RegistrySupplier<I> register(Identifier id, Supplier<? extends I> supplier) {
        RegistryObject<I> holder = registerFor(id.getNamespace()).register(id.getPath(), supplier);
        RegistrySupplier<I> entry = new RegistrySupplier<>(holder::get, id);
        entries.put(id, entry);
        return entry;
    }

    public boolean contains(Identifier id) {
        return entries.containsKey(id);
    }

    @SuppressWarnings("unchecked")
    public Optional<ResourceKey<T>> getKey(T value) {
        for (Map.Entry<Identifier, RegistrySupplier<?>> entry : entries.entrySet()) {
            if (entry.getValue().getOrNull() == value) {
                return Optional.of(ResourceKey.create((ResourceKey<Registry<T>>) registryKey, entry.getKey()));
            }
        }
        return Optional.empty();
    }

    @SuppressWarnings("unchecked")
    public T get(Identifier id) {
        RegistrySupplier<?> entry = entries.get(id);
        return entry == null ? null : (T) entry.get();
    }
}
