/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.blockentity.BlockEntityTrillium;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FaunaPlus.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlockEntityTrillium>> TRILLIUM_TYPE = BLOCK_ENTITIES.register("trillium", () -> new BlockEntityType<>(BlockEntityTrillium::new, ModBlocks.TRILLIUM.get()));

    public static void init(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }

}
