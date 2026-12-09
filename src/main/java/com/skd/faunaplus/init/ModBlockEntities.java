/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.blockentity.BlockEntityTrillium;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FaunaPlus.MODID);

    public static final RegistryObject<BlockEntityType<BlockEntityTrillium>> TRILLIUM_TYPE = BLOCK_ENTITIES.register("trillium", () -> new BlockEntityType<>(BlockEntityTrillium::new, Set.of(ModBlocks.TRILLIUM.get())));

    public static void init(BusGroup bus) {
        BLOCK_ENTITIES.register(bus);
    }

}
