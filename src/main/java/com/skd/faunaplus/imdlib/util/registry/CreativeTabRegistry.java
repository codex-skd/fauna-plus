package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.world.item.CreativeModeTab;

import java.util.function.Supplier;

public class CreativeTabRegistry {

    // TODO(port): Item.Properties.arch$tab is gone in 1.21; items must be added to tabs via BuildCreativeModeTabContentsEvent.
    public interface TabSupplier extends Supplier<CreativeModeTab> {
    }
}
