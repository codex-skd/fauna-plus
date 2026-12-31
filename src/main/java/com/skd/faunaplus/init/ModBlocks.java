/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 26.3 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.block.BlockTrillium;
import com.skd.faunaplus.block.BlockTurkey;
import com.skd.faunaplus.block.BlockTurkeyRaw;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

public class ModBlocks {

    public static final RegistrySupplier<BlockTrillium> TRILLIUM = register("trillium", () -> new BlockTrillium(props("trillium")));
    public static final RegistrySupplier<BlockTurkeyRaw> TURKEY_RAW = register("turkey_raw", () -> new BlockTurkeyRaw(props("turkey_raw")));
    public static final RegistrySupplier<BlockTurkey> TURKEY_COOKED = register("turkey_cooked", () -> new BlockTurkey(props("turkey_cooked")));

    private static BlockBehaviour.Properties props(String name) {
        // NOTE(port): blocks must carry their registry id in the properties before construction.
        return BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(FaunaPlus.MODID, name)));
    }

    private static <T extends Block> RegistrySupplier<T> register(String name, Supplier<T> supplier) {
        return IMDLib.getRegistry(Registries.BLOCK).register(Identifier.fromNamespaceAndPath(FaunaPlus.MODID, name), supplier);
    }

    public static void init() {
        // Ensures the class is loaded (and its blocks registered) at mod init time.
    }

}
