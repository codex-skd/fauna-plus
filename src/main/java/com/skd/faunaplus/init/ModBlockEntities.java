/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.blockentity.BlockEntityTrillium;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {

    public static final RegistrySupplier<BlockEntityType<BlockEntityTrillium>> TRILLIUM_TYPE =
            IMDLib.getRegistry(Registries.BLOCK_ENTITY_TYPE).register(
                    ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, "trillium"),
                    () -> BlockEntityType.Builder.of(BlockEntityTrillium::new, ModBlocks.TRILLIUM.get()).build(null));

    public static void init() {
        // Ensures the class is loaded (and its block entity types registered) at mod init time.
    }

}
