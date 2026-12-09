/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Forge 26.1.2 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class CreativeTabRegistry {

    private static final Map<Supplier<CreativeModeTab>, List<Item>> ITEMS = new LinkedHashMap<>();
    private static boolean listenerRegistered = false;

    public interface TabSupplier extends Supplier<CreativeModeTab> {
    }

    public static synchronized void register(BusGroup modEventBus) {
        if (listenerRegistered) {
            return;
        }
        BuildCreativeModeTabContentsEvent.BUS.addListener(CreativeTabRegistry::onBuildContents);
        listenerRegistered = true;
    }

    public static void registerItem(TabSupplier tab, Item item) {
        if (tab != null) {
            ITEMS.computeIfAbsent(tab, key -> new ArrayList<>()).add(item);
        }
    }

    public static void registerItem(CreativeModeTab tab, Item item) {
        if (tab != null) {
            registerItem(() -> tab, item);
        }
    }

    private static void onBuildContents(BuildCreativeModeTabContentsEvent event) {
        ITEMS.forEach((tabSupplier, items) -> {
            CreativeModeTab tab;
            try {
                tab = tabSupplier.get();
            } catch (RuntimeException e) {
                return;
            }
            if (tab == event.getTab()) {
                for (Item item : items) {
                    event.accept(new ItemStack(item), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                }
            }
        });
    }
}
