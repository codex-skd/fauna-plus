/*
 * Ported from IMDLib (c) 2021 itsmeow, MIT License.
 * https://github.com/itsmeow/IMDLib
 * Adapted for Fabric 26.3 in Fauna Plus.
 */
package com.skd.faunaplus.imdlib.util.registry;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Collects items added to creative tabs through the IMDLib API. On Fabric the tab contents
 * are filled through {@link CreativeModeTabEvents}; call {@link #hook(ResourceKey, TabSupplier)}
 * once the tab has been registered to wire the collected items into its modification event.
 */
public class CreativeTabRegistry {

    private static final Map<TabSupplier, List<Item>> ITEMS = new LinkedHashMap<>();
    private static final Map<ResourceKey<CreativeModeTab>, Boolean> HOOKED = new LinkedHashMap<>();

    public interface TabSupplier extends Supplier<CreativeModeTab> {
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

    /**
     * Wires every item registered for the given tab supplier into the tab's
     * {@link CreativeModeTabEvents#modifyOutputEvent(ResourceKey)} event.
     */
    public static synchronized void hook(ResourceKey<CreativeModeTab> tabKey, TabSupplier tabSupplier) {
        if (HOOKED.putIfAbsent(tabKey, Boolean.TRUE) != null) {
            return;
        }
        CreativeModeTabEvents.modifyOutputEvent(tabKey).register(output -> {
            List<Item> items = ITEMS.get(tabSupplier);
            if (items != null) {
                for (Item item : items) {
                    output.accept(new ItemStack(item), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                }
            }
        });
    }
}
