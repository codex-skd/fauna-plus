/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib;

import com.skd.faunaplus.imdlib.entity.EntityRegistrarHandler;
import com.skd.faunaplus.imdlib.util.registry.IMDDataComponents;
import com.skd.faunaplus.imdlib.util.registry.Registrar;
import com.skd.faunaplus.imdlib.util.registry.RegistrarManager;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.Optional;

public class IMDLib {

    private static Optional<RegistrarManager> REGISTRIES = Optional.empty();
    private static MinecraftServer SERVER;

    public static Optional<RegistrarManager> getRegistries() {
        return REGISTRIES;
    }

    public static <T> Registrar<T> getRegistry(ResourceKey<Registry<T>> key) {
        if (!getRegistries().isPresent()) {
            throw new RuntimeException("Registries have not been initialized yet! Call IMDLib.setRegistry(modid) or use IMDLib.entityHandler(modid)");
        }
        return getRegistries().get().get(key);
    }

    public static void setRegistry(String modid) {
        REGISTRIES = Optional.of(new RegistrarManager(modid));
        IMDDataComponents.init();
    }

    public static void setStaticServerInstance(MinecraftServer server) {
        SERVER = server;
    }

    public static MinecraftServer getStaticServerInstance() {
        MinecraftServer server = getStaticServerInstanceOrNull();
        if (server == null) {
            throw new RuntimeException("Server not initialized yet! Call IMDLib.setStaticServerInstance(server) or use IMDLib.entityHandler(modid)");
        }
        return server;
    }

    /**
     * Returns the current server, or null when no server exists yet (for example during mod loading).
     */
    public static MinecraftServer getStaticServerInstanceOrNull() {
        if (SERVER == null) {
            MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
            if (server != null) {
                SERVER = server;
            }
        }
        return SERVER;
    }

    public static EntityRegistrarHandler entityHandler(String modid) {
        setRegistry(modid);
        return new EntityRegistrarHandler(modid);
    }
}
