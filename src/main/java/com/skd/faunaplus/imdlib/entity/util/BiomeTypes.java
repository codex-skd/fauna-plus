/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.20.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.util;

import com.google.common.collect.Lists;
import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.util.SafePlatform;
import net.fabricmc.fabric.api.event.registry.DynamicRegistrySetupCallback;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import org.apache.logging.log4j.LogManager;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class BiomeTypes {

    public static Type HOT;
    public static Type COLD;

    public static Type SPARSE;
    public static Type DENSE;

    public static Type WET;
    public static Type DRY;

    public static Type SAVANNA;
    public static Type CONIFEROUS;
    public static Type JUNGLE;

    public static Type SPOOKY;
    public static Type DEAD;
    public static Type LUSH;
    public static Type MUSHROOM;
    public static Type MAGICAL;
    public static Type RARE;
    public static Type PLATEAU;
    public static Type MODIFIED;

    public static Type OCEAN;
    public static Type RIVER;
    public static Type WATER;

    public static Type BADLANDS;
    public static Type FOREST;
    public static Type PLAINS;
    public static Type HILL;
    public static Type SWAMP;
    public static Type SANDY;
    public static Type SNOWY;
    public static Type WASTELAND;
    public static Type BEACH;
    public static Type VOID;
    public static Type UNDERGROUND;

    public static Type PEAK;
    public static Type SLOPE;
    public static Type MOUNTAIN;

    public static Type OVERWORLD;
    public static Type NETHER;
    public static Type END;

    // NOTE(port): the biome registry is a dynamic (data pack) registry; it is captured from
    // Fabric's DynamicRegistrySetupCallback when the biome registry layer loads, with the server /
    // client registry access as fallbacks for later lookups.
    private static volatile Registry<Biome> CAPTURED;

    public static final Supplier<Registry<Biome>> REG = BiomeTypes::resolve;

    static {
        init();
    }

    public static void init() {
        // Fabric API 1.20.1 has no equivalent of most Forge biome tags (c:climate_* differ), so the
        // mod ships its own fauna_plus:is_* tags with the same vanilla biomes as Forge 1.20.1.
        HOT = get(biomeTag("is_hot"));
        COLD = get(biomeTag("is_cold"));
        SPARSE = get(biomeTag("is_sparse"));
        DENSE = get(biomeTag("is_dense"));
        WET = get(biomeTag("is_wet"));
        DRY = get(biomeTag("is_dry"));
        SAVANNA = get(BiomeTags.IS_SAVANNA);
        CONIFEROUS = get(biomeTag("is_coniferous"));
        JUNGLE = get(BiomeTags.IS_JUNGLE);
        SPOOKY = get(biomeTag("is_spooky"));
        DEAD = get(biomeTag("is_dead"));
        LUSH = get(biomeTag("is_lush"));
        MUSHROOM = get(biomeTag("is_mushroom"));
        MAGICAL = get(biomeTag("is_magical"));
        RARE = get(biomeTag("is_rare"));
        PLATEAU = get(biomeTag("is_plateau"));
        MODIFIED = get(TagKey.create(Registries.BIOME, new ResourceLocation("fauna_plus:is_modified")));
        OCEAN = get(BiomeTags.IS_OCEAN);
        RIVER = get(BiomeTags.IS_RIVER);
        WATER = get(biomeTag("is_water"));
        BADLANDS = get(BiomeTags.IS_BADLANDS);
        FOREST = get(BiomeTags.IS_FOREST);
        PLAINS = get(biomeTag("is_plains"));
        HILL = get(BiomeTags.IS_HILL);
        SWAMP = get(biomeTag("is_swamp"));
        SANDY = get(biomeTag("is_sandy"));
        SNOWY = get(biomeTag("is_snowy"));
        WASTELAND = get(biomeTag("is_wasteland"));
        BEACH = get(BiomeTags.IS_BEACH);
        VOID = get(biomeTag("is_void"));
        UNDERGROUND = get(biomeTag("is_underground"));
        PEAK = get(biomeTag("is_peak"));
        SLOPE = get(biomeTag("is_slope"));
        MOUNTAIN = get(biomeTag("is_mountain"));
        OVERWORLD = get(BiomeTags.IS_OVERWORLD);
        NETHER = get(BiomeTags.IS_NETHER);
        END = get(BiomeTags.IS_END);

        DynamicRegistrySetupCallback.EVENT.register(view -> view.getOptional(Registries.BIOME).ifPresent(reg -> CAPTURED = reg));
    }

    private static Registry<Biome> resolve() {
        Registry<Biome> captured = CAPTURED;
        if (captured != null) {
            return captured;
        }
        try {
            return IMDLib.getStaticServerInstance().registryAccess().registryOrThrow(Registries.BIOME);
        } catch (RuntimeException ignored) {
        }
        if (SafePlatform.isClientEnv()) {
            try {
                net.minecraft.client.multiplayer.ClientLevel level = net.minecraft.client.Minecraft.getInstance().level;
                if (level != null) {
                    return level.registryAccess().registryOrThrow(Registries.BIOME);
                }
            } catch (RuntimeException ignored) {
            }
        }
        throw new RuntimeException("Biome registry not available yet (no data pack registries loaded)");
    }

    /** Creates a {@code fauna_plus:} biome tag key. */
    private static TagKey<Biome> biomeTag(String path) {
        return TagKey.create(Registries.BIOME, new ResourceLocation(FaunaPlus.MODID, path));
    }

    private static BiomeTypes.Type get(TagKey<Biome> tagKey) {
        return new BiomeTypes.Type(biome -> REG.get().getHolderOrThrow(ResourceKey.create(Registries.BIOME, biome.location())).is(tagKey));
    }

    public static Set<Type> getTypes(ResourceKey<Biome> biome) {
        return Type.TYPES.stream().filter(t -> t.hasType(biome)).collect(Collectors.toSet());
    }

    public static Set<ResourceKey<Biome>> getBiomes(Type type) {
        Registry<Biome> reg;
        try {
            reg = REG.get();
        } catch (RuntimeException e) {
            LogManager.getLogger().warn("Failed to access biome registry", e);
            return new HashSet<>();
        }
        return reg.stream().map(reg::getResourceKey).filter(Optional::isPresent).map(Optional::get).filter(type::hasType).collect(Collectors.toSet());
    }

    public static class Type {
        protected static Set<Type> TYPES = new HashSet<>();
        private final Predicate<ResourceKey<Biome>> validator;
        private final java.util.Map<ResourceKey<Biome>, Boolean> validations = new HashMap<>();
        private final Set<ResourceKey<Biome>> DEFAULTS = new HashSet<>();

        public Type(Predicate<ResourceKey<Biome>> validator) {
            this.validator = validator;
            TYPES.add(this);
        }

        public Type(Predicate<ResourceKey<Biome>> validator, Predicate<Biome> ctxValidator) {
            this.validator = biome -> validator.test(biome) || ctxValidator.test(REG.get().getHolderOrThrow(ResourceKey.create(Registries.BIOME, biome.location())).value());
            TYPES.add(this);
        }

        public Type addDefaults(ResourceKey<Biome>... biomes) {
            DEFAULTS.addAll(Lists.newArrayList(biomes));
            return this;
        }

        public boolean hasType(ResourceKey<Biome> biome) {
            if (DEFAULTS.contains(biome)) {
                return true;
            }
            if (validations.containsKey(biome)) {
                return validations.get(biome);
            }
            boolean result = validator.test(biome);
            validations.put(biome, result);
            return result;
        }
    }
}
