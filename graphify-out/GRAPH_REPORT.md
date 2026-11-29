# Graph Report - 1.21.1  (2026-11-29)

## Corpus Check
- 168 files · ~83,348 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 2628 nodes · 5836 edges · 125 communities (117 shown, 8 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 144 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `664500a5`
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
- ModelCrab
- ModelCrayfish
- ModelHorseshoeCrab
- AgeableTypeData
- HungerNonTamedTargetGoal.java
- EntityUtil.java
- .createNavigation
- EntityTameableWithSelectiveTypes
- .playStepSound

## God Nodes (most connected - your core abstractions)
1. `EntityTypeContainer` - 130 edges
2. `EntityReindeer` - 77 edges
3. `IVariant` - 69 edges
4. `ModelBAP` - 60 edges
5. `HeadType` - 59 edges
6. `EntityLammergeier` - 44 edges
7. `Builder` - 43 edges
8. `AbstractEntityBuilder` - 40 edges
9. `EntityFeralWolf` - 39 edges
10. `EntityCoyote` - 38 edges

## Surprising Connections (you probably didn't know these)
- `FaunaPlus` --references--> `TabSupplier`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/FaunaPlus.java → src/main/java/com/skd/faunaplus/imdlib/util/registry/CreativeTabRegistry.java
- `ModelBear` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBear.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBadger` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBadger.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBoar` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBoar.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java
- `ModelBobbitWorm` --inherits--> `ModelBAP`  [EXTRACTED]
  src/main/java/com/skd/faunaplus/client/model/entity/ModelBobbitWorm.java → src/main/java/com/skd/faunaplus/client/model/abstracts/ModelBAP.java

## Import Cycles
- None detected.

## Communities (125 total, 8 thin omitted)

### Community 0 - "Builder"
Cohesion: 0.05
Nodes (36): MobRenderer, ModelLayerLocation, BaseRenderer, Context, ApplyRotations, BlockLightLevel, Builder, HandleRotation (+28 more)

### Community 1 - "IMDLib.java"
Cohesion: 0.07
Nodes (28): ItemEntity, DislikeTargetGoal, EntityGoose, FindItemsGoal, BlockPos, CompoundTag, DamageSource, DifficultyInstance (+20 more)

### Community 2 - "IVariant"
Cohesion: 0.06
Nodes (36): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelSongbird, LayerDefinition, ModelPart (+28 more)

### Community 3 - "EntityBadger.java"
Cohesion: 0.06
Nodes (39): Block, BlockGetter, CollisionContext, DirectionProperty, Enemy, FluidState, HitResult, Mirror (+31 more)

### Community 4 - "HeadBlockEntity"
Cohesion: 0.10
Nodes (20): BlockEntity, BlockEntityRenderer, BlockEntityType, HeadBlockEntity, Block, BlockPos, BlockState, Direction (+12 more)

### Community 5 - "AnimalSkullBlock"
Cohesion: 0.15
Nodes (6): EntityCoyote, Builder, CompoundTag, DamageSource, Override, SoundEvent

### Community 6 - "EntityDeer.java"
Cohesion: 0.09
Nodes (19): EntityDeer, EntityDeerVariant, BlockPos, BlockState, DamageSource, DifficultyInstance, Entity, EntityType (+11 more)

### Community 7 - "EntityTypeDefinition"
Cohesion: 0.09
Nodes (9): EntityTypeDefinition, Biome, EntityFactory, MobCategory, Override, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 8 - "EntitySquirrel.java"
Cohesion: 0.11
Nodes (19): EntitySquirrel, AgeableMob, Biome, BlockPos, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+11 more)

### Community 9 - "EntityPheasant"
Cohesion: 0.09
Nodes (24): EntityQuetzal, AgeableMob, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance, EntityDataAccessor (+16 more)

### Community 10 - "IEntityTypeDefinition"
Cohesion: 0.06
Nodes (9): IEntityTypeDefinition, Biome, Builder, EntityFactory, MobCategory, ResourceKey, SpawnPlacementType, SpawnPredicate (+1 more)

