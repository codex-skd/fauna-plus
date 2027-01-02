package com.skd.faunaplus.client;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.client.model.abstracts.AnimMath;
import com.mojang.math.Axis;
import com.skd.faunaplus.blockentity.BlockEntityTrillium;
import com.skd.faunaplus.client.model.block.ModelTrillium;
import com.skd.faunaplus.client.model.block.ModelTrilliumMulti;
import com.skd.faunaplus.client.model.block.ModelTrilliumMulti2;
import com.skd.faunaplus.client.model.entity.ModelAlligator;
import com.skd.faunaplus.client.model.entity.ModelArapaima;
import com.skd.faunaplus.client.model.entity.ModelBadger;
import com.skd.faunaplus.client.model.entity.ModelBarracuda;
import com.skd.faunaplus.client.model.entity.ModelBlackBear;
import com.skd.faunaplus.client.model.block.head.ModelBlackBearHead;
import com.skd.faunaplus.client.model.armor.ModelBearCape;
import com.skd.faunaplus.client.model.armor.ModelWolfCape;
import com.skd.faunaplus.client.model.block.head.ModelBoarHead;
import com.skd.faunaplus.client.model.block.head.ModelBrownBearHead;
import com.skd.faunaplus.client.model.block.head.ModelCoyoteHead;
import com.skd.faunaplus.client.model.block.head.ModelDeerHead;
import com.skd.faunaplus.client.model.block.head.ModelFeralWolfHead;
import com.skd.faunaplus.client.model.block.head.ModelGazelleHead;
import com.skd.faunaplus.client.model.block.head.ModelMooseHead;
import com.skd.faunaplus.client.model.block.head.ModelReindeerHead;
import com.skd.faunaplus.client.model.entity.ModelBoar;
import com.skd.faunaplus.client.model.entity.ModelBobbitWorm;
import com.skd.faunaplus.client.model.entity.ModelButterfly;
import com.skd.faunaplus.client.model.entity.ModelCoyote;
import com.skd.faunaplus.client.model.entity.ModelCrocodile;
import com.skd.faunaplus.client.model.entity.ModelDragonfly;
import com.skd.faunaplus.client.model.entity.ModelCrab;
import com.skd.faunaplus.client.model.entity.ModelColossalSquid;
import com.skd.faunaplus.client.model.entity.ModelCrayfish;
import com.skd.faunaplus.client.model.entity.ModelBrownBear;
import com.skd.faunaplus.client.model.entity.ModelDeer;
import com.skd.faunaplus.client.model.entity.ModelFeralWolf;
import com.skd.faunaplus.client.model.entity.ModelFlyingFish;
import com.skd.faunaplus.client.model.entity.ModelFreshwaterEel;
import com.skd.faunaplus.client.model.entity.ModelGazelle;
import com.skd.faunaplus.client.model.entity.ModelGiantSquid;
import com.skd.faunaplus.client.model.entity.ModelGoose;
import com.skd.faunaplus.client.model.entity.ModelHoatzin;
import com.skd.faunaplus.client.model.entity.ModelHorseshoeCrab;
import com.skd.faunaplus.client.model.entity.ModelJellyfish;
import com.skd.faunaplus.client.model.entity.ModelLammergeier;
import com.skd.faunaplus.client.model.entity.ModelLamprey;
import com.skd.faunaplus.client.model.entity.ModelMoose;
import com.skd.faunaplus.client.model.entity.ModelNautilus;
import com.skd.faunaplus.client.model.entity.ModelOctopus;
import com.skd.faunaplus.client.model.entity.ModelPheasant;
import com.skd.faunaplus.client.model.entity.ModelPiranha;
import com.skd.faunaplus.client.model.entity.ModelQuetzal;
import com.skd.faunaplus.client.model.entity.ModelReindeer;
import com.skd.faunaplus.client.model.entity.ModelSaltwaterEel;
import com.skd.faunaplus.client.model.entity.ModelSongbird;
import com.skd.faunaplus.client.model.entity.ModelSongbirdSmall;
import com.skd.faunaplus.client.model.entity.ModelSquirrel;
import com.skd.faunaplus.client.model.entity.ModelTarantula;
import com.skd.faunaplus.client.model.entity.ModelTurkey;
import com.skd.faunaplus.client.model.entity.ModelWalrus;
import com.skd.faunaplus.client.model.entity.shark.ModelBaskingShark;
import com.skd.faunaplus.client.model.entity.shark.ModelBlueShark;
import com.skd.faunaplus.client.model.entity.shark.ModelBullShark;
import com.skd.faunaplus.client.model.entity.shark.ModelGoblinShark;
import com.skd.faunaplus.client.model.entity.shark.ModelGreatWhiteShark;
import com.skd.faunaplus.client.model.entity.shark.ModelGreenlandShark;
import com.skd.faunaplus.client.model.entity.shark.ModelHammerheadShark;
import com.skd.faunaplus.client.model.entity.shark.ModelMakoShark;
import com.skd.faunaplus.client.model.entity.shark.ModelTigerShark;
import com.skd.faunaplus.client.model.entity.shark.ModelWhaleShark;
import com.skd.faunaplus.client.model.entity.shark.ModelWhiteTipShark;
import com.skd.faunaplus.client.model.entity.whale.ModelWhaleBeluga;
import com.skd.faunaplus.client.model.entity.whale.ModelWhaleBlue;
import com.skd.faunaplus.client.model.entity.whale.ModelWhaleCuviers;
import com.skd.faunaplus.client.model.entity.whale.ModelWhaleFalseKiller;
import com.skd.faunaplus.client.model.entity.whale.ModelWhaleNarwhal;
import com.skd.faunaplus.client.model.entity.whale.ModelWhaleNorthernBottlenose;
import com.skd.faunaplus.client.model.entity.whale.ModelWhalePilot;
import com.skd.faunaplus.client.model.entity.whale.ModelWhaleRight;
import com.skd.faunaplus.client.model.entity.whale.ModelWhaleSperm;
import com.skd.faunaplus.client.renderer.blockentity.RenderBlockTrillium;
import com.skd.faunaplus.client.renderer.entity.RenderTarantulaHair;
import com.skd.faunaplus.client.renderer.layers.GooseItemLayerRenderer;
import com.skd.faunaplus.client.renderer.layers.LayerEyes;
import com.skd.faunaplus.client.renderer.layers.LayerEyesCondition;
import com.skd.faunaplus.entity.EntityDeer;
import com.skd.faunaplus.imdlib.client.render.RenderFactory;
import com.skd.faunaplus.init.ModBlockEntities;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Pose;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class FaunaPlusClient {

    private static final RenderFactory R = new RenderFactory(FaunaPlus.MODID);

    public static void init(IEventBus modBus) {
        modBus.addListener(FaunaPlusClient::registerRenderers);
        modBus.addListener(FaunaPlusClient::registerBlockEntityRenderers);
        modBus.addListener(FaunaPlusClient::registerLayerDefinitions);
        modBus.addListener(FaunaPlusClient::clientSetup);
        ArmorClientExtensions.init(modBus);
    }

    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ModEntities.FLYING_FISH.getContainerItem().addPropertyOverrides(ModEntities.FLYING_FISH.getContainerItem()));
    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        R.addRender(ModEntities.PHEASANT::getEntityType, 0.5F, r -> r.tBabyVariant("pheasant_baby").mSingle(ModelPheasant::new, "pheasant").childScale(0.5F));
        R.addRender(ModEntities.TURKEY::getEntityType, 0.5F, r -> r.tBabyVariant("turkey_baby").mSingle(ModelTurkey::new, "turkey").ageScale(0.8F, 0.5F));
        R.addRender(ModEntities.GOOSE::getEntityType, 0.5F, r -> r.tBabyVariant("goose_baby").mSingle(ModelGoose::new, "goose").ageScale(0.8F, 0.5F).layer(GooseItemLayerRenderer::new));
        R.addRender(ModEntities.SQUIRREL::getEntityType, 0.3F, r -> r.tVariant().mSingle(ModelSquirrel::new, "squirrel").ageScale(0.4F, 0.28F));
        R.addRender(ModEntities.BADGER::getEntityType, 0.4F, r -> r.tVariant().mSingle(ModelBadger::new, "badger").ageScale(0.7F, 0.35F));
        RenderFactory.addRender(ModEntities.PROJECTILE_BADGER_DIRT::get, RenderFactory.nothing());
        R.addRender(ModEntities.DEER::getEntityType, 1F, r -> r.tBabyVariant("deer_baby").mSingle(ModelDeer::new, "deer").childScale(0.6F).layer(t -> new LayerEyesCondition<>(t, ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/deer_christmas_glow.png"), e -> EntityDeer.EntityDeerVariant.isChristmas)));
        R.addRender(ModEntities.REINDEER::getEntityType, 1F, r -> r.tVariant().mSingle(ModelReindeer::new, "reindeer").ageScale(1.3F, 0.7F).layer(t -> new LayerEyesCondition<>(t, ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/reindeer_christmas_glow.png"), e -> e.getVariantNameOrEmpty().endsWith("_christmas"))));
        R.addRender(ModEntities.MOOSE::getEntityType, 0.8F, r -> r.tVariant().mSingle(ModelMoose::new, "moose").simpleScale(e -> 1.5F));
        R.addRender(ModEntities.BLACK_BEAR::getEntityType, 1F, r -> r.tVariant().mSingle(ModelBlackBear::new, "black_bear").childScale(0.5F));
        R.addRender(ModEntities.BROWN_BEAR::getEntityType, 1F, r -> r.tCondition(AgeableMob::isBaby, "brownbear_baby", "brownbear").mSingle(ModelBrownBear::new, "brown_bear").childScale(0.5F));
        R.addRender(ModEntities.BOAR::getEntityType, 0.6F, r -> r.tBabyVariant("boar_baby").mSingle(ModelBoar::new, "boar").childScale(0.6F));
        R.addRender(ModEntities.FERAL_WOLF::getEntityType, 0.5F, r -> r.tVariant().mSingle(ModelFeralWolf::new, "feral_wolf").childScale(0.5F).layer(t -> new LayerEyesCondition<>(t, ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/feralwolf_eyes.png"), e -> !e.isTame())));
        R.addRender(ModEntities.COYOTE::getEntityType, 0.5F, r -> r.tMapped(e -> e.isTame() || (e.isDaytime() && !e.isHostileDaytime()) ? "coyote" : "coyote_hostile").mSingle(ModelCoyote::new, "coyote").childScale(0.5F).layer(t -> new LayerEyesCondition<>(t, ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/coyote_hostile_eyes.png"), e -> !e.isTame() && !(e.isDaytime() && !e.isHostileDaytime()))));
        R.addRender(ModEntities.LAMMERGEIER::getEntityType, 0.3F, r -> r.tVariant().mSingle(ModelLammergeier::new, "lammergeier"));
        R.addRender(ModEntities.SONGBIRD::getEntityType, 0.3F, r -> r.tVariant().mCondition(e -> e.getVariantNameOrEmpty().isEmpty() || !e.getVariantNameOrEmpty().startsWith("small"), ModelSongbird::new, "songbird", ModelSongbirdSmall::new, "songbird_small").ageScale(0.5F, 0.3F));
        R.addRender(ModEntities.BUTTERFLY::getEntityType, 0.1F, r -> r.tVariant().mSingle(ModelButterfly::new, "butterfly").simpleScale(e -> e.getDimensions(Pose.STANDING).width()));
        R.addRender(ModEntities.DRAGONFLY::getEntityType, 0.1F, r -> r.tVariant().mSingle(ModelDragonfly::new, "dragonfly").simpleScale(e -> (e.getDimensions(Pose.STANDING).width() / 2F)));
        R.addRender(ModEntities.QUETZAL::getEntityType, 0.4F, r -> r.tSingle("quetzal").mSingle(ModelQuetzal::new, "quetzal").simpleScale(e -> 0.7F));
        R.addRender(ModEntities.HOATZIN::getEntityType, 0.4F, r -> r.tSingle("hoatzin").mSingle(ModelHoatzin::new, "hoatzin").simpleScale(e -> 0.65F));
        R.addRender(ModEntities.GAZELLE::getEntityType, 0.8F, r -> r.tVariant().childScale(0.6F).mMapped(e -> {
                    String v = e.getVariantNameOrEmpty();
                    if(v.equals("blackbuck_light") || v.equals("blackbuck_dark")) {
                        return "blackbuck_gazelle";
                    }
                    return v.isEmpty() ? "blackbuck_gazelle" : v + "_gazelle";
                }, ModelGazelle::new, "blackbuck_gazelle")
                .mEntry(ModelGazelle::new, "chinkara_gazelle")
                .mEntry(ModelGazelle::new, "erlanger_gazelle")
                .mEntry(ModelGazelle::springbok, "springbok_gazelle"));
        R.addRender(ModEntities.CRAB::getEntityType, 0.4F, r -> r.tVariant().mSingle(ModelCrab::new, "crab").childScale(0.45F));
        R.addRender(ModEntities.HORSESHOE_CRAB::getEntityType, 0.4F, r -> r.tVariant().mSingle(ModelHorseshoeCrab::new, "horseshoe_crab").childScale(0.45F));
        R.addRender(ModEntities.BOBBIT_WORM::getEntityType, 0.4F, r -> r.tVariant().mSingle(ModelBobbitWorm::new, "bobbit_worm"));
        R.addRender(ModEntities.CRAYFISH::getEntityType, 0.4F, r -> r.tVariant().mSingle(ModelCrayfish::new, "crayfish").simpleScale(e -> 0.6F));
        R.addRender(ModEntities.ARAPAIMA::getEntityType, 0.6F, r -> r.tSingle("arapaima").mSingle(ModelArapaima::new, "arapaima"));
        R.addRender(ModEntities.BARRACUDA::getEntityType, 1F, r -> r.tSingle("barracuda").mSingle(ModelBarracuda::new, "barracuda").simpleScale(e -> 0.6F));
        R.addRender(ModEntities.PIRANHA::getEntityType, 0.4F, r -> r.tSingle("piranha").mSingle(ModelPiranha::new, "piranha").simpleScale(e -> 0.3F));
        R.addRender(ModEntities.NAUTILUS::getEntityType, 0.4F, r -> r.tSingle("nautilus").mSingle(ModelNautilus::new, "nautilus").simpleScale(e -> 0.7F));
        R.addRender(ModEntities.JELLYFISH::getEntityType, 0.5F, r -> r.tVariant().mMapped(e -> {
                    String v = e.getVariantNameOrEmpty();
                    return "jellyfish_" + (v.isEmpty() ? "moon" : v);
                }, ModelJellyfish::new, "jellyfish_moon")
                .mEntry(ModelJellyfish::new, "jellyfish_barrel")
                .mEntry(ModelJellyfish::new, "jellyfish_crown")
                .mEntry(ModelJellyfish::new, "jellyfish_japanese_sea_nettle")
                .mEntry(ModelJellyfish::new, "jellyfish_purple_striped")
                .mEntry(ModelJellyfish::new, "jellyfish_white_spotted")
                .preRender((e, s, p) -> {
                    float a = e.getDimensions(Pose.STANDING).width();
                    s.scale(a, a, a);
                    s.translate(0F, 0.5F, 0F);
                }));
        R.addRender(ModEntities.LAMPREY::getEntityType, 0.4F, r -> r.tVariant().mSingle(ModelLamprey::new, "lamprey").preRender((e, s, p) -> {
            s.scale(0.5F, 0.5F, 0.5F);
            if (e.getVehicle() != null) {
                s.mulPose(Axis.YP.rotationDegrees(180F));
                s.translate(0, 0, 0.5F);
            }
        }));
        R.addRender(ModEntities.EEL_FRESHWATER::getEntityType, 0.4F, r -> r.tVariant().mMapped(e -> {
                    String v = e.getVariantNameOrEmpty();
                    return "freshwater_eel_" + (v.isEmpty() ? "longfin" : v);
                }, root -> new ModelFreshwaterEel<>(root, 3.44F), "freshwater_eel_longfin")
                .mEntry(root -> new ModelFreshwaterEel<>(root, 3.58F), "freshwater_eel_silver"));
        R.addRender(ModEntities.EEL_SALTWATER::getEntityType, 0.4F, r -> r.tVariant().mMapped(e -> {
                    String v = e.getVariantNameOrEmpty();
                    return "saltwater_eel_" + (v.isEmpty() ? "moray" : v);
                }, root -> new ModelSaltwaterEel<>(root, 0.53F), "saltwater_eel_moray")
                .mEntry(root -> new ModelSaltwaterEel<>(root, 2.17F), "saltwater_eel_conger")
                .mEntry(root -> new ModelSaltwaterEel<>(root, 1.76F), "saltwater_eel_dragon")
                .mEntry(root -> new ModelSaltwaterEel<>(root, 1.98F), "saltwater_eel_ribbon")
                .mEntry(root -> new ModelSaltwaterEel<>(root, 2.6F), "saltwater_eel_snowflake"));
        R.addRender(ModEntities.FLYING_FISH::getEntityType, 1F, r -> r.tVariant().mSingle(ModelFlyingFish::new, "flying_fish").simpleScale(e -> 0.4F));
        R.addRender(ModEntities.TARANTULA::getEntityType, 1F, r -> r.tVariant().mSingle(ModelTarantula::new, "tarantula").preRender((e, s, p) -> {
            if(e.isClimbing()) {
                s.mulPose(Axis.XP.rotationDegrees(-90F));
                s.translate(0.0F, 0.75F, -0.5F);
            }
        }).layer(t -> new LayerEyes<>(t, ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/tarantula_eyes.png"))));
        RenderFactory.addRender(ModEntities.PROJECTILE_TARANTULA_HAIR::get, RenderTarantulaHair::new);
        RenderFactory.addRender(ModEntities.PROJECTILE_PHEASANT_EGG::get, ThrownItemRenderer::new);
        RenderFactory.addRender(ModEntities.PROJECTILE_TURKEY_EGG::get, ThrownItemRenderer::new);
        RenderFactory.addRender(ModEntities.PROJECTILE_GOOSE_EGG::get, ThrownItemRenderer::new);
        RenderFactory.addRender(ModEntities.PROJECTILE_GOLDEN_GOOSE_EGG::get, ThrownItemRenderer::new);
        R.addRender(ModEntities.CROCODILE::getEntityType, 0.8F, r -> r.tVariant().mSingle(ModelCrocodile::new, "crocodile").childScale(0.6F));
        R.addRender(ModEntities.ALLIGATOR::getEntityType, 0.8F, r -> r.tVariant().mSingle(ModelAlligator::new, "alligator").childScale(0.6F));
        R.addRender(ModEntities.SHARK::getEntityType, 2F, r -> r.tVariant().mMapped(e -> {
                    String v = e.getVariantNameOrEmpty();
                    if(v.equals("whitetip")) {
                        return "white_tip_shark";
                    }
                    return v.isEmpty() ? "bull_shark" : v + "_shark";
                }, ModelBullShark::new, "bull_shark")
                .mEntry(ModelBlueShark::new, "blue_shark")
                .mEntry(ModelTigerShark::new, "tiger_shark")
                .mEntry(ModelWhiteTipShark::new, "white_tip_shark")
                .mEntry(ModelGreenlandShark::new, "greenland_shark")
                .mEntry(ModelHammerheadShark::new, "hammerhead_shark")
                .mEntry(ModelGoblinShark::new, "goblin_shark")
                .mEntry(ModelMakoShark::new, "mako_shark")
                .mEntry(ModelGreatWhiteShark::new, "great_white_shark")
                .mEntry(ModelBaskingShark::new, "basking_shark")
                .mEntry(ModelWhaleShark::new, "whale_shark")
                .preRender((e, s, p) -> {
                    switch(e.getVariantNameOrEmpty()) {
                        case "blue":
                        case "bull":
                            s.scale(0.8F, 0.8F, 0.8F);
                            break;
                        case "tiger":
                            s.scale(1.1F, 1.1F, 1.1F);
                            break;
                        case "whitetip":
                            s.scale(0.9F, 0.9F, 0.9F);
                            break;
                        case "greenland":
                            s.scale(1.7F, 1.7F, 1.7F);
                            s.translate(0F, 0.3F, 0F);
                            break;
                        case "hammerhead":
                            s.scale(1.3F, 1.3F, 1.3F);
                            break;
                        case "goblin":
                            s.scale(0.7F, 0.7F, 0.7F);
                            break;
                        case "great_white":
                            s.scale(1.2F, 1.2F, 1.2F);
                            break;
                        case "basking":
                        case "mako":
                        case "whale":
                        default:
                    }
                }));
        R.addRender(ModEntities.WHALE::getEntityType, 3F, r -> r.tVariant()
                .mMapped(e -> {
                    String v = e.getVariantNameOrEmpty();
                    if(v.equals("sperm_albino")) {
                        return "sperm_whale";
                    }
                    return v.isEmpty() ? "beluga_whale" : v + "_whale";
                }, ModelWhaleBeluga::new, "beluga_whale")
                .mEntry(ModelWhaleCuviers::new, "cuviers_whale")
                .mEntry(ModelWhaleFalseKiller::new, "false_killer_whale")
                .mEntry(ModelWhaleNarwhal::new, "narwhal_whale")
                .mEntry(ModelWhaleNorthernBottlenose::new, "bottlenose_whale")
                .mEntry(ModelWhalePilot::new, "pilot_whale")
                .mEntry(ModelWhaleSperm::new, "sperm_whale")
                .mEntry(ModelWhaleBlue::new, "blue_whale")
                .mEntry(ModelWhaleRight::new, "right_whale")
                );
        R.addRender(ModEntities.SQUID_COLOSSAL::getEntityType, 5F, r -> r.tSingle("squid_colossal").mSingle(ModelColossalSquid::new, "colossal_squid").simpleScale(e -> 1.9F).handleRotation((e, p) -> Mth.lerp(p, e.lastTentacleAngle, e.tentacleAngle)).applyRotations((e, s, a, y, p) -> {
            float f = Mth.lerp(p, e.prevSquidPitch, e.squidPitch);
            s.translate(0.0F, 0.5F, 0.0F);
            s.mulPose(Axis.YP.rotationDegrees(180.0F - y));
            s.mulPose(Axis.XP.rotationDegrees(f));
            s.translate(0.0F, -1.2F, 0.0F);
        }));
        R.addRender(ModEntities.SQUID_GIANT::getEntityType, 3F, r -> r.tSingle("squid_giant").mSingle(ModelGiantSquid::new, "giant_squid").simpleScale(e -> 1.9F).handleRotation((e, p) -> Mth.lerp(p, e.lastTentacleAngle, e.tentacleAngle)).applyRotations((e, s, a, y, p) -> {
            float f = Mth.lerp(p, e.prevSquidPitch, e.squidPitch);
            s.translate(0.0F, 0.5F, 0.0F);
            s.mulPose(Axis.YP.rotationDegrees(180.0F - y));
            s.mulPose(Axis.XP.rotationDegrees(f));
            s.translate(0.0F, -1.2F, 0.0F);
        }));
        R.addRender(ModEntities.OCTOPUS::getEntityType, 1F, r -> r.tVariant().mSingle(ModelOctopus::new, "octopus").handleRotation((e, p) -> Mth.lerp(p, e.lastTentacleAngle, e.tentacleAngle)).applyRotations((e, s, a, y, p) -> {
            s.mulPose(Axis.YP.rotationDegrees(180.0F - y));
            float swim = AnimMath.smooth(e.getSwimAmount(p));
            s.translate(0.0F, 0.5F * swim, 0.0F);
            s.mulPose(Axis.XP.rotationDegrees(Mth.lerp(p, e.prevSquidPitch, e.squidPitch) * swim));
        }));
        R.addRender(ModEntities.WALRUS::getEntityType, 1.5F, r -> r.tSingle("walrus").mSingle(ModelWalrus::new, "walrus"));
    }

    public static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.TRILLIUM_TYPE.get(), RenderBlockTrillium::new);
    }

    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "coyote"), "main"), ModelCoyote::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "lammergeier"), "main"), ModelLammergeier::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "feral_wolf"), "main"), ModelFeralWolf::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "pheasant"), "main"), ModelPheasant::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "turkey"), "main"), ModelTurkey::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "goose"), "main"), ModelGoose::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "squirrel"), "main"), ModelSquirrel::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "badger"), "main"), ModelBadger::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "deer"), "main"), ModelDeer::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "reindeer"), "main"), ModelReindeer::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "moose"), "main"), ModelMoose::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "black_bear"), "main"), ModelBlackBear::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "boar"), "main"), ModelBoar::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_single"), "main"), ModelTrillium::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_double"), "main"), ModelTrilliumMulti::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "trillium_triple"), "main"), ModelTrilliumMulti2::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "boar_head"), "main"), ModelBoarHead::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "black_bear_head"), "main"), ModelBlackBearHead::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "brown_bear_head"), "main"), ModelBrownBearHead::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "coyote_head"), "main"), ModelCoyoteHead::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "deer_head"), "main"), ModelDeerHead::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "feral_wolf_head"), "main"), ModelFeralWolfHead::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "moose_head"), "main"), ModelMooseHead::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "reindeer_head"), "main"), ModelReindeerHead::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "blackbuck_gazelle_head"), "main"), ModelGazelleHead::createBlackbuckLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "chinkara_gazelle_head"), "main"), ModelGazelleHead::createChinkaraLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "erlanger_gazelle_head"), "main"), ModelGazelleHead::createErlangerLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "springbok_gazelle_head"), "main"), ModelGazelleHead::createSpringbokLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "brown_bear"), "main"), ModelBrownBear::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "blackbuck_gazelle"), "main"), ModelGazelle::createBlackbuck);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "chinkara_gazelle"), "main"), ModelGazelle::createChinkara);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "erlanger_gazelle"), "main"), ModelGazelle::createErlanger);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "springbok_gazelle"), "main"), ModelGazelle::createSpringbok);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "songbird"), "main"), ModelSongbird::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "wolf_cape"), "main"), ModelWolfCape::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "bear_cape"), "main"), ModelBearCape::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "songbird_small"), "main"), ModelSongbirdSmall::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "butterfly"), "main"), ModelButterfly::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "dragonfly"), "main"), ModelDragonfly::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "quetzal"), "main"), ModelQuetzal::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "hoatzin"), "main"), ModelHoatzin::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "bobbit_worm"), "main"), ModelBobbitWorm::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "crab"), "main"), ModelCrab::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "horseshoe_crab"), "main"), ModelHorseshoeCrab::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "crayfish"), "main"), ModelCrayfish::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "arapaima"), "main"), ModelArapaima::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "barracuda"), "main"), ModelBarracuda::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "piranha"), "main"), ModelPiranha::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "nautilus"), "main"), ModelNautilus::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "flying_fish"), "main"), ModelFlyingFish::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "freshwater_eel_longfin"), "main"), ModelFreshwaterEel::createLongfinLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "freshwater_eel_silver"), "main"), ModelFreshwaterEel::createSilverLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "jellyfish_moon"), "main"), ModelJellyfish::createMoonLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "jellyfish_barrel"), "main"), ModelJellyfish::createBarrelLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "jellyfish_crown"), "main"), ModelJellyfish::createCrownLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "jellyfish_japanese_sea_nettle"), "main"), ModelJellyfish::createJapaneseSeaNettleLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "jellyfish_purple_striped"), "main"), ModelJellyfish::createPurpleStripedLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "jellyfish_white_spotted"), "main"), ModelJellyfish::createWhiteSpottedLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "lamprey"), "main"), ModelLamprey::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "saltwater_eel_conger"), "main"), ModelSaltwaterEel::createCongerLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "saltwater_eel_dragon"), "main"), ModelSaltwaterEel::createDragonLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "saltwater_eel_moray"), "main"), ModelSaltwaterEel::createMorayLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "saltwater_eel_ribbon"), "main"), ModelSaltwaterEel::createRibbonLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "saltwater_eel_snowflake"), "main"), ModelSaltwaterEel::createSnowflakeLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "tarantula"), "main"), ModelTarantula::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "crocodile"), "main"), ModelCrocodile::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "alligator"), "main"), ModelAlligator::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "basking_shark"), "main"), ModelBaskingShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "blue_shark"), "main"), ModelBlueShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "bull_shark"), "main"), ModelBullShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "goblin_shark"), "main"), ModelGoblinShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "great_white_shark"), "main"), ModelGreatWhiteShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "greenland_shark"), "main"), ModelGreenlandShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "hammerhead_shark"), "main"), ModelHammerheadShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "mako_shark"), "main"), ModelMakoShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "tiger_shark"), "main"), ModelTigerShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "whale_shark"), "main"), ModelWhaleShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "white_tip_shark"), "main"), ModelWhiteTipShark::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "beluga_whale"), "main"), ModelWhaleBeluga::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "cuviers_whale"), "main"), ModelWhaleCuviers::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "false_killer_whale"), "main"), ModelWhaleFalseKiller::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "narwhal_whale"), "main"), ModelWhaleNarwhal::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "bottlenose_whale"), "main"), ModelWhaleNorthernBottlenose::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "pilot_whale"), "main"), ModelWhalePilot::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "sperm_whale"), "main"), ModelWhaleSperm::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "blue_whale"), "main"), ModelWhaleBlue::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "right_whale"), "main"), ModelWhaleRight::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "octopus"), "main"), ModelOctopus::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "giant_squid"), "main"), ModelGiantSquid::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "colossal_squid"), "main"), ModelColossalSquid::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "walrus"), "main"), ModelWalrus::createBodyLayer);
    }
}
