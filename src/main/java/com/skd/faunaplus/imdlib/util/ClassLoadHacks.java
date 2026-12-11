/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import org.apache.logging.log4j.LogManager;

import java.util.function.Supplier;

public final class ClassLoadHacks {

    public static void runOnDist(Supplier<Runnable> clientTarget, Supplier<Runnable> serverTarget) {
        EnvType env = FabricLoader.getInstance().getEnvironmentType();
        if (env == EnvType.CLIENT) {
            clientTarget.get().run();
        } else if (env == EnvType.SERVER) {
            serverTarget.get().run();
        } else {
            throw new IllegalArgumentException("UNSIDED?");
        }
    }

    public static void runWhenLoaded(String modid, Supplier<Runnable> target) {
        runIf(SafePlatform.isModLoaded(modid) || modid.equals("minecraft"), target);
    }

    public static void runIf(boolean condition, Supplier<Runnable> target) {
        if (condition) {
            target.get().run();
        }
    }

    public static <T> T getInteropProxy(Class<T> baseType, String modid, String classNameActive, String classNameInactive) {
        T proxy = null;
        try {
            if (SafePlatform.isModLoaded(modid)) {
                proxy = Class.forName(classNameActive).asSubclass(baseType).getDeclaredConstructor().newInstance();
            } else {
                proxy = Class.forName(classNameInactive).asSubclass(baseType).getDeclaredConstructor().newInstance();
            }
        } catch (ReflectiveOperationException e) {
            LogManager.getLogger().error("Error retrieving compatibility class. This is a bug.", e);
        }
        return proxy;
    }

    public static <T> T getClassIfActive(Class<T> baseType, String modid, String classNameActive) {
        T proxy = null;
        try {
            if (SafePlatform.isModLoaded(modid)) {
                proxy = Class.forName(classNameActive).asSubclass(baseType).getDeclaredConstructor().newInstance();
            }
        } catch (ReflectiveOperationException e) {
            LogManager.getLogger().error("Error retrieving compatibility class. This is a bug.", e);
        }
        return proxy;
    }
}
