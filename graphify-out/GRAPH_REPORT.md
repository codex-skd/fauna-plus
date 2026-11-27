# Graph Report - 1.21.1  (2026-11-27)

## Corpus Check
- 97 files · ~34,627 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 1431 nodes · 3131 edges · 74 communities (67 shown, 7 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 109 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ed514c11`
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
- .getAttributeBuilder
- ModEntities.java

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
- `ModelBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBadger` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBadger.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelDeer` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelDeer.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelMoose` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelMoose.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelPheasant` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelPheasant.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java

## Import Cycles
- None detected.

## Communities (74 total, 7 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.05
Nodes (36): MobRenderer, ModelLayerLocation, BaseRenderer, Context, ApplyRotations, BlockLightLevel, Builder, HandleRotation (+28 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.05
Nodes (39): BiomeModifier, DefaultDispenseItemBehavior, Holder, MapCodec, Mod, ModContainer, Phase, SpawnEggItem (+31 more)

### Community 2 - "IVariant"
Cohesion: 0.06
Nodes (28): AgeableMobGroupData, Deprecated, IContainerEntity, EntityType, SuppressWarnings, ISelectiveVariantTypes, Biome, LevelAccessor (+20 more)

### Community 3 - "EntityBadger.java"
Cohesion: 0.15
Nodes (13): Enemy, EntityAIBadgerDigDirtThrow, EntityBadger, Biome, DifficultyInstance, EntityType, ItemStack, Level (+5 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.07
Nodes (25): BlockEntity, BlockEntityRenderer, BlockEntityType, EventBusSubscriber, RegisterSpawnPlacementsEvent, HeadBlockEntity, Block, BlockPos (+17 more)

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
Cohesion: 0.09
Nodes (23): PathNavigation, EntitySquirrel, AgeableMob, Biome, BlockPos, Builder, DamageSource, DifficultyInstance (+15 more)

### Community 9 - "EntityPheasant"
Cohesion: 0.07
Nodes (28): Animal, EntityPheasant, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+20 more)

### Community 10 - "IEntityTypeDefinition"
Cohesion: 0.07
Nodes (7): IEntityTypeDefinition, Biome, Builder, EntityFactory, MobCategory, Nullable, ResourceKey

### Community 11 - "AbstractEntityBuilder"
Cohesion: 0.16
Nodes (10): AbstractEntityBuilder, Biome, Builder, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType (+2 more)

### Community 12 - "IContainable"
Cohesion: 0.14
Nodes (13): IBucketable, InteractionHand, ItemStack, Override, Player, IContainable, Builder, CompoundTag (+5 more)

### Community 13 - "HeadType"
Cohesion: 0.15
Nodes (8): EntityBlock, GenericSkullBlock, ItemBlockHeadType, Override, HeadType, Pair, ResourceLocation, RegistrySupplier

### Community 14 - "EntityAIEatGrassCustom"
Cohesion: 0.16
Nodes (9): MeleeAttackGoal, EntityMoose, DamageSource, Entity, EntityType, ItemStack, Level, Override (+1 more)

### Community 15 - "EntityBearNeutral"
Cohesion: 0.13
Nodes (8): EntityBearNeutral, AgeableMob, CompoundTag, DamageSource, ItemStack, Override, ServerLevel, SoundEvent

### Community 16 - "IEntityBuilder"
Cohesion: 0.10
Nodes (8): IEntityBuilder, Biome, Builder, MobCategory, ResourceKey, SpawnPlacementType, SpawnPredicate, Types

### Community 17 - "EntityRegistrarHandler.java"
Cohesion: 0.16
Nodes (10): EntityAttributeCreationEvent, EntityRegistrarHandler, EntityFactory, EntityType, Mob, MobCategory, SuppressWarnings, Builder (+2 more)

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.35
Nodes (5): Cube, ModelPart, PoseStack, RenderUtil, Vec3

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.13
Nodes (15): HurtByTargetGoal, BearHurtByTargetGoal, BlackBearVariant, BlockPos, BlockState, DifficultyInstance, Entity, EntityType (+7 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.16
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
Cohesion: 0.17
Nodes (8): AbstractEntityBuilderContainable, Builder, EntityTypeContainerContainable, EntityDataAccessor, EntityFactory, Item, LazyLoadedValue, Override

### Community 26 - "ModelBAP"
Cohesion: 0.25
Nodes (3): EntityModel, ModelPart, ModelBAP

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.21
Nodes (12): InteractionResult, ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, Nullable, Override (+4 more)

### Community 29 - "IContainerItem.java"
Cohesion: 0.21
Nodes (9): IContainerItem, BlockPos, Component, EntityType, ItemStack, Level, Mob, ServerLevel (+1 more)

### Community 30 - "ModelBear"
Cohesion: 0.20
Nodes (8): ModelPart, Override, PoseStack, VertexConsumer, ModelBear, LayerDefinition, ModelPart, ModelBlackBear

### Community 32 - "Builder"
Cohesion: 0.22
Nodes (5): Builder, CreativeModeTab, Entity, EntityModel, ModelPart

### Community 33 - "TabSupplier"
Cohesion: 0.24
Nodes (9): BuildCreativeModeTabContentsEvent, Item, Block, CreativeModeTab, CreativeTabRegistry, CreativeModeTab, IEventBus, Item (+1 more)

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.21
Nodes (6): Loading, ModConfigSpec, ConfigBuilderForge, Builder, MinecraftServer, Override

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.20
Nodes (7): RegisterLayerDefinitions, FaunaPlusClient, IEventBus, RegisterRenderers, EntityRendererProvider, EntityType, RenderFactory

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
Cohesion: 0.24
Nodes (7): Goal, EntityAIEatGrassCustom, BlockPos, BlockState, Level, Mob, Override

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
Cohesion: 0.22
Nodes (5): Block, BlockPos, BlockState, Mob, ResourceLocation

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
Cohesion: 0.25
Nodes (8): BlockPos, EntityType, ImmutableList, LazyLoadedValue, MobSpawnType, RandomSource, ServerLevelAccessor, SuppressWarnings

### Community 54 - "HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26"
Cohesion: 0.25
Nodes (7): Estado, HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26, Hecho, Pendiente, Restricciones activas, Rutas clave, Siguiente paso

### Community 55 - "CustomConfigurationInit"
Cohesion: 0.38
Nodes (3): CustomConfigurationInit, CustomConfigurationLoad, FunctionalInterface

### Community 56 - ".registerPlacement"
Cohesion: 0.25
Nodes (3): SpawnPlacementType, SpawnPredicate, Types

### Community 57 - ".HeadType"
Cohesion: 0.25
Nodes (6): HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON, LivingEntity

### Community 58 - "IMDDataComponents"
Cohesion: 0.23
Nodes (5): EntityAnimalEatsGrassWithTypes, Animal, EntityType, Level, Override

### Community 59 - "Analisis - Better Animals Plus -> Fauna Plus (NeoForge 1.21.1)"
Cohesion: 0.33
Nodes (5): Analisis - Better Animals Plus -> Fauna Plus (NeoForge 1.21.1), Cambios 1.19 -> 1.21.1 (resumen), Plan propuesto, Riesgos, Tamano

### Community 60 - "THIRD_PARTY_NOTICES.md"
Cohesion: 0.33
Nodes (4): IMDLib - MIT License, Third-Party Notices, Credits and license, Fauna Plus

### Community 61 - "GenericSkullBlock.java"
Cohesion: 0.47
Nodes (4): BlockEntity, BlockPos, BlockState, Override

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
Cohesion: 0.26
Nodes (8): HitResult, EntityBadgerDirt, Builder, EntityType, Level, LivingEntity, Override, ThrowableProjectile

### Community 69 - ".onPickupSuccess"
Cohesion: 0.48
Nodes (3): DataComponentType, IMDDataComponents, DeferredHolder

### Community 72 - ".getAttributeBuilder"
Cohesion: 0.60
Nodes (3): EntityAnimalWithSelectiveTypes, EntityType, Level

### Community 73 - "ModEntities.java"
Cohesion: 0.60
Nodes (3): EntityType, Mob, ModEntities

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **7 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `IMDLib.java`, `IVariant`, `EntityBadger.java`, `EntityDeer.java`, `EntitySquirrel.java`, `EntityPheasant`, `IEntityTypeDefinition`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `EntityRegistrarHandler.java`, `EntityBearNeutral.java`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `EntityTypeContainerContainable`, `ConfigBuilder`, `IContainerItem.java`, `EntityVariantList`, `HeadType.java`, `EntityTypeContainer.java`, `.registerPlacement`, `.HeadType`, `Strategy`, `ModEntities.java`?**
  _High betweenness centrality (0.252) - this node is a cross-community bridge._
- **Why does `IVariantTypes` connect `IVariant` to `Builder`, `EntitySquirrel.java`, `EntityPheasant`, `HeadType.java`, `EntityBearNeutral.java`, `IContainerItem.java`?**
  _High betweenness centrality (0.134) - this node is a cross-community bridge._
- **Why does `IVariant` connect `IVariant` to `Builder`, `TabSupplier`, `HeadBlockEntity`, `EntityDeer.java`, `EntityTypeDefinition`, `IEntityTypeDefinition`, `AbstractEntityBuilder`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `HeadType.java`, `EntityBearNeutral.java`, `EntityTypeContainer.java`, `.HeadType`, `ItemBlockSkull.java`, `IContainerItem.java`, `EntityVariantList`?**
  _High betweenness centrality (0.129) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.05133161512027491 - nodes in this community are weakly interconnected._
- **Should `IMDLib.java` be split into smaller, more focused modules?**
  _Cohesion score 0.051929824561403506 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.05981981981981982 - nodes in this community are weakly interconnected._