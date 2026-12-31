/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.config;

import net.minecraft.server.MinecraftServer;

import java.util.function.Consumer;

public class CommonConfigAPI {

    public static void createConfig(ConfigType type, Consumer<ConfigBuilder> init, Runnable onLoad) {
        new ConfigBuilderForge(type, init, onLoad);
    }

    public static void createClientReplaceConfig(Consumer<ConfigBuilder> init, Runnable onLoad) {
        new ConfigBuilderForge(ConfigType.CLIENT, init, onLoad, false);
    }

    public static void createServerConfig(Consumer<ConfigBuilder> init, Consumer<MinecraftServer> onLoad) {
        new ConfigBuilderForge(init, onLoad);
    }

    public static void loadClientReplace() {
    }

    public enum ConfigType {
        SERVER,
        CLIENT,
        COMMON;
    }
}
