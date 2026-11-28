# Graph Report - 1.21.1  (2026-11-28)

## Corpus Check
- 107 files · ~46,420 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 1648 nodes · 3622 edges · 74 communities (67 shown, 7 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 113 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `685f5429`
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
- ModEntities.java

## God Nodes (most connected - your core abstractions)
1. `EntityTypeContainer` - 105 edges
2. `IVariant` - 65 edges
3. `HeadType` - 59 edges
4. `Builder` - 43 edges
5. `AbstractEntityBuilder` - 38 edges
6. `EntityBear` - 37 edges
7. `IEntityTypeDefinition` - 36 edges
8. `EntityTypeDefinition` - 35 edges
9. `ModelBAP` - 32 edges
10. `EntityBearNeutral` - 30 edges

## Surprising Connections (you probably didn't know these)
- `ModelBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBadger` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBadger.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBoar` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBoar.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBrownBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBrownBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelDeer` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelDeer.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java

## Import Cycles
- None detected.

## Communities (74 total, 7 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.05
Nodes (35): MobRenderer, BaseRenderer, Context, ApplyRotations, BlockLightLevel, Builder, HandleRotation, ImplRenderer (+27 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.07
Nodes (24): BiomeModifier, Holder, MapCodec, Phase, IMDBiomeModifier, Biome, IEventBus, Override (+16 more)

### Community 2 - "IVariant"
Cohesion: 0.08
Nodes (23): AgeableMobGroupData, IContainerEntity, EntityType, SuppressWarnings, ISelectiveVariantTypes, Biome, LevelAccessor, MobSpawnType (+15 more)

### Community 3 - "EntityBadger.java"
Cohesion: 0.08
Nodes (24): Enemy, HitResult, EntityAIBadgerDigDirtThrow, EntityBadger, Biome, DifficultyInstance, EntityType, ItemStack (+16 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.08
Nodes (23): BlockEntity, BlockEntityRenderer, BlockEntityType, EventBusSubscriber, HeadBlockEntity, Block, BlockPos, BlockState (+15 more)

### Community 5 - "AnimalSkullBlock"
Cohesion: 0.15
Nodes (18): Block, BlockGetter, CollisionContext, DirectionProperty, FluidState, Mirror, RenderShape, Rotation (+10 more)

### Community 6 - "EntityDeer.java"
Cohesion: 0.08
Nodes (26): Mod, ModContainer, EntityDeer, EntityDeerVariant, BlockPos, BlockState, DamageSource, DifficultyInstance (+18 more)

### Community 7 - "EntityTypeDefinition"
Cohesion: 0.06
Nodes (22): AbstractEntityBuilder, Biome, Builder, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType (+14 more)

### Community 8 - "EntitySquirrel.java"
Cohesion: 0.11
Nodes (19): EntitySquirrel, AgeableMob, Biome, BlockPos, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+11 more)

### Community 9 - "EntityPheasant"
Cohesion: 0.11
Nodes (19): EntityPheasant, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance, EntityDataAccessor, EntityType (+11 more)

### Community 10 - "IEntityTypeDefinition"
Cohesion: 0.06
Nodes (7): IEntityTypeDefinition, Biome, Builder, EntityFactory, MobCategory, Nullable, ResourceKey

### Community 11 - "AbstractEntityBuilder"
Cohesion: 0.27
Nodes (4): EntityVariant, Entity, Override, ResourceLocation

### Community 12 - "IContainable"
Cohesion: 0.14
Nodes (13): IBucketable, InteractionHand, ItemStack, Override, Player, IContainable, Builder, CompoundTag (+5 more)

### Community 13 - "HeadType"
Cohesion: 0.16
Nodes (7): GenericSkullBlock, ItemBlockHeadType, Override, HeadType, Pair, ResourceLocation, RegistrySupplier

### Community 14 - "EntityAIEatGrassCustom"
Cohesion: 0.06
Nodes (24): Goal, EntityAIEatGrassCustom, BlockPos, BlockState, Level, Mob, Override, FollowParentGoalButNotStupid (+16 more)

### Community 15 - "EntityBearNeutral"
Cohesion: 0.06
Nodes (26): HurtByTargetGoal, AttackPlayerGoal, BearHurtByTargetGoal, BearMeleeAttackGoal, BlackBearVariant, EntityBearNeutral, AgeableMob, BlockPos (+18 more)

### Community 16 - "IEntityBuilder"
Cohesion: 0.06
Nodes (20): SafeVarargs, BiomeTypes, Biome, LazyLoadedValue, Registry, ResourceKey, Type, IEntityBuilder (+12 more)

### Community 17 - "EntityRegistrarHandler.java"
Cohesion: 0.16
Nodes (10): EntityAttributeCreationEvent, EntityRegistrarHandler, EntityFactory, EntityType, Mob, MobCategory, SuppressWarnings, Builder (+2 more)

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.35
Nodes (5): Cube, ModelPart, PoseStack, Vec3, RenderUtil

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.07
Nodes (28): LightningBolt, MoveToBlockGoal, PathfinderMob, EntityAIEatBerries, BlockPos, LevelReader, Override, BoarAIEatCrops (+20 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.17
Nodes (6): SpawnerData, EntityConfiguration, EntityTypeContainer, Biome, EntityDataAccessor, ResourceKey

### Community 21 - "ItemModFishBucket.java"
Cohesion: 0.19
Nodes (13): BucketItem, Fluid, ItemModFishBucket, BlockPos, Component, CreativeModeTab, ItemStack, Level (+5 more)

### Community 22 - "RenderUtil"
Cohesion: 0.16
Nodes (13): MultiBufferSource, Override, PoseStack, RenderLayerParent, RenderType, ResourceLocation, LayerEyes, MultiBufferSource (+5 more)

### Community 23 - "ItemModEntityContainer.java"
Cohesion: 0.19
Nodes (13): InteractionResultHolder, ITooltipFunction, FunctionalInterface, ItemModEntityContainer, Component, CreativeModeTab, InteractionHand, ItemStack (+5 more)

### Community 25 - "EntityTypeContainerContainable"
Cohesion: 0.29
Nodes (4): AbstractEntityBuilderContainable, Builder, EntityFactory, Override

### Community 26 - "ModelBAP"
Cohesion: 0.25
Nodes (3): EntityModel, ModelPart, ModelBAP

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.23
Nodes (12): InteractionResult, ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, Nullable, Override (+4 more)

### Community 29 - "IContainerItem.java"
Cohesion: 0.21
Nodes (9): IContainerItem, BlockPos, Component, EntityType, ItemStack, Level, Mob, ServerLevel (+1 more)

### Community 30 - "ModelBear"
Cohesion: 0.20
Nodes (8): ModelPart, Override, PoseStack, VertexConsumer, ModelBear, LayerDefinition, ModelPart, ModelBlackBear

### Community 31 - "EntityVariantList"
Cohesion: 0.16
Nodes (7): Deprecated, EntityVariantList, Deprecated, ImmutableList, IVariant, Entity, ResourceLocation

### Community 32 - "Builder"
Cohesion: 0.17
Nodes (8): Builder, BlockPos, BlockState, CreativeModeTab, Entity, EntityModel, ModelPart, ResourceLocation

### Community 33 - "TabSupplier"
Cohesion: 0.22
Nodes (9): BuildCreativeModeTabContentsEvent, Item, Block, CreativeModeTab, CreativeTabRegistry, CreativeModeTab, IEventBus, Item (+1 more)

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.21
Nodes (6): Loading, ModConfigSpec, ConfigBuilderForge, Builder, MinecraftServer, Override

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.15
Nodes (9): ModelLayerLocation, RegisterLayerDefinitions, FaunaPlusClient, IEventBus, RegisterRenderers, EntityRendererProvider, EntityType, RenderFactory (+1 more)

### Community 37 - "ModelReplacementHandler"
Cohesion: 0.22
Nodes (7): EntityRendererProvider, EntityType, Logger, Pair, SuppressWarnings, ModelReplacementHandler, ReplaceDefinition

### Community 38 - "BiomeTypes.java"
Cohesion: 0.10
Nodes (20): Pose, PossibleJump, EntityGazelle, BlockPos, BlockState, DamageSource, DifficultyInstance, EntityDimensions (+12 more)

### Community 39 - "NearestAttackableTargetGoal"
Cohesion: 0.20
Nodes (8): NearestAttackableTargetGoal, HungerNearestAttackableTargetGoal, LivingEntity, Override, LivingEntity, Mob, Override, PeacefulNearestAttackableTargetGoal

### Community 40 - "BiomeListBuilder"
Cohesion: 0.10
Nodes (9): EntityBear, Builder, CompoundTag, DamageSource, Entity, EntityDimensions, ItemStack, Override (+1 more)

### Community 41 - "Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)"
Cohesion: 0.15
Nodes (12): Cierre de la Tanda 1 (2026-11-25), Cómo retomar, Después de la Tanda 3, Lo hecho hasta ahora, Notas operativas, Pendiente fuera de la Tanda 1, Pendientes inmediatos (antes de seguir con grupos nuevos), Plan de ruta para retomar (pausa del desarrollo, 2026-11-26) (+4 more)

### Community 43 - "AbstractEntityBuilderContainable"
Cohesion: 0.16
Nodes (13): Animal, EntityAnimalWithTypes, AgeableMob, Builder, CompoundTag, DifficultyInstance, EntityType, Level (+5 more)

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

### Community 50 - "AttackPlayerGoal"
Cohesion: 0.13
Nodes (15): PanicGoal, SpawnGroupData, BearPanicGoal, GroupData, AgeableMob, BlockPos, BlockState, DifficultyInstance (+7 more)

### Community 51 - ".ReplacementConfig"
Cohesion: 0.31
Nodes (4): FunctionalInterface, OverridesConfiguration, ReplacementConfig, TriConsumer

### Community 52 - "ConfigType"
Cohesion: 0.24
Nodes (6): CommonConfigAPI, ConfigType, CLIENT, COMMON, SERVER, MinecraftServer

### Community 53 - "EntityTypeContainer.java"
Cohesion: 0.29
Nodes (8): BlockPos, EntityType, ImmutableList, LazyLoadedValue, MobSpawnType, RandomSource, ServerLevelAccessor, SuppressWarnings

### Community 54 - "HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26"
Cohesion: 0.25
Nodes (7): Estado, HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26, Hecho, Pendiente, Restricciones activas, Rutas clave, Siguiente paso

### Community 55 - "CustomConfigurationInit"
Cohesion: 0.12
Nodes (7): MeleeAttackGoal, AttackPlayerGoal, BearHurtByTargetGoal, BearMeleeAttackGoal, LivingEntity, Mob, Player

### Community 56 - ".registerPlacement"
Cohesion: 0.25
Nodes (3): SpawnPlacementType, SpawnPredicate, Types

### Community 57 - ".HeadType"
Cohesion: 0.17
Nodes (7): HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON, LivingEntity, Mob

### Community 58 - "IMDDataComponents"
Cohesion: 0.23
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGazelle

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
Cohesion: 0.33
Nodes (7): DefaultDispenseItemBehavior, SpawnEggItem, Component, EntityType, ItemStack, Override, ModSpawnEggItem

### Community 69 - ".onPickupSuccess"
Cohesion: 0.48
Nodes (3): DataComponentType, IMDDataComponents, DeferredHolder

### Community 70 - "SuperCallApplyRotations"
Cohesion: 0.20
Nodes (5): ContainableEntityTypeDefinition, EntityTypeContainerContainable, EntityDataAccessor, Item, LazyLoadedValue

### Community 72 - ".getAttributeBuilder"
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBrownBear

### Community 73 - "ModEntities.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBoar

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **7 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `IMDLib.java`, `IVariant`, `EntityBadger.java`, `EntityDeer.java`, `EntitySquirrel.java`, `EntityPheasant`, `IEntityTypeDefinition`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `EntityRegistrarHandler.java`, `EntityBearNeutral.java`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `ConfigBuilder`, `IContainerItem.java`, `EntityVariantList`, `Builder`, `BiomeTypes.java`, `BiomeListBuilder`, `AttackPlayerGoal`, `EntityTypeContainer.java`, `.registerPlacement`, `.HeadType`, `.ModSpawnEggItem`, `SuperCallApplyRotations`, `Strategy`?**
  _High betweenness centrality (0.283) - this node is a cross-community bridge._
- **Why does `IVariant` connect `EntityVariantList` to `Builder`, `TabSupplier`, `IVariant`, `HeadBlockEntity`, `EntityDeer.java`, `EntityTypeDefinition`, `IEntityTypeDefinition`, `AbstractEntityBuilder`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `HeadType.java`, `EntityTypeContainer.java`, `.HeadType`, `ItemBlockSkull.java`, `IContainerItem.java`?**
  _High betweenness centrality (0.128) - this node is a cross-community bridge._
- **Why does `IVariantTypes` connect `IVariant` to `Builder`, `Builder`, `EntityPheasant`, `AbstractEntityBuilderContainable`, `EntityBearNeutral`, `IContainerItem.java`?**
  _High betweenness centrality (0.076) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.052407614781634936 - nodes in this community are weakly interconnected._
- **Should `IMDLib.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0746606334841629 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.07597895967270601 - nodes in this community are weakly interconnected._