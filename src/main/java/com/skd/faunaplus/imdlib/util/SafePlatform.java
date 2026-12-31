/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Forge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util;

import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.client.util.ModelReplacementHandler;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;

public class SafePlatform {

    public static boolean isModLoaded(String modid) {
        return "minecraft".equals(modid) || ModList.get().isLoaded(modid);
    }

    public static boolean isClientEnv() {
        return FMLEnvironment.dist == Dist.CLIENT;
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

    public static String modId() {
        return ModelReplacementHandler.INSTANCE != null
                ? ModelReplacementHandler.INSTANCE.parent_modid
                : IMDLib.getRegistries().get().getModId();
    }
}
