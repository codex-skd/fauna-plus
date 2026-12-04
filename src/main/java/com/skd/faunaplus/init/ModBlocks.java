/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.block.BlockTrillium;
import com.skd.faunaplus.block.BlockTurkey;
import com.skd.faunaplus.block.BlockTurkeyRaw;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FaunaPlus.MODID);

    public static final DeferredBlock<BlockTrillium> TRILLIUM = BLOCKS.registerBlock("trillium", p -> new BlockTrillium(p));
    public static final DeferredBlock<BlockTurkeyRaw> TURKEY_RAW = BLOCKS.registerBlock("turkey_raw", p -> new BlockTurkeyRaw(p));
    public static final DeferredBlock<BlockTurkey> TURKEY_COOKED = BLOCKS.registerBlock("turkey_cooked", p -> new BlockTurkey(p));

    public static void init(IEventBus bus) {
        BLOCKS.register(bus);
    }

}
