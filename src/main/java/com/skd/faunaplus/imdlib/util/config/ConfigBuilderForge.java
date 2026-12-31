/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.config;

import com.skd.faunaplus.imdlib.IMDLib;
import net.minecraft.server.MinecraftServer;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ConfigBuilderForge extends ConfigBuilder {

    private ModConfigSpec.Builder builder;
    private ModConfigSpec spec;
    private CommonConfigAPI.ConfigType type;

    public ConfigBuilderForge(CommonConfigAPI.ConfigType type, Consumer<ConfigBuilder> init, Runnable onLoad) {
        this(type, init, onLoad, true);
    }

    public ConfigBuilderForge(CommonConfigAPI.ConfigType type, Consumer<ConfigBuilder> init, Runnable onLoad, boolean includeComment) {
        super(type, init, onLoad);
        this.type = type;
        final Pair<ConfigBuilder, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(b -> {
            this.builder = b;
            if (includeComment) {
                b.comment("This is a " + type.name().toLowerCase() + " configuration file. Configurations with further options are located in: .minecraft/saves/(your world)/serverconfig/. Placing a server configuration in .minecraft/defaultconfigs/ will copy it to newly created worlds automatically.");
            }
            init.accept(this);
            return this;
        });
        this.spec = specPair.getRight();
        ModLoadingContext.get().getActiveContainer().registerConfig(configType(type), spec);
        ModLoadingContext.get().getActiveContainer().getEventBus().addListener(ModConfigEvent.Loading.class, this::onLoadForge);
    }

    public ConfigBuilderForge(Consumer<ConfigBuilder> init, Consumer<MinecraftServer> onLoad) {
        super(init, onLoad);
        this.type = CommonConfigAPI.ConfigType.SERVER;
        final Pair<ConfigBuilder, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(b -> {
            this.builder = b;
            init.accept(this);
            return this;
        });
        this.spec = specPair.getRight();
        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.SYNCED, spec);
        ModLoadingContext.get().getActiveContainer().getEventBus().addListener(ModConfigEvent.Loading.class, this::onLoadForge);
    }

    private static ModConfig.Type configType(CommonConfigAPI.ConfigType type) {
        // NOTE(port): SERVER configs are now SYNCED; COMMON configs are now LOCAL in 26.3.
        return type == CommonConfigAPI.ConfigType.CLIENT ? ModConfig.Type.CLIENT
                : (type == CommonConfigAPI.ConfigType.COMMON ? ModConfig.Type.LOCAL : ModConfig.Type.SYNCED);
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
