# Graph Report - 1.21.1  (2026-11-27)

## Corpus Check
- 95 files · ~34,385 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 1412 nodes · 3099 edges · 73 communities (66 shown, 7 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 109 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `23a0a3a7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Builder
- IMDLib.java
- IVariant
- EntityBadger.java
- HeadBlockEntity
- AnimalSkullBlock
- EntityDeer.java
- EntityTypeDefinition
- EntitySquirrel.java
- EntityPheasant
- IEntityTypeDefinition
- AbstractEntityBuilder
- IContainable
- HeadType
- EntityAIEatGrassCustom
- EntityBearNeutral
- IEntityBuilder
- EntityRegistrarHandler.java
- EntityAnimalWithTypes
- EntityBearNeutral.java
- EntityTypeContainer
- ItemModFishBucket.java
- RenderUtil
- ItemModEntityContainer.java
- CustomConfigurationHolder
- EntityTypeContainerContainable
- ModelBAP
- ItemBlockSkull.java
- ConfigBuilder
- IContainerItem.java
- ModelBear
- EntityVariantList
- Builder
- TabSupplier
- ConfigBuilderForge
- FaunaPlusClient.java
- IHaveHunger
- ModelReplacementHandler
- BiomeTypes.java
- NearestAttackableTargetGoal
- BiomeListBuilder
- Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)
- SafePlatform
- AbstractEntityBuilderContainable
- ModelBadger
- ModelDeer.java
- ModelMoose.java
- ModelPheasant.java
- ModelSquirrel.java
- HeadType.java
- AttackPlayerGoal
- .ReplacementConfig
- ConfigType
- EntityTypeContainer.java
- HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26
- CustomConfigurationInit
- .registerPlacement
- .HeadType
- IMDDataComponents
- Analisis - Better Animals Plus -> Fauna Plus (NeoForge 1.21.1)
- THIRD_PARTY_NOTICES.md
- GenericSkullBlock.java
- CLAUDE.md — fauna_plus (1.21.1)
- Flujo de trabajo — Fauna Plus (NeoForge)
- gradlew
- .ModSpawnEggItem
- Changelog
- .onPickupSuccess
- SuperCallApplyRotations
- Strategy
- .getAttributeBuilder

## God Nodes (most connected - your core abstractions)
1. `EntityTypeContainer` - 99 edges
2. `IVariant` - 65 edges
3. `HeadType` - 59 edges
4. `Builder` - 43 edges
5. `AbstractEntityBuilder` - 38 edges
6. `IEntityTypeDefinition` - 36 edges
7. `EntityTypeDefinition` - 35 edges
8. `EntityBearNeutral` - 30 edges
9. `EntityTypeContainerContainable` - 28 edges
10. `ModelBAP` - 26 edges

## Surprising Connections (you probably didn't know these)
- `FaunaPlusClient` --references--> `RenderFactory`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/FaunaPlusClient.java → src/main/java/com/skd/faunaplus/imdlib/client/render/RenderFactory.java
- `ModelBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBadger` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBadger.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelDeer` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelDeer.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelMoose` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelMoose.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java

## Import Cycles
- None detected.

## Communities (73 total, 7 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.13
Nodes (12): RenderType, BlockLightLevel, HandleRotation, ImplRenderer, BlockPos, FunctionalInterface, MultiBufferSource, Override (+4 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.06
Nodes (34): BiomeModifier, DataComponentType, DefaultDispenseItemBehavior, Holder, MapCodec, Phase, SpawnEggItem, IMDBiomeModifier (+26 more)

### Community 2 - "IVariant"
Cohesion: 0.08
Nodes (23): AgeableMobGroupData, IContainerEntity, EntityType, SuppressWarnings, ISelectiveVariantTypes, Biome, LevelAccessor, MobSpawnType (+15 more)

### Community 3 - "EntityBadger.java"
Cohesion: 0.07
Nodes (28): Enemy, HitResult, MeleeAttackGoal, EntityAIBadgerDigDirtThrow, EntityBadger, Biome, DifficultyInstance, EntityType (+20 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.08
Nodes (24): BlockEntity, BlockEntityRenderer, BlockEntityType, EventBusSubscriber, HeadBlockEntity, Block, BlockPos, BlockState (+16 more)

### Community 5 - "AnimalSkullBlock"
Cohesion: 0.09
Nodes (24): Block, BlockGetter, CollisionContext, DirectionProperty, FluidState, LevelReader, Mirror, MoveToBlockGoal (+16 more)

### Community 6 - "EntityDeer.java"
Cohesion: 0.09
Nodes (19): EntityDeer, EntityDeerVariant, BlockPos, BlockState, DamageSource, DifficultyInstance, Entity, EntityType (+11 more)

### Community 7 - "EntityTypeDefinition"
Cohesion: 0.09
Nodes (9): EntityTypeDefinition, Biome, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 8 - "EntitySquirrel.java"
Cohesion: 0.11
Nodes (19): PathNavigation, EntitySquirrel, AgeableMob, Biome, BlockPos, Builder, DamageSource, DifficultyInstance (+11 more)

### Community 9 - "EntityPheasant"
Cohesion: 0.11
Nodes (19): EntityPheasant, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance, EntityDataAccessor, EntityType (+11 more)

### Community 10 - "IEntityTypeDefinition"
Cohesion: 0.07
Nodes (7): IEntityTypeDefinition, Biome, EntityFactory, MobCategory, Nullable, ResourceKey, SpawnPlacementType

### Community 11 - "AbstractEntityBuilder"
Cohesion: 0.16
Nodes (10): AbstractEntityBuilder, Biome, Builder, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType (+2 more)

### Community 12 - "IContainable"
Cohesion: 0.19
Nodes (8): IContainable, Builder, CompoundTag, InteractionHand, Item, ItemStack, Mob, Player

### Community 13 - "HeadType"
Cohesion: 0.16
Nodes (7): GenericSkullBlock, ItemBlockHeadType, Override, HeadType, Pair, ResourceLocation, RegistrySupplier

### Community 14 - "EntityAIEatGrassCustom"
Cohesion: 0.06
Nodes (25): Cube, Goal, EntityAIEatGrassCustom, BlockPos, BlockState, Level, Mob, Override (+17 more)

### Community 15 - "EntityBearNeutral"
Cohesion: 0.13
Nodes (8): EntityBearNeutral, AgeableMob, CompoundTag, DamageSource, ItemStack, Override, ServerLevel, SoundEvent

### Community 16 - "IEntityBuilder"
Cohesion: 0.10
Nodes (8): IEntityBuilder, Biome, Builder, MobCategory, ResourceKey, SpawnPlacementType, SpawnPredicate, Types

### Community 17 - "EntityRegistrarHandler.java"
Cohesion: 0.15
Nodes (11): EntityAttributeCreationEvent, RegisterSpawnPlacementsEvent, EntityRegistrarHandler, EntityFactory, EntityType, Mob, MobCategory, SuppressWarnings (+3 more)

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.16
Nodes (13): Animal, EntityAnimalWithTypes, AgeableMob, Builder, CompoundTag, DifficultyInstance, EntityType, Level (+5 more)

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.13
Nodes (15): HurtByTargetGoal, BearHurtByTargetGoal, BlackBearVariant, BlockPos, BlockState, DifficultyInstance, Entity, EntityType (+7 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.17
Nodes (5): SpawnerData, EntityConfiguration, EntityTypeContainer, Biome, ResourceKey

### Community 21 - "ItemModFishBucket.java"
Cohesion: 0.19
Nodes (13): BucketItem, Fluid, ItemModFishBucket, BlockPos, Component, CreativeModeTab, ItemStack, Level (+5 more)

### Community 22 - "RenderUtil"
Cohesion: 0.22
Nodes (3): Builder, ResourceLocation, PreRenderCallback

### Community 23 - "ItemModEntityContainer.java"
Cohesion: 0.19
Nodes (13): InteractionResultHolder, ITooltipFunction, FunctionalInterface, ItemModEntityContainer, Component, CreativeModeTab, InteractionHand, ItemStack (+5 more)

### Community 25 - "EntityTypeContainerContainable"
Cohesion: 0.14
Nodes (9): AbstractEntityBuilderContainable, Builder, ContainableEntityTypeDefinition, EntityTypeContainerContainable, EntityDataAccessor, EntityFactory, Item, LazyLoadedValue (+1 more)

### Community 26 - "ModelBAP"
Cohesion: 0.25
Nodes (3): EntityModel, ModelPart, ModelBAP

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.23
Nodes (12): InteractionResult, ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, Nullable, Override (+4 more)

### Community 29 - "IContainerItem.java"
Cohesion: 0.23
Nodes (9): IContainerItem, BlockPos, Component, EntityType, ItemStack, Level, Mob, ServerLevel (+1 more)

### Community 30 - "ModelBear"
Cohesion: 0.20
Nodes (8): ModelPart, Override, PoseStack, VertexConsumer, ModelBear, LayerDefinition, ModelPart, ModelBlackBear

### Community 31 - "EntityVariantList"
Cohesion: 0.13
Nodes (4): Deprecated, EntityVariantList, Deprecated, ImmutableList

### Community 32 - "Builder"
Cohesion: 0.16
Nodes (8): Builder, BlockPos, BlockState, CreativeModeTab, Entity, EntityModel, ModelPart, ResourceLocation

### Community 33 - "TabSupplier"
Cohesion: 0.22
Nodes (9): BuildCreativeModeTabContentsEvent, Item, Block, CreativeModeTab, CreativeTabRegistry, CreativeModeTab, IEventBus, Item (+1 more)

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.21
Nodes (6): Loading, ModConfigSpec, ConfigBuilderForge, Builder, MinecraftServer, Override

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.20
Nodes (5): RegisterRenderers, RenderDef, EntityRendererProvider, EntityType, RenderFactory

### Community 37 - "ModelReplacementHandler"
Cohesion: 0.22
Nodes (7): EntityRendererProvider, EntityType, Logger, Pair, SuppressWarnings, ModelReplacementHandler, ReplaceDefinition

### Community 38 - "BiomeTypes.java"
Cohesion: 0.33
Nodes (7): BiomeTypes, Biome, LazyLoadedValue, Registry, ResourceKey, Type, TagKey

### Community 39 - "NearestAttackableTargetGoal"
Cohesion: 0.20
Nodes (8): NearestAttackableTargetGoal, HungerNearestAttackableTargetGoal, LivingEntity, Override, LivingEntity, Mob, Override, PeacefulNearestAttackableTargetGoal

### Community 40 - "BiomeListBuilder"
Cohesion: 0.21
Nodes (5): SafeVarargs, BiomeListBuilder, Biome, ResourceKey, SuppressWarnings

### Community 41 - "Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)"
Cohesion: 0.15
Nodes (12): Cierre de la Tanda 1 (2026-11-25), Cómo retomar, Después de la Tanda 3, Lo hecho hasta ahora, Notas operativas, Pendiente fuera de la Tanda 1, Pendientes inmediatos (antes de seguir con grupos nuevos), Plan de ruta para retomar (pausa del desarrollo, 2026-11-26) (+4 more)

### Community 43 - "AbstractEntityBuilderContainable"
Cohesion: 0.21
Nodes (6): ModelLayerLocation, Context, EntityModel, EntityRendererProvider, ModelPart, ModelContainer

### Community 44 - "ModelBadger"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBadger

### Community 45 - "ModelDeer.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelDeer

### Community 46 - "ModelMoose.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelMoose

### Community 47 - "ModelPheasant.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelPheasant

### Community 48 - "ModelSquirrel.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSquirrel

### Community 49 - "HeadType.java"
Cohesion: 0.15
Nodes (6): IVariant, Entity, ResourceLocation, Block, LivingEntity, Mob

### Community 50 - "AttackPlayerGoal"
Cohesion: 0.20
Nodes (3): AttackPlayerGoal, BearMeleeAttackGoal, Player

### Community 51 - ".ReplacementConfig"
Cohesion: 0.31
Nodes (4): FunctionalInterface, OverridesConfiguration, ReplacementConfig, TriConsumer

### Community 52 - "ConfigType"
Cohesion: 0.24
Nodes (6): CommonConfigAPI, ConfigType, CLIENT, COMMON, SERVER, MinecraftServer

### Community 53 - "EntityTypeContainer.java"
Cohesion: 0.19
Nodes (9): BlockPos, EntityDataAccessor, EntityType, ImmutableList, LazyLoadedValue, MobSpawnType, RandomSource, ServerLevelAccessor (+1 more)

### Community 54 - "HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26"
Cohesion: 0.25
Nodes (7): Estado, HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26, Hecho, Pendiente, Restricciones activas, Rutas clave, Siguiente paso

### Community 55 - "CustomConfigurationInit"
Cohesion: 0.47
Nodes (3): CustomConfigurationInit, CustomConfigurationLoad, FunctionalInterface

### Community 57 - ".HeadType"
Cohesion: 0.40
Nodes (5): HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON

### Community 58 - "IMDDataComponents"
Cohesion: 0.18
Nodes (11): Mod, ModContainer, RegisterLayerDefinitions, FaunaPlusClient, IEventBus, FaunaPlus, CreativeModeTab, DeferredHolder (+3 more)

### Community 59 - "Analisis - Better Animals Plus -> Fauna Plus (NeoForge 1.21.1)"
Cohesion: 0.33
Nodes (5): Analisis - Better Animals Plus -> Fauna Plus (NeoForge 1.21.1), Cambios 1.19 -> 1.21.1 (resumen), Plan propuesto, Riesgos, Tamano

### Community 60 - "THIRD_PARTY_NOTICES.md"
Cohesion: 0.33
Nodes (4): IMDLib - MIT License, Third-Party Notices, Credits and license, Fauna Plus

### Community 61 - "GenericSkullBlock.java"
Cohesion: 0.38
Nodes (5): EntityBlock, BlockEntity, BlockPos, BlockState, Override

### Community 62 - "CLAUDE.md — fauna_plus (1.21.1)"
Cohesion: 0.40
Nodes (4): CLAUDE.md — fauna_plus (1.21.1), Prioridad de instrucciones, Recordatorios específicos, Workflow del mod

### Community 63 - "Flujo de trabajo — Fauna Plus (NeoForge)"
Cohesion: 0.50
Nodes (3): Buenas practicas, Especifico del mod, Flujo de trabajo — Fauna Plus (NeoForge)

### Community 64 - "gradlew"
Cohesion: 0.83
Nodes (3): gradlew script, die(), warn()

### Community 65 - ".ModSpawnEggItem"
Cohesion: 0.29
Nodes (4): MobRenderer, BaseRenderer, Context, RenderLayer

### Community 69 - ".onPickupSuccess"
Cohesion: 0.43
Nodes (5): IBucketable, InteractionHand, ItemStack, Override, Player

### Community 70 - "SuperCallApplyRotations"
Cohesion: 0.33
Nodes (5): ApplyRotations, SuperCallApplyRotations, NONE, POST, PRE

### Community 71 - "Strategy"
Cohesion: 0.40
Nodes (5): Strategy, CONDITION, MAPPER, MAPPER_CONDITION, SINGLE

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **7 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `IMDLib.java`, `IVariant`, `EntityBadger.java`, `EntityDeer.java`, `EntitySquirrel.java`, `EntityPheasant`, `IEntityTypeDefinition`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `EntityRegistrarHandler.java`, `EntityBearNeutral.java`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `EntityTypeContainerContainable`, `ConfigBuilder`, `IContainerItem.java`, `EntityVariantList`, `Builder`, `HeadType.java`, `EntityTypeContainer.java`, `.registerPlacement`, `IMDDataComponents`, `.getAttributeBuilder`?**
  _High betweenness centrality (0.280) - this node is a cross-community bridge._
- **Why does `IVariant` connect `HeadType.java` to `Builder`, `TabSupplier`, `IVariant`, `HeadBlockEntity`, `EntityDeer.java`, `EntityTypeDefinition`, `IEntityTypeDefinition`, `AbstractEntityBuilder`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `EntityBearNeutral.java`, `EntityTypeContainer.java`, `ItemBlockSkull.java`, `IContainerItem.java`, `EntityVariantList`?**
  _High betweenness centrality (0.161) - this node is a cross-community bridge._
- **Why does `IVariantTypes` connect `IVariant` to `Builder`, `Builder`, `EntityPheasant`, `EntityAnimalWithTypes`, `EntityBearNeutral.java`, `IContainerItem.java`?**
  _High betweenness centrality (0.127) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.1349206349206349 - nodes in this community are weakly interconnected._
- **Should `IMDLib.java` be split into smaller, more focused modules?**
  _Cohesion score 0.05516431924882629 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.07597895967270601 - nodes in this community are weakly interconnected._