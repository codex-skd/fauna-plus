# Graph Report - 1.21.1  (2026-11-30)

## Corpus Check
- 246 files · ~112,734 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 3484 nodes · 7649 edges · 158 communities (149 shown, 9 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 154 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f125918d`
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
- EntityUtil.java

## God Nodes (most connected - your core abstractions)
1. `EntityTypeContainer` - 159 edges
2. `ModelBAP` - 88 edges
3. `EntityReindeer` - 77 edges
4. `IVariant` - 73 edges
5. `HeadType` - 59 edges
6. `EntityTypeContainerContainable` - 58 edges
7. `ModEntities` - 49 edges
8. `EntityButterfly` - 48 edges
9. `EntityLammergeier` - 44 edges
10. `Builder` - 43 edges

## Surprising Connections (you probably didn't know these)
- `FaunaPlus` --references--> `TabSupplier`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/FaunaPlus.java → src/main/java/com/skd/faunaplus/imdlib/util/registry/CreativeTabRegistry.java
- `ModelBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelAlligator` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelAlligator.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelArapaima` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelArapaima.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBadger` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBadger.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java

## Import Cycles
- None detected.

## Communities (158 total, 9 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.14
Nodes (13): ApplyRotations, ImplRenderer, BlockPos, MultiBufferSource, Override, Pair, PoseStack, RenderType (+5 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.07
Nodes (28): DislikeTargetGoal, EntityGoose, FindItemsGoal, BlockPos, CompoundTag, DamageSource, DifficultyInstance, Entity (+20 more)

### Community 2 - "IVariant"
Cohesion: 0.06
Nodes (36): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSongbird, LayerDefinition, ModelPart (+28 more)

### Community 3 - "EntityBadger.java"
Cohesion: 0.06
Nodes (42): Block, BlockGetter, CollisionContext, DirectionProperty, EntityRenderer, FluidState, Mirror, RenderShape (+34 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.10
Nodes (20): BlockEntity, BlockEntityRenderer, BlockEntityType, HeadBlockEntity, Block, BlockPos, BlockState, Direction (+12 more)

### Community 5 - "AnimalSkullBlock"
Cohesion: 0.09
Nodes (18): EntityCoyote, AgeableMob, BlockPos, BlockState, Builder, CompoundTag, DamageSource, EntityDataAccessor (+10 more)

### Community 6 - "EntityDeer.java"
Cohesion: 0.07
Nodes (25): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelDeer, EntityDeer, EntityDeerVariant (+17 more)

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
Nodes (8): GenericSkullBlock, ItemBlockHeadType, Override, HeadType, Block, Pair, ResourceLocation, RegistrySupplier

### Community 14 - "EntityAIEatGrassCustom"
Cohesion: 0.07
Nodes (19): EntityAIEatGrassCustom, BlockPos, BlockState, Level, Mob, Override, EntityMoose, DamageSource (+11 more)

### Community 15 - "EntityBearNeutral"
Cohesion: 0.15
Nodes (6): EntityBearNeutral, CompoundTag, DamageSource, ItemStack, Override, SoundEvent

### Community 16 - "IEntityBuilder"
Cohesion: 0.10
Nodes (8): IEntityBuilder, Biome, Builder, MobCategory, ResourceKey, SpawnPlacementType, SpawnPredicate, Types

### Community 17 - "EntityRegistrarHandler.java"
Cohesion: 0.15
Nodes (8): EntityAttributeCreationEvent, RegisterSpawnPlacementsEvent, EntityRegistrarHandler, EntityFactory, EntityType, Mob, MobCategory, SuppressWarnings

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.08
Nodes (23): Cube, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGoose, LayerDefinition (+15 more)

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.07
Nodes (28): LightningBolt, MoveToBlockGoal, EntityAIEatBerries, BlockPos, LevelReader, Override, PathfinderMob, BoarAIEatCrops (+20 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.17
Nodes (6): SpawnerData, EntityConfiguration, EntityTypeContainer, Biome, EntityDataAccessor, ResourceKey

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
Cohesion: 0.14
Nodes (9): EntityModel, ModelPart, ModelBAP, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer (+1 more)

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.23
Nodes (12): ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, InteractionResult, Nullable, Override (+4 more)

### Community 28 - "ConfigBuilder"
Cohesion: 0.14
Nodes (4): CommonConfigAPI, MinecraftServer, ConfigBuilder, MinecraftServer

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
Cohesion: 0.11
Nodes (14): Builder, HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON, BlockPos, BlockState (+6 more)

### Community 33 - "TabSupplier"
Cohesion: 0.22
Nodes (9): BuildCreativeModeTabContentsEvent, Item, Block, CreativeModeTab, CreativeTabRegistry, CreativeModeTab, IEventBus, Item (+1 more)

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.19
Nodes (9): ModConfigSpec, ConfigType, CLIENT, COMMON, SERVER, ConfigBuilderForge, Builder, MinecraftServer (+1 more)

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.21
Nodes (7): FMLClientSetupEvent, FaunaPlusClient, IEventBus, RegisterRenderers, EntityRendererProvider, EntityType, RenderFactory

### Community 36 - "IHaveHunger"
Cohesion: 0.08
Nodes (27): EntityTameableFlyingWithTypes, BlockPos, BlockState, Builder, CompoundTag, DamageSource, Entity, EntityDataAccessor (+19 more)

### Community 37 - "ModelReplacementHandler"
Cohesion: 0.15
Nodes (11): EntityRendererProvider, EntityType, FunctionalInterface, Logger, Pair, SuppressWarnings, ModelReplacementHandler, OverridesConfiguration (+3 more)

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
Nodes (17): PlayerRideableJumping, SoundType, AgeableMob, BlockPos, BlockState, DifficultyInstance, Entity, EntityDataAccessor (+9 more)

### Community 44 - "ModelBadger"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBadger

### Community 45 - "ModelDeer.java"
Cohesion: 0.09
Nodes (15): EntitySaltwaterEel, EntityType, Level, LivingEntity, Override, SoundEvent, EntityEelBase, Entity (+7 more)

### Community 46 - "ModelMoose.java"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelMoose

### Community 47 - "ModelPheasant.java"
Cohesion: 0.09
Nodes (21): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelPheasant, EntityPheasant, BlockPos (+13 more)

### Community 48 - "ModelSquirrel.java"
Cohesion: 0.11
Nodes (15): EntityArapaima, CompoundTag, DifficultyInstance, EntityType, InteractionHand, InteractionResult, Level, LivingEntity (+7 more)

### Community 49 - "HeadType.java"
Cohesion: 0.12
Nodes (7): Animal, EntityReindeer, Builder, Component, DamageSource, LivingEntity, Override

### Community 50 - "AttackPlayerGoal"
Cohesion: 0.05
Nodes (32): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelDragonfly, EntityDragonfly, BlockPos (+24 more)

### Community 51 - ".ReplacementConfig"
Cohesion: 0.11
Nodes (9): AIMeleeAttack, EntityLammergeier, Builder, Entity, LivingEntity, MoveControl, MoveFunction, Override (+1 more)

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
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCoyote

### Community 57 - ".HeadType"
Cohesion: 0.14
Nodes (10): Loading, IMDLib, MinecraftServer, Registry, ResourceKey, IEventBus, Registry, ResourceKey (+2 more)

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
Nodes (4): BearHurtByTargetGoal, BearMeleeAttackGoal, LivingEntity, Mob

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
Nodes (12): EntityAnimalWithTypes, AgeableMob, Builder, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType (+4 more)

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
Nodes (4): PanicGoal, AttackPlayerGoal, BearPanicGoal, Player

### Community 79 - "FollowParentGoalButNotStupid"
Cohesion: 0.17
Nodes (10): IVariantTypes, CompoundTag, LevelAccessor, MobSpawnType, Nullable, ResourceLocation, SpawnGroupData, TypeData (+2 more)

### Community 80 - "IMDLibClient.java"
Cohesion: 0.11
Nodes (15): EntityBarracuda, CompoundTag, DifficultyInstance, EntityType, InteractionHand, InteractionResult, Level, LivingEntity (+7 more)

### Community 81 - ".mobInteract"
Cohesion: 0.33
Nodes (4): InteractionHand, InteractionResult, ItemStack, Player

### Community 82 - ".getAmbientSound"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelFeralWolf

### Community 83 - "HurtByTargetGoal"
Cohesion: 0.20
Nodes (8): NearestAttackableTargetGoal, HungerNearestAttackableTargetGoal, LivingEntity, Override, LivingEntity, Mob, Override, PeacefulNearestAttackableTargetGoal

### Community 84 - "CustomConfigurationInit"
Cohesion: 0.16
Nodes (7): BlockLightLevel, Builder, HandleRotation, EntityRendererProvider, FunctionalInterface, PreRenderCallback, RenderDef

### Community 85 - ".onPickupSuccess"
Cohesion: 0.43
Nodes (5): IBucketable, InteractionHand, ItemStack, Override, Player

### Community 86 - "RegistrarManager"
Cohesion: 0.12
Nodes (5): Deprecated, ImmutableList, EntityVariantList, Deprecated, ImmutableList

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
Nodes (4): MeleeAttackGoal, AttackPlayerGoal, BearMeleeAttackGoal, Player

### Community 91 - "EntityTameableBetterAnimalsPlus"
Cohesion: 0.08
Nodes (29): RangedAttackMob, Spider, EntityTarantula, Biome, Builder, CompoundTag, DifficultyInstance, EntityType (+21 more)

### Community 92 - "AIMeleeAttack"
Cohesion: 0.26
Nodes (7): DeferredRegister, IEventBus, Registry, ResourceKey, ResourceLocation, SuppressWarnings, Registrar

### Community 94 - "EntityAIFollowOwnerFlying"
Cohesion: 0.24
Nodes (6): Goal, EntityAIFollowOwnerFlying, FlyingPathNavigation, Level, LivingEntity, Override

### Community 95 - "ModEntities.java"
Cohesion: 0.23
Nodes (8): BiomeModifier, Holder, MapCodec, Phase, IMDBiomeModifier, Biome, IEventBus, Override

### Community 96 - "Goal"
Cohesion: 0.33
Nodes (4): FollowParentGoalButNotStupid, Animal, Mob, Override

### Community 97 - "ModelLammergeier"
Cohesion: 0.13
Nodes (15): EntityCrabLikeBase, BlockPos, Builder, Entity, EntityType, InteractionHand, InteractionResult, ItemStack (+7 more)

### Community 98 - "FaunaPlus.java"
Cohesion: 0.21
Nodes (6): ModelLayerLocation, RegisterLayerDefinitions, Context, EntityModel, ModelPart, ModelContainer

### Community 99 - ".init"
Cohesion: 0.14
Nodes (12): EntityPiranha, CompoundTag, DamageSource, DifficultyInstance, Entity, EntityType, Level, MobSpawnType (+4 more)

### Community 100 - "EntityTypeContainer.java"
Cohesion: 0.17
Nodes (9): EntityCrocidilian, AgeableMob, EntityType, ItemStack, Level, Override, PathNavigation, ServerLevel (+1 more)

### Community 101 - "EntityTameableFlying"
Cohesion: 0.07
Nodes (30): FlyingAnimal, EntityHoatzin, AgeableMob, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance (+22 more)

### Community 102 - "ModNetwork.java"
Cohesion: 0.33
Nodes (7): DefaultDispenseItemBehavior, SpawnEggItem, Component, EntityType, ItemStack, Override, ModSpawnEggItem

### Community 103 - "EntityLammergeier.java"
Cohesion: 0.24
Nodes (7): DamageSource, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack, Player

### Community 104 - ".getAmbientSound"
Cohesion: 0.05
Nodes (29): JumpGoal, EntityFlyingFish, FlyingFishFlyGoal, BlockPos, EntityType, Level, Override, SoundEvent (+21 more)

### Community 105 - "ClientConfigurationPacket"
Cohesion: 0.17
Nodes (12): EntityCrayfish, BlockPos, DifficultyInstance, EntityType, ItemStack, Level, LevelAccessor, MobSpawnType (+4 more)

### Community 106 - "AILanding"
Cohesion: 0.42
Nodes (3): AILanding, BlockPos, Level

### Community 107 - "LammerMoveHelper"
Cohesion: 0.15
Nodes (10): MoveControl, HybridMoveController, Mob, Override, Override, Vec3, LammerMoveHelper, Override (+2 more)

### Community 108 - ".playStepSound"
Cohesion: 0.21
Nodes (7): BlockPos, EntityType, LazyLoadedValue, MobSpawnType, RandomSource, ServerLevelAccessor, SuppressWarnings

### Community 109 - ".createNavigation"
Cohesion: 0.18
Nodes (9): EntityNautilus, DamageSource, EntityType, Level, MovementEmission, Override, PathNavigation, SoundEvent (+1 more)

### Community 110 - ".playStepSound"
Cohesion: 0.11
Nodes (17): CustomPacketPayload, FriendlyByteBuf, Mod, ModContainer, PlayerLoggedInEvent, RegisterPayloadHandlersEvent, FaunaPlus, CreativeModeTab (+9 more)

### Community 111 - "EntityHorseshoeCrab.java"
Cohesion: 0.29
Nodes (4): HurtByTargetGoal, BearHurtByTargetGoal, LivingEntity, Mob

### Community 112 - "EntityCrab"
Cohesion: 0.23
Nodes (3): EntityCrab, Builder, Override

### Community 113 - "EntityCrab.java"
Cohesion: 0.29
Nodes (4): EfficientMoveTowardsTargetGoal, LivingEntity, Override, PathfinderMob

### Community 114 - "IHaveHunger"
Cohesion: 0.06
Nodes (33): AIMoveRandom, EntityJellyfish, Builder, Component, CompoundTag, DamageSource, DifficultyInstance, EntityDataAccessor (+25 more)

### Community 115 - "IContainerEntity"
Cohesion: 0.21
Nodes (7): EntityTameableBetterAnimalsPlus, EntityType, Item, Level, LivingEntity, Override, TamableAnimal

### Community 116 - "Builder"
Cohesion: 0.17
Nodes (8): AbstractEntityBuilderBAPTameable, Builder, EntityTypeContainerBAPTameable, EntityFactory, Override, TameableEntityTypeDefinition, Builder, EntityFactory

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
Cohesion: 0.20
Nodes (10): EntityWaterMobWithTypes, Builder, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType, Override (+2 more)

### Community 124 - "ModelTarantula"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelJellyfish

### Community 125 - "EntityAIEatGrassCustom"
Cohesion: 0.21
Nodes (9): EntityHorseshoeCrab, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType, Override, ServerLevelAccessor (+1 more)

### Community 126 - "Builder"
Cohesion: 0.10
Nodes (17): EntityWaterMobPathingWithTypes, Builder, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType, Override (+9 more)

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
Cohesion: 0.22
Nodes (8): EntityAlligator, EntityType, Level, Override, EntityType, Mob, ModEntities, EntityRegistrarHandlerBAP

### Community 133 - "HungerNonTamedTargetGoal.java"
Cohesion: 0.38
Nodes (4): NonTameRandomTargetGoal, HungerNonTamedTargetGoal, LivingEntity, Override

### Community 134 - "Strategy"
Cohesion: 0.40
Nodes (5): Strategy, CONDITION, MAPPER, MAPPER_CONDITION, SINGLE

### Community 135 - "SuperCallApplyRotations"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelLamprey

### Community 136 - "EntityWaterMobBucketable"
Cohesion: 0.21
Nodes (9): EntityWaterMobBucketable, Builder, CompoundTag, EntityType, InteractionHand, InteractionResult, Level, Override (+1 more)

### Community 137 - "EntityWaterMobPathingBucketable"
Cohesion: 0.21
Nodes (9): EntityWaterMobPathingBucketable, Builder, CompoundTag, EntityType, InteractionHand, InteractionResult, Level, Override (+1 more)

### Community 138 - "EntityWaterMobPathingWithTypes"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSquirrel

### Community 139 - "EntityCrab.java"
Cohesion: 0.19
Nodes (10): AIHurtByTarget, DifficultyInstance, EntityDataAccessor, EntityType, Level, LivingEntity, Mob, MobSpawnType (+2 more)

### Community 140 - "ISelectiveVariantTypes"
Cohesion: 0.31
Nodes (5): EntityFreshwaterEel, EntityType, Level, Override, SoundEvent

### Community 141 - "ModelLammergeier"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelLammergeier

### Community 142 - ".HeadType"
Cohesion: 0.24
Nodes (4): Builder, EntityFactory, Override, Builder

### Community 143 - "IContainerEntity"
Cohesion: 0.26
Nodes (4): IContainerEntity, EntityType, SuppressWarnings, Builder

### Community 144 - "ModelCrab"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCrab

### Community 145 - "EntityWaterMobPathing"
Cohesion: 0.28
Nodes (7): EntityWaterMobPathing, EntityType, Level, Override, PathNavigation, Vec3, WaterAnimal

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
Cohesion: 0.33
Nodes (3): CustomConfigurationInit, CustomConfigurationLoad, FunctionalInterface

### Community 152 - "ClientConfigurationPacket"
Cohesion: 0.32
Nodes (4): EventBusSubscriber, IMDLibClient, RegisterRenderers, SubscribeEvent

### Community 153 - "AgeableTypeData"
Cohesion: 0.36
Nodes (3): AgeableMobGroupData, AgeableTypeData, Override

### Community 155 - "IMDDataComponents"
Cohesion: 0.48
Nodes (3): DataComponentType, IMDDataComponents, DeferredHolder

### Community 158 - "EntityUtil.java"
Cohesion: 0.53
Nodes (4): EntityUtil, AgeableMob, MobSpawnType, SpawnGroupData

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **9 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `EntityCrocodile.java`, `IMDLib.java`, `IVariant`, `EntityAlligator.java`, `EntityDeer.java`, `EntitySquirrel.java`, `EntityPheasant`, `IEntityTypeDefinition`, `EntityCrab.java`, `ISelectiveVariantTypes`, `AbstractEntityBuilder`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `.HeadType`, `EntityRegistrarHandler.java`, `HeadType`, `EntityBearNeutral.java`, `IContainerEntity`, `IEntityBuilder`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `ConfigBuilder`, `IContainerItem.java`, `Builder`, `BiomeTypes.java`, `BiomeListBuilder`, `AbstractEntityBuilderContainable`, `ModelDeer.java`, `ModelPheasant.java`, `ModelSquirrel.java`, `HeadType.java`, `AttackPlayerGoal`, `ConfigType`, `EntityTypeContainer.java`, `CustomConfigurationInit`, `SuperCallApplyRotations`, `BiomeTypes.java`, `IMDLibClient.java`, `RegistrarManager`, `EntityTameableBetterAnimalsPlus`, `ModEntities.java`, `.init`, `EntityTameableFlying`, `ModNetwork.java`, `.getAmbientSound`, `ClientConfigurationPacket`, `.playStepSound`, `.createNavigation`, `.playStepSound`, `EntityCrab`, `IHaveHunger`, `IContainerEntity`, `Builder`, `EntityAIEatGrassCustom`?**
  _High betweenness centrality (0.164) - this node is a cross-community bridge._
- **Why does `IVariantTypes` connect `FollowParentGoalButNotStupid` to `Builder`, `IMDLib.java`, `Builder`, `IHaveHunger`, `EntityLammergeier.java`, `EntityUtil.java`, `EntityGazelle`, `AbstractEntityBuilderContainable`, `EntityTameableBetterAnimalsPlus`, `IContainerEntity`, `HeadType.java`, `.ReplacementConfig`, `CustomConfigurationInit`, `ModSpawnEggItem`, `IContainerItem.java`, `Builder`?**
  _High betweenness centrality (0.107) - this node is a cross-community bridge._
- **Why does `ModelBAP` connect `ModelBAP` to `ModelCrocodile`, `IVariant`, `EntityDeer.java`, `SuperCallApplyRotations`, `EntityWaterMobPathingWithTypes`, `AbstractEntityBuilder`, `ModelLammergeier`, `ModelCrab`, `ModelArapaima`, `ModelBarracuda`, `EntityAnimalWithTypes`, `ModelNautilus`, `ModelPiranha`, `ModelBear`, `ModelBadger`, `ModelMoose.java`, `ModelPheasant.java`, `AttackPlayerGoal`, `ConfigType`, `EntityTypeContainer.java`, `.registerPlacement`, `IMDDataComponents`, `.getAttributeBuilder`, `ModEntities.java`, `ModelReindeer`, `.getAmbientSound`, `IMDDataComponents`, `EntityAnimalWithSelectiveTypes`, `ModelCrayfish`, `ModelHorseshoeCrab`, `IMDBiomeModifier.java`, `EntityUtil.java`, `ModelTarantula`, `ModelAlligator`?**
  _High betweenness centrality (0.099) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.14333333333333334 - nodes in this community are weakly interconnected._
- **Should `IMDLib.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06875 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.05662862159789289 - nodes in this community are weakly interconnected._