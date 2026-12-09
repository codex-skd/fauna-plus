/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.block.BlockTrillium;
import com.skd.faunaplus.block.BlockTurkey;
import com.skd.faunaplus.block.BlockTurkeyRaw;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {

    private static net.minecraft.resources.ResourceKey<Block> blockId(String name) {
        return net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.BLOCK, net.minecraft.resources.Identifier.fromNamespaceAndPath(FaunaPlus.MODID, name));
    }

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, FaunaPlus.MODID);

    public static final RegistryObject<BlockTrillium> TRILLIUM = BLOCKS.register("trillium", () -> new BlockTrillium(BlockBehaviour.Properties.of().setId(blockId("trillium"))));
    public static final RegistryObject<BlockTurkeyRaw> TURKEY_RAW = BLOCKS.register("turkey_raw", () -> new BlockTurkeyRaw(BlockBehaviour.Properties.of().setId(blockId("turkey_raw"))));
    public static final RegistryObject<BlockTurkey> TURKEY_COOKED = BLOCKS.register("turkey_cooked", () -> new BlockTurkey(BlockBehaviour.Properties.of().setId(blockId("turkey_cooked"))));

    public static void init(BusGroup bus) {
        BLOCKS.register(bus);
    }

}
