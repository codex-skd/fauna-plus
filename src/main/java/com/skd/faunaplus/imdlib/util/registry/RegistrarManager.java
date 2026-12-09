/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Forge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Registration manager. Must be instantiated during the mod constructor, before registry events fire.
 */
public class RegistrarManager {

    private final String modid;
    private final BusGroup eventBus;
    private final Map<ResourceKey<? extends Registry<?>>, Registrar<?>> registrars = new LinkedHashMap<>();

    public RegistrarManager(String modid) {
        this.modid = modid;
        this.eventBus = FMLJavaModLoadingContext.get().getModBusGroup();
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
