/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for NeoForge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.client.render;

import com.skd.faunaplus.client.renderer.state.BAPRenderState;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.ItemSupplier;

import java.util.function.Function;
import java.util.function.Supplier;

public record RenderFactory(String modid) {

    public static <T extends Entity> void addRender(Supplier<EntityType<? extends T>> type, EntityRendererProvider<T> renderer) {
        // NOTE(port): Fabric EntityRendererRegistry replaces the direct vanilla EntityRenderers call.
        EntityRendererRegistry.register(type.get(), renderer);
    }

    public static <T extends Entity & ItemSupplier> EntityRendererProvider<T> sprite() {
        return ThrownItemRenderer::new;
    }

    public static <T extends Entity> EntityRendererProvider<T> nothing() {
        return r -> new EntityRenderer<T, EntityRenderState>(r) {
            @Override
            public EntityRenderState createRenderState() {
                return new EntityRenderState();
            }
        };
    }

    public <T extends Mob, M extends EntityModel<BAPRenderState>> ImplRenderer.Builder<T, M> r(float shadowSize) {
        return ImplRenderer.factory(modid, shadowSize);
    }

    public <T extends Mob, M extends EntityModel<BAPRenderState>> void addRender(Supplier<EntityType<? extends T>> type, float shadowSize, Function<ImplRenderer.Builder<T, M>, ImplRenderer.Builder<T, M>> render) {
        EntityRendererRegistry.register(type.get(), render.apply(this.r(shadowSize)).done());
    }
}
