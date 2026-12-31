/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 1.21.1 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.client;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.imdlib.blockentity.HeadBlockEntity;
import com.skd.faunaplus.imdlib.client.render.RenderFactory;
import com.skd.faunaplus.imdlib.client.render.RenderGenericHead;
import com.skd.faunaplus.imdlib.client.util.ModelReplacementHandler;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;

public class IMDLibClient {

    public static ModelReplacementHandler getReplacementHandler(String modid) {
        return new ModelReplacementHandler(modid);
    }

    public static RenderFactory getRenderRegistry(String modid) {
        return new RenderFactory(modid);
    }

    public static void registerRenderers() {
        BlockEntityRendererRegistry.register(HeadBlockEntity.HEAD_TYPE.get(), RenderGenericHead::new);
    }
}
