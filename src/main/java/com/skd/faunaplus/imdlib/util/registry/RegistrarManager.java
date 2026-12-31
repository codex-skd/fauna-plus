/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.20.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Registration manager. Registrations are eager on Fabric; {@link Registrar} instances register
 * directly into the vanilla registries as entries are added.
 */
public class RegistrarManager {

    private final String modid;
    private final Map<ResourceKey<? extends Registry<?>>, Registrar<?>> registrars = new LinkedHashMap<>();

    public RegistrarManager(String modid) {
        this.modid = modid;
    }

    public String getModId() {
        return modid;
    }

    @SuppressWarnings("unchecked")
    public <T> Registrar<T> get(ResourceKey<? extends Registry<T>> key) {
        Registrar<T> registrar = (Registrar<T>) registrars.get(key);
        if (registrar == null) {
            registrar = new Registrar<>(modid, key);
            registrars.put(key, registrar);
        }
        return registrar;
    }
}
