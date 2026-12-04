/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util;

import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.block.GenericSkullBlock;
import com.skd.faunaplus.imdlib.blockentity.HeadBlockEntity;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.entity.interfaces.IVariantTypes;
import com.skd.faunaplus.imdlib.entity.util.builder.IEntityBuilder;
import com.skd.faunaplus.imdlib.entity.util.variant.EntityVariant;
import com.skd.faunaplus.imdlib.entity.util.variant.IVariant;
import com.skd.faunaplus.imdlib.item.ItemBlockHeadType;
import com.skd.faunaplus.imdlib.util.registry.CreativeTabRegistry;
import com.skd.faunaplus.imdlib.util.registry.RegistrarManager;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class HeadType {

    protected static final Set<HeadType> HEADS = new HashSet<>();
    protected static final Map<String, HeadType> HEADS_MAP = new HashMap<>();
    protected static final Map<Identifier, HeadType> HEADS_BLOCK_MAP = new HashMap<>();
    private final String name;
    private final PlacementType placement;
    private final EntityTypeContainer<? extends Mob> container;
    private final String modid;
    // TODO(T3): client model hook, port to 26.1.2 render states (was Supplier<Function<String, Function<ModelPart, EntityModel<? extends Entity>>>>)
    public Supplier<Function<String, Function<Object, Object>>> modelSupplier;
    public Function<String, String> modelLocation;
    private IVariant singletonVariant;
    private final Map<IVariant, Pair<RegistrySupplier<GenericSkullBlock>, RegistrySupplier<ItemBlockHeadType>>> heads = new HashMap<>();
    private final Set<RegistrySupplier<ItemBlockHeadType>> items = new HashSet<>();
    private final Set<RegistrySupplier<GenericSkullBlock>> blocks = new HashSet<>();
    private final Map<Identifier, IVariant> reverseVariantMap = new HashMap<>();
    private final Consumer<RegistrarManager> registerVariants;

    public HeadType(String modid, CreativeModeTab group, CreativeTabRegistry.TabSupplier group_Supplied, String name, PlacementType placement, HeadIDMapping mapping, @Nullable Function<IVariant, String> variantMapper, @Nullable IVariant singletonVariant, @Nullable String singletonID, EntityTypeContainer<? extends Mob> container) {
        this.name = name;
        this.modid = modid;
        this.placement = placement;
        this.container = container;
        if (!container.hasVariants() && mapping != HeadIDMapping.SINGLETON) {
            throw new RuntimeException("Tried to create non-singleton head type with a variantless entity!");
        }
        this.registerVariants = registries -> {
            switch (mapping) {
                case NAMES:
                    for (IVariant variant : container.getVariants()) {
                        if (variant.hasHead()) {
                            setupVariant(registries, variant, group, group_Supplied, variant.getName());
                        }
                    }
                    break;
                case NUMBERS:
                    for (IVariant variant : container.getVariants()) {
                        if (variant.hasHead()) {
                            setupVariant(registries, variant, group, group_Supplied, String.valueOf(container.getVariants().indexOf(variant) + 1));
                        }
                    }
                    break;
                case CUSTOM:
                    for (IVariant variant : container.getVariants()) {
                        if (variant.hasHead()) {
                            setupVariant(registries, variant, group, group_Supplied, variantMapper.apply(variant));
                        }
                    }
                    break;
                case SINGLETON:
                    setupVariant(registries, singletonVariant, group, group_Supplied, singletonID);
                    this.singletonVariant = singletonVariant;
                    break;
                default:
                    break;
            }
        };
        HEADS.add(this);
        HEADS_MAP.put(name, this);
    }

    public void register(RegistrarManager registries) {
        registerVariants.accept(registries);
    }

    protected void setupVariant(RegistrarManager registries, IVariant variant, CreativeModeTab group, CreativeTabRegistry.TabSupplier group_Supplied, String id) {
        Identifier rl = Identifier.fromNamespaceAndPath(this.getMod(), this.getName() + "_" + id);
        RegistrySupplier<GenericSkullBlock> block = registries.get(Registries.BLOCK).register(rl, () -> new GenericSkullBlock(this, id));
        RegistrySupplier<ItemBlockHeadType> item;
        if (group != null) {
            item = registries.get(Registries.ITEM).register(rl, () -> new ItemBlockHeadType(block.get(), this, id, variant, group));
        } else if (group_Supplied != null) {
            item = registries.get(Registries.ITEM).register(rl, () -> new ItemBlockHeadType(block.get(), this, id, variant, group_Supplied));
        } else {
            item = registries.get(Registries.ITEM).register(rl, () -> new ItemBlockHeadType(block.get(), this, id, variant, new Item.Properties()));
        }
        heads.put(variant, Pair.of(block, item));
        blocks.add(block);
        items.add(item);
        reverseVariantMap.put(rl, variant);
        HEADS_BLOCK_MAP.put(rl, this);
    }

    public static Set<HeadType> values() {
        return HEADS;
    }

    public static HeadType valueOf(String name) {
        return HEADS_MAP.get(name);
    }

    public static HeadType valueOf(Block block) {
        return HEADS_BLOCK_MAP.get(block);
    }

    public static GenericSkullBlock[] getAllBlocks() {
        return HeadType.values().stream().map(HeadType::getBlockObjects).flatMap(Collection::stream).map(supplier -> supplier.get()).collect(Collectors.toList()).toArray(new GenericSkullBlock[0]);
    }

    public IVariant getVariantForBlock(Block block) {
        Optional<ResourceKey<Block>> opt = IMDLib.getRegistry(Registries.BLOCK).getKey(block);
        return opt.isPresent() ? reverseVariantMap.get(opt.get().identifier()) : null;
    }

    public Pair<RegistrySupplier<GenericSkullBlock>, RegistrySupplier<ItemBlockHeadType>> getPairForVariant(IVariant variant) {
        return heads.get(variant);
    }

    public RegistrySupplier<GenericSkullBlock> getBlockForVariant(IVariant variant) {
        if (getPairForVariant(variant) == null)
            return null;
        return getPairForVariant(variant).getLeft();
    }

    public RegistrySupplier<ItemBlockHeadType> getItemForVariant(IVariant variant) {
        if (getPairForVariant(variant) == null)
            return null;
        return getPairForVariant(variant).getRight();
    }

    public RegistrySupplier<GenericSkullBlock> getSingletonBlock() {
        if (getPairForVariant(singletonVariant) == null)
            return null;
        return getPairForVariant(singletonVariant).getLeft();
    }

    public RegistrySupplier<ItemBlockHeadType> getSingletonItem() {
        if (getPairForVariant(singletonVariant) == null)
            return null;
        return getPairForVariant(singletonVariant).getRight();
    }

    public Set<RegistrySupplier<ItemBlockHeadType>> getItemObjects() {
        return items;
    }

    public Set<RegistrySupplier<GenericSkullBlock>> getBlockObjects() {
        return blocks;
    }

    public HeadBlockEntity createTE(BlockPos pos, BlockState state) {
        return new HeadBlockEntity(this, pos, state);
    }

    public String getName() {
        return name;
    }

    public PlacementType getPlacementType() {
        return placement;
    }

    // TODO(T3): client model hook, port to 26.1.2 render states (was Supplier<Function<String, Function<ModelPart, EntityModel<? extends Entity>>>>)
    public Supplier<Function<String, Function<Object, Object>>> getModelSupplier() {
        return modelSupplier;
    }

    public Function<String, String> getModelLocation() {
        return modelLocation;
    }

    public EntityTypeContainer<? extends Mob> getContainer() {
        return this.container;
    }

    public IVariant getSingletonVariant() {
        return this.singletonVariant;
    }

    public void drop(Mob entity, int chance) {
        drop(entity, chance, getHeadID(entity).orElse(null));
    }

    public void drop(Mob entity, int chance, IVariant variant) {
        if (variant != null && entity.level() instanceof ServerLevel serverLevel && !entity.isBaby()) {
            if (entity.getRandom().nextInt(chance) == 0) {
                ItemStack stack = new ItemStack(this.getItemForVariant(variant).get());
                entity.spawnAtLocation(serverLevel, stack, 0.5F);
            }
        }
    }

    private Optional<IVariant> getHeadID(Mob entity) {
        if (entity instanceof IVariantTypes<?> && this.container.hasVariants()) {
            IVariantTypes<?> ent = (IVariantTypes<?>) entity;
            return ent.getVariant();
        }
        return Optional.of(this.singletonVariant);
    }

    public String getMod() {
        return this.modid;
    }

    public enum PlacementType {
        FLOOR_AND_WALL,
        WALL_ONLY
    }

    public enum HeadIDMapping {
        NAMES,
        NUMBERS,
        CUSTOM,
        SINGLETON
    }

    public static class Builder<T extends Mob, C extends EntityTypeContainer<T>, B extends IEntityBuilder<T, C, B>> {

        private final String name;
        private final B initial;
        private PlacementType placement;
        // TODO(T3): client model hook, port to 26.1.2 render states (was Supplier<Function<String, Function<ModelPart, EntityModel<? extends Entity>>>>)
        private Supplier<Function<String, Function<Object, Object>>> modelSupplier;
        private Function<String, String> modelLocation;
        private HeadIDMapping idMapping;
        private Function<IVariant, String> customMapper;
        private IVariant singletonVariant;
        private String singletonID;
        private CreativeModeTab group;
        private CreativeTabRegistry.TabSupplier group_Supplied;

        public Builder(B initial, String name) {
            this.initial = initial;
            this.name = name;
            this.placement = PlacementType.WALL_ONLY;
            this.idMapping = null;
        }

        public Builder<T, C, B> itemGroup(CreativeModeTab group) {
            this.group = group;
            return this;
        }

        public Builder<T, C, B> itemGroup(CreativeTabRegistry.TabSupplier group) {
            this.group_Supplied = group;
            return this;
        }

        public Builder<T, C, B> mapToNames() {
            this.idMapping = HeadIDMapping.NAMES;
            return this;
        }

        public Builder<T, C, B> mapToNumbers() {
            this.idMapping = HeadIDMapping.NUMBERS;
            return this;
        }

        public Builder<T, C, B> mapToCustom(Function<IVariant, String> customMapper) {
            this.idMapping = HeadIDMapping.CUSTOM;
            this.customMapper = customMapper;
            return this;
        }

        public Builder<T, C, B> singleton(String id, String texture) {
            this.idMapping = HeadIDMapping.SINGLETON;
            this.singletonID = id;
            this.singletonVariant = new EntityVariant(initial.getMod(), id, texture);
            return this;
        }

        public Builder<T, C, B> allowFloor() {
            this.placement = PlacementType.FLOOR_AND_WALL;
            return this;
        }

        // TODO(T3): client model hook, port to 26.1.2 render states (was Supplier<Function<ModelPart, EntityModel<? extends Entity>>>)
        public Builder<T, C, B> setModel(Supplier<Function<Object, Object>> modelSupplier, String modelLocation) {
            if (SafePlatform.isClientEnv()) {
                this.modelSupplier = () -> s -> t -> modelSupplier.get().apply(t);
            }
            this.modelLocation = s -> modelLocation;
            return this;
        }

        // TODO(T3): client model hook, port to 26.1.2 render states (was Supplier<Function<String, Function<ModelPart, EntityModel<? extends Entity>>>>)
        public Builder<T, C, B> setModelMapped(Supplier<Function<String, Function<Object, Object>>> modelSupplier, Function<String, String> modelLocation) {
            if (SafePlatform.isClientEnv()) {
                this.modelSupplier = modelSupplier;
            }
            this.modelLocation = modelLocation;
            return this;
        }

        public B done() {
            initial.setHeadBuild(this::build);
            return initial;
        }

        public HeadType build(C container) {
            if (idMapping == null) {
                throw new RuntimeException("No ID mapping set for head builder " + name);
            }
            HeadType type = new HeadType(initial.getMod(), group, group_Supplied, name, placement, idMapping, customMapper, singletonVariant, singletonID, container);
            if (SafePlatform.isClientEnv()) {
                type.modelSupplier = modelSupplier;
                type.modelLocation = modelLocation;
            }
            return type;
        }
    }
}
