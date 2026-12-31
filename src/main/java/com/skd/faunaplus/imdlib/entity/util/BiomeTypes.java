/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity.util;

import com.google.common.base.Suppliers;
import com.google.common.collect.Lists;
import com.skd.faunaplus.imdlib.IMDLib;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.common.Tags;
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

    public static final Supplier<Registry<Biome>> REG = Suppliers.memoize(() -> IMDLib.getStaticServerInstance().registryAccess().lookupOrThrow(Registries.BIOME));

    static {
        init();
    }

    public static void init() {
        HOT = get(Tags.Biomes.IS_HOT);
        COLD = get(Tags.Biomes.IS_COLD);
        SPARSE = get(Tags.Biomes.IS_SPARSE_VEGETATION);
        DENSE = get(Tags.Biomes.IS_DENSE_VEGETATION);
        WET = get(Tags.Biomes.IS_WET);
        DRY = get(Tags.Biomes.IS_DRY);
        SAVANNA = get(Tags.Biomes.IS_SAVANNA);
        CONIFEROUS = get(Tags.Biomes.IS_CONIFEROUS_TREE);
        JUNGLE = get(Tags.Biomes.IS_JUNGLE);
        SPOOKY = get(Tags.Biomes.IS_SPOOKY);
        DEAD = get(Tags.Biomes.IS_DEAD);
        LUSH = get(Tags.Biomes.IS_LUSH);
        MUSHROOM = get(Tags.Biomes.IS_MUSHROOM);
        MAGICAL = get(Tags.Biomes.IS_MAGICAL);
        RARE = get(Tags.Biomes.IS_RARE);
        PLATEAU = get(Tags.Biomes.IS_PLATEAU);
        MODIFIED = get(TagKey.create(Registries.BIOME, Identifier.parse("fauna_plus:is_modified")));
        OCEAN = get(Tags.Biomes.IS_OCEAN);
        RIVER = get(Tags.Biomes.IS_RIVER);
        WATER = get(Tags.Biomes.IS_AQUATIC);
        BADLANDS = get(Tags.Biomes.IS_BADLANDS);
        FOREST = get(Tags.Biomes.IS_FOREST);
        PLAINS = get(Tags.Biomes.IS_PLAINS);
        HILL = get(Tags.Biomes.IS_HILL);
        SWAMP = get(Tags.Biomes.IS_SWAMP);
        SANDY = get(Tags.Biomes.IS_SANDY);
        SNOWY = get(Tags.Biomes.IS_SNOWY);
        WASTELAND = get(Tags.Biomes.IS_WASTELAND);
        BEACH = get(Tags.Biomes.IS_BEACH);
        VOID = get(Tags.Biomes.IS_VOID);
        UNDERGROUND = get(Tags.Biomes.IS_UNDERGROUND);
        PEAK = get(Tags.Biomes.IS_MOUNTAIN_PEAK);
        SLOPE = get(Tags.Biomes.IS_MOUNTAIN_SLOPE);
        MOUNTAIN = get(Tags.Biomes.IS_MOUNTAIN);
        OVERWORLD = get(Tags.Biomes.IS_OVERWORLD);
        NETHER = get(BiomeTags.IS_NETHER);
        END = get(BiomeTags.IS_END);
    }

    private static BiomeTypes.Type get(TagKey<Biome> tagKey) {
        // NOTE(port): Registry#getHolderOrThrow was removed; RegistryLookup#get(ResourceKey) returns the Holder.
        return new BiomeTypes.Type(biome -> REG.get().get(biome).orElseThrow().is(tagKey));
    }

    public static Set<Type> getTypes(ResourceKey<Biome> biome) {
        return Type.TYPES.stream().filter(t -> t.hasType(biome)).collect(Collectors.toSet());
    }

    public static Set<ResourceKey<Biome>> getBiomes(Type type) {
        MinecraftServer server = IMDLib.getStaticServerInstanceOrNull();
        if (server == null) {
            // NeoForge validates config defaults during mod loading, before the dynamic biome registry exists.
            LogManager.getLogger().debug("Server not available yet; cannot resolve biomes for type {}", type);
            return new HashSet<>();
        }
        Registry<Biome> reg = server.registryAccess().lookupOrThrow(Registries.BIOME);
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
            this.validator = biome -> validator.test(biome) || ctxValidator.test(REG.get().get(biome).orElseThrow().value());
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
