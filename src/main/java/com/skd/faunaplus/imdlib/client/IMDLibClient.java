/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.client;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.imdlib.blockentity.HeadBlockEntity;
import com.skd.faunaplus.imdlib.client.render.RenderFactory;
import com.skd.faunaplus.imdlib.client.render.RenderGenericHead;
import com.skd.faunaplus.imdlib.client.util.ModelReplacementHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = FaunaPlus.MODID, value = Dist.CLIENT)
public class IMDLibClient {

    public static ModelReplacementHandler getReplacementHandler(String modid) {
        return new ModelReplacementHandler(modid);
    }

    public static RenderFactory getRenderRegistry(String modid) {
        return new RenderFactory(modid);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(HeadBlockEntity.HEAD_TYPE.get(), RenderGenericHead::new);
    }
}