### Community 11 - "AbstractEntityBuilder"
Cohesion: 0.08
Nodes (23): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelTurkey, EntityTurkey, BlockPos (+15 more)

### Community 12 - "IContainable"
Cohesion: 0.21
Nodes (8): IContainable, Builder, CompoundTag, InteractionHand, Item, ItemStack, Mob, Player

### Community 13 - "HeadType"
Cohesion: 0.13
Nodes (10): GenericSkullBlock, ItemBlockHeadType, Block, CreativeModeTab, Override, HeadType, Mob, Pair (+2 more)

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
Cohesion: 0.12
Nodes (11): EntityAttributeCreationEvent, RegisterSpawnPlacementsEvent, EntityRegistrarHandler, EntityFactory, EntityType, Mob, MobCategory, SuppressWarnings (+3 more)

### Community 18 - "EntityAnimalWithTypes"
Cohesion: 0.12
Nodes (17): Cube, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelGoose, GooseItemLayerRenderer (+9 more)

### Community 19 - "EntityBearNeutral.java"
Cohesion: 0.07
Nodes (28): LightningBolt, MoveToBlockGoal, PathfinderMob, EntityAIEatBerries, BlockPos, LevelReader, Override, BoarAIEatCrops (+20 more)

### Community 20 - "EntityTypeContainer"
Cohesion: 0.11
Nodes (13): SpawnerData, EntityConfiguration, EntityTypeContainer, Biome, BlockPos, EntityDataAccessor, EntityType, LazyLoadedValue (+5 more)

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
Cohesion: 0.13
Nodes (9): EntityModel, ModelPart, ModelBAP, LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer (+1 more)

### Community 27 - "ItemBlockSkull.java"
Cohesion: 0.19
Nodes (13): Item, ItemBlockSkull, Block, BlockPlaceContext, BlockState, CreativeModeTab, InteractionResult, Nullable (+5 more)

### Community 28 - "ConfigBuilder"
Cohesion: 0.14
Nodes (4): CommonConfigAPI, MinecraftServer, ConfigBuilder, MinecraftServer

### Community 29 - "IContainerItem.java"
Cohesion: 0.15
Nodes (12): DataComponentType, IContainerItem, BlockPos, Component, EntityType, ItemStack, Level, Mob (+4 more)

### Community 30 - "ModelBear"
Cohesion: 0.20
Nodes (8): ModelPart, Override, PoseStack, VertexConsumer, ModelBear, LayerDefinition, ModelPart, ModelBlackBear

### Community 31 - "EntityVariantList"
Cohesion: 0.10
Nodes (21): Biome, BlockPos, BlockState, DifficultyInstance, Entity, EntityDataAccessor, EntityType, InteractionHand (+13 more)

### Community 32 - "Builder"
Cohesion: 0.10
Nodes (15): Builder, HeadIDMapping, CUSTOM, NAMES, NUMBERS, SINGLETON, BlockPos, BlockState (+7 more)

### Community 33 - "TabSupplier"
Cohesion: 0.38
Nodes (6): BuildCreativeModeTabContentsEvent, CreativeTabRegistry, CreativeModeTab, IEventBus, Item, TabSupplier

### Community 34 - "ConfigBuilderForge"
Cohesion: 0.16
Nodes (10): Loading, ModConfigSpec, ConfigType, CLIENT, COMMON, SERVER, ConfigBuilderForge, Builder (+2 more)

### Community 35 - "FaunaPlusClient.java"
Cohesion: 0.20
Nodes (7): RegisterLayerDefinitions, FaunaPlusClient, IEventBus, RegisterRenderers, EntityRendererProvider, EntityType, RenderFactory

### Community 36 - "IHaveHunger"
Cohesion: 0.14
Nodes (15): EntityTameableFlyingWithTypes, BlockPos, BlockState, Builder, CompoundTag, DamageSource, Entity, EntityDataAccessor (+7 more)

### Community 37 - "ModelReplacementHandler"
Cohesion: 0.14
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
Cohesion: 0.11
Nodes (16): PanicGoal, PlayerRideableJumping, SoundType, BlockPos, BlockState, Component, DifficultyInstance, Entity (+8 more)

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
Cohesion: 0.15
Nodes (3): Builder, DamageSource, Override

### Community 50 - "AttackPlayerGoal"
Cohesion: 0.23
Nodes (5): AbstractEntityBuilderBAPTameable, Builder, EntityFactory, Override, TameableEntityTypeDefinition

### Community 51 - ".ReplacementConfig"
Cohesion: 0.13
Nodes (6): AIRandomFly, EntityLammergeier, Builder, MoveControl, Override, SoundEvent

### Community 52 - "ConfigType"
Cohesion: 0.07
Nodes (22): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelBobbitWorm, EntityBobbitWorm, Block (+14 more)

### Community 53 - "EntityTypeContainer.java"
Cohesion: 0.24
Nodes (7): DeferredRegister, IEventBus, Registry, ResourceKey, ResourceLocation, SuppressWarnings, Registrar

### Community 54 - "HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26"
Cohesion: 0.25
Nodes (7): Estado, HANDOFF Fauna Plus (NeoForge 1.21.1) — 2026-11-26, Hecho, Pendiente, Restricciones activas, Rutas clave, Siguiente paso

### Community 55 - "CustomConfigurationInit"
Cohesion: 0.14
Nodes (15): HurtByTargetGoal, BearHurtByTargetGoal, BlackBearVariant, AgeableMob, DifficultyInstance, Entity, EntityType, Level (+7 more)

### Community 56 - ".registerPlacement"
Cohesion: 0.24
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCoyote

### Community 57 - ".HeadType"
Cohesion: 0.13
Nodes (10): IMDLib, MinecraftServer, Registry, ResourceKey, Block, IEventBus, Registry, ResourceKey (+2 more)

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
Cohesion: 0.24
Nodes (7): BiomeModifier, MapCodec, Phase, IMDBiomeModifier, Biome, IEventBus, Override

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
Cohesion: 0.21
Nodes (8): IVariantTypes, CompoundTag, LevelAccessor, MobSpawnType, Nullable, ResourceLocation, SpawnGroupData, TypeData

### Community 80 - "IMDLibClient.java"
Cohesion: 0.32
Nodes (4): EventBusSubscriber, IMDLibClient, RegisterRenderers, SubscribeEvent

### Community 81 - ".mobInteract"
Cohesion: 0.28
Nodes (4): InteractionHand, InteractionResult, ItemStack, Player

### Community 82 - ".getAmbientSound"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelFeralWolf

### Community 83 - "HurtByTargetGoal"
Cohesion: 0.20
Nodes (8): NearestAttackableTargetGoal, HungerNearestAttackableTargetGoal, LivingEntity, Override, LivingEntity, Mob, Override, PeacefulNearestAttackableTargetGoal

### Community 84 - "CustomConfigurationInit"
Cohesion: 0.08
Nodes (24): EntityCrayfish, BlockPos, DifficultyInstance, EntityType, ItemStack, Level, LevelAccessor, MobSpawnType (+16 more)

### Community 85 - ".onPickupSuccess"
Cohesion: 0.43
Nodes (5): IBucketable, InteractionHand, ItemStack, Override, Player

### Community 86 - "RegistrarManager"
Cohesion: 0.12
Nodes (8): Deprecated, ImmutableList, EntityVariantList, Deprecated, ImmutableList, IVariant, Entity, ResourceLocation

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
Cohesion: 0.22
Nodes (7): EntityTameableBetterAnimalsPlus, EntityType, Item, Level, LivingEntity, Override, TamableAnimal

### Community 92 - "AIMeleeAttack"
Cohesion: 0.19
Nodes (4): AIMeleeAttack, Entity, LivingEntity, MoveFunction

### Community 93 - "Builder"
Cohesion: 0.13
Nodes (6): EntityFeralWolf, Builder, CompoundTag, DamageSource, Override, SoundEvent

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
Cohesion: 0.13
Nodes (15): EntityCrabLikeBase, BlockPos, Builder, Entity, EntityType, InteractionHand, InteractionResult, ItemStack (+7 more)

### Community 98 - "FaunaPlus.java"
Cohesion: 0.31
Nodes (8): Mod, ModContainer, FaunaPlus, CreativeModeTab, DeferredHolder, DeferredRegister, IEventBus, Logger

### Community 99 - ".init"
Cohesion: 0.16
Nodes (6): Animal, EntityReindeer, AgeableMob, LivingEntity, ServerLevel, Vec3

### Community 100 - "EntityTypeContainer.java"
Cohesion: 0.23
Nodes (12): Holder, EntityAnimalWithSelectiveTypes, EntityType, Level, ISelectiveVariantTypes, Biome, LevelAccessor, MobSpawnType (+4 more)

### Community 101 - "EntityTameableFlying"
Cohesion: 0.07
Nodes (30): FlyingAnimal, EntityHoatzin, AgeableMob, BlockPos, BlockState, Builder, DamageSource, DifficultyInstance (+22 more)

### Community 102 - "ModNetwork.java"
Cohesion: 0.15
Nodes (9): CustomPacketPayload, FriendlyByteBuf, PlayerLoggedInEvent, RegisterPayloadHandlersEvent, ClientConfigurationPacket, Override, IEventBus, ModNetwork (+1 more)

### Community 103 - "EntityLammergeier.java"
Cohesion: 0.24
Nodes (7): DamageSource, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack, Player

### Community 105 - "ClientConfigurationPacket"
Cohesion: 0.18
Nodes (12): EntityTameableWithTypes, AgeableMob, Builder, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType (+4 more)

### Community 106 - "AILanding"
Cohesion: 0.42
Nodes (3): AILanding, BlockPos, Level

### Community 107 - "LammerMoveHelper"
Cohesion: 0.39
Nodes (4): MoveControl, Override, Vec3, LammerMoveHelper

### Community 108 - ".playStepSound"
Cohesion: 0.18
Nodes (4): CustomConfigurationInit, CustomConfigurationLoad, FunctionalInterface, Nullable

### Community 110 - ".playStepSound"
Cohesion: 0.16
Nodes (10): AgeableMob, EntityDataAccessor, EntityType, InteractionHand, InteractionResult, ItemStack, Level, LivingEntity (+2 more)

### Community 111 - "EntityHorseshoeCrab.java"
Cohesion: 0.21
Nodes (9): EntityHorseshoeCrab, CompoundTag, DifficultyInstance, EntityType, Level, MobSpawnType, Override, ServerLevelAccessor (+1 more)

### Community 112 - "EntityCrab"
Cohesion: 0.23
Nodes (3): EntityCrab, Builder, Override

### Community 113 - "EntityCrab.java"
Cohesion: 0.19
Nodes (10): AIHurtByTarget, DifficultyInstance, EntityDataAccessor, EntityType, Level, LivingEntity, Mob, MobSpawnType (+2 more)

### Community 115 - "IContainerEntity"
Cohesion: 0.26
Nodes (4): IContainerEntity, EntityType, SuppressWarnings, Builder

### Community 116 - "ModelCrab"
Cohesion: 0.26
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCrab

### Community 117 - "ModelCrayfish"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelCrayfish

### Community 118 - "ModelHorseshoeCrab"
Cohesion: 0.27
Nodes (6): LayerDefinition, ModelPart, Override, PoseStack, VertexConsumer, ModelHorseshoeCrab

### Community 119 - "AgeableTypeData"
Cohesion: 0.36
Nodes (3): AgeableMobGroupData, AgeableTypeData, Override

### Community 120 - "HungerNonTamedTargetGoal.java"
Cohesion: 0.38
Nodes (4): NonTameRandomTargetGoal, HungerNonTamedTargetGoal, LivingEntity, Override

### Community 121 - "EntityUtil.java"
Cohesion: 0.53
Nodes (4): EntityUtil, AgeableMob, MobSpawnType, SpawnGroupData

### Community 122 - ".createNavigation"
Cohesion: 0.40
Nodes (3): EntityType, Level, PathNavigation

### Community 123 - "EntityTameableWithSelectiveTypes"
Cohesion: 0.60
Nodes (3): EntityTameableWithSelectiveTypes, EntityType, Level

## Knowledge Gaps
- **44 isolated node(s):** `SINGLE`, `MAPPER`, `MAPPER_CONDITION`, `CONDITION`, `PRE` (+39 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **8 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `EntityTypeContainer` connect `EntityTypeContainer` to `IMDLib.java`, `IVariant`, `EntityBadger.java`, `EntityDeer.java`, `EntitySquirrel.java`, `EntityPheasant`, `IEntityTypeDefinition`, `AbstractEntityBuilder`, `HeadType`, `EntityAIEatGrassCustom`, `EntityBearNeutral`, `IEntityBuilder`, `EntityRegistrarHandler.java`, `EntityBearNeutral.java`, `ItemModFishBucket.java`, `ItemModEntityContainer.java`, `CustomConfigurationHolder`, `ConfigBuilder`, `IContainerItem.java`, `Builder`, `BiomeTypes.java`, `BiomeListBuilder`, `AbstractEntityBuilderContainable`, `ModelPheasant.java`, `ConfigType`, `CustomConfigurationInit`, `.ModSpawnEggItem`, `SuperCallApplyRotations`, `EntityGazelle`, `BiomeTypes.java`, `CustomConfigurationInit`, `RegistrarManager`, `EntityTameableBetterAnimalsPlus`, `ModEntities.java`, `FaunaPlus.java`, `.init`, `EntityTameableFlying`, `ModNetwork.java`, `.playStepSound`, `EntityHorseshoeCrab.java`, `EntityCrab`, `EntityCrab.java`, `IContainerEntity`?**
  _High betweenness centrality (0.177) - this node is a cross-community bridge._
- **Why does `ModelBAP` connect `ModelBAP` to `IVariant`, `AbstractEntityBuilder`, `EntityAnimalWithTypes`, `ModelBear`, `ModelBadger`, `ModelDeer.java`, `ModelMoose.java`, `ModelPheasant.java`, `ModelSquirrel.java`, `ConfigType`, `.registerPlacement`, `IMDDataComponents`, `.getAttributeBuilder`, `ModEntities.java`, `ModelReindeer`, `.getAmbientSound`, `IMDDataComponents`, `EntityAnimalWithSelectiveTypes`, `ModelCrab`, `ModelCrayfish`, `ModelHorseshoeCrab`?**
  _High betweenness centrality (0.074) - this node is a cross-community bridge._
- **Why does `IVariantTypes` connect `FollowParentGoalButNotStupid` to `Builder`, `IMDLib.java`, `Builder`, `.init`, `EntityTypeContainer.java`, `EntityLammergeier.java`, `ClientConfigurationPacket`, `AbstractEntityBuilderContainable`, `.ReplacementConfig`, `CustomConfigurationInit`, `IContainerEntity`, `CustomConfigurationInit`, `EntityUtil.java`, `IContainerItem.java`?**
  _High betweenness centrality (0.068) - this node is a cross-community bridge._
- **What connects `SINGLE`, `MAPPER`, `MAPPER_CONDITION` to the rest of the system?**
  _44 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Builder` be split into smaller, more focused modules?**
  _Cohesion score 0.05133161512027491 - nodes in this community are weakly interconnected._
- **Should `IMDLib.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06875 - nodes in this community are weakly interconnected._
- **Should `IVariant` be split into smaller, more focused modules?**
  _Cohesion score 0.05662862159789289 - nodes in this community are weakly interconnected._