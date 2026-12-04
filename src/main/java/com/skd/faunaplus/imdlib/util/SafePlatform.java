/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util;

import com.skd.faunaplus.imdlib.IMDLib;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;

public class SafePlatform {

    public static boolean isModLoaded(String modid) {
        return "minecraft".equals(modid) || ModList.get().isLoaded(modid);
    }

    public static boolean isClientEnv() {
        return FMLEnvironment.getDist() == Dist.CLIENT;
    }

    public static boolean isServerEnv() {
        return !isClientEnv();
    }

    public static boolean isForge() {
        return true;
    }

    public static boolean isFabric() {
        return false;
    }

    // TODO(T3): client model hook, port to 26.1.2 render states (ModelReplacementHandler was client-only)
    public static String modId() {
        return IMDLib.getRegistries().get().getModId();
    }
}
