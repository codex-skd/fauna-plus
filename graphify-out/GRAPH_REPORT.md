# Graph Report - 1.21.1  (2026-11-28)

## Corpus Check
- 140 files · ~69,775 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 2261 nodes · 5032 edges · 111 communities (102 shown, 9 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 139 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ec5cd5d3`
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
- .createNavigation
- .playStepSound

## God Nodes (most connected - your core abstractions)
1. `EntityTypeContainer` - 116 edges
2. `EntityReindeer` - 77 edges
3. `IVariant` - 69 edges
4. `HeadType` - 59 edges
5. `ModelBAP` - 44 edges
6. `EntityLammergeier` - 44 edges
7. `Builder` - 43 edges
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

## Communities (111 total, 9 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.05
Nodes (36): MobRenderer, ModelLayerLocation, BaseRenderer, Context, ApplyRotations, BlockLightLevel, Builder, HandleRotation (+28 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.07
Nodes (28): ItemEntity, DislikeTargetGoal, EntityGoose, FindItemsGoal, BlockPos, CompoundTag, DamageSource, DifficultyInstance (+20 more)

### Community 2 - "IVariant"
Cohesion: 0.13
Nodes (6): Deprecated, Deprecated, IVariant, Entity, ResourceLocation, Mob

### Community 3 - "EntityBadger.java"
Cohesion: 0.06
Nodes (39): Block, BlockGetter, CollisionContext, DirectionProperty, Enemy, FluidState, HitResult, Mirror (+31 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.15
Nodes (10): BlockEntity, BlockEntityType, HeadBlockEntity, Block, BlockPos, BlockState, Direction, LazyLoadedValue (+2 more)

### Community 5 - "AnimalSkullBlock"
Cohesion: 0.15
Nodes (6): EntityCoyote, Builder, CompoundTag, DamageSource, Override, SoundEvent

### Community 6 - "EntityDeer.java"
Cohesion: 0.27
Nodes (4): EntityVariant, Entity, Override, ResourceLocation

### Community 7 - "EntityTypeDefinition"
Cohesion: 0.06
Nodes (22): AbstractEntityBuilder, Biome, Builder, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType (+14 more)

### Community 8 - "EntitySquirrel.java"
Cohesion: 0.06
Nodes (35): PanicGoal, EntityDeer, EntityDeerVariant, BlockPos, BlockState, DamageSource, DifficultyInstance, Entity (+27 more)

### Community 9 - "EntityPheasant"
Cohesion: 0.16
Nodes (12): EntityAnimalWithTypes, AgeableMob, Builder, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType (+4 more)

### Community 10 - "IEntityTypeDefinition"
Cohesion: 0.06
Nodes (9): IEntityTypeDefinition, Biome, EntityFactory, MobCategory, Nullable, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 11 - "AbstractEntityBuilder"
Cohesion: 0.08
Nodes (23): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelTurkey, EntityTurkey, BlockPos (+15 more)

### Community 12 - "IContainable"
Cohesion: 0.21
Nodes (8): IContainable, Builder, CompoundTag, InteractionHand, Item, ItemStack, Mob, Player

### Community 13 - "HeadType"
Cohesion: 0.14
Nodes (8): GenericSkullBlock, ItemBlockHeadType, Override, HeadType, LivingEntity, Pair, ResourceLocation, RegistrySupplier

### Community 14 - "EntityAIEatGrassCustom"
Cohesion: 0.13
Nodes (11): EntityAIEatGrassCustom, BlockPos, BlockState, Level, Mob, Override, EntityAnimalEatsGrassWithTypes, Animal (+3 more)

### Community 15 - "EntityBearNeutral"
Cohesion: 0.05
Nodes (33): NearestAttackableTargetGoal, HungerNearestAttackableTargetGoal, LivingEntity, Override, LivingEntity, Mob, Override, PeacefulNearestAttackableTargetGoal (+25 more)

### Community 16 - "IEntityBuilder"
Cohesion: 0.06
Nodes (20): SafeVarargs, BiomeTypes, Biome, LazyLoadedValue, Registry, ResourceKey, TagKey, Type (+12 more)

### Community 17 - "EntityRegistrarHandler.java"
Cohesion: 0.20
Nodes (8): EntityAttributeCreationEvent, RegisterSpawnPlacementsEvent, EntityRegistrarHandler, EntityFactory, EntityType, Mob, MobCategory, SuppressWarnings

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.12
Nodes (17): Cube, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGoose, GooseItemLayerRenderer (+9 more)

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.07
Nodes (28): LightningBolt, MoveToBlockGoal, PathfinderMob, EntityAIEatBerries, BlockPos, LevelReader, Override, BoarAIEatCrops (+20 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.13
Nodes (5): SpawnerData, EntityConfiguration, EntityTypeContainer, Biome, ResourceKey

### Community 21 - "ItemModFishBucket.java"
Cohesion: 0.18
Nodes (15): BucketItem, Fluid, ITooltipFunction, FunctionalInterface, ItemModFishBucket, BlockPos, Component, CreativeModeTab (+7 more)

### Community 22 - "RenderUtil"
Cohesion: 0.16
Nodes (13): MultiBufferSource, Override, PoseStack, RenderLayerParent, RenderType, ResourceLocation, LayerEyes, MultiBufferSource (+5 more)

### Community 23 - "ItemModEntityContainer.java"
Cohesion: 0.21
Nodes (11): InteractionResultHolder, ItemModEntityContainer, Component, CreativeModeTab, InteractionHand, ItemStack, Level, Override (+3 more)

### Community 26 - "ModelBAP"
Cohesion: 0.24
Nodes (3): EntityModel, ModelPart, ModelBAP

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.21
Nodes (12): ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, InteractionResult, Nullable, Override (+4 more)

### Community 29 - "IContainerItem.java"
Cohesion: 0.21
Nodes (9): IContainerItem, BlockPos, Component, EntityType, ItemStack, Level, Mob, ServerLevel (+1 more)

### Community 30 - "ModelBear"
Cohesion: 0.20
Nodes (8): ModelPart, Override, PoseStack, VertexConsumer, ModelBear, LayerDefinition, ModelPart, ModelBlackBear

### Community 31 - "EntityVariantList"
Cohesion: 0.07
Nodes (27): EntityFeralWolf, Biome, BlockPos, BlockState, Builder, CompoundTag, DamageSource, DifficultyInstance (+19 more)

### Community 32 - "Builder"
Cohesion: 0.13
Nodes (13): Builder, HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON, BlockPos, BlockState (+5 more)

### Community 33 - "TabSupplier"
Cohesion: 0.24
Nodes (9): BuildCreativeModeTabContentsEvent, Item, Block, CreativeModeTab, CreativeTabRegistry, CreativeModeTab, IEventBus, Item (+1 more)

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.21
Nodes (6): Loading, ModConfigSpec, ConfigBuilderForge, Builder, MinecraftServer, Override

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.20
Nodes (7): RegisterLayerDefinitions, FaunaPlusClient, IEventBus, RegisterRenderers, EntityRendererProvider, EntityType, RenderFactory

### Community 36 - "IHaveHunger"
Cohesion: 0.08
Nodes (27): EntityTameableFlyingWithTypes, BlockPos, BlockState, Builder, CompoundTag, DamageSource, Entity, EntityDataAccessor (+19 more)

### Community 37 - "ModelReplacementHandler"
Cohesion: 0.22
Nodes (7): EntityRendererProvider, EntityType, Logger, Pair, SuppressWarnings, ModelReplacementHandler, ReplaceDefinition

### Community 38 - "BiomeTypes.java"
Cohesion: 0.10
Nodes (19): PossibleJump, EntityGazelle, BlockPos, BlockState, DamageSource, DifficultyInstance, EntityDimensions, EntityType (+11 more)

### Community 39 - "NearestAttackableTargetGoal"
Cohesion: 0.11
Nodes (19): EntitySquirrel, AgeableMob, Biome, BlockPos, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+11 more)

### Community 40 - "BiomeListBuilder"
Cohesion: 0.10
Nodes (11): EntityBear, AgeableMob, Builder, CompoundTag, DamageSource, Entity, EntityDataAccessor, ItemStack (+3 more)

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
Cohesion: 0.17
Nodes (8): EntityMoose, DamageSource, Entity, EntityType, ItemStack, Level, Override, SuppressWarnings

### Community 53 - "EntityTypeContainer.java"
Cohesion: 0.07
Nodes (24): BiomeModifier, Holder, MapCodec, Phase, IMDBiomeModifier, Biome, IEventBus, Override (+16 more)

### Community 54 - "HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26"
Cohesion: 0.25
Nodes (7): Estado, HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26, Hecho, Pendiente, Restricciones activas, Rutas clave, Siguiente paso

### Community 55 - "CustomConfigurationInit"
Cohesion: 0.16
Nodes (10): AgeableMob, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack, Level, LivingEntity (+2 more)

### Community 56 - ".registerPlacement"
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCoyote

### Community 57 - ".HeadType"
Cohesion: 0.17
Nodes (11): BlockEntityRenderer, HeadModel, Context, Direction, Entity, EntityModel, MultiBufferSource, Override (+3 more)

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
Cohesion: 0.18
Nodes (6): HurtByTargetGoal, MeleeAttackGoal, BearHurtByTargetGoal, BearMeleeAttackGoal, LivingEntity, Mob

### Community 70 - "SuperCallApplyRotations"
Cohesion: 0.14
Nodes (9): AbstractEntityBuilderContainable, Builder, ContainableEntityTypeDefinition, EntityTypeContainerContainable, EntityDataAccessor, EntityFactory, Item, LazyLoadedValue (+1 more)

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
Cohesion: 0.22
Nodes (9): SpawnGroupData, GroupData, BlockPos, BlockState, DifficultyInstance, EntityDimensions, MobSpawnType, Pose (+1 more)

### Community 77 - "EntityAIEatGrassCustom"
Cohesion: 0.29
Nodes (7): GroundPathNavigation, PathFinder, PathType, Level, Mob, Override, WaterfowlNavigator

### Community 78 - "BiomeListBuilder"
Cohesion: 0.20
Nodes (3): AttackPlayerGoal, BearPanicGoal, Player

### Community 79 - "FollowParentGoalButNotStupid"
Cohesion: 0.20
Nodes (8): IVariantTypes, CompoundTag, LevelAccessor, MobSpawnType, Nullable, ResourceLocation, SpawnGroupData, TypeData

### Community 80 - "IMDLibClient.java"
Cohesion: 0.32
Nodes (4): EventBusSubscriber, IMDLibClient, RegisterRenderers, SubscribeEvent

### Community 81 - ".mobInteract"
Cohesion: 0.33
Nodes (4): InteractionHand, InteractionResult, ItemStack, Player

### Community 82 - ".getAmbientSound"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelFeralWolf

### Community 83 - "HurtByTargetGoal"
Cohesion: 0.26
Nodes (4): IContainerEntity, EntityType, SuppressWarnings, Builder

### Community 84 - "CustomConfigurationInit"
Cohesion: 0.31
Nodes (4): FunctionalInterface, OverridesConfiguration, ReplacementConfig, TriConsumer

### Community 85 - ".onPickupSuccess"
Cohesion: 0.43
Nodes (5): IBucketable, InteractionHand, ItemStack, Override, Player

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
Cohesion: 0.24
Nodes (4): Builder, EntityFactory, Override, Builder

### Community 94 - "EntityAIFollowOwnerFlying"
Cohesion: 0.24
Nodes (6): Goal, EntityAIFollowOwnerFlying, FlyingPathNavigation, Level, LivingEntity, Override

### Community 95 - "ModEntities.java"
Cohesion: 0.23
Nodes (7): EntityTypeContainerBAPTameable, EntityType, Mob, ModEntities, EntityRegistrarHandlerBAP, Builder, EntityFactory

### Community 96 - "Goal"
Cohesion: 0.33
Nodes (4): FollowParentGoalButNotStupid, Animal, Mob, Override

### Community 97 - "ModelLammergeier"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelLammergeier

### Community 98 - "FaunaPlus.java"
Cohesion: 0.31
Nodes (8): Mod, ModContainer, FaunaPlus, CreativeModeTab, DeferredHolder, DeferredRegister, IEventBus, Logger

### Community 99 - ".init"
Cohesion: 0.24
Nodes (6): CommonConfigAPI, ConfigType, CLIENT, COMMON, SERVER, MinecraftServer

### Community 100 - "EntityTypeContainer.java"
Cohesion: 0.19
Nodes (9): BlockPos, EntityDataAccessor, EntityType, ImmutableList, LazyLoadedValue, MobSpawnType, RandomSource, ServerLevelAccessor (+1 more)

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

### Community 108 - ".playStepSound"
Cohesion: 0.38
Nodes (4): NonTameRandomTargetGoal, HungerNonTamedTargetGoal, LivingEntity, Override

### Community 109 - ".createNavigation"
Cohesion: 0.40
Nodes (3): EntityType, Level, PathNavigation

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **9 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `IMDLib.java`, `IVariant`, `EntityBadger.java`, `EntitySquirrel.java`, `IEntityTypeDefinition`, `AbstractEntityBuilder`, `HeadType`, `EntityBearNeutral`, `IEntityBuilder`, `EntityRegistrarHandler.java`, `EntityBearNeutral.java`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `ConfigBuilder`, `IContainerItem.java`, `Builder`, `BiomeTypes.java`, `NearestAttackableTargetGoal`, `BiomeListBuilder`, `AbstractEntityBuilderContainable`, `HeadType.java`, `ConfigType`, `EntityTypeContainer.java`, `.ModSpawnEggItem`, `SuperCallApplyRotations`, `BiomeTypes.java`, `HurtByTargetGoal`, `RegistrarManager`, `EntityTameableBetterAnimalsPlus`, `Builder`, `ModEntities.java`, `FaunaPlus.java`, `EntityTypeContainer.java`, `ModNetwork.java`, `ClientConfigurationPacket`?**
  _High betweenness centrality (0.224) - this node is a cross-community bridge._
- **Why does `EntityReindeer` connect `HeadType.java` to `.getAmbientSound`, `AbstractEntityBuilderContainable`, `ModelReindeer`, `FollowParentGoalButNotStupid`, `.mobInteract`, `EntityTypeContainerContainable`, `ModEntities.java`?**
  _High betweenness centrality (0.113) - this node is a cross-community bridge._
- **Why does `IVariantTypes` connect `FollowParentGoalButNotStupid` to `Builder`, `IMDLib.java`, `Builder`, `IHaveHunger`, `EntityLammergeier.java`, `EntitySquirrel.java`, `EntityPheasant`, `EntityGazelle`, `AbstractEntityBuilderContainable`, `EntityBearNeutral`, `HeadType.java`, `.ReplacementConfig`, `HurtByTargetGoal`, `IContainerItem.java`?**
  _High betweenness centrality (0.107) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.05133161512027491 - nodes in this community are weakly interconnected._
- **Should `IMDLib.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06875 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.13438735177865613 - nodes in this community are weakly interconnected._