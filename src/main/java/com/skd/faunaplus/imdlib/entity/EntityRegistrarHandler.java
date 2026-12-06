/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.entity;

import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.blockentity.HeadBlockEntity;
import com.skd.faunaplus.imdlib.entity.interfaces.IContainable;
import com.skd.faunaplus.imdlib.entity.util.BiomeTypes;
import com.skd.faunaplus.imdlib.entity.util.EntityTypeContainerContainable;
import com.skd.faunaplus.imdlib.entity.util.IMDBiomeModifier;
import com.skd.faunaplus.imdlib.entity.util.builder.IEntityBuilder;
import com.skd.faunaplus.imdlib.item.IContainerItem;
import com.skd.faunaplus.imdlib.item.ItemModFishBucket;
import com.skd.faunaplus.imdlib.item.ModSpawnEggItem;
import com.skd.faunaplus.imdlib.util.HeadType;
import com.skd.faunaplus.imdlib.util.config.CommonConfigAPI;
import com.skd.faunaplus.imdlib.util.registry.CreativeTabRegistry;
import com.skd.faunaplus.imdlib.util.registry.Registrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;

import com.google.common.base.Suppliers;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

public class EntityRegistrarHandler {

    private static final Set<EntityTypeContainer<?>> PENDING_PLACEMENTS = Collections.newSetFromMap(new IdentityHashMap<>());
    private static final Set<EntityTypeContainer<?>> ALL_CONTAINERS = Collections.newSetFromMap(new IdentityHashMap<>());

    public final String modid;
    public final LinkedHashMap<String, EntityTypeContainer<? extends Mob>> ENTITIES = new LinkedHashMap<>();

    public EntityRegistrarHandler(String modid) {
        this.modid = modid;
    }

    public static void registerSpawnPlacement(EntityTypeContainer<?> container) {
        PENDING_PLACEMENTS.add(container);
    }

    public static Set<EntityTypeContainer<?>> getAllContainers() {
        return Collections.unmodifiableSet(ALL_CONTAINERS);
    }

    public void init() {
        var eventBus = ModLoadingContext.get().getActiveContainer().getEventBus();
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(ServerStartingEvent.class, event -> IMDLib.setStaticServerInstance(event.getServer()));
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(ServerStoppedEvent.class, event -> IMDLib.setStaticServerInstance(null));
        eventBus.addListener(EntityAttributeCreationEvent.class, this::onEntityAttributes);
        eventBus.addListener(RegisterSpawnPlacementsEvent.class, this::onRegisterSpawnPlacements);
        CreativeTabRegistry.register(eventBus);
        IMDBiomeModifier.register(eventBus);

        BiomeTypes.init();
        for (HeadType type : HeadType.values()) {
            type.register(IMDLib.getRegistries().get());
        }

        Registrar<Item> items = IMDLib.getRegistry(Registries.ITEM);
        for (EntityTypeContainer<?> container : ENTITIES.values()) {
            if (container instanceof EntityTypeContainerContainable<?, ?>) {
                EntityTypeContainerContainable<?, ?> c = (EntityTypeContainerContainable<?, ?>) container;
                Identifier containerKey = Identifier.fromNamespaceAndPath(modid, c.getContainerItemName());
                if (!items.contains(containerKey)) {
                    items.register(containerKey, c::getContainerItem);
                }
                Identifier emptyContainerKey = Identifier.fromNamespaceAndPath(modid, c.getEmptyContainerItemName());
                if (!emptyContainerKey.getPath().isEmpty() && !items.contains(emptyContainerKey)) {
                    items.register(emptyContainerKey, c::getEmptyContainerItem);
                }
            }
            if (container.hasEgg()) {
                container.egg = items.register(Identifier.fromNamespaceAndPath(container.getModId(), container.getEntityName().toLowerCase() + "_spawn_egg"), () -> new ModSpawnEggItem(container));
            }
        }
        Registrar<BlockEntityType<?>> blockEntities = IMDLib.getRegistry(Registries.BLOCK_ENTITY_TYPE);
        blockEntities.register(Identifier.fromNamespaceAndPath(modid, "head"), HeadBlockEntity.HEAD_TYPE::get);
        Registrar<EntityType<?>> entityTypes = IMDLib.getRegistry(Registries.ENTITY_TYPE);
        for (EntityTypeContainer<?> container : ENTITIES.values()) {
            Identifier rl = Identifier.fromNamespaceAndPath(modid, container.getEntityName());
            entityTypes.register(rl, container::getEntityType);
            container.registerPlacement();
        }

        CommonConfigAPI.createServerConfig(builder -> {
            builder.push("entities");
            ENTITIES.values().forEach(c -> c.createConfiguration(builder));
            builder.pop();
        }, server -> {
            ENTITIES.values().forEach(c -> c.getConfiguration().load());
            ENTITIES.forEach((name, container) -> container.registerPlacement());
        });

        CommonConfigAPI.createConfig(CommonConfigAPI.ConfigType.CLIENT, builder -> {
            builder.push("entities");
            ENTITIES.values().forEach(c -> c.clientCustomConfigurationInit(builder));
            builder.pop();
        }, () -> ENTITIES.values().forEach(EntityTypeContainer::clientCustomConfigurationLoad));
    }

    @SuppressWarnings("unchecked")
    private void onEntityAttributes(EntityAttributeCreationEvent event) {
        for (EntityTypeContainer<?> container : ENTITIES.values()) {
            // 26.1.2: TemptGoal reads Attributes.TEMPT_RANGE, which Mob.createMobAttributes() does not define (Animal does).
            AttributeSupplier.Builder attributes = container.getAttributeBuilder().get();
            attributes.add(Attributes.TEMPT_RANGE, 10.0D);
            event.put((EntityType<? extends LivingEntity>) container.getEntityType(), attributes.build());
        }
    }

    @SuppressWarnings("unchecked")
    private void onRegisterSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        for (EntityTypeContainer<?> container : PENDING_PLACEMENTS) {
            EntityTypeContainer<? extends Mob> c = (EntityTypeContainer<? extends Mob>) container;
            SpawnPlacementType placementType = c.getDefinition().getPlacementType();
            Heightmap.Types heightmap = c.getDefinition().getPlacementHeightMapType();
            SpawnPlacements.SpawnPredicate<? extends Mob> predicate = c.getDefinition().getPlacementPredicate();
            event.register(c.getEntityType(), placementType, heightmap, (SpawnPlacements.SpawnPredicate) predicate, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        }
    }

    @SuppressWarnings("unchecked")
    public <T extends Mob> EntityTypeContainer<T> getEntityTypeContainer(String name) {
        return (EntityTypeContainer<T>) ENTITIES.get(name);
    }

    @SuppressWarnings("unchecked")
    public <T extends Mob> EntityType<T> getEntityType(String name) {
        return (EntityType<T>) ENTITIES.get(name).getEntityType();
    }

    public <T extends Mob> EntityTypeContainer<T> add(Class<T> entityClass, EntityType.EntityFactory<T> factory, String name, Supplier<AttributeSupplier.Builder> attributeMap, Function<EntityTypeContainer.Builder<T>, EntityTypeContainer.Builder<T>> transformer) {
        return add(transformer.apply(EntityTypeContainer.Builder.create(entityClass, factory, name, attributeMap, modid)));
    }

    public <T extends Mob & IContainable, I extends Item & IContainerItem<T>> EntityTypeContainerContainable<T, I> addContainable(Class<T> entityClass, EntityType.EntityFactory<T> factory, String name, Supplier<AttributeSupplier.Builder> attributeMap, Function<EntityTypeContainerContainable.Builder<T, I>, EntityTypeContainerContainable.Builder<T, I>> transformer) {
        return add(transformer.apply(EntityTypeContainerContainable.Builder.create(entityClass, factory, name, attributeMap, modid)));
    }

    public <T extends Mob & IContainable> EntityTypeContainerContainable<T, ItemModFishBucket<T>> addContainableB(Class<T> entityClass, EntityType.EntityFactory<T> factory, String name, Supplier<AttributeSupplier.Builder> attributeMap, Function<EntityTypeContainerContainable.Builder<T, ItemModFishBucket<T>>, EntityTypeContainerContainable.Builder<T, ItemModFishBucket<T>>> transformer) {
        return add(transformer.apply(EntityTypeContainerContainable.Builder.create(entityClass, factory, name, attributeMap, modid)));
    }

    public <T extends Mob, C extends EntityTypeContainer<T>> C add(IEntityBuilder<T, C, ?> builder) {
        C c = builder.build();
        c.entityType = Suppliers.memoize(() -> this.createEntityType(c));
        c.onTypeAdded();
        ENTITIES.put(c.getEntityName(), c);
        ALL_CONTAINERS.add(c);
        return c;
    }

    public <T extends Mob> EntityType<T> createEntityType(EntityTypeContainer<T> container) {
        return createEntityType(container.getDefinition().getEntityFactory(), container.getEntityName(), container.getDefinition().getSpawnClassification(), 64, 1, true, container.getWidth(), container.getHeight());
    }

    public <T extends Entity> EntityType<T> createEntityType(EntityType.EntityFactory<T> factory, String entityNameIn, MobCategory classification, int trackingRange, int updateInterval, boolean velUpdates, float width, float height) {
        // NOTE(port): EntityType.Builder#build now requires the entity's registry ResourceKey instead of a String id.
        return EntityType.Builder.of(factory, classification).clientTrackingRange(trackingRange).updateInterval(updateInterval).sized(width, height).build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(modid, entityNameIn.toLowerCase())));
    }
}
