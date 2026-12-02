# Graph Report - 1.21.1  (2026-12-02)

## Corpus Check
- 289 files · ~152,775 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 4066 nodes · 8996 edges · 207 communities (197 shown, 10 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 189 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `17c8b6c2`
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
- EntityWaterMobBucketable
- EntityWaterMobPathingBucketable
- EntityWaterMobPathingWithTypes
- EntityCrab.java
- ISelectiveVariantTypes
- ModelLammergeier
- .HeadType
- IContainerEntity
- ModelCrab
- EntityWaterMobPathing
- ModelArapaima
- ModelBarracuda
- ModelNautilus
- ModelPiranha
- WaterBoundPathNavigation
- .getAmbientSound
- ClientConfigurationPacket
- AgeableTypeData
- EntityTypeDefinition.java
- IMDDataComponents
- LammerMoveHelper
- ModelGreatWhiteShark
- EntityUtil.java
- ModelGreenlandShark
- ModelHammerheadShark
- ModelMakoShark
- ModelTigerShark
- ModelWhaleShark.java
- ModelWhiteTipShark
- EntityTarantulaHair
- LammerMoveHelper
- ModelBlackBear.java
- ModEntities.java
- EntityWaterMobPathingWithTypes
- EntityShark.java
- ImplRenderer.java
- IVariant
- ModMathHelper.java
- EntityCrabLikeBase
- ModelWhaleBlue.java
- ModelWhaleCuviers.java
- ModelWhaleFalseKiller.java
- ModelWhaleNarwhal.java
- ModelWhaleNorthernBottlenose.java
- ModelWhalePilot.java
- ModelWhaleRight.java
- ModelWhaleSperm.java
- RenderLayer
- EntityVariant
- LayerEyesCondition.java
- FaunaPlusClient.java
- EntityWaterMobPathingWithSelectiveTypes
- .getBreedOffspring
- AIRandomFly
- .getBreedOffspring
- BlackBearVariant
- EntityAnimalWithSelectiveTypes
- .doHurtTarget
- .registerGoals
- BlockPos
- GoHomeGoal
- FaunaPlusClient.java
- EntityGiantSquid.java
- MoveHelperController
- TravelGoal
- LammerMoveHelper
- GoToWaterGoal
- HurtByTargetGoal
- ModelBlackBear.java
- BlockPos
- .playStepSound

## God Nodes (most connected - your core abstractions)
1. `EntityTypeContainer` - 171 edges
2. `ModelBAP` - 136 edges
3. `IVariant` - 78 edges
4. `EntityReindeer` - 77 edges
5. `HeadType` - 59 edges
6. `EntityTypeContainerContainable` - 58 edges
7. `ModEntities` - 55 edges
8. `EntityShark` - 54 edges
9. `EntityWalrus` - 50 edges
10. `EntityButterfly` - 48 edges

## Surprising Connections (you probably didn't know these)
- `FaunaPlus` --references--> `TabSupplier`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/FaunaPlus.java → src/main/java/com/skd/faunaplus/imdlib/util/registry/CreativeTabRegistry.java
- `FaunaPlusClient` --references--> `RenderFactory`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/FaunaPlusClient.java → src/main/java/com/skd/faunaplus/imdlib/client/render/RenderFactory.java
- `ModelBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelAlligator` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelAlligator.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelArapaima` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelArapaima.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java

## Import Cycles
- None detected.

## Communities (207 total, 10 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.12
Nodes (11): MobRenderer, BaseRenderer, Context, ImplRenderer, BlockPos, MultiBufferSource, Override, PoseStack (+3 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.07
Nodes (28): DislikeTargetGoal, EntityGoose, FindItemsGoal, BlockPos, CompoundTag, DamageSource, DifficultyInstance, Entity (+20 more)

### Community 2 - "IVariant"
Cohesion: 0.14
Nodes (14): Biome, DifficultyInstance, EntityDataAccessor, EntityType, Level, LevelAccessor, MobSpawnType, MoverType (+6 more)

### Community 3 - "EntityBadger.java"
Cohesion: 0.06
Nodes (42): Block, BlockGetter, CollisionContext, DirectionProperty, EntityRenderer, FluidState, Mirror, RenderShape (+34 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.11
Nodes (18): Biome, BlockPos, BlockState, DifficultyInstance, EntityDataAccessor, EntityType, InteractionHand, InteractionResult (+10 more)

### Community 5 - "AnimalSkullBlock"
Cohesion: 0.15
Nodes (6): EntityCoyote, Builder, CompoundTag, DamageSource, Override, SoundEvent

### Community 6 - "EntityDeer.java"
Cohesion: 0.07
Nodes (25): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelDeer, EntityDeer, EntityDeerVariant (+17 more)

### Community 7 - "EntityTypeDefinition"
Cohesion: 0.09
Nodes (9): EntityTypeDefinition, Biome, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 8 - "EntitySquirrel.java"
Cohesion: 0.11
Nodes (19): EntitySquirrel, AgeableMob, Biome, BlockPos, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+11 more)

### Community 9 - "EntityPheasant"
Cohesion: 0.07
Nodes (30): FlyingAnimal, EntityQuetzal, AgeableMob, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance (+22 more)

### Community 10 - "IEntityTypeDefinition"
Cohesion: 0.06
Nodes (10): IEntityTypeDefinition, Biome, Builder, EntityFactory, MobCategory, Nullable, ResourceKey, SpawnPlacementType (+2 more)

### Community 11 - "AbstractEntityBuilder"
Cohesion: 0.08
Nodes (23): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelTurkey, EntityTurkey, BlockPos (+15 more)

### Community 12 - "IContainable"
Cohesion: 0.19
Nodes (8): IContainable, Builder, CompoundTag, InteractionHand, Item, ItemStack, Mob, Player

### Community 13 - "HeadType"
Cohesion: 0.14
Nodes (8): GenericSkullBlock, ItemBlockHeadType, Override, HeadType, LivingEntity, Pair, ResourceLocation, RegistrySupplier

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
Cohesion: 0.14
Nodes (12): BlockEntityType, EntityAttributeCreationEvent, RegisterSpawnPlacementsEvent, EntityRegistrarHandler, EntityFactory, EntityType, Mob, MobCategory (+4 more)

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.14
Nodes (12): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGoose, GooseItemLayerRenderer, MultiBufferSource (+4 more)

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.09
Nodes (22): LightningBolt, BoarAIEatCrops, EntityBoar, AgeableMob, Animal, Biome, BlockPos, BlockState (+14 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.09
Nodes (15): SpawnerData, EntityConfiguration, EntityTypeContainer, Biome, BlockPos, EntityDataAccessor, EntityType, ImmutableList (+7 more)

### Community 21 - "ItemModFishBucket.java"
Cohesion: 0.19
Nodes (13): BucketItem, Fluid, ItemModFishBucket, BlockPos, Component, CreativeModeTab, ItemStack, Level (+5 more)

### Community 22 - "RenderUtil"
Cohesion: 0.31
Nodes (7): MultiBufferSource, Override, PoseStack, RenderLayerParent, RenderType, ResourceLocation, LayerEyes

### Community 23 - "ItemModEntityContainer.java"
Cohesion: 0.19
Nodes (13): InteractionResultHolder, ITooltipFunction, FunctionalInterface, ItemModEntityContainer, Component, CreativeModeTab, InteractionHand, ItemStack (+5 more)

### Community 26 - "ModelBAP"
Cohesion: 0.13
Nodes (9): EntityModel, ModelPart, ModelBAP, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer (+1 more)

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.23
Nodes (12): ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, InteractionResult, Nullable, Override (+4 more)

### Community 28 - "ConfigBuilder"
Cohesion: 0.11
Nodes (14): EntityShark, Biome, DamageSource, Entity, EntityDataAccessor, EntityDimensions, EntityType, Level (+6 more)

### Community 29 - "IContainerItem.java"
Cohesion: 0.23
Nodes (9): IContainerItem, BlockPos, Component, EntityType, ItemStack, Level, Mob, ServerLevel (+1 more)

### Community 30 - "ModelBear"
Cohesion: 0.33
Nodes (5): ModelPart, Override, PoseStack, VertexConsumer, ModelBear

### Community 31 - "EntityVariantList"
Cohesion: 0.14
Nodes (6): EntityFeralWolf, Builder, CompoundTag, DamageSource, Override, SoundEvent

### Community 32 - "Builder"
Cohesion: 0.12
Nodes (13): Builder, HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON, BlockPos, BlockState (+5 more)

### Community 33 - "TabSupplier"
Cohesion: 0.22
Nodes (9): BuildCreativeModeTabContentsEvent, Item, Block, CreativeModeTab, CreativeTabRegistry, CreativeModeTab, IEventBus, Item (+1 more)

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.13
Nodes (11): ModConfigSpec, CommonConfigAPI, ConfigType, CLIENT, COMMON, SERVER, MinecraftServer, ConfigBuilderForge (+3 more)

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.17
Nodes (8): EventBusSubscriber, RegisterRenderers, IMDLibClient, RegisterRenderers, EntityRendererProvider, EntityType, RenderFactory, SubscribeEvent

### Community 36 - "IHaveHunger"
Cohesion: 0.08
Nodes (27): EntityTameableFlyingWithTypes, BlockPos, BlockState, Builder, CompoundTag, DamageSource, Entity, EntityDataAccessor (+19 more)

### Community 37 - "ModelReplacementHandler"
Cohesion: 0.11
Nodes (9): EntityRendererProvider, EntityType, Logger, Pair, SuppressWarnings, ModelReplacementHandler, ReplaceDefinition, ClassLoadHacks (+1 more)

### Community 38 - "BiomeTypes.java"
Cohesion: 0.18
Nodes (14): PossibleJump, BlockPos, DifficultyInstance, EntityDimensions, EntityType, Level, Mob, MobSpawnType (+6 more)

### Community 39 - "NearestAttackableTargetGoal"
Cohesion: 0.16
Nodes (10): AbstractEntityBuilder, Biome, Builder, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType (+2 more)

### Community 40 - "BiomeListBuilder"
Cohesion: 0.10
Nodes (11): EntityBear, AgeableMob, Builder, CompoundTag, DamageSource, Entity, EntityDataAccessor, ItemStack (+3 more)

### Community 41 - "Plan de ruta - Port Fauna Plus (NeoForge 1.21.1)"
Cohesion: 0.15
Nodes (12): Cierre de la Tanda 1 (2026-11-25), Cómo retomar, Después de la Tanda 3, Lo hecho hasta ahora, Notas operativas, Pendiente fuera de la Tanda 1, Pendientes inmediatos (antes de seguir con grupos nuevos), Plan de ruta para retomar (pausa del desarrollo, 2026-11-26) (+4 more)

### Community 42 - "SafePlatform"
Cohesion: 0.15
Nodes (6): EntityWalrus, Builder, Entity, ItemStack, Override, WanderGoal

### Community 43 - "AbstractEntityBuilderContainable"
Cohesion: 0.13
Nodes (14): PlayerRideableJumping, SoundType, BlockPos, BlockState, DifficultyInstance, Entity, EntityDataAccessor, EntityType (+6 more)

### Community 44 - "ModelBadger"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBadger

### Community 45 - "ModelDeer.java"
Cohesion: 0.07
Nodes (20): EntityFreshwaterEel, EntityType, Level, Override, SoundEvent, EntitySaltwaterEel, EntityType, Level (+12 more)

### Community 46 - "ModelMoose.java"
Cohesion: 0.13
Nodes (12): EntityBAPCephalopod, DamageSource, EntityDimensions, EntityType, Level, LivingEntity, Override, Pose (+4 more)

### Community 47 - "ModelPheasant.java"
Cohesion: 0.09
Nodes (21): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelPheasant, EntityPheasant, BlockPos (+13 more)

### Community 48 - "ModelSquirrel.java"
Cohesion: 0.11
Nodes (15): EntityArapaima, CompoundTag, DifficultyInstance, EntityType, InteractionHand, InteractionResult, Level, LivingEntity (+7 more)

### Community 49 - "HeadType.java"
Cohesion: 0.12
Nodes (4): Builder, Component, DamageSource, Override

### Community 50 - "AttackPlayerGoal"
Cohesion: 0.05
Nodes (32): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelDragonfly, EntityDragonfly, BlockPos (+24 more)

### Community 51 - ".ReplacementConfig"
Cohesion: 0.14
Nodes (7): RandomStrollGoal, AIRandomFly, EntityLammergeier, Builder, MoveControl, Override, SoundEvent

### Community 52 - "ConfigType"
Cohesion: 0.07
Nodes (22): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBobbitWorm, EntityBobbitWorm, Block (+14 more)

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
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCoyote

### Community 57 - ".HeadType"
Cohesion: 0.31
Nodes (5): IEventBus, Registry, ResourceKey, SuppressWarnings, RegistrarManager

### Community 58 - "IMDDataComponents"
Cohesion: 0.15
Nodes (13): Enemy, EntityAIBadgerDigDirtThrow, EntityBadger, Biome, DifficultyInstance, EntityType, ItemStack, Level (+5 more)

### Community 59 - "Analisis - Better Animals Plus -> Fauna Plus (NeoForge 1.21.1)"
Cohesion: 0.33
Nodes (5): Analisis - Better Animals Plus -> Fauna Plus (NeoForge 1.21.1), Cambios 1.19 -> 1.21.1 (resumen), Plan propuesto, Riesgos, Tamano

### Community 60 - "THIRD_PARTY_NOTICES.md"
Cohesion: 0.33
Nodes (4): IMDLib - MIT License, Third-Party Notices, Credits and license, Fauna Plus

### Community 61 - "GenericSkullBlock.java"
Cohesion: 0.08
Nodes (21): EntityWhale, Biome, Entity, EntityDataAccessor, EntityDimensions, EntityType, Level, LivingEntity (+13 more)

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
Cohesion: 0.34
Nodes (7): BiomeTypes, Biome, LazyLoadedValue, Registry, ResourceKey, TagKey, Type

### Community 72 - ".getAttributeBuilder"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBrownBear

### Community 73 - "ModEntities.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBoar

### Community 74 - "EntityGazelle"
Cohesion: 0.15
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
Cohesion: 0.15
Nodes (6): EntityOctopus, Builder, CompoundTag, Entity, Override, OctopusAIAttackForFriend

### Community 79 - "FollowParentGoalButNotStupid"
Cohesion: 0.05
Nodes (36): AgeableMobGroupData, EntityWaterMobPathingWithSelectiveTypes, EntityType, Level, EntityWaterMobPathingWithTypes, Builder, CompoundTag, DifficultyInstance (+28 more)

### Community 80 - "IMDLibClient.java"
Cohesion: 0.07
Nodes (24): EntityBarracuda, CompoundTag, DifficultyInstance, EntityType, InteractionHand, InteractionResult, Level, LivingEntity (+16 more)

### Community 81 - ".mobInteract"
Cohesion: 0.29
Nodes (4): InteractionHand, InteractionResult, ItemStack, Player

### Community 82 - ".getAmbientSound"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelFeralWolf

### Community 83 - "HurtByTargetGoal"
Cohesion: 0.20
Nodes (8): NearestAttackableTargetGoal, HungerNearestAttackableTargetGoal, LivingEntity, Override, LivingEntity, Mob, Override, PeacefulNearestAttackableTargetGoal

### Community 84 - "CustomConfigurationInit"
Cohesion: 0.14
Nodes (13): EntitySharkBase, CompoundTag, DifficultyInstance, Entity, EntityType, Level, LivingEntity, MobSpawnType (+5 more)

### Community 85 - ".onPickupSuccess"
Cohesion: 0.16
Nodes (6): FunctionalInterface, OverridesConfiguration, ReplacementConfig, TriConsumer, ConfigBuilder, MinecraftServer

### Community 86 - "RegistrarManager"
Cohesion: 0.10
Nodes (19): BlockEntity, BlockEntityRenderer, HeadBlockEntity, Block, BlockPos, BlockState, Direction, LazyLoadedValue (+11 more)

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
Cohesion: 0.20
Nodes (3): AttackPlayerGoal, BearMeleeAttackGoal, Player

### Community 91 - "EntityTameableBetterAnimalsPlus"
Cohesion: 0.14
Nodes (15): RangedAttackMob, Spider, EntityTarantula, Biome, Builder, CompoundTag, DifficultyInstance, EntityType (+7 more)

### Community 92 - "AIMeleeAttack"
Cohesion: 0.28
Nodes (7): DeferredRegister, IEventBus, Registry, ResourceKey, ResourceLocation, SuppressWarnings, Registrar

### Community 93 - "Builder"
Cohesion: 0.21
Nodes (11): EntityBAPSquid, BlockPos, Entity, EntityType, Level, LevelAccessor, LivingEntity, MobSpawnType (+3 more)

### Community 94 - "EntityAIFollowOwnerFlying"
Cohesion: 0.24
Nodes (6): Goal, EntityAIFollowOwnerFlying, FlyingPathNavigation, Level, LivingEntity, Override

### Community 95 - "ModEntities.java"
Cohesion: 0.27
Nodes (7): BiomeModifier, Holder, MapCodec, Phase, IMDBiomeModifier, Biome, Override

### Community 96 - "Goal"
Cohesion: 0.33
Nodes (4): FollowParentGoalButNotStupid, Animal, Mob, Override

### Community 97 - "ModelLammergeier"
Cohesion: 0.13
Nodes (15): EntityCrabLikeBase, BlockPos, Builder, Entity, EntityType, InteractionHand, InteractionResult, ItemStack (+7 more)

### Community 98 - "FaunaPlus.java"
Cohesion: 0.19
Nodes (4): Builder, ResourceLocation, PreRenderCallback, TextureContainer

### Community 99 - ".init"
Cohesion: 0.14
Nodes (12): EntityPiranha, CompoundTag, DamageSource, DifficultyInstance, Entity, EntityType, Level, MobSpawnType (+4 more)

### Community 100 - "EntityTypeContainer.java"
Cohesion: 0.17
Nodes (9): EntityCrocidilian, AgeableMob, EntityType, ItemStack, Level, Override, PathNavigation, ServerLevel (+1 more)

### Community 101 - "EntityTameableFlying"
Cohesion: 0.09
Nodes (24): EntityHoatzin, AgeableMob, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+16 more)

### Community 102 - "ModNetwork.java"
Cohesion: 0.33
Nodes (7): DefaultDispenseItemBehavior, SpawnEggItem, Component, EntityType, ItemStack, Override, ModSpawnEggItem

### Community 103 - "EntityLammergeier.java"
Cohesion: 0.20
Nodes (7): DamageSource, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack, Player

### Community 104 - ".getAmbientSound"
Cohesion: 0.05
Nodes (29): JumpGoal, EntityFlyingFish, FlyingFishFlyGoal, BlockPos, EntityType, Level, Override, SoundEvent (+21 more)

### Community 105 - "ClientConfigurationPacket"
Cohesion: 0.17
Nodes (12): EntityCrayfish, BlockPos, DifficultyInstance, EntityType, ItemStack, Level, LevelAccessor, MobSpawnType (+4 more)

### Community 106 - "AILanding"
Cohesion: 0.27
Nodes (3): AILanding, BlockPos, Level

### Community 107 - "LammerMoveHelper"
Cohesion: 0.23
Nodes (7): MoveControl, HybridMoveController, Mob, Override, Override, WaterAnimal, WaterMoveHelper

### Community 108 - ".playStepSound"
Cohesion: 0.13
Nodes (14): MoveToBlockGoal, GoToWaterGoal, BlockPos, DifficultyInstance, EntityType, InteractionHand, InteractionResult, Level (+6 more)

### Community 109 - ".createNavigation"
Cohesion: 0.06
Nodes (33): EntityNautilus, DamageSource, EntityType, Level, MovementEmission, Override, PathNavigation, SoundEvent (+25 more)

### Community 110 - ".playStepSound"
Cohesion: 0.15
Nodes (9): CustomPacketPayload, FriendlyByteBuf, PlayerLoggedInEvent, RegisterPayloadHandlersEvent, ClientConfigurationPacket, Override, IEventBus, ModNetwork (+1 more)

### Community 111 - "EntityHorseshoeCrab.java"
Cohesion: 0.16
Nodes (9): PanicGoal, EntitySongbird, Animal, Builder, DamageSource, Item, ItemStack, Override (+1 more)

### Community 112 - "EntityCrab"
Cohesion: 0.23
Nodes (3): EntityCrab, Builder, Override

### Community 113 - "EntityCrab.java"
Cohesion: 0.29
Nodes (4): EfficientMoveTowardsTargetGoal, LivingEntity, Override, PathfinderMob

### Community 114 - "IHaveHunger"
Cohesion: 0.08
Nodes (23): AIMoveRandom, EntityJellyfish, Builder, Component, CompoundTag, DamageSource, DifficultyInstance, EntityDataAccessor (+15 more)

### Community 115 - "IContainerEntity"
Cohesion: 0.16
Nodes (10): EntityTameableBetterAnimalsPlus, EntityType, Item, Level, LivingEntity, Override, EntityTameableWithSelectiveTypes, EntityType (+2 more)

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
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelFlyingFish

### Community 121 - "EntityUtil.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelFreshwaterEel

### Community 122 - ".createNavigation"
Cohesion: 0.40
Nodes (3): EntityType, Level, PathNavigation

### Community 123 - "ModSpawnEggItem"
Cohesion: 0.19
Nodes (11): EntityWaterMobWithTypes, Builder, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType, Override (+3 more)

### Community 124 - "ModelTarantula"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelJellyfish

### Community 125 - "EntityAIEatGrassCustom"
Cohesion: 0.21
Nodes (9): EntityHorseshoeCrab, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType, Override, ServerLevelAccessor (+1 more)

### Community 126 - "Builder"
Cohesion: 0.16
Nodes (5): EntityGazelle, BlockState, DamageSource, ItemStack, Override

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
Cohesion: 0.16
Nodes (10): AgeableMob, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack, Level, LivingEntity (+2 more)

### Community 131 - "LayerEyesCondition.java"
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelOctopus

### Community 132 - "EntityAlligator.java"
Cohesion: 0.39
Nodes (4): EntityAlligator, EntityType, Level, Override

### Community 133 - "HungerNonTamedTargetGoal.java"
Cohesion: 0.38
Nodes (4): NonTameRandomTargetGoal, HungerNonTamedTargetGoal, LivingEntity, Override

### Community 134 - "Strategy"
Cohesion: 0.47
Nodes (3): Biome, ResourceKey, OceanBiomeHelper

### Community 135 - "SuperCallApplyRotations"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelLamprey

### Community 136 - "EntityWaterMobBucketable"
Cohesion: 0.18
Nodes (5): EntityReindeer, AgeableMob, LivingEntity, ServerLevel, Vec3

### Community 137 - "EntityWaterMobPathingBucketable"
Cohesion: 0.16
Nodes (14): AgeableMob, DamageSource, DifficultyInstance, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, LevelAccessor (+6 more)

### Community 138 - "EntityWaterMobPathingWithTypes"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBlueShark

### Community 139 - "EntityCrab.java"
Cohesion: 0.19
Nodes (10): AIHurtByTarget, DifficultyInstance, EntityDataAccessor, EntityType, Level, LivingEntity, Mob, MobSpawnType (+2 more)

### Community 140 - "ISelectiveVariantTypes"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBullShark

### Community 141 - "ModelLammergeier"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelColossalSquid

### Community 142 - ".HeadType"
Cohesion: 0.35
Nodes (5): Cube, ModelPart, PoseStack, Vec3, RenderUtil

### Community 143 - "IContainerEntity"
Cohesion: 0.23
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGazelle

### Community 144 - "ModelCrab"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCrab

### Community 145 - "EntityWaterMobPathing"
Cohesion: 0.26
Nodes (6): EntityWaterMobPathing, EntityType, Level, Override, PathNavigation, Vec3

### Community 146 - "ModelArapaima"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelArapaima

### Community 147 - "ModelBarracuda"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBarracuda

### Community 148 - "ModelNautilus"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelNautilus

### Community 149 - "ModelPiranha"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelPiranha

### Community 150 - "WaterBoundPathNavigation"
Cohesion: 0.47
Nodes (3): CustomConfigurationInit, CustomConfigurationLoad, FunctionalInterface

### Community 152 - "ClientConfigurationPacket"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGiantSquid

### Community 153 - "AgeableTypeData"
Cohesion: 0.24
Nodes (5): EntityAIEatBerries, BlockPos, LevelReader, Override, PathfinderMob

### Community 154 - "EntityTypeDefinition.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSaltwaterEel

### Community 155 - "IMDDataComponents"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBaskingShark

### Community 156 - "LammerMoveHelper"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGoblinShark

### Community 157 - "ModelGreatWhiteShark"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGreatWhiteShark

### Community 158 - "EntityUtil.java"
Cohesion: 0.53
Nodes (4): EntityUtil, AgeableMob, MobSpawnType, SpawnGroupData

### Community 159 - "ModelGreenlandShark"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGreenlandShark

### Community 160 - "ModelHammerheadShark"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelHammerheadShark

### Community 161 - "ModelMakoShark"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelMakoShark

### Community 162 - "ModelTigerShark"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelTigerShark

### Community 163 - "ModelWhaleShark.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleShark

### Community 164 - "ModelWhiteTipShark"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhiteTipShark

### Community 165 - "EntityTarantulaHair"
Cohesion: 0.25
Nodes (5): ModelLayerLocation, Context, EntityModel, ModelPart, ModelContainer

### Community 166 - "LammerMoveHelper"
Cohesion: 0.25
Nodes (6): EntityAIEatGrassCustom, BlockPos, BlockState, Level, Mob, Override

### Community 167 - "ModelBlackBear.java"
Cohesion: 0.29
Nodes (6): HybridPathNavigator, BlockPos, Level, Override, PathFinder, WaterBoundPathNavigation

### Community 168 - "ModEntities.java"
Cohesion: 0.23
Nodes (5): EntityAnimalEatsGrassWithTypes, Animal, EntityType, Level, Override

### Community 169 - "EntityWaterMobPathingWithTypes"
Cohesion: 0.21
Nodes (4): AIMeleeAttack, Entity, LivingEntity, MoveFunction

### Community 170 - "EntityShark.java"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelLammergeier

### Community 171 - "ImplRenderer.java"
Cohesion: 0.14
Nodes (12): ApplyRotations, EntityRendererProvider, Pair, Strategy, CONDITION, MAPPER, MAPPER_CONDITION, SINGLE (+4 more)

### Community 172 - "IVariant"
Cohesion: 0.11
Nodes (8): Deprecated, Deprecated, ImmutableList, IVariant, Entity, ResourceLocation, Block, Mob

### Community 173 - "ModMathHelper.java"
Cohesion: 0.12
Nodes (13): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleBeluga, LayerDefinition, ModelPart (+5 more)

### Community 174 - "EntityCrabLikeBase"
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSongbird

### Community 175 - "ModelWhaleBlue.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleBlue

### Community 176 - "ModelWhaleCuviers.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleCuviers

### Community 177 - "ModelWhaleFalseKiller.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleFalseKiller

### Community 178 - "ModelWhaleNarwhal.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleNarwhal

### Community 179 - "ModelWhaleNorthernBottlenose.java"
Cohesion: 0.15
Nodes (11): EntityColossalSquid, EntityType, Level, Override, EntityTypeContainerBAPTameable, EntityType, Mob, ModEntities (+3 more)

### Community 180 - "ModelWhalePilot.java"
Cohesion: 0.31
Nodes (8): Mod, ModContainer, FaunaPlus, CreativeModeTab, DeferredHolder, DeferredRegister, IEventBus, Logger

### Community 181 - "ModelWhaleRight.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleRight

### Community 182 - "ModelWhaleSperm.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleSperm

### Community 183 - "RenderLayer"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelMoose

### Community 184 - "EntityVariant"
Cohesion: 0.13
Nodes (9): DataComponentType, Loading, IEventBus, IMDLib, MinecraftServer, Registry, ResourceKey, IMDDataComponents (+1 more)

### Community 185 - "LayerEyesCondition.java"
Cohesion: 0.33
Nodes (6): MultiBufferSource, Override, PoseStack, RenderLayerParent, ResourceLocation, LayerEyesCondition

### Community 186 - "FaunaPlusClient.java"
Cohesion: 0.38
Nodes (5): EntityBlock, BlockEntity, BlockPos, BlockState, Override

### Community 187 - "EntityWaterMobPathingWithSelectiveTypes"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSongbirdSmall

### Community 188 - ".getBreedOffspring"
Cohesion: 0.47
Nodes (3): Entity, ResourceLocation, WolfVariant

### Community 189 - "AIRandomFly"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSquirrel

### Community 190 - ".getBreedOffspring"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWalrus

### Community 191 - "BlackBearVariant"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelWhaleNorthernBottlenose

### Community 192 - "EntityAnimalWithSelectiveTypes"
Cohesion: 0.60
Nodes (3): EntityAnimalWithSelectiveTypes, EntityType, Level

### Community 193 - ".doHurtTarget"
Cohesion: 0.20
Nodes (4): BlockLightLevel, HandleRotation, FunctionalInterface, RenderDef

### Community 194 - ".registerGoals"
Cohesion: 0.20
Nodes (3): AttackPlayerGoal, BearPanicGoal, Player

### Community 195 - "BlockPos"
Cohesion: 0.27
Nodes (3): BlockPos, BlockState, CompoundTag

### Community 197 - "FaunaPlusClient.java"
Cohesion: 0.32
Nodes (4): FMLClientSetupEvent, RegisterLayerDefinitions, FaunaPlusClient, IEventBus

### Community 198 - "EntityGiantSquid.java"
Cohesion: 0.36
Nodes (4): EntityGiantSquid, EntityType, Level, Override

### Community 199 - "MoveHelperController"
Cohesion: 0.29
Nodes (3): Level, PathNavigation, MoveHelperController

### Community 201 - "LammerMoveHelper"
Cohesion: 0.43
Nodes (3): Override, Vec3, LammerMoveHelper

### Community 203 - "HurtByTargetGoal"
Cohesion: 0.33
Nodes (4): HurtByTargetGoal, BearHurtByTargetGoal, LivingEntity, Mob

### Community 204 - "ModelBlackBear.java"
Cohesion: 0.47
Nodes (3): LayerDefinition, ModelPart, ModelBlackBear

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **10 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `EntityCrocodile.java`, `IMDLib.java`, `IVariant`, `EntityAlligator.java`, `EntityDeer.java`, `EntityWaterMobBucketable`, `EntityPheasant`, `EntitySquirrel.java`, `EntityCrab.java`, `AbstractEntityBuilder`, `EntityWaterMobPathingBucketable`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityTypeDefinition`, `EntityWaterMobPathing`, `EntityRegistrarHandler.java`, `EntityBearNeutral.java`, `HeadType`, `IEntityBuilder`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `ConfigBuilder`, `IContainerItem.java`, `Builder`, `BiomeTypes.java`, `BiomeListBuilder`, `SafePlatform`, `AbstractEntityBuilderContainable`, `IVariant`, `ModelDeer.java`, `ModelPheasant.java`, `ModelSquirrel.java`, `AttackPlayerGoal`, `ModelWhaleNorthernBottlenose.java`, `ConfigType`, `EntityTypeContainer.java`, `ModelWhalePilot.java`, `CustomConfigurationInit`, `EntityVariant`, `IMDDataComponents`, `GenericSkullBlock.java`, `EntityGiantSquid.java`, `SuperCallApplyRotations`, `BiomeTypes.java`, `FollowParentGoalButNotStupid`, `IMDLibClient.java`, `.onPickupSuccess`, `EntityTameableBetterAnimalsPlus`, `ModEntities.java`, `.init`, `EntityTameableFlying`, `ModNetwork.java`, `.getAmbientSound`, `ClientConfigurationPacket`, `.playStepSound`, `.createNavigation`, `.playStepSound`, `EntityHorseshoeCrab.java`, `EntityCrab`, `IHaveHunger`, `IContainerEntity`, `EntityAIEatGrassCustom`, `Builder`?**
  _High betweenness centrality (0.136) - this node is a cross-community bridge._
- **Why does `ModelBAP` connect `ModelBAP` to `ModelCrocodile`, `LayerEyesCondition.java`, `EntityDeer.java`, `SuperCallApplyRotations`, `EntityWaterMobPathingWithTypes`, `AbstractEntityBuilder`, `ISelectiveVariantTypes`, `ModelLammergeier`, `IContainerEntity`, `ModelCrab`, `ModelArapaima`, `ModelBarracuda`, `EntityAnimalWithTypes`, `ModelNautilus`, `ModelPiranha`, `ClientConfigurationPacket`, `EntityTypeDefinition.java`, `IMDDataComponents`, `LammerMoveHelper`, `ModelGreatWhiteShark`, `ModelBear`, `ModelGreenlandShark`, `ModelHammerheadShark`, `ModelMakoShark`, `ModelTigerShark`, `ModelWhaleShark.java`, `ModelWhiteTipShark`, `EntityShark.java`, `ModelBadger`, `ModMathHelper.java`, `EntityCrabLikeBase`, `ModelPheasant.java`, `ModelWhaleBlue.java`, `ModelWhaleCuviers.java`, `AttackPlayerGoal`, `ModelWhaleFalseKiller.java`, `ConfigType`, `EntityTypeContainer.java`, `ModelWhaleNarwhal.java`, `RenderLayer`, `.registerPlacement`, `ModelWhaleRight.java`, `ModelWhaleSperm.java`, `EntityWaterMobPathingWithSelectiveTypes`, `AIRandomFly`, `.getBreedOffspring`, `BlackBearVariant`, `.getAttributeBuilder`, `ModEntities.java`, `ModelReindeer`, `.getAmbientSound`, `IMDDataComponents`, `EntityAnimalWithSelectiveTypes`, `ModelCrayfish`, `ModelHorseshoeCrab`, `IMDBiomeModifier.java`, `EntityUtil.java`, `ModelTarantula`, `ModelAlligator`?**
  _High betweenness centrality (0.132) - this node is a cross-community bridge._
- **Why does `IVariantTypes` connect `FollowParentGoalButNotStupid` to `Builder`, `IMDLib.java`, `IHaveHunger`, `EntityLammergeier.java`, `EntityWaterMobBucketable`, `EntityGazelle`, `AbstractEntityBuilderContainable`, `.playStepSound`, `ImplRenderer.java`, `BiomeListBuilder`, `IContainerItem.java`, `.ReplacementConfig`, `CustomConfigurationInit`, `ModSpawnEggItem`, `ConfigBuilder`, `GenericSkullBlock.java`, `EntityUtil.java`?**
  _High betweenness centrality (0.080) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.1225071225071225 - nodes in this community are weakly interconnected._
- **Should `IMDLib.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06875 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._