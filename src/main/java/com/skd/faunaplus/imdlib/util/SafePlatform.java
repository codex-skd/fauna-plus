/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 26.3 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util;

import com.skd.faunaplus.imdlib.IMDLib;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;

public class SafePlatform {

    public static boolean isModLoaded(String modid) {
        return "minecraft".equals(modid) || FabricLoader.getInstance().isModLoaded(modid);
    }

    public static boolean isClientEnv() {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
    }

    public static boolean isServerEnv() {
        return !isClientEnv();
    }

    public static boolean isForge() {
        return false;
    }

    public static boolean isFabric() {
        return true;
    }

    // TODO(T3): client model hook, port to 26.3 render states (ModelReplacementHandler was client-only)
    public static String modId() {
        return IMDLib.getRegistries().get().getModId();
    }
}
