/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Forge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.config;

import com.skd.faunaplus.imdlib.IMDLib;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ConfigBuilderForge extends ConfigBuilder {

    private ForgeConfigSpec.Builder builder;
    private ForgeConfigSpec spec;
    private CommonConfigAPI.ConfigType type;

    public ConfigBuilderForge(CommonConfigAPI.ConfigType type, Consumer<ConfigBuilder> init, Runnable onLoad) {
        this(type, init, onLoad, true);
    }

    public ConfigBuilderForge(CommonConfigAPI.ConfigType type, Consumer<ConfigBuilder> init, Runnable onLoad, boolean includeComment) {
        super(type, init, onLoad);
        this.type = type;
        final Pair<ConfigBuilder, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(b -> {
            this.builder = b;
            if (includeComment) {
                b.comment("This is a " + type.name().toLowerCase() + " configuration file. Configurations with further options are located in: .minecraft/saves/(your world)/serverconfig/. Placing a server configuration in .minecraft/defaultconfigs/ will copy it to newly created worlds automatically.");
            }
            init.accept(this);
            return this;
        });
        this.spec = specPair.getRight();
        ModLoadingContext.get().registerConfig(configType(type), spec);
        ModConfigEvent.Loading.getBus(FMLJavaModLoadingContext.get().getModBusGroup()).addListener(this::onLoadForge);
    }

    public ConfigBuilderForge(Consumer<ConfigBuilder> init, Consumer<MinecraftServer> onLoad) {
        super(init, onLoad);
        this.type = CommonConfigAPI.ConfigType.SERVER;
        final Pair<ConfigBuilder, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(b -> {
            this.builder = b;
            init.accept(this);
            return this;
        });
        this.spec = specPair.getRight();
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, spec);
        ModConfigEvent.Loading.getBus(FMLJavaModLoadingContext.get().getModBusGroup()).addListener(this::onLoadForge);
    }

    private static ModConfig.Type configType(CommonConfigAPI.ConfigType type) {
        return type == CommonConfigAPI.ConfigType.CLIENT ? ModConfig.Type.CLIENT
                : (type == CommonConfigAPI.ConfigType.COMMON ? ModConfig.Type.COMMON : ModConfig.Type.SERVER);
    }

    private void onLoadForge(ModConfigEvent.Loading event) {
        LogManager.getLogger().debug("Loading {}", event.getConfig().getFileName());
        if (event.getConfig().getSpec() == spec) {
            this.onLoad(type == CommonConfigAPI.ConfigType.SERVER ? IMDLib.getStaticServerInstance() : null);
        }
    }

    @Override
    public <T> Supplier<T> define(String path, T defaultValue) {
        return builder.worldRestart().define(path, defaultValue)::get;
    }

    @Override
    public Supplier<Double> defineInRange(String path, double defaultValue, double min, double max) {
        return builder.worldRestart().defineInRange(path, defaultValue, min, max)::get;
    }

    @Override
    public Supplier<Integer> defineInRange(String path, int defaultValue, int min, int max) {
        return builder.worldRestart().defineInRange(path, defaultValue, min, max)::get;
    }

    @Override
    public Supplier<Long> defineInRange(String path, long defaultValue, long min, long max) {
        return builder.worldRestart().defineInRange(path, defaultValue, min, max)::get;
    }

    @Override
    public <T> Supplier<List<? extends T>> defineList(String path, List<? extends T> defaultValue, T baseTypeValue, Predicate<Object> elementValidator) {
        return builder.worldRestart().defineList(path, defaultValue, elementValidator)::get;
    }

    @Override
    public <T> Supplier<List<? extends T>> defineList(String path, Supplier<List<? extends T>> defaultSupplier, T baseTypeValue, Predicate<Object> elementValidator) {
        return builder.worldRestart().defineList(path, defaultSupplier, elementValidator)::get;
    }

    @Override
    public <T> Supplier<T> define(String path, String comment, T defaultValue) {
        return builder.comment(comment).worldRestart().define(path, defaultValue)::get;
    }

    @Override
    public Supplier<Double> defineInRange(String path, String comment, double defaultValue, double min, double max) {
        return builder.comment(comment).worldRestart().defineInRange(path, defaultValue, min, max)::get;
    }

    @Override
    public Supplier<Integer> defineInRange(String path, String comment, int defaultValue, int min, int max) {
        return builder.comment(comment).worldRestart().defineInRange(path, defaultValue, min, max)::get;
    }

    @Override
    public Supplier<Long> defineInRange(String path, String comment, long defaultValue, long min, long max) {
        return builder.comment(comment).worldRestart().defineInRange(path, defaultValue, min, max)::get;
    }

    @Override
    public <T> Supplier<List<? extends T>> defineList(String path, String comment, List<? extends T> defaultValue, T baseTypeValue, Predicate<Object> elementValidator) {
        return builder.comment(comment).worldRestart().defineList(path, defaultValue, elementValidator)::get;
    }

    @Override
    public <T> Supplier<List<? extends T>> defineList(String path, String comment, Supplier<List<? extends T>> defaultSupplier, T baseTypeValue, Predicate<Object> elementValidator) {
        return builder.comment(comment).worldRestart().defineList(path, defaultSupplier, elementValidator)::get;
    }

    @Override
    public void push(String path) {
        builder.push(path);
    }

    @Override
    public void pop() {
        builder.pop();
    }
}
