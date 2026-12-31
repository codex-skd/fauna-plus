/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.block.BlockTrillium;
import com.skd.faunaplus.block.BlockTurkey;
import com.skd.faunaplus.block.BlockTurkeyRaw;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, FaunaPlus.MODID);

    public static final RegistryObject<BlockTrillium> TRILLIUM = BLOCKS.register("trillium", () -> new BlockTrillium());
    public static final RegistryObject<BlockTurkeyRaw> TURKEY_RAW = BLOCKS.register("turkey_raw", () -> new BlockTurkeyRaw());
    public static final RegistryObject<BlockTurkey> TURKEY_COOKED = BLOCKS.register("turkey_cooked", () -> new BlockTurkey());

    public static void init(IEventBus bus) {
        BLOCKS.register(bus);
    }

}
