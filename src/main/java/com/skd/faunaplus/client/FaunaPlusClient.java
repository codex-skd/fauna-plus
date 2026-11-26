package com.skd.faunaplus.client;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.client.model.entity.ModelPheasant;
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
    }

    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "pheasant"), "main"), ModelPheasant::createBodyLayer);
    }
}
