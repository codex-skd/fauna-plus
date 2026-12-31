/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.20.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.config;

import com.skd.faunaplus.imdlib.IMDLib;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.MinecraftServer;

import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Fabric replacement for the NeoForge {@code ModConfigSpec}-based builder. Self-contained:
 * values live in a JSON file under {@code config/fauna_plus/} ({@code server.json},
 * {@code client.json} or {@code common.json}). The file is created with the defined defaults
 * on first use and read back on every load. Server configs are additionally re-read (and their
 * load callback fired) when a server starts, mirroring the per-world reload of the NeoForge
 * SYNCED config.
 *
 * <p>Default values are stored as suppliers and only materialized when the config file is
 * written, since some defaults (entity spawn biome lists) need the loaded biome registry.
 * Keys are grouped into sections via {@link #push(String)}/{@link #pop()} (written as nested JSON),
 * and a flat legacy file is backed up to {@code .bak} before being rewritten with sections.
 */
public class ConfigBuilderForge extends ConfigBuilder {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private enum ValueKind {
        BOOLEAN, INT, LONG, DOUBLE, STRING, STRING_LIST
    }

    private record Entry(ValueKind kind, Supplier<?> defaultSupplier) {
    }

    private final CommonConfigAPI.ConfigType type;
    private final Path file;
    /** Flat "section.section.key" -> current value; entries not present fall back to their default supplier. */
    private final Map<String, Object> values = new LinkedHashMap<>();
    private final Map<String, Entry> entries = new LinkedHashMap<>();
    /** Active section path pushed via {@link #push(String)}, used to prefix subsequently registered keys. */
    private final Deque<String> sections = new ArrayDeque<>();

    public ConfigBuilderForge(CommonConfigAPI.ConfigType type, Consumer<ConfigBuilder> init, Runnable onLoad) {
        this(type, init, onLoad, true);
    }

    public ConfigBuilderForge(CommonConfigAPI.ConfigType type, Consumer<ConfigBuilder> init, Runnable onLoad, boolean includeComment) {
        super(type, init, onLoad);
        this.type = type;
        this.file = fileFor(type);
        init.accept(this);
        // Server configs are (re)loaded when a server starts, matching the NeoForge SYNCED config;
        // until then the defined defaults are read lazily.
        if (type == CommonConfigAPI.ConfigType.SERVER) {
            ServerLifecycleEvents.SERVER_STARTING.register(server -> {
                this.load(true);
                this.onLoad(server);
            });
            this.load(false);
        } else {
            this.load(true);
        }
    }

    public ConfigBuilderForge(Consumer<ConfigBuilder> init, Consumer<MinecraftServer> onLoad) {
        super(init, onLoad);
        this.type = CommonConfigAPI.ConfigType.SERVER;
        this.file = fileFor(CommonConfigAPI.ConfigType.SERVER);
        init.accept(this);
        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            this.load(true);
            this.onLoad(server);
        });
        this.load(false);
    }

    private static Path fileFor(CommonConfigAPI.ConfigType type) {
        return FabricLoader.getInstance().getConfigDir()
                .resolve("fauna_plus")
                .resolve(type.name().toLowerCase() + ".json");
    }

    private synchronized void load(boolean writeDefaults) {
        try {
            if (Files.exists(file)) {
                Map<String, Object> flat = readFlat(file);
                boolean hasMissing = false;
                for (Map.Entry<String, Entry> entry : entries.entrySet()) {
                    Object loaded = flat.get(entry.getKey());
                    if (loaded != null) {
                        values.put(entry.getKey(), coerce(loaded, entry.getValue().kind()));
                    } else {
                        values.remove(entry.getKey());
                        hasMissing = true;
                    }
                }
                if (writeDefaults && hasMissing) {
                    Path backup = file.resolveSibling(file.getFileName() + ".bak");
                    try {
                        if (!Files.exists(backup)) {
                            Files.copy(file, backup);
                        }
                    } catch (IOException e) {
                        org.apache.logging.log4j.LogManager.getLogger().warn("Failed to back up Fauna Plus {} config, not rewriting it", type.name().toLowerCase(), e);
                        return;
                    }
                    save();
                }
            } else if (writeDefaults) {
                values.clear();
                save();
            }
        } catch (RuntimeException e) {
            org.apache.logging.log4j.LogManager.getLogger().warn("Failed to read Fauna Plus {} config, using defaults", type.name().toLowerCase(), e);
        }
    }

    private synchronized void save() {
        try {
            // Materialize any default that has not been resolved yet (e.g. biome lists needing the loaded registry).
            for (Map.Entry<String, Entry> entry : entries.entrySet()) {
                values.computeIfAbsent(entry.getKey(), key -> entry.getValue().defaultSupplier().get());
            }
            Files.createDirectories(file.getParent());
            Map<String, Object> nested = new LinkedHashMap<>();
            for (String key : entries.keySet()) {
                Map<String, Object> target = nested;
                String[] parts = key.split("\\.");
                for (int i = 0; i < parts.length - 1; i++) {
                    target = (Map<String, Object>) target.computeIfAbsent(parts[i], k -> new LinkedHashMap<String, Object>());
                }
                target.put(parts[parts.length - 1], values.get(key));
            }
            Files.writeString(file, GSON.toJson(nested), StandardCharsets.UTF_8);
        } catch (IOException e) {
            org.apache.logging.log4j.LogManager.getLogger().warn("Failed to write Fauna Plus {} config", type.name().toLowerCase(), e);
        }
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> readFlat(Path file) {
        String json;
        try {
            json = Files.readString(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Map<String, Object> nested = GSON.fromJson(json, new TypeToken<LinkedHashMap<String, Object>>() {}.getType());
        Map<String, Object> flat = new LinkedHashMap<>();
        if (nested != null) {
            flatten("", nested, flat);
        }
        return flat;
    }

    @SuppressWarnings("unchecked")
    private static void flatten(String prefix, Map<String, Object> source, Map<String, Object> flat) {
        for (Map.Entry<String, Object> entry : source.entrySet()) {
            String path = prefix.isEmpty() ? entry.getKey() : prefix + "." + entry.getKey();
            if (entry.getValue() instanceof Map<?, ?> map) {
                flatten(path, (Map<String, Object>) map, flat);
            } else {
                flat.put(path, entry.getValue());
            }
        }
    }

    /** Converts a raw JSON value into the value kind registered for its key. */
    private static Object coerce(Object raw, ValueKind kind) {
        switch (kind) {
            case BOOLEAN:
                return raw instanceof Boolean bool ? bool : false;
            case INT:
                return raw instanceof Number number ? number.intValue() : 0;
            case LONG:
                return raw instanceof Number number ? number.longValue() : 0L;
            case DOUBLE:
                return raw instanceof Number number ? number.doubleValue() : 0D;
            case STRING:
                return raw instanceof String string ? string : "";
            case STRING_LIST:
                if (raw instanceof List<?> list) {
                    return list.stream().map(String::valueOf).collect(Collectors.toList());
                }
                return new ArrayList<String>();
            default:
                return raw;
        }
    }

    /** Joins the active sections with the given relative path into a full dotted key. */
    private String fullKey(String path) {
        if (sections.isEmpty()) {
            return path;
        }
        StringBuilder builder = new StringBuilder();
        for (String section : sections) {
            builder.append(section).append('.');
        }
        return builder.append(path).toString();
    }

    @SuppressWarnings("unchecked")
    private <T> Supplier<T> register(String path, ValueKind kind, Supplier<?> defaultSupplier) {
        String key = fullKey(path);
        entries.put(key, new Entry(kind, defaultSupplier));
        return () -> {
            Object value = values.get(key);
            return (T) (value != null ? value : defaultSupplier.get());
        };
    }

    @Override
    public <T> Supplier<T> define(String path, T defaultValue) {
        ValueKind kind = defaultValue instanceof Boolean ? ValueKind.BOOLEAN
                : defaultValue instanceof Integer ? ValueKind.INT
                : defaultValue instanceof Long ? ValueKind.LONG
                : defaultValue instanceof Double ? ValueKind.DOUBLE
                : ValueKind.STRING;
        Object def = defaultValue;
        return register(path, kind, () -> def);
    }

    @Override
    public Supplier<Double> defineInRange(String path, double defaultValue, double min, double max) {
        Object def = defaultValue;
        return register(path, ValueKind.DOUBLE, () -> def);
    }

    @Override
    public Supplier<Integer> defineInRange(String path, int defaultValue, int min, int max) {
        Object def = defaultValue;
        return register(path, ValueKind.INT, () -> def);
    }

    @Override
    public Supplier<Long> defineInRange(String path, long defaultValue, long min, long max) {
        Object def = defaultValue;
        return register(path, ValueKind.LONG, () -> def);
    }

    @Override
    public <T> Supplier<List<? extends T>> defineList(String path, List<? extends T> defaultValue, T baseTypeValue, Predicate<Object> elementValidator) {
        List<? extends T> def = defaultValue;
        return registerList(path, () -> def);
    }

    @Override
    public <T> Supplier<List<? extends T>> defineList(String path, Supplier<List<? extends T>> defaultSupplier, T baseTypeValue, Predicate<Object> elementValidator) {
        return registerList(path, defaultSupplier);
    }

    @Override
    public <T> Supplier<T> define(String path, String comment, T defaultValue) {
        return define(path, defaultValue);
    }

    @Override
    public Supplier<Double> defineInRange(String path, String comment, double defaultValue, double min, double max) {
        return defineInRange(path, defaultValue, min, max);
    }

    @Override
    public Supplier<Integer> defineInRange(String path, String comment, int defaultValue, int min, int max) {
        return defineInRange(path, defaultValue, min, max);
    }

    @Override
    public Supplier<Long> defineInRange(String path, String comment, long defaultValue, long min, long max) {
        return defineInRange(path, defaultValue, min, max);
    }

    @Override
    public <T> Supplier<List<? extends T>> defineList(String path, String comment, List<? extends T> defaultValue, T baseTypeValue, Predicate<Object> elementValidator) {
        return defineList(path, defaultValue, baseTypeValue, elementValidator);
    }

    @Override
    public <T> Supplier<List<? extends T>> defineList(String path, String comment, Supplier<List<? extends T>> defaultSupplier, T baseTypeValue, Predicate<Object> elementValidator) {
        return defineList(path, defaultSupplier, baseTypeValue, elementValidator);
    }

    @SuppressWarnings("unchecked")
    private <T> Supplier<List<? extends T>> registerList(String path, Supplier<List<? extends T>> defaultSupplier) {
        String key = fullKey(path);
        entries.put(key, new Entry(ValueKind.STRING_LIST, defaultSupplier));
        return () -> (List<? extends T>) (List<?>) values.computeIfAbsent(key, k -> copyOf(defaultSupplier.get()));
    }


    private static <E> List<E> copyOf(List<? extends E> source) {
        return new ArrayList<E>(source);
    }

    @Override
    public void push(String path) {
        // Sections prefix every key registered until the matching pop(); they are written as nested JSON.
        sections.addLast(path);
    }

    @Override
    public void pop() {
        if (!sections.isEmpty()) {
            sections.removeLast();
        }
    }
}
