/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Fabric 26.3 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.projectile.EntityGoldenGooseEgg;
import com.skd.faunaplus.entity.projectile.EntityGooseEgg;
import com.skd.faunaplus.entity.projectile.EntityPheasantEgg;
import com.skd.faunaplus.entity.projectile.EntityTurkeyEgg;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.util.registry.RegistrySupplier;
import com.skd.faunaplus.item.ItemBetterFood;
import com.skd.faunaplus.item.ItemCape;
import com.skd.faunaplus.item.ItemHorseshoeCrabBlood;
import com.skd.faunaplus.item.ItemThrowableCustomEgg;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;

import java.util.function.Consumer;

public class ModItems {

    /** Item registration helper replacing {@code DeferredRegister.Items}: the item id must be
     *  set on the properties before the item is constructed (26.x requirement). */
    private static final ItemRegistrar ITEMS = new ItemRegistrar();

    public static final RegistrySupplier<Item> VENISON_RAW = ITEMS.registerItem("venisonraw", p -> new ItemBetterFood(p, 4, 0F, 32, true));
    public static final RegistrySupplier<Item> VENISON_COOKED = ITEMS.registerItem("venisoncooked", p -> new ItemBetterFood(p, 8, 1.2F, 32, true));
    public static final RegistrySupplier<Item> ANTLER = ITEMS.registerItem("antler", Item::new);
    public static final RegistrySupplier<Item> BLUBBER = ITEMS.registerItem("blubber", p -> new ItemBetterFood(
        p.component(DataComponents.COOKING_FUEL, new CookingFuel(new ResolvableInt.Constant(800), new ResolvableFloat.Constant(1.0F))), 1, 2.0F, 32, false));
    public static final RegistrySupplier<Item> PHEASANT_RAW = ITEMS.registerItem("pheasantraw", p -> new ItemBetterFood(p, 3, 0F, 32, true));
    public static final RegistrySupplier<Item> PHEASANT_COOKED = ITEMS.registerItem("pheasantcooked", p -> new ItemBetterFood(p, 7, 1.2F, 32, true));
    public static final RegistrySupplier<Item> CRAB_MEAT_RAW = ITEMS.registerItem("crab_meat_raw", p -> new ItemBetterFood(p, 2, 1F, 16, true));
    public static final RegistrySupplier<Item> CRAB_MEAT_COOKED = ITEMS.registerItem("crab_meat_cooked", p -> new ItemBetterFood(p, 5, 1.2F, 16, true));
    public static final RegistrySupplier<Item> CRAYFISH_RAW = ITEMS.registerItem("crayfish_raw", p -> new ItemBetterFood(p, 1, 1F, 16, true));
    public static final RegistrySupplier<Item> CRAYFISH_COOKED = ITEMS.registerItem("crayfish_cooked", p -> new ItemBetterFood(p, 3, 1.2F, 16, true));
    public static final RegistrySupplier<Item> CRAYFISH_BLUE = ITEMS.registerItem("crayfish_blue", p -> new ItemBetterFood(p, 1, 1F, 16, true));
    public static final RegistrySupplier<Item> TURKEY_LEG_RAW = ITEMS.registerItem("turkey_leg_raw", p -> new ItemBetterFood(p, 2, 0F, 16, true));
    public static final RegistrySupplier<Item> TURKEY_LEG_COOKED = ITEMS.registerItem("turkey_leg_cooked", p -> new ItemBetterFood(p, 4, 1.2F, 16, true));
    public static final RegistrySupplier<Item> EEL_MEAT_RAW = ITEMS.registerItem("eel_meat_raw", p -> new ItemBetterFood(p, 1, 0F, 32, true));
    public static final RegistrySupplier<Item> EEL_MEAT_COOKED = ITEMS.registerItem("eel_meat_cooked", p -> new ItemBetterFood(p, 4, 0.7F, 32, true));
    public static final RegistrySupplier<Item> FRIED_EGG = ITEMS.registerItem("fried_egg", p -> new ItemBetterFood(p, 5, 1.5F, 16, true));
    public static final RegistrySupplier<Item> CALAMARI_RAW = ITEMS.registerItem("calamari_raw", p -> new ItemBetterFood(p, 2, 0.25F, 32, true));
    public static final RegistrySupplier<Item> CALAMARI_COOKED = ITEMS.registerItem("calamari_cooked", p -> new ItemBetterFood(p, 7, 0.65F, 32, true));
    public static final RegistrySupplier<Item> HORSESHOE_CRAB_BLOOD = ITEMS.registerItem("horseshoe_crab_blood", p -> new ItemHorseshoeCrabBlood(p.stacksTo(1).craftRemainder(Items.GLASS_BOTTLE)));
    public static final RegistrySupplier<Item> QUETZAL_FEATHER = ITEMS.registerItem("quetzal_feather", Item::new);
    public static final RegistrySupplier<Item> PHEASANT_EGG = ITEMS.registerItem("pheasant_egg", p -> new ItemThrowableCustomEgg<>(p, () -> ModEntities.PROJECTILE_PHEASANT_EGG.get(), EntityPheasantEgg::new, EntityPheasantEgg::new));
    public static final RegistrySupplier<Item> TURKEY_EGG = ITEMS.registerItem("turkey_egg", p -> new ItemThrowableCustomEgg<>(p, () -> ModEntities.PROJECTILE_TURKEY_EGG.get(), EntityTurkeyEgg::new, EntityTurkeyEgg::new));
    public static final RegistrySupplier<Item> GOOSE_EGG = ITEMS.registerItem("goose_egg", p -> new ItemThrowableCustomEgg<>(p, () -> ModEntities.PROJECTILE_GOOSE_EGG.get(), EntityGooseEgg::new, EntityGooseEgg::new));
    public static final RegistrySupplier<Item> GOLDEN_GOOSE_EGG = ITEMS.registerItem("golden_goose_egg", p -> new ItemThrowableCustomEgg<>(p, () -> ModEntities.PROJECTILE_GOLDEN_GOOSE_EGG.get(), EntityGoldenGooseEgg::new, EntityGoldenGooseEgg::new) {
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
            tooltip.accept(Component.translatable("tooltip.fauna_plus.golden_goose_egg").withStyle(ChatFormatting.YELLOW).withStyle(ChatFormatting.BOLD));
        }
    });
    public static final RegistrySupplier<Item> WOLF_PELT_SNOWY = ITEMS.registerItem("wolf_pelt_snowy", Item::new);
    public static final RegistrySupplier<Item> WOLF_PELT_TIMBER = ITEMS.registerItem("wolf_pelt_timber", Item::new);
    public static final RegistrySupplier<Item> WOLF_PELT_BLACK = ITEMS.registerItem("wolf_pelt_black", Item::new);
    public static final RegistrySupplier<Item> WOLF_PELT_ARCTIC = ITEMS.registerItem("wolf_pelt_arctic", Item::new);
    public static final RegistrySupplier<Item> WOLF_PELT_BROWN = ITEMS.registerItem("wolf_pelt_brown", Item::new);
    public static final RegistrySupplier<Item> WOLF_PELT_RED = ITEMS.registerItem("wolf_pelt_red", Item::new);
    public static final RegistrySupplier<Item> BEAR_SKIN_BROWN = ITEMS.registerItem("bear_skin_brown", Item::new);
    public static final RegistrySupplier<Item> BEAR_SKIN_BLACK = ITEMS.registerItem("bear_skin_black", Item::new);
    public static final RegistrySupplier<Item> BEAR_SKIN_KERMODE = ITEMS.registerItem("bear_skin_kermode", Item::new);
    public static final RegistrySupplier<Item> ADVANCEMENT_ICON_JELLYFISH = ITEMS.registerItem("advancement_icon_jellyfish", Item::new);
    public static final RegistrySupplier<Item> ADVANCEMENT_ICON_JELLYFISH_CROSS = ITEMS.registerItem("advancement_icon_jellyfish_cross", Item::new);
    public static final RegistrySupplier<Item> ADVANCEMENT_ICON_SHARK = ITEMS.registerItem("advancement_icon_shark", Item::new);
    public static final RegistrySupplier<Item> ADVANCEMENT_ICON_LAMPREY = ITEMS.registerItem("advancement_icon_lamprey", Item::new);
    public static final RegistrySupplier<Item> ADVANCEMENT_ICON_SQUIRREL = ITEMS.registerItem("advancement_icon_squirrel", Item::new);
    public static final RegistrySupplier<Item> ADVANCEMENT_ICON_BADGER = ITEMS.registerItem("advancement_icon_badger", Item::new);
    public static final RegistrySupplier<Item> ADVANCEMENT_ICON_SUCCENING = ITEMS.registerItem("advancement_icon_succening", Item::new);
    public static final RegistrySupplier<Item> ADVANCEMENT_ICON_OCTOPUS = ITEMS.registerItem("advancement_icon_octopus", Item::new);
    public static final RegistrySupplier<Item> WOLF_CAPE_CLASSIC = ITEMS.registerItem("wolf_cape_classic", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_CLASSIC, p));
    public static final RegistrySupplier<Item> WOLF_CAPE_TIMBER = ITEMS.registerItem("wolf_cape_timber", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_TIMBER, p));
    public static final RegistrySupplier<Item> WOLF_CAPE_BLACK = ITEMS.registerItem("wolf_cape_black", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_BLACK, p));
    public static final RegistrySupplier<Item> WOLF_CAPE_ARCTIC = ITEMS.registerItem("wolf_cape_arctic", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_ARCTIC, p));
    public static final RegistrySupplier<Item> WOLF_CAPE_BROWN = ITEMS.registerItem("wolf_cape_brown", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_BROWN, p));
    public static final RegistrySupplier<Item> WOLF_CAPE_RED = ITEMS.registerItem("wolf_cape_red", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_RED, p));
    public static final RegistrySupplier<Item> BEAR_CAPE_BROWN = ITEMS.registerItem("bear_cape_brown", p -> new ItemCape(ModArmorMaterials.BEAR_CAPE_BROWN, p));
    public static final RegistrySupplier<Item> BEAR_CAPE_BLACK = ITEMS.registerItem("bear_cape_black", p -> new ItemCape(ModArmorMaterials.BEAR_CAPE_BLACK, p));
    public static final RegistrySupplier<Item> BEAR_CAPE_KERMODE = ITEMS.registerItem("bear_cape_kermode", p -> new ItemCape(ModArmorMaterials.BEAR_CAPE_KERMODE, p));
    public static final RegistrySupplier<BlockItem> TRILLIUM = ITEMS.registerSimpleBlockItem(ModBlocks.TRILLIUM);
    public static final RegistrySupplier<BlockItem> TURKEY_RAW_BLOCK = ITEMS.registerSimpleBlockItem(ModBlocks.TURKEY_RAW);
    public static final RegistrySupplier<BlockItem> TURKEY_COOKED_BLOCK = ITEMS.registerSimpleBlockItem(ModBlocks.TURKEY_COOKED);

    /** Item registration helper replacing {@code DeferredRegister.Items}: the item id must be
     *  set on the properties before the item is constructed (26.x requirement). */
    public static class ItemRegistrar {
        public <I extends Item> RegistrySupplier<I> registerItem(String name, java.util.function.Function<Item.Properties, I> factory) {
            Identifier id = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, name);
            I item = factory.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)));
            return IMDLib.getRegistry(Registries.ITEM).register(id, () -> item);
        }

        @SuppressWarnings("unchecked")
        public <B extends net.minecraft.world.level.block.Block> RegistrySupplier<BlockItem> registerSimpleBlockItem(RegistrySupplier<B> block) {
            Identifier id = Identifier.fromNamespaceAndPath(FaunaPlus.MODID, block.getId().getPath());
            // NOTE(port): no description prefix override - block items use the block translation key by default.
            BlockItem item = new BlockItem(block.get(), new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)));
            return IMDLib.getRegistry(Registries.ITEM).register(id, () -> item);
        }
    }

    public static void init() {
        // Ensures the class is loaded (and its items registered) at mod init time.
    }

}
