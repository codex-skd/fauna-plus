# Graph Report - 1.21.1  (2026-11-28)

## Corpus Check
- 132 files · ~64,336 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 2116 nodes · 4701 edges · 109 communities (103 shown, 6 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 136 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `2e772e4f`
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
- EntityGazelle
- ModelReindeer
- BiomeTypes.java
- EntityAIEatGrassCustom
- BiomeListBuilder
- FollowParentGoalButNotStupid
- IMDLibClient.java
- .mobInteract
- .getAmbientSound
- HurtByTargetGoal
- CustomConfigurationInit
- .onPickupSuccess
- RegistrarManager
- AgeableTypeData
- IMDDataComponents
- EntityAnimalWithSelectiveTypes
- EntityTameableWithSelectiveTypes
- EntityTameableBetterAnimalsPlus
- AIMeleeAttack
- Builder
- EntityAIFollowOwnerFlying
- ModEntities.java
- Goal
- ModelLammergeier
- FaunaPlus.java
- .init
- EntityTypeContainer.java
- EntityTameableFlying
- ModNetwork.java
- EntityLammergeier.java
- .getAmbientSound
- ClientConfigurationPacket
- AILanding
- LammerMoveHelper
- .playStepSound

## God Nodes (most connected - your core abstractions)
1. `EntityTypeContainer` - 112 edges
2. `EntityReindeer` - 77 edges
3. `IVariant` - 68 edges
4. `HeadType` - 59 edges
5. `EntityLammergeier` - 44 edges
6. `Builder` - 43 edges
7. `ModelBAP` - 40 edges
8. `AbstractEntityBuilder` - 40 edges
9. `EntityFeralWolf` - 39 edges
10. `EntityCoyote` - 38 edges

## Surprising Connections (you probably didn't know these)
- `ModelBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBadger` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBadger.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBoar` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBoar.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBrownBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBrownBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelCoyote` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelCoyote.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java

## Import Cycles
- None detected.

## Communities (109 total, 6 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.05
Nodes (36): MobRenderer, ModelLayerLocation, BaseRenderer, Context, ApplyRotations, BlockLightLevel, Builder, HandleRotation (+28 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.26
Nodes (5): Loading, IMDLib, MinecraftServer, Registry, ResourceKey

### Community 2 - "IVariant"
Cohesion: 0.14
Nodes (7): Deprecated, EntityVariantList, Deprecated, ImmutableList, IVariant, Entity, ResourceLocation

### Community 3 - "EntityBadger.java"
Cohesion: 0.09
Nodes (21): Enemy, HitResult, EntityAIBadgerDigDirtThrow, EntityBadger, Biome, DifficultyInstance, EntityType, ItemStack (+13 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.15
Nodes (10): BlockEntity, BlockEntityType, HeadBlockEntity, Block, BlockPos, BlockState, Direction, LazyLoadedValue (+2 more)

### Community 5 - "AnimalSkullBlock"
Cohesion: 0.06
Nodes (24): NonTameRandomTargetGoal, HungerNonTamedTargetGoal, LivingEntity, Override, EntityCoyote, AgeableMob, BlockPos, BlockState (+16 more)

### Community 6 - "EntityDeer.java"
Cohesion: 0.09
Nodes (19): EntityDeer, EntityDeerVariant, BlockPos, BlockState, DamageSource, DifficultyInstance, Entity, EntityType (+11 more)

### Community 7 - "EntityTypeDefinition"
Cohesion: 0.09
Nodes (9): EntityTypeDefinition, Biome, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 8 - "EntitySquirrel.java"
Cohesion: 0.05
Nodes (39): PanicGoal, EntityPheasant, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+31 more)

### Community 9 - "EntityPheasant"
Cohesion: 0.16
Nodes (12): EntityAnimalWithTypes, AgeableMob, Builder, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType (+4 more)

### Community 10 - "IEntityTypeDefinition"
Cohesion: 0.06
Nodes (9): IEntityTypeDefinition, Biome, EntityFactory, MobCategory, Nullable, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 11 - "AbstractEntityBuilder"
Cohesion: 0.17
Nodes (10): AbstractEntityBuilder, Biome, Builder, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType (+2 more)

### Community 12 - "IContainable"
Cohesion: 0.19
Nodes (8): IContainable, Builder, CompoundTag, InteractionHand, Item, ItemStack, Mob, Player

### Community 13 - "HeadType"
Cohesion: 0.10
Nodes (10): GenericSkullBlock, Context, ItemBlockHeadType, Override, HeadType, LivingEntity, Mob, Pair (+2 more)

### Community 14 - "EntityAIEatGrassCustom"
Cohesion: 0.07
Nodes (19): EntityAIEatGrassCustom, BlockPos, BlockState, Level, Mob, Override, EntityMoose, DamageSource (+11 more)

### Community 15 - "EntityBearNeutral"
Cohesion: 0.14
Nodes (6): EntityBearNeutral, CompoundTag, DamageSource, ItemStack, Override, SoundEvent

### Community 16 - "IEntityBuilder"
Cohesion: 0.10
Nodes (8): IEntityBuilder, Biome, Builder, MobCategory, ResourceKey, SpawnPlacementType, SpawnPredicate, Types

### Community 17 - "EntityRegistrarHandler.java"
Cohesion: 0.17
Nodes (7): EntityAttributeCreationEvent, RegisterSpawnPlacementsEvent, EntityRegistrarHandler, EntityType, Mob, MobCategory, SuppressWarnings

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.35
Nodes (5): Cube, ModelPart, PoseStack, Vec3, RenderUtil

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.07
Nodes (28): LightningBolt, MoveToBlockGoal, PathfinderMob, EntityAIEatBerries, BlockPos, LevelReader, Override, BoarAIEatCrops (+20 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.17
Nodes (5): SpawnerData, EntityTypeContainer, Biome, EntityDataAccessor, ResourceKey

### Community 21 - "ItemModFishBucket.java"
Cohesion: 0.19
Nodes (13): BucketItem, Fluid, ItemModFishBucket, BlockPos, Component, CreativeModeTab, ItemStack, Level (+5 more)

### Community 22 - "RenderUtil"
Cohesion: 0.16
Nodes (13): MultiBufferSource, Override, PoseStack, RenderLayerParent, RenderType, ResourceLocation, LayerEyes, MultiBufferSource (+5 more)

### Community 23 - "ItemModEntityContainer.java"
Cohesion: 0.19
Nodes (13): InteractionResultHolder, ITooltipFunction, FunctionalInterface, ItemModEntityContainer, Component, CreativeModeTab, InteractionHand, ItemStack (+5 more)

### Community 26 - "ModelBAP"
Cohesion: 0.23
Nodes (3): EntityModel, ModelPart, ModelBAP

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.23
Nodes (12): ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, InteractionResult, Nullable, Override (+4 more)

### Community 28 - "ConfigBuilder"
Cohesion: 0.17
Nodes (3): EntityConfiguration, ConfigBuilder, MinecraftServer

### Community 29 - "IContainerItem.java"
Cohesion: 0.23
Nodes (9): IContainerItem, BlockPos, Component, EntityType, ItemStack, Level, Mob, ServerLevel (+1 more)

### Community 30 - "ModelBear"
Cohesion: 0.20
Nodes (8): ModelPart, Override, PoseStack, VertexConsumer, ModelBear, LayerDefinition, ModelPart, ModelBlackBear

### Community 31 - "EntityVariantList"
Cohesion: 0.07
Nodes (27): EntityFeralWolf, Biome, BlockPos, BlockState, Builder, CompoundTag, DamageSource, DifficultyInstance (+19 more)

### Community 32 - "Builder"
Cohesion: 0.10
Nodes (14): Builder, HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON, BlockPos, BlockState (+6 more)

### Community 33 - "TabSupplier"
Cohesion: 0.22
Nodes (9): BuildCreativeModeTabContentsEvent, Item, Block, CreativeModeTab, CreativeTabRegistry, CreativeModeTab, IEventBus, Item (+1 more)

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.19
Nodes (9): ModConfigSpec, ConfigType, CLIENT, COMMON, SERVER, ConfigBuilderForge, Builder, MinecraftServer (+1 more)

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.20
Nodes (7): RegisterLayerDefinitions, FaunaPlusClient, IEventBus, RegisterRenderers, EntityRendererProvider, EntityType, RenderFactory

### Community 36 - "IHaveHunger"
Cohesion: 0.14
Nodes (15): GroundPathNavigation, EntityTameableFlyingWithTypes, BlockPos, BlockState, Builder, CompoundTag, DamageSource, Entity (+7 more)

### Community 37 - "ModelReplacementHandler"
Cohesion: 0.14
Nodes (11): EntityRendererProvider, EntityType, FunctionalInterface, Logger, Pair, SuppressWarnings, ModelReplacementHandler, OverridesConfiguration (+3 more)

### Community 38 - "BiomeTypes.java"
Cohesion: 0.10
Nodes (19): PossibleJump, EntityGazelle, BlockPos, BlockState, DamageSource, DifficultyInstance, EntityDimensions, EntityType (+11 more)

### Community 39 - "NearestAttackableTargetGoal"
Cohesion: 0.20
Nodes (8): NearestAttackableTargetGoal, HungerNearestAttackableTargetGoal, LivingEntity, Override, LivingEntity, Mob, Override, PeacefulNearestAttackableTargetGoal

### Community 40 - "BiomeListBuilder"
Cohesion: 0.05
Nodes (31): MeleeAttackGoal, Pose, SpawnGroupData, AttackPlayerGoal, BearHurtByTargetGoal, BearMeleeAttackGoal, BearPanicGoal, EntityBear (+23 more)

### Community 41 - "Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)"
Cohesion: 0.15
Nodes (12): Cierre de la Tanda 1 (2026-11-25), Cómo retomar, Después de la Tanda 3, Lo hecho hasta ahora, Notas operativas, Pendiente fuera de la Tanda 1, Pendientes inmediatos (antes de seguir con grupos nuevos), Plan de ruta para retomar (pausa del desarrollo, 2026-11-26) (+4 more)

### Community 43 - "AbstractEntityBuilderContainable"
Cohesion: 0.10
Nodes (17): PlayerRideableJumping, SoundType, AgeableMob, BlockPos, BlockState, DifficultyInstance, Entity, EntityDataAccessor (+9 more)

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
Cohesion: 0.12
Nodes (7): Animal, EntityReindeer, Builder, Component, DamageSource, LivingEntity, Override

### Community 50 - "AttackPlayerGoal"
Cohesion: 0.23
Nodes (5): AbstractEntityBuilderBAPTameable, Builder, EntityFactory, Override, TameableEntityTypeDefinition

### Community 51 - ".ReplacementConfig"
Cohesion: 0.13
Nodes (6): AIRandomFly, EntityLammergeier, Builder, MoveControl, Override, SoundEvent

### Community 52 - "ConfigType"
Cohesion: 0.18
Nodes (12): EntityTameableWithTypes, AgeableMob, Builder, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType (+4 more)

### Community 53 - "EntityTypeContainer.java"
Cohesion: 0.28
Nodes (7): DeferredRegister, IEventBus, Registry, ResourceKey, ResourceLocation, SuppressWarnings, Registrar

### Community 54 - "HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26"
Cohesion: 0.25
Nodes (7): Estado, HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26, Hecho, Pendiente, Restricciones activas, Rutas clave, Siguiente paso

### Community 55 - "CustomConfigurationInit"
Cohesion: 0.20
Nodes (3): AttackPlayerGoal, BearMeleeAttackGoal, Player

### Community 56 - ".registerPlacement"
Cohesion: 0.23
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCoyote

### Community 57 - ".HeadType"
Cohesion: 0.20
Nodes (10): BlockEntityRenderer, HeadModel, Direction, Entity, EntityModel, MultiBufferSource, Override, PoseStack (+2 more)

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
Cohesion: 0.38
Nodes (7): DefaultDispenseItemBehavior, SpawnEggItem, Component, EntityType, ItemStack, Override, ModSpawnEggItem

### Community 69 - ".onPickupSuccess"
Cohesion: 0.14
Nodes (15): HurtByTargetGoal, BearHurtByTargetGoal, BlackBearVariant, AgeableMob, DifficultyInstance, Entity, EntityType, Level (+7 more)

### Community 70 - "SuperCallApplyRotations"
Cohesion: 0.14
Nodes (9): AbstractEntityBuilderContainable, Builder, ContainableEntityTypeDefinition, EntityTypeContainerContainable, EntityDataAccessor, EntityFactory, Item, LazyLoadedValue (+1 more)

### Community 71 - "Strategy"
Cohesion: 0.15
Nodes (18): Block, BlockGetter, CollisionContext, DirectionProperty, FluidState, Mirror, RenderShape, Rotation (+10 more)

### Community 72 - ".getAttributeBuilder"
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBrownBear

### Community 73 - "ModEntities.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBoar

### Community 74 - "EntityGazelle"
Cohesion: 0.37
Nodes (8): ISelectiveVariantTypes, Biome, LevelAccessor, MobSpawnType, Nullable, Override, ResourceKey, SpawnGroupData

### Community 75 - "ModelReindeer"
Cohesion: 0.18
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelReindeer

### Community 76 - "BiomeTypes.java"
Cohesion: 0.33
Nodes (7): BiomeTypes, Biome, LazyLoadedValue, Registry, ResourceKey, TagKey, Type

### Community 77 - "EntityAIEatGrassCustom"
Cohesion: 0.27
Nodes (7): BiomeModifier, Holder, MapCodec, Phase, IMDBiomeModifier, Biome, Override

### Community 78 - "BiomeListBuilder"
Cohesion: 0.21
Nodes (5): SafeVarargs, BiomeListBuilder, Biome, ResourceKey, SuppressWarnings

### Community 79 - "FollowParentGoalButNotStupid"
Cohesion: 0.21
Nodes (8): IVariantTypes, CompoundTag, LevelAccessor, MobSpawnType, Nullable, ResourceLocation, SpawnGroupData, TypeData

### Community 80 - "IMDLibClient.java"
Cohesion: 0.32
Nodes (4): EventBusSubscriber, IMDLibClient, RegisterRenderers, SubscribeEvent

### Community 81 - ".mobInteract"
Cohesion: 0.32
Nodes (4): InteractionHand, InteractionResult, ItemStack, Player

### Community 82 - ".getAmbientSound"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelFeralWolf

### Community 83 - "HurtByTargetGoal"
Cohesion: 0.26
Nodes (4): IContainerEntity, EntityType, SuppressWarnings, Builder

### Community 84 - "CustomConfigurationInit"
Cohesion: 0.47
Nodes (3): CustomConfigurationInit, CustomConfigurationLoad, FunctionalInterface

### Community 85 - ".onPickupSuccess"
Cohesion: 0.43
Nodes (5): IBucketable, InteractionHand, ItemStack, Override, Player

### Community 86 - "RegistrarManager"
Cohesion: 0.31
Nodes (5): IEventBus, Registry, ResourceKey, SuppressWarnings, RegistrarManager

### Community 87 - "AgeableTypeData"
Cohesion: 0.36
Nodes (3): AgeableMobGroupData, AgeableTypeData, Override

### Community 88 - "IMDDataComponents"
Cohesion: 0.48
Nodes (3): DataComponentType, IMDDataComponents, DeferredHolder

### Community 89 - "EntityAnimalWithSelectiveTypes"
Cohesion: 0.60
Nodes (3): EntityAnimalWithSelectiveTypes, EntityType, Level

### Community 90 - "EntityTameableWithSelectiveTypes"
Cohesion: 0.60
Nodes (3): EntityTameableWithSelectiveTypes, EntityType, Level

### Community 91 - "EntityTameableBetterAnimalsPlus"
Cohesion: 0.22
Nodes (7): EntityTameableBetterAnimalsPlus, EntityType, Item, Level, LivingEntity, Override, TamableAnimal

### Community 92 - "AIMeleeAttack"
Cohesion: 0.19
Nodes (4): AIMeleeAttack, Entity, LivingEntity, MoveFunction

### Community 93 - "Builder"
Cohesion: 0.21
Nodes (5): EntityFactory, Builder, EntityFactory, Override, Builder

### Community 94 - "EntityAIFollowOwnerFlying"
Cohesion: 0.26
Nodes (5): EntityAIFollowOwnerFlying, FlyingPathNavigation, Level, LivingEntity, Override

### Community 95 - "ModEntities.java"
Cohesion: 0.23
Nodes (7): EntityTypeContainerBAPTameable, EntityType, Mob, ModEntities, EntityRegistrarHandlerBAP, Builder, EntityFactory

### Community 96 - "Goal"
Cohesion: 0.30
Nodes (5): Goal, FollowParentGoalButNotStupid, Animal, Mob, Override

### Community 97 - "ModelLammergeier"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelLammergeier

### Community 98 - "FaunaPlus.java"
Cohesion: 0.31
Nodes (8): Mod, ModContainer, FaunaPlus, CreativeModeTab, DeferredHolder, DeferredRegister, IEventBus, Logger

### Community 99 - ".init"
Cohesion: 0.24
Nodes (3): IEventBus, CommonConfigAPI, MinecraftServer

### Community 100 - "EntityTypeContainer.java"
Cohesion: 0.25
Nodes (8): BlockPos, EntityType, ImmutableList, LazyLoadedValue, MobSpawnType, RandomSource, ServerLevelAccessor, SuppressWarnings

### Community 101 - "EntityTameableFlying"
Cohesion: 0.31
Nodes (6): FlyingAnimal, EntityTameableFlying, EntityType, Level, Override, Vec3

### Community 102 - "ModNetwork.java"
Cohesion: 0.24
Nodes (4): PlayerLoggedInEvent, RegisterPayloadHandlersEvent, IEventBus, ModNetwork

### Community 103 - "EntityLammergeier.java"
Cohesion: 0.24
Nodes (7): DamageSource, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack, Player

### Community 105 - "ClientConfigurationPacket"
Cohesion: 0.36
Nodes (5): CustomPacketPayload, FriendlyByteBuf, ClientConfigurationPacket, Override, StreamCodec

### Community 106 - "AILanding"
Cohesion: 0.42
Nodes (3): AILanding, BlockPos, Level

### Community 107 - "LammerMoveHelper"
Cohesion: 0.39
Nodes (4): MoveControl, Override, Vec3, LammerMoveHelper

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **6 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `IVariant`, `EntityBadger.java`, `EntityDeer.java`, `EntitySquirrel.java`, `IEntityTypeDefinition`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `EntityRegistrarHandler.java`, `EntityBearNeutral.java`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `ConfigBuilder`, `IContainerItem.java`, `Builder`, `BiomeTypes.java`, `BiomeListBuilder`, `AbstractEntityBuilderContainable`, `HeadType.java`, `.ModSpawnEggItem`, `.onPickupSuccess`, `SuperCallApplyRotations`, `EntityAIEatGrassCustom`, `HurtByTargetGoal`, `EntityTameableBetterAnimalsPlus`, `Builder`, `ModEntities.java`, `FaunaPlus.java`, `EntityTypeContainer.java`, `ModNetwork.java`, `ClientConfigurationPacket`?**
  _High betweenness centrality (0.262) - this node is a cross-community bridge._
- **Why does `IVariantTypes` connect `FollowParentGoalButNotStupid` to `Builder`, `Builder`, `.onPickupSuccess`, `EntityLammergeier.java`, `EntitySquirrel.java`, `EntityPheasant`, `EntityGazelle`, `AbstractEntityBuilderContainable`, `HeadType.java`, `.ReplacementConfig`, `ConfigType`, `HurtByTargetGoal`, `IContainerItem.java`?**
  _High betweenness centrality (0.123) - this node is a cross-community bridge._
- **Why does `EntityLammergeier` connect `.ReplacementConfig` to `IHaveHunger`, `EntityLammergeier.java`, `AILanding`, `LammerMoveHelper`, `FollowParentGoalButNotStupid`, `EntityTameableBetterAnimalsPlus`, `AIMeleeAttack`, `EntityAIFollowOwnerFlying`, `ModEntities.java`?**
  _High betweenness centrality (0.115) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.05175438596491228 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.1422924901185771 - nodes in this community are weakly interconnected._
- **Should `EntityBadger.java` be split into smaller, more focused modules?**
  _Cohesion score 0.09487179487179487 - nodes in this community are weakly interconnected._