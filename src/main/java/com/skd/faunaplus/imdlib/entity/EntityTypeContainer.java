/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity;

import com.google.common.collect.ImmutableList;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.entity.interfaces.ISelectiveVariantTypes;
import com.skd.faunaplus.imdlib.entity.util.builder.IEntityTypeDefinition;
import com.skd.faunaplus.imdlib.entity.util.variant.EntityVariantList;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.imdlib.item.ModSpawnEggItem;
import com.skd.faunaplus.imdlib.util.HeadType;
import com.skd.faunaplus.imdlib.util.config.ConfigBuilder;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.material.Fluids;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;

import java.util.*;
import com.google.common.base.Suppliers;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class EntityTypeContainer<T extends Mob> {

    protected final IEntityTypeDefinition<T> definition;
    public boolean despawn;
    public Supplier<Set<ResourceKey<Biome>>> spawnBiomesSupplier;
    public EntityConfiguration config;
    protected EntityVariantList variantList;
    protected EntityDataAccessor<String> variantDataKey;
    protected boolean placementRegistered = false;
    protected Set<ResourceKey<Biome>> spawnBiomesCache = null;
    protected Supplier<Set<ResourceKey<Biome>>> spawnCostBiomesSupplier;
    protected Set<ResourceKey<Biome>> spawnCostBiomesCache = null;
    protected HeadType headType;
    protected RegistrySupplier<ModSpawnEggItem> egg;
    protected Supplier<EntityType<T>> entityType;

    protected final CustomConfigurationHolder<T> customConfigHolder = new CustomConfigurationHolder<>(this);
    protected final CustomConfigurationHolder<T> customConfigHolderClient = new CustomConfigurationHolder<>(this);

    // NOTE(port): SpawnerData no longer carries the spawn weight in 26.1.2; weight is passed to MobSpawnSettings.Builder#addSpawn.
    protected final Supplier<MobSpawnSettings.SpawnerData> spawnEntry = Suppliers.memoize(() -> new MobSpawnSettings.SpawnerData(this.entityType.get(), config.spawnMinGroup.get(), config.spawnMaxGroup.get()));

    public EntityTypeContainer(IEntityTypeDefinition<T> def) {
        this.definition = def;
        if (this.hasVariants()) {
            variantList = new EntityVariantList(def.getVariantAmount());
            variantList.add(def.getVariants());
            // Define the synched data key eagerly: SynchedEntityData.Builder sizes its array
            // from the class's defined ids, so a lazy defineId during defineSynchedData overflows it.
            this.getVariantDataKey();
        }
        spawnBiomesSupplier = def.getDefaultSpawnBiomes() != null ? def.getDefaultSpawnBiomes() : HashSet::new;
        spawnCostBiomesSupplier = spawnBiomesSupplier;
    }

    @SuppressWarnings("deprecation")
    public static <T extends Mob> boolean waterSpawn(EntityType<T> type, ServerLevelAccessor world, EntitySpawnReason reason, BlockPos pos, RandomSource rand) {
        return pos.getY() > 45 && pos.getY() < (world.getSeaLevel() - 1) && world.getFluidState(pos).getType() == Fluids.WATER;
    }

    public static List<String> setBiomesToIDs(Set<ResourceKey<Biome>> set) {
        return set.parallelStream().filter(Objects::nonNull).map(biomeResourceKey -> biomeResourceKey.identifier().toString()).collect(Collectors.toList());
    }

    public IEntityTypeDefinition<T> getDefinition() {
        return definition;
    }

    public EntityType<T> getEntityType() {
        return entityType.get();
    }

    public EntityConfiguration getConfiguration() {
        return this.config;
    }

    public String getModId() {
        return definition.getModId();
    }

    public boolean hasEgg() {
        return definition.hasEgg();
    }

    public boolean hasSpawns() {
        return definition.hasSpawns();
    }

    public float getWidth() {
        return definition.getWidth();
    }

    public float getHeight() {
        return definition.getHeight();
    }

    public Class<T> getEntityClass() {
        return definition.getEntityClass();
    }

    public String getEntityName() {
        return definition.getEntityName();
    }

    public Supplier<AttributeSupplier.Builder> getAttributeBuilder() {
        return definition.getAttributeMap();
    }

    public HeadType getHeadType() {
        return this.headType;
    }

    public CustomConfigurationHolder<T> getCustomConfiguration() {
        return customConfigHolder;
    }

    public CustomConfigurationHolder<T> getCustomConfigurationClient() {
        return customConfigHolderClient;
    }

    void setHeadType(HeadType headType) {
        this.headType = headType;
    }

    public boolean hasVariants() {
        return definition.getVariantAmount() > 0;
    }

    public int getVariantMax() {
        return definition.getVariantAmount();
    }

    public MobSpawnSettings.SpawnerData getSpawnEntry() {
        return spawnEntry.get();
    }

    public boolean despawns() {
        return despawn;
    }

    public RegistrySupplier<ModSpawnEggItem> getEggItem() {
        return egg;
    }

    public void registerPlacement() {
        if (definition.getPlacementType() != null && definition.getPlacementPredicate() != null && definition.getPlacementHeightMapType() != null) {
            if (!placementRegistered) {
                EntityRegistrarHandler.registerSpawnPlacement(this);
                placementRegistered = true;
            }
        }
    }

    protected void createConfiguration(ConfigBuilder builder) {
        this.config = new EntityConfiguration(builder);
    }

    protected void customConfigurationLoad() {
        if (definition.getCustomConfigLoad() != null) {
            definition.getCustomConfigLoad().load(customConfigHolder);
        }
    }

    protected void clientCustomConfigurationLoad() {
        if (definition.getCustomClientConfigLoad() != null) {
            definition.getCustomClientConfigLoad().load(customConfigHolderClient);
        }
    }

    protected void customConfigurationInit(ConfigBuilder builder) {
        if (definition.getCustomConfigInit() != null) {
            definition.getCustomConfigInit().init(customConfigHolder, builder);
        }
    }

    protected void clientCustomConfigurationInit(ConfigBuilder builder) {
        if (definition.getCustomClientConfigInit() != null) {
            builder.push(this.getEntityName());
            definition.getCustomClientConfigInit().init(customConfigHolderClient, builder);
            builder.pop();
        }
    }

    public void onTypeAdded() {
    }

    public List<String> getBiomeIDs() {
        return setBiomesToIDs(this.getSpawnBiomes());
    }

    public List<String> getSpawnCostBiomeIDs() {
        return setBiomesToIDs(this.getSpawnCostBiomes());
    }

    public Set<ResourceKey<Biome>> getSpawnBiomes() {
        if (this.spawnBiomesCache == null) {
            this.spawnBiomesCache = spawnBiomesSupplier.get();
        }
        return this.spawnBiomesCache;
    }

    public Set<ResourceKey<Biome>> getSpawnCostBiomes() {
        if (this.spawnCostBiomesCache == null) {
            this.spawnCostBiomesCache = spawnCostBiomesSupplier.get();
        }
        return this.spawnCostBiomesCache;
    }

    public void setSpawnBiomesSupplier(Supplier<Set<ResourceKey<Biome>>> biomesSupplier) {
        this.spawnBiomesCache = null;
        this.spawnBiomesSupplier = biomesSupplier;
    }

    public void setSpawnCostBiomesSupplier(Supplier<Set<ResourceKey<Biome>>> biomesSupplier) {
        this.spawnCostBiomesCache = null;
        this.spawnCostBiomesSupplier = biomesSupplier;
    }

    public Optional<IVariant> getVariantForName(String name) {
        return this.variantList.getVariantForName(name);
    }

    @Deprecated
    public Optional<IVariant> getVariantForIndex(int index) {
        return this.variantList.getVariantForIndex(index);
    }

    public ImmutableList<IVariant> getVariants() {
        return this.variantList.getVariantList();
    }

    @Deprecated
    public int getVariantIndex(IVariant variant) {
        return this.variantList.getVariantIndex(variant);
    }

    public EntityDataAccessor<String> getVariantDataKey() {
        if (this.variantDataKey == null) {
            // NeoForge 26.1.2 requires SynchedEntityData.defineId to be called from the entity class itself,
            // so each variant entity declares a static VARIANT_DATA_KEY that is read here.
            this.variantDataKey = readStaticKey(this.getEntityClass(), "VARIANT_DATA_KEY");
        }
        return this.variantDataKey;
    }

    @SuppressWarnings("unchecked")
    protected static <D> EntityDataAccessor<D> readStaticKey(Class<?> entityClass, String fieldName) {
        try {
            java.lang.reflect.Field field = entityClass.getDeclaredField(fieldName);
            return (EntityDataAccessor<D>) field.get(null);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Entity class " + entityClass.getName() + " must declare a public static " + fieldName + " (EntityDataAccessor) defined with SynchedEntityData.defineId", e);
        }
    }

    /**
     * Forces static initialization of the superclasses of an entity class, so their synched data
     * ids are defined before a container defines an id on the entity class itself. Otherwise the
     * new id overlaps a parent id (e.g. AgeableMob) and the SynchedEntityData array is too small.
     */
    public static void initSuperclasses(Class<?> entityClass) {
        Class<?> parent = entityClass.getSuperclass();
        if (parent != null) {
            try {
                Class.forName(parent.getName(), true, parent.getClassLoader());
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Could not initialize " + parent.getName(), e);
            }
        }
    }

    public static class Builder<T extends Mob> extends AbstractEntityBuilder<T, EntityTypeContainer<T>, Builder<T>> {

        private Builder(Class<T> EntityClass, EntityType.EntityFactory<T> factory, String entityNameIn, Supplier<AttributeSupplier.Builder> attributeMap, String modid) {
            super(EntityClass, factory, entityNameIn, attributeMap, modid);
        }

        public static <T extends Mob> Builder<T> create(Class<T> EntityClass, EntityType.EntityFactory<T> factory, String entityNameIn, Supplier<AttributeSupplier.Builder> attributeMap, String modid) {
            return new Builder<>(EntityClass, factory, entityNameIn, attributeMap, modid);
        }

        public EntityTypeContainer<T> rawBuild() {
            return new EntityTypeContainer<>(new EntityTypeDefinition<>(this));
        }

        @Override
        public Builder<T> getImplementation() {
            return this;
        }
    }

    public class EntityConfiguration {
        public Supplier<Boolean> doSpawning;
        public Supplier<Boolean> biomeVariants;
        public Supplier<Integer> spawnMinGroup;
        public Supplier<Integer> spawnMaxGroup;
        public Supplier<Integer> spawnWeight;
        public Supplier<Boolean> useSpawnCosts;
        public Supplier<Double> spawnCostPer;
        public Supplier<Double> spawnMaxCost;
        public Supplier<List<? extends String>> biomesList;
        public Supplier<List<? extends String>> spawnCostBiomes;
        public Supplier<Boolean> doDespawn;

        protected EntityConfiguration(ConfigBuilder builder) {
            EntityTypeContainer<T> container = EntityTypeContainer.this;
            builder.push(container.getEntityName());
            {
                if (definition.getSpawnClassification() == MobCategory.CREATURE)
                    doDespawn = builder.define("can_despawn", "Allows the entity to despawn freely when no players are nearby, like vanilla monsters do", definition.despawns());
                if (hasSpawns()) {
                    builder.push("spawning");
                    {
                        doSpawning = builder.define("spawn_naturally", "Enables natural spawning - More info on these options: https://minecraft.fandom.com/wiki/Spawn#Java_Edition", true);
                        spawnWeight = builder.defineInRange("spawn_weight", "The spawn weight compared to other entities (typically between 6-20)", definition.getSpawnWeight(), 1, 9999);
                        spawnMinGroup = builder.defineInRange("minimum_group_size", "Minimum amount of entities in spawned groups", definition.getSpawnMinGroup(), 1, 9999);
                        spawnMaxGroup = builder.defineInRange("maximum_group_size", "Maximum amount of entities in spawned groups - Must be greater or equal to min value", definition.getSpawnMaxGroup(), 1, 9999);
                        biomesList = builder.defineList("spawn_biomes", "Enter biome IDs. Supports modded biomes https://minecraft.fandom.com/wiki/Biome#Biome_IDs", () -> setBiomesToIDs(definition.getDefaultSpawnBiomes().get()), "", input -> input instanceof String);
                        if (ISelectiveVariantTypes.class.isAssignableFrom(getEntityClass())) {
                            biomeVariants = builder.define("biome_based_variants", "Enables biome based variant selection. This will make this entity choose variants tailored to the biome they spawn in (Only applies to natural spawns)", true);
                        }
                        builder.push("spawn_costs");
                        {
                            useSpawnCosts = builder.define("use_spawn_costs", "Whether to use spawn costs in spawning or not", definition.useSpawnCosts());
                            spawnCostPer = builder.defineInRange("cost_per_spawn", "Cost to spawning algorithm per entity spawned", definition.getSpawnCostPer(), Double.MIN_VALUE, Double.MAX_VALUE);
                            spawnMaxCost = builder.defineInRange("maximum_cost_per_biome", "Maximum cost the spawning algorithm can accrue for this entity", definition.getSpawnMaxCost(), Double.MIN_VALUE, Double.MAX_VALUE);
                            spawnCostBiomes = builder.defineList("spawn_cost_biomes", "Enter biome IDs to use these costs in. Supports modded biomes. An empty list will use spawn_biomes https://minecraft.fandom.com/wiki/Biome#Biome_IDs", new ArrayList<>(), "", input -> input instanceof String);
                        }
                        builder.pop();
                    }
                    builder.pop();
                }
                EntityTypeContainer.this.customConfigurationInit(builder);
            }
            builder.pop();
        }

        protected void load() {
            if (hasSpawns()) {
                despawn = definition.getSpawnClassification() == MobCategory.CREATURE ? doDespawn.get() : definition.despawns();
                Function<Supplier<List<? extends String>>, Set<ResourceKey<Biome>>> biomesLoader = configList -> {
                    HashSet<ResourceKey<Biome>> biomeKeys = new HashSet<>();
                    for (String biomeName : configList.get()) {
                        Identifier rl = Identifier.parse(biomeName);
                        try {
                            Registry<Biome> reg = IMDLib.getStaticServerInstance().registryAccess().lookupOrThrow(Registries.BIOME);
                            if (!reg.containsKey(rl)) {
                                LogManager.getLogger().error("Invalid biome \"" + biomeName + "\" for entity " + getEntityName() + ". No biome exists with that name. Skipping.");
                            } else {
                                biomeKeys.add(ResourceKey.create(Registries.BIOME, rl));
                            }
                        } catch (Exception e) {
                            LogManager.getLogger().warn("Invalid biome name: \"" + biomeName + "\" for entity " + getEntityName() + ". Is it formatted correctly? Skipping.", e);
                        }
                    }
                    return biomeKeys;
                };
                EntityTypeContainer.this.setSpawnBiomesSupplier(() -> {
                    List<? extends String> configured = biomesList.get();
                    if (configured == null || configured.isEmpty()) {
                        // The config default for spawn_biomes is computed during mod loading, when the
                        // dynamic biome registry is unavailable (yielding an empty list); resolve the
                        // definition's default biomes lazily now that the server exists.
                        Set<ResourceKey<Biome>> defaults = definition.getDefaultSpawnBiomes() != null ? definition.getDefaultSpawnBiomes().get() : null;
                        return defaults != null ? new HashSet<>(defaults) : new HashSet<>();
                    }
                    return biomesLoader.apply(biomesList);
                });
                if (useSpawnCosts.get()) {
                    EntityTypeContainer.this.setSpawnCostBiomesSupplier(spawnCostBiomes.get().size() == 0 ? spawnBiomesSupplier : () -> biomesLoader.apply(spawnCostBiomes));
                }
            }
            EntityTypeContainer.this.customConfigurationLoad();
        }
    }

    public static class CustomConfigurationHolder<T extends Mob> {
        protected Map<String, Pair<Class<?>, Supplier<?>>> values = new HashMap<>();
        protected EntityTypeContainer<T> container;

        CustomConfigurationHolder(EntityTypeContainer<T> container) {
            this.container = container;
        }

        public int getInt(String path) {
            return getIntHolder(path).get();
        }

        public String getString(String path) {
            return getStringHolder(path).get();
        }

        public double getDouble(String path) {
            return getDoubleHolder(path).get();
        }

        public long getLong(String path) {
            return getLongHolder(path).get();
        }

        public boolean getBoolean(String path) {
            return getBooleanHolder(path).get();
        }

        public <V> Supplier<V> getAnyHolder(Class<? extends V> clazz, String path) {
            Pair<Class<?>, Supplier<?>> v = values.get(path);
            return v.getLeft().isAssignableFrom(clazz) ? () -> clazz.cast(v.getRight().get()) : null;
        }

        public Supplier<Integer> getIntHolder(String path) {
            Pair<Class<?>, Supplier<?>> v = values.get(path);
            return v.getLeft().isAssignableFrom(Integer.class) ? () -> (Integer) v.getRight().get() : null;
        }

        public Supplier<String> getStringHolder(String path) {
            Pair<Class<?>, Supplier<?>> v = values.get(path);
            return v.getLeft().isAssignableFrom(String.class) ? () -> (String) v.getRight().get() : null;
        }

        public Supplier<Double> getDoubleHolder(String path) {
            Pair<Class<?>, Supplier<?>> v = values.get(path);
            return v.getLeft().isAssignableFrom(Double.class) ? () -> (Double) v.getRight().get() : null;
        }

        public Supplier<Long> getLongHolder(String path) {
            Pair<Class<?>, Supplier<?>> v = values.get(path);
            return v.getLeft().isAssignableFrom(Long.class) ? () -> (Long) v.getRight().get() : null;
        }

        public Supplier<Boolean> getBooleanHolder(String path) {
            Pair<Class<?>, Supplier<?>> v = values.get(path);
            return v.getLeft().isAssignableFrom(Boolean.class) ? () -> (Boolean) v.getRight().get() : null;
        }

        public void put(String path, Class<?> type, Supplier<?> value) {
            values.put(path, Pair.of(type, value));
        }
    }

    @FunctionalInterface
    public interface CustomConfigurationLoad {
        void load(CustomConfigurationHolder<?> holder);
    }

    @FunctionalInterface
    public interface CustomConfigurationInit {
        void init(CustomConfigurationHolder<?> holder, ConfigBuilder builder);
    }
}
