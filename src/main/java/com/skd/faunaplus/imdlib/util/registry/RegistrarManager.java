/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Registration manager. Must be instantiated during the mod constructor, before registry events fire.
 */
public class RegistrarManager {

    private final String modid;
    private final IEventBus eventBus;
    private final Map<ResourceKey<? extends Registry<?>>, Registrar<?>> registrars = new LinkedHashMap<>();

    public RegistrarManager(String modid) {
        this.modid = modid;
        this.eventBus = ModLoadingContext.get().getActiveContainer().getEventBus();
    }

    public String getModId() {
        return modid;
    }

    @SuppressWarnings("unchecked")
    public <T> Registrar<T> get(ResourceKey<? extends Registry<T>> key) {
        Registrar<T> registrar = (Registrar<T>) registrars.get(key);
        if (registrar == null) {
            registrar = new Registrar<>(modid, key, eventBus);
            registrars.put(key, registrar);
        }
        return registrar;
    }
}
