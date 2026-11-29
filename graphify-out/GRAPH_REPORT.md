# Graph Report - 1.21.1  (2026-11-29)

## Corpus Check
- 194 files · ~96,197 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 2946 nodes · 6531 edges · 136 communities (127 shown, 9 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 151 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `5e3e1d17`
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
- ClientConfigurationPacket
- AILanding
- LammerMoveHelper
- .playStepSound
- .createNavigation
- .playStepSound
- EntityHorseshoeCrab.java
- EntityCrab
- EntityCrab.java
- IHaveHunger
- IContainerEntity
- Builder
- ModelCrayfish
- ModelHorseshoeCrab
- AgeableTypeData
- IMDBiomeModifier.java
- EntityUtil.java
- .createNavigation
- ModSpawnEggItem
- ModelTarantula
- EntityAIEatGrassCustom
- Builder
- ModelAlligator
- ModelCrocodile
- EntityCrocodile.java
- RenderLayer
- LayerEyesCondition.java
- EntityAlligator.java
- HungerNonTamedTargetGoal.java
- Strategy
- SuperCallApplyRotations

## God Nodes (most connected - your core abstractions)
1. `EntityTypeContainer` - 140 edges
2. `EntityReindeer` - 77 edges
3. `IVariant` - 73 edges
4. `ModelBAP` - 70 edges
5. `HeadType` - 59 edges
6. `EntityButterfly` - 48 edges
7. `EntityLammergeier` - 44 edges
8. `Builder` - 43 edges
9. `EntityAnimalWithTypes` - 40 edges
10. `AbstractEntityBuilder` - 40 edges

## Surprising Connections (you probably didn't know these)
- `FaunaPlus` --references--> `TabSupplier`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/FaunaPlus.java → src/main/java/com/skd/faunaplus/imdlib/util/registry/CreativeTabRegistry.java
- `FaunaPlusClient` --references--> `RenderFactory`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/FaunaPlusClient.java → src/main/java/com/skd/faunaplus/imdlib/client/render/RenderFactory.java
- `ModelBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelAlligator` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelAlligator.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBadger` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBadger.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java

## Import Cycles
- None detected.

## Communities (136 total, 9 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.13
Nodes (13): ApplyRotations, BlockLightLevel, HandleRotation, ImplRenderer, BlockPos, FunctionalInterface, MultiBufferSource, Override (+5 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.07
Nodes (28): ItemEntity, DislikeTargetGoal, EntityGoose, FindItemsGoal, BlockPos, CompoundTag, DamageSource, DifficultyInstance (+20 more)

### Community 2 - "IVariant"
Cohesion: 0.06
Nodes (37): PanicGoal, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSongbird, LayerDefinition (+29 more)

### Community 3 - "EntityBadger.java"
Cohesion: 0.15
Nodes (18): Block, BlockGetter, CollisionContext, DirectionProperty, FluidState, Mirror, RenderShape, Rotation (+10 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.10
Nodes (20): BlockEntity, BlockEntityRenderer, BlockEntityType, HeadBlockEntity, Block, BlockPos, BlockState, Direction (+12 more)

### Community 5 - "AnimalSkullBlock"
Cohesion: 0.13
Nodes (7): EntityCoyote, Builder, CompoundTag, DamageSource, LivingEntity, Override, SoundEvent

### Community 6 - "EntityDeer.java"
Cohesion: 0.05
Nodes (35): EntityCrayfish, BlockPos, DifficultyInstance, EntityType, ItemStack, Level, LevelAccessor, MobSpawnType (+27 more)

### Community 7 - "EntityTypeDefinition"
Cohesion: 0.09
Nodes (9): EntityTypeDefinition, Biome, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 8 - "EntitySquirrel.java"
Cohesion: 0.06
Nodes (35): Enemy, EntityAIBadgerDigDirtThrow, EntityBadger, Biome, DifficultyInstance, EntityType, ItemStack, Level (+27 more)

### Community 9 - "EntityPheasant"
Cohesion: 0.09
Nodes (24): EntityQuetzal, AgeableMob, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+16 more)

### Community 10 - "IEntityTypeDefinition"
Cohesion: 0.07
Nodes (9): IEntityTypeDefinition, Biome, EntityFactory, MobCategory, Nullable, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 11 - "AbstractEntityBuilder"
Cohesion: 0.08
Nodes (23): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelTurkey, EntityTurkey, BlockPos (+15 more)

### Community 12 - "IContainable"
Cohesion: 0.21
Nodes (8): IContainable, Builder, CompoundTag, InteractionHand, Item, ItemStack, Mob, Player

### Community 13 - "HeadType"
Cohesion: 0.14
Nodes (8): GenericSkullBlock, ItemBlockHeadType, Override, HeadType, Mob, Pair, ResourceLocation, RegistrySupplier

### Community 14 - "EntityAIEatGrassCustom"
Cohesion: 0.17
Nodes (8): EntityMoose, DamageSource, Entity, EntityType, ItemStack, Level, Override, SuppressWarnings

### Community 15 - "EntityBearNeutral"
Cohesion: 0.15
Nodes (6): EntityBearNeutral, CompoundTag, DamageSource, ItemStack, Override, SoundEvent

### Community 16 - "IEntityBuilder"
Cohesion: 0.10
Nodes (8): IEntityBuilder, Biome, Builder, MobCategory, ResourceKey, SpawnPlacementType, SpawnPredicate, Types

### Community 17 - "EntityRegistrarHandler.java"
Cohesion: 0.12
Nodes (7): EntityAttributeCreationEvent, RegisterSpawnPlacementsEvent, EntityRegistrarHandler, EntityType, Mob, MobCategory, SuppressWarnings

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.12
Nodes (17): Cube, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGoose, GooseItemLayerRenderer (+9 more)

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.07
Nodes (28): LightningBolt, MoveToBlockGoal, PathfinderMob, EntityAIEatBerries, BlockPos, LevelReader, Override, BoarAIEatCrops (+20 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.13
Nodes (13): SpawnerData, EntityConfiguration, EntityTypeContainer, Biome, BlockPos, EntityDataAccessor, EntityType, LazyLoadedValue (+5 more)

### Community 21 - "ItemModFishBucket.java"
Cohesion: 0.18
Nodes (15): BucketItem, Fluid, ITooltipFunction, FunctionalInterface, ItemModFishBucket, BlockPos, Component, CreativeModeTab (+7 more)

### Community 22 - "RenderUtil"
Cohesion: 0.31
Nodes (7): MultiBufferSource, Override, PoseStack, RenderLayerParent, RenderType, ResourceLocation, LayerEyes

### Community 23 - "ItemModEntityContainer.java"
Cohesion: 0.20
Nodes (11): InteractionResultHolder, ItemModEntityContainer, Component, CreativeModeTab, InteractionHand, ItemStack, Level, Override (+3 more)

### Community 26 - "ModelBAP"
Cohesion: 0.15
Nodes (9): EntityModel, ModelPart, ModelBAP, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer (+1 more)

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.23
Nodes (12): ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, InteractionResult, Nullable, Override (+4 more)

### Community 29 - "IContainerItem.java"
Cohesion: 0.21
Nodes (9): IContainerItem, BlockPos, Component, EntityType, ItemStack, Level, Mob, ServerLevel (+1 more)

### Community 30 - "ModelBear"
Cohesion: 0.20
Nodes (8): ModelPart, Override, PoseStack, VertexConsumer, ModelBear, LayerDefinition, ModelPart, ModelBlackBear

### Community 31 - "EntityVariantList"
Cohesion: 0.06
Nodes (30): EntityFeralWolf, Biome, BlockPos, BlockState, Builder, CompoundTag, DamageSource, DifficultyInstance (+22 more)

### Community 32 - "Builder"
Cohesion: 0.11
Nodes (14): Builder, HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON, BlockPos, BlockState (+6 more)

### Community 33 - "TabSupplier"
Cohesion: 0.22
Nodes (9): BuildCreativeModeTabContentsEvent, Item, Block, CreativeModeTab, CreativeTabRegistry, CreativeModeTab, IEventBus, Item (+1 more)

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.16
Nodes (10): Loading, ModConfigSpec, ConfigType, CLIENT, COMMON, SERVER, ConfigBuilderForge, Builder (+2 more)

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.24
Nodes (5): EntityRenderer, RegisterRenderers, EntityRendererProvider, EntityType, RenderFactory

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
Cohesion: 0.17
Nodes (10): AbstractEntityBuilder, Biome, Builder, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType (+2 more)

### Community 40 - "BiomeListBuilder"
Cohesion: 0.10
Nodes (11): EntityBear, AgeableMob, Builder, CompoundTag, DamageSource, Entity, EntityDataAccessor, ItemStack (+3 more)

### Community 41 - "Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)"
Cohesion: 0.15
Nodes (12): Cierre de la Tanda 1 (2026-11-25), Cómo retomar, Después de la Tanda 3, Lo hecho hasta ahora, Notas operativas, Pendiente fuera de la Tanda 1, Pendientes inmediatos (antes de seguir con grupos nuevos), Plan de ruta para retomar (pausa del desarrollo, 2026-11-26) (+4 more)

### Community 43 - "AbstractEntityBuilderContainable"
Cohesion: 0.10
Nodes (17): PlayerRideableJumping, SoundType, AgeableMob, BlockPos, BlockState, Component, DifficultyInstance, Entity (+9 more)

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
Cohesion: 0.09
Nodes (21): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelPheasant, EntityPheasant, BlockPos (+13 more)

### Community 48 - "ModelSquirrel.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSquirrel

### Community 49 - "HeadType.java"
Cohesion: 0.13
Nodes (5): EntityReindeer, Builder, DamageSource, Override, SoundEvent

### Community 50 - "AttackPlayerGoal"
Cohesion: 0.05
Nodes (32): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelDragonfly, EntityDragonfly, BlockPos (+24 more)

### Community 51 - ".ReplacementConfig"
Cohesion: 0.13
Nodes (6): AIRandomFly, EntityLammergeier, Builder, MoveControl, Override, SoundEvent

### Community 52 - "ConfigType"
Cohesion: 0.06
Nodes (28): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBobbitWorm, HybridPathNavigator, BlockPos (+20 more)

### Community 53 - "EntityTypeContainer.java"
Cohesion: 0.06
Nodes (29): IntegerProperty, ParticleOptions, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelButterfly (+21 more)

### Community 54 - "HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26"
Cohesion: 0.25
Nodes (7): Estado, HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26, Hecho, Pendiente, Restricciones activas, Rutas clave, Siguiente paso

### Community 55 - "CustomConfigurationInit"
Cohesion: 0.15
Nodes (13): BlackBearVariant, AgeableMob, BlockPos, BlockState, DifficultyInstance, Entity, EntityType, Level (+5 more)

### Community 56 - ".registerPlacement"
Cohesion: 0.23
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCoyote

### Community 57 - ".HeadType"
Cohesion: 0.10
Nodes (13): DataComponentType, IMDLib, MinecraftServer, Registry, ResourceKey, Block, IMDDataComponents, DeferredHolder (+5 more)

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
Cohesion: 0.15
Nodes (15): AgeableSizeTypeData, EntityAnimalWithTypesAndSize, AgeableMobGroupData, Builder, CompoundTag, DifficultyInstance, EntityDataAccessor, EntityDimensions (+7 more)

### Community 69 - ".onPickupSuccess"
Cohesion: 0.20
Nodes (5): MeleeAttackGoal, BearHurtByTargetGoal, BearMeleeAttackGoal, LivingEntity, Mob

### Community 70 - "SuperCallApplyRotations"
Cohesion: 0.14
Nodes (9): AbstractEntityBuilderContainable, Builder, ContainableEntityTypeDefinition, EntityTypeContainerContainable, EntityDataAccessor, EntityFactory, Item, LazyLoadedValue (+1 more)

### Community 71 - "Strategy"
Cohesion: 0.33
Nodes (7): BiomeTypes, Biome, LazyLoadedValue, Registry, ResourceKey, TagKey, Type

### Community 72 - ".getAttributeBuilder"
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBrownBear

### Community 73 - "ModEntities.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBoar

### Community 74 - "EntityGazelle"
Cohesion: 0.16
Nodes (13): Animal, EntityAnimalWithTypes, AgeableMob, Builder, CompoundTag, DifficultyInstance, EntityType, Level (+5 more)

### Community 75 - "ModelReindeer"
Cohesion: 0.18
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelReindeer

### Community 76 - "BiomeTypes.java"
Cohesion: 0.22
Nodes (9): SpawnGroupData, GroupData, BlockPos, BlockState, DifficultyInstance, EntityDimensions, MobSpawnType, Pose (+1 more)

### Community 77 - "EntityAIEatGrassCustom"
Cohesion: 0.29
Nodes (7): GroundPathNavigation, PathType, Level, Mob, Override, PathFinder, WaterfowlNavigator

### Community 78 - "BiomeListBuilder"
Cohesion: 0.20
Nodes (3): AttackPlayerGoal, BearPanicGoal, Player

### Community 79 - "FollowParentGoalButNotStupid"
Cohesion: 0.06
Nodes (31): AgeableMobGroupData, Deprecated, ImmutableList, IContainerEntity, EntityType, SuppressWarnings, ISelectiveVariantTypes, Biome (+23 more)

### Community 80 - "IMDLibClient.java"
Cohesion: 0.32
Nodes (4): EventBusSubscriber, IMDLibClient, RegisterRenderers, SubscribeEvent

### Community 81 - ".mobInteract"
Cohesion: 0.22
Nodes (4): InteractionHand, InteractionResult, ItemStack, Player

### Community 82 - ".getAmbientSound"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelFeralWolf

### Community 83 - "HurtByTargetGoal"
Cohesion: 0.20
Nodes (8): NearestAttackableTargetGoal, HungerNearestAttackableTargetGoal, LivingEntity, Override, LivingEntity, Mob, Override, PeacefulNearestAttackableTargetGoal

### Community 84 - "CustomConfigurationInit"
Cohesion: 0.09
Nodes (23): Context, MultiBufferSource, Override, Pose, PoseStack, ResourceLocation, VertexConsumer, RenderTarantulaHair (+15 more)

### Community 85 - ".onPickupSuccess"
Cohesion: 0.43
Nodes (5): IBucketable, InteractionHand, ItemStack, Override, Player

### Community 87 - "AgeableTypeData"
Cohesion: 0.21
Nodes (5): SafeVarargs, BiomeListBuilder, Biome, ResourceKey, SuppressWarnings

### Community 88 - "IMDDataComponents"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelHoatzin

### Community 89 - "EntityAnimalWithSelectiveTypes"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelQuetzal

### Community 90 - "EntityTameableWithSelectiveTypes"
Cohesion: 0.22
Nodes (3): AttackPlayerGoal, BearMeleeAttackGoal, Player

### Community 91 - "EntityTameableBetterAnimalsPlus"
Cohesion: 0.14
Nodes (15): RangedAttackMob, Spider, EntityTarantula, Biome, Builder, CompoundTag, DifficultyInstance, EntityType (+7 more)

### Community 93 - "Builder"
Cohesion: 0.21
Nodes (3): Builder, ResourceLocation, TextureContainer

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
Cohesion: 0.08
Nodes (24): EntityHorseshoeCrab, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType, Override, ServerLevelAccessor (+16 more)

### Community 98 - "FaunaPlus.java"
Cohesion: 0.19
Nodes (7): ModelLayerLocation, Context, EntityModel, EntityRendererProvider, ModelPart, Pair, ModelContainer

### Community 100 - "EntityTypeContainer.java"
Cohesion: 0.17
Nodes (9): EntityCrocidilian, AgeableMob, EntityType, ItemStack, Level, Override, PathNavigation, ServerLevel (+1 more)

### Community 101 - "EntityTameableFlying"
Cohesion: 0.07
Nodes (30): FlyingAnimal, EntityHoatzin, AgeableMob, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance (+22 more)

### Community 102 - "ModNetwork.java"
Cohesion: 0.15
Nodes (9): CustomPacketPayload, FriendlyByteBuf, PlayerLoggedInEvent, RegisterPayloadHandlersEvent, ClientConfigurationPacket, Override, IEventBus, ModNetwork (+1 more)

### Community 103 - "EntityLammergeier.java"
Cohesion: 0.18
Nodes (9): DamageSource, Entity, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack, MoveFunction (+1 more)

### Community 105 - "ClientConfigurationPacket"
Cohesion: 0.31
Nodes (4): FunctionalInterface, OverridesConfiguration, ReplacementConfig, TriConsumer

### Community 106 - "AILanding"
Cohesion: 0.42
Nodes (3): AILanding, BlockPos, Level

### Community 107 - "LammerMoveHelper"
Cohesion: 0.22
Nodes (7): MoveControl, HybridMoveController, Mob, Override, Override, Vec3, LammerMoveHelper

### Community 108 - ".playStepSound"
Cohesion: 0.33
Nodes (3): CustomConfigurationInit, CustomConfigurationLoad, FunctionalInterface

### Community 110 - ".playStepSound"
Cohesion: 0.18
Nodes (11): Mod, ModContainer, RegisterLayerDefinitions, FaunaPlusClient, IEventBus, FaunaPlus, CreativeModeTab, DeferredHolder (+3 more)

### Community 111 - "EntityHorseshoeCrab.java"
Cohesion: 0.29
Nodes (4): HurtByTargetGoal, BearHurtByTargetGoal, LivingEntity, Mob

### Community 112 - "EntityCrab"
Cohesion: 0.08
Nodes (19): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCrab, AIHurtByTarget, EntityCrab (+11 more)

### Community 113 - "EntityCrab.java"
Cohesion: 0.24
Nodes (7): DeferredRegister, IEventBus, Registry, ResourceKey, ResourceLocation, SuppressWarnings, Registrar

### Community 114 - "IHaveHunger"
Cohesion: 0.21
Nodes (5): EntityAnimalEatsGrassWithTypes, Animal, EntityType, Level, Override

### Community 115 - "IContainerEntity"
Cohesion: 0.22
Nodes (7): EntityTameableBetterAnimalsPlus, EntityType, Item, Level, LivingEntity, Override, TamableAnimal

### Community 116 - "Builder"
Cohesion: 0.23
Nodes (5): AbstractEntityBuilderBAPTameable, Builder, EntityFactory, Override, TameableEntityTypeDefinition

### Community 117 - "ModelCrayfish"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCrayfish

### Community 118 - "ModelHorseshoeCrab"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelHorseshoeCrab

### Community 120 - "IMDBiomeModifier.java"
Cohesion: 0.23
Nodes (8): BiomeModifier, Holder, MapCodec, Phase, IMDBiomeModifier, Biome, IEventBus, Override

### Community 121 - "EntityUtil.java"
Cohesion: 0.16
Nodes (11): AgeableMob, BlockPos, BlockState, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack (+3 more)

### Community 122 - ".createNavigation"
Cohesion: 0.40
Nodes (3): EntityType, Level, PathNavigation

### Community 123 - "ModSpawnEggItem"
Cohesion: 0.33
Nodes (7): DefaultDispenseItemBehavior, SpawnEggItem, Component, EntityType, ItemStack, Override, ModSpawnEggItem

### Community 124 - "ModelTarantula"
Cohesion: 0.22
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelTarantula

### Community 125 - "EntityAIEatGrassCustom"
Cohesion: 0.28
Nodes (6): EntityAIEatGrassCustom, BlockPos, BlockState, Level, Mob, Override

### Community 126 - "Builder"
Cohesion: 0.23
Nodes (5): EntityFactory, Builder, EntityFactory, Override, Builder

### Community 127 - "ModelAlligator"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelAlligator

### Community 128 - "ModelCrocodile"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCrocodile

### Community 129 - "EntityCrocodile.java"
Cohesion: 0.29
Nodes (7): EntityCrocodile, Biome, EntityType, Level, MobSpawnType, Override, ResourceKey

### Community 130 - "RenderLayer"
Cohesion: 0.29
Nodes (4): MobRenderer, BaseRenderer, Context, RenderLayer

### Community 131 - "LayerEyesCondition.java"
Cohesion: 0.33
Nodes (6): MultiBufferSource, Override, PoseStack, RenderLayerParent, ResourceLocation, LayerEyesCondition

### Community 132 - "EntityAlligator.java"
Cohesion: 0.39
Nodes (4): EntityAlligator, EntityType, Level, Override

### Community 133 - "HungerNonTamedTargetGoal.java"
Cohesion: 0.38
Nodes (4): NonTameRandomTargetGoal, HungerNonTamedTargetGoal, LivingEntity, Override

### Community 134 - "Strategy"
Cohesion: 0.40
Nodes (5): Strategy, CONDITION, MAPPER, MAPPER_CONDITION, SINGLE

### Community 135 - "SuperCallApplyRotations"
Cohesion: 0.50
Nodes (4): SuperCallApplyRotations, NONE, POST, PRE

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **9 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `EntityCrocodile.java`, `IMDLib.java`, `IVariant`, `EntityAlligator.java`, `EntityDeer.java`, `EntitySquirrel.java`, `EntityPheasant`, `IEntityTypeDefinition`, `AbstractEntityBuilder`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `EntityRegistrarHandler.java`, `EntityBearNeutral.java`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `ConfigBuilder`, `IContainerItem.java`, `Builder`, `BiomeTypes.java`, `BiomeListBuilder`, `AbstractEntityBuilderContainable`, `ModelPheasant.java`, `HeadType.java`, `AttackPlayerGoal`, `ConfigType`, `EntityTypeContainer.java`, `CustomConfigurationInit`, `SuperCallApplyRotations`, `BiomeTypes.java`, `FollowParentGoalButNotStupid`, `RegistrarManager`, `EntityTameableBetterAnimalsPlus`, `ModEntities.java`, `ModelLammergeier`, `EntityTameableFlying`, `ModNetwork.java`, `.getAmbientSound`, `.playStepSound`, `EntityCrab`, `IContainerEntity`, `IMDBiomeModifier.java`, `ModSpawnEggItem`, `Builder`?**
  _High betweenness centrality (0.202) - this node is a cross-community bridge._
- **Why does `ModelBAP` connect `ModelBAP` to `ModelCrocodile`, `IVariant`, `AbstractEntityBuilder`, `EntityAnimalWithTypes`, `ModelBear`, `ModelBadger`, `ModelDeer.java`, `ModelMoose.java`, `ModelPheasant.java`, `ModelSquirrel.java`, `AttackPlayerGoal`, `ConfigType`, `EntityTypeContainer.java`, `.registerPlacement`, `IMDDataComponents`, `.getAttributeBuilder`, `ModEntities.java`, `ModelReindeer`, `.getAmbientSound`, `IMDDataComponents`, `EntityAnimalWithSelectiveTypes`, `EntityCrab`, `ModelCrayfish`, `ModelHorseshoeCrab`, `ModelTarantula`, `ModelAlligator`?**
  _High betweenness centrality (0.075) - this node is a cross-community bridge._
- **Why does `IVariant` connect `FollowParentGoalButNotStupid` to `IMDLib.java`, `EntityAlligator.java`, `HeadBlockEntity`, `EntityDeer.java`, `EntityTypeDefinition`, `IEntityTypeDefinition`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `EntityTypeContainer`, `ItemBlockSkull.java`, `IContainerItem.java`, `EntityVariantList`, `Builder`, `TabSupplier`, `NearestAttackableTargetGoal`, `AbstractEntityBuilderContainable`, `HeadType.java`, `CustomConfigurationInit`, `.HeadType`, `.ModSpawnEggItem`, `RegistrarManager`?**
  _High betweenness centrality (0.072) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.13333333333333333 - nodes in this community are weakly interconnected._
- **Should `IMDLib.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06875 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.05583972719522592 - nodes in this community are weakly interconnected._