package com.skd.faunaplus.client;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.client.model.entity.ModelBadger;
import com.skd.faunaplus.client.model.entity.ModelBlackBear;
import com.skd.faunaplus.client.model.entity.ModelDeer;
import com.skd.faunaplus.client.model.entity.ModelMoose;
import com.skd.faunaplus.client.model.entity.ModelPheasant;
import com.skd.faunaplus.client.model.entity.ModelSquirrel;
import com.skd.faunaplus.client.renderer.layers.LayerEyesCondition;
import com.skd.faunaplus.entity.EntityDeer;
import com.skd.faunaplus.imdlib.client.render.RenderFactory;
import com.skd.faunaplus.init.ModEntities;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class FaunaPlusClient {

    private static final RenderFactory R = new RenderFactory(FaunaPlus.MODID);

    public static void init(IEventBus modBus) {
        modBus.addListener(FaunaPlusClient::registerRenderers);
        modBus.addListener(FaunaPlusClient::registerLayerDefinitions);
    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        R.addRender(ModEntities.PHEASANT::getEntityType, 0.5F, r -> r.tBabyVariant("pheasant_baby").mSingle(ModelPheasant::new, "pheasant").childScale(0.5F).handleRotation((e, p) -> {
            float f = e.oFlap + (e.wingRotation - e.oFlap) * p;
            float f1 = e.oFlapSpeed + (e.destPos - e.oFlapSpeed) * p;
            return (Mth.sin(f) + 1.0F) * f1;
        }));
        R.addRender(ModEntities.SQUIRREL::getEntityType, 0.3F, r -> r.tVariant().mSingle(ModelSquirrel::new, "squirrel").ageScale(0.5F, 0.35F));
        R.addRender(ModEntities.BADGER::getEntityType, 0.4F, r -> r.tVariant().mSingle(ModelBadger::new, "badger").ageScale(0.7F, 0.35F));
        RenderFactory.addRender(ModEntities.PROJECTILE_BADGER_DIRT::get, RenderFactory.nothing());
        R.addRender(ModEntities.DEER::getEntityType, 1F, r -> r.tBabyVariant("deer_baby").mSingle(ModelDeer::new, "deer").childScale(0.6F).layer(t -> new LayerEyesCondition<>(t, ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "textures/entity/deer_christmas_glow.png"), e -> EntityDeer.EntityDeerVariant.isChristmas)));
        R.addRender(ModEntities.MOOSE::getEntityType, 0.8F, r -> r.tVariant().mSingle(ModelMoose::new, "moose").simpleScale(e -> 1.5F));
        R.addRender(ModEntities.BLACK_BEAR::getEntityType, 1F, r -> r.tVariant().mSingle(ModelBlackBear::new, "black_bear").childScale(0.5F));
    }

    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "pheasant"), "main"), ModelPheasant::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "squirrel"), "main"), ModelSquirrel::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "badger"), "main"), ModelBadger::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "deer"), "main"), ModelDeer::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "moose"), "main"), ModelMoose::createBodyLayer);
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "black_bear"), "main"), ModelBlackBear::createBodyLayer);
    }
}
