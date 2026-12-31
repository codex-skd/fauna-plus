/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import com.skd.faunaplus.entity.projectile.EntityGoldenGooseEgg;
import com.skd.faunaplus.entity.projectile.EntityGooseEgg;
import com.skd.faunaplus.entity.projectile.EntityPheasantEgg;
import com.skd.faunaplus.entity.projectile.EntityTurkeyEgg;
import com.skd.faunaplus.item.ItemBetterFood;
import com.skd.faunaplus.item.ItemCape;
import com.skd.faunaplus.item.ItemHorseshoeCrabBlood;
import com.skd.faunaplus.item.ItemThrowableCustomEgg;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;

import java.util.function.Consumer;

import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    private static net.minecraft.resources.ResourceKey<Item> itemId(String name) {
        return net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.ITEM, net.minecraft.resources.Identifier.fromNamespaceAndPath(FaunaPlus.MODID, name));
    }

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, FaunaPlus.MODID);

    public static final RegistryObject<Item> VENISON_RAW = ITEMS.register("venisonraw", () -> new ItemBetterFood(new Item.Properties().setId(itemId("venisonraw")), 4, 0F, 32, true));
    public static final RegistryObject<Item> VENISON_COOKED = ITEMS.register("venisoncooked", () -> new ItemBetterFood(new Item.Properties().setId(itemId("venisoncooked")), 8, 1.2F, 32, true));
    public static final RegistryObject<Item> ANTLER = ITEMS.register("antler", () -> new Item(new Item.Properties().setId(itemId("antler"))));
    public static final RegistryObject<Item> BLUBBER = ITEMS.register("blubber", () -> new ItemBetterFood(
        new Item.Properties().setId(itemId("blubber")).component(DataComponents.COOKING_FUEL, new CookingFuel(new ResolvableInt.Constant(800), new ResolvableFloat.Constant(1.0F))), 1, 2.0F, 32, false));
    public static final RegistryObject<Item> PHEASANT_RAW = ITEMS.register("pheasantraw", () -> new ItemBetterFood(new Item.Properties().setId(itemId("pheasantraw")), 3, 0F, 32, true));
    public static final RegistryObject<Item> PHEASANT_COOKED = ITEMS.register("pheasantcooked", () -> new ItemBetterFood(new Item.Properties().setId(itemId("pheasantcooked")), 7, 1.2F, 32, true));
    public static final RegistryObject<Item> CRAB_MEAT_RAW = ITEMS.register("crab_meat_raw", () -> new ItemBetterFood(new Item.Properties().setId(itemId("crab_meat_raw")), 2, 1F, 16, true));
    public static final RegistryObject<Item> CRAB_MEAT_COOKED = ITEMS.register("crab_meat_cooked", () -> new ItemBetterFood(new Item.Properties().setId(itemId("crab_meat_cooked")), 5, 1.2F, 16, true));
    public static final RegistryObject<Item> CRAYFISH_RAW = ITEMS.register("crayfish_raw", () -> new ItemBetterFood(new Item.Properties().setId(itemId("crayfish_raw")), 1, 1F, 16, true));
    public static final RegistryObject<Item> CRAYFISH_COOKED = ITEMS.register("crayfish_cooked", () -> new ItemBetterFood(new Item.Properties().setId(itemId("crayfish_cooked")), 3, 1.2F, 16, true));
    public static final RegistryObject<Item> CRAYFISH_BLUE = ITEMS.register("crayfish_blue", () -> new ItemBetterFood(new Item.Properties().setId(itemId("crayfish_blue")), 1, 1F, 16, true));
    public static final RegistryObject<Item> TURKEY_LEG_RAW = ITEMS.register("turkey_leg_raw", () -> new ItemBetterFood(new Item.Properties().setId(itemId("turkey_leg_raw")), 2, 0F, 16, true));
    public static final RegistryObject<Item> TURKEY_LEG_COOKED = ITEMS.register("turkey_leg_cooked", () -> new ItemBetterFood(new Item.Properties().setId(itemId("turkey_leg_cooked")), 4, 1.2F, 16, true));
    public static final RegistryObject<Item> EEL_MEAT_RAW = ITEMS.register("eel_meat_raw", () -> new ItemBetterFood(new Item.Properties().setId(itemId("eel_meat_raw")), 1, 0F, 32, true));
    public static final RegistryObject<Item> EEL_MEAT_COOKED = ITEMS.register("eel_meat_cooked", () -> new ItemBetterFood(new Item.Properties().setId(itemId("eel_meat_cooked")), 4, 0.7F, 32, true));
    public static final RegistryObject<Item> FRIED_EGG = ITEMS.register("fried_egg", () -> new ItemBetterFood(new Item.Properties().setId(itemId("fried_egg")), 5, 1.5F, 16, true));
    public static final RegistryObject<Item> CALAMARI_RAW = ITEMS.register("calamari_raw", () -> new ItemBetterFood(new Item.Properties().setId(itemId("calamari_raw")), 2, 0.25F, 32, true));
    public static final RegistryObject<Item> CALAMARI_COOKED = ITEMS.register("calamari_cooked", () -> new ItemBetterFood(new Item.Properties().setId(itemId("calamari_cooked")), 7, 0.65F, 32, true));
    public static final RegistryObject<Item> HORSESHOE_CRAB_BLOOD = ITEMS.register("horseshoe_crab_blood", () -> new ItemHorseshoeCrabBlood(new Item.Properties().setId(itemId("horseshoe_crab_blood")).stacksTo(1).craftRemainder(Items.GLASS_BOTTLE)));
    public static final RegistryObject<Item> QUETZAL_FEATHER = ITEMS.register("quetzal_feather", () -> new Item(new Item.Properties().setId(itemId("quetzal_feather"))));
    public static final RegistryObject<Item> PHEASANT_EGG = ITEMS.register("pheasant_egg", () -> new ItemThrowableCustomEgg<>(new Item.Properties().setId(itemId("pheasant_egg")), () -> ModEntities.PROJECTILE_PHEASANT_EGG.get(), EntityPheasantEgg::new, EntityPheasantEgg::new));
    public static final RegistryObject<Item> TURKEY_EGG = ITEMS.register("turkey_egg", () -> new ItemThrowableCustomEgg<>(new Item.Properties().setId(itemId("turkey_egg")), () -> ModEntities.PROJECTILE_TURKEY_EGG.get(), EntityTurkeyEgg::new, EntityTurkeyEgg::new));
    public static final RegistryObject<Item> GOOSE_EGG = ITEMS.register("goose_egg", () -> new ItemThrowableCustomEgg<>(new Item.Properties().setId(itemId("goose_egg")), () -> ModEntities.PROJECTILE_GOOSE_EGG.get(), EntityGooseEgg::new, EntityGooseEgg::new));
    public static final RegistryObject<Item> GOLDEN_GOOSE_EGG = ITEMS.register("golden_goose_egg", () -> new ItemThrowableCustomEgg<>(new Item.Properties().setId(itemId("golden_goose_egg")), () -> ModEntities.PROJECTILE_GOLDEN_GOOSE_EGG.get(), EntityGoldenGooseEgg::new, EntityGoldenGooseEgg::new) {
        @Override
        public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
            tooltip.accept(Component.translatable("tooltip.fauna_plus.golden_goose_egg").withStyle(ChatFormatting.YELLOW).withStyle(ChatFormatting.BOLD));
        }
    });
    public static final RegistryObject<Item> WOLF_PELT_SNOWY = ITEMS.register("wolf_pelt_snowy", () -> new Item(new Item.Properties().setId(itemId("wolf_pelt_snowy"))));
    public static final RegistryObject<Item> WOLF_PELT_TIMBER = ITEMS.register("wolf_pelt_timber", () -> new Item(new Item.Properties().setId(itemId("wolf_pelt_timber"))));
    public static final RegistryObject<Item> WOLF_PELT_BLACK = ITEMS.register("wolf_pelt_black", () -> new Item(new Item.Properties().setId(itemId("wolf_pelt_black"))));
    public static final RegistryObject<Item> WOLF_PELT_ARCTIC = ITEMS.register("wolf_pelt_arctic", () -> new Item(new Item.Properties().setId(itemId("wolf_pelt_arctic"))));
    public static final RegistryObject<Item> WOLF_PELT_BROWN = ITEMS.register("wolf_pelt_brown", () -> new Item(new Item.Properties().setId(itemId("wolf_pelt_brown"))));
    public static final RegistryObject<Item> WOLF_PELT_RED = ITEMS.register("wolf_pelt_red", () -> new Item(new Item.Properties().setId(itemId("wolf_pelt_red"))));
    public static final RegistryObject<Item> BEAR_SKIN_BROWN = ITEMS.register("bear_skin_brown", () -> new Item(new Item.Properties().setId(itemId("bear_skin_brown"))));
    public static final RegistryObject<Item> BEAR_SKIN_BLACK = ITEMS.register("bear_skin_black", () -> new Item(new Item.Properties().setId(itemId("bear_skin_black"))));
    public static final RegistryObject<Item> BEAR_SKIN_KERMODE = ITEMS.register("bear_skin_kermode", () -> new Item(new Item.Properties().setId(itemId("bear_skin_kermode"))));
    public static final RegistryObject<Item> ADVANCEMENT_ICON_JELLYFISH = ITEMS.register("advancement_icon_jellyfish", () -> new Item(new Item.Properties().setId(itemId("advancement_icon_jellyfish"))));
    public static final RegistryObject<Item> ADVANCEMENT_ICON_JELLYFISH_CROSS = ITEMS.register("advancement_icon_jellyfish_cross", () -> new Item(new Item.Properties().setId(itemId("advancement_icon_jellyfish_cross"))));
    public static final RegistryObject<Item> ADVANCEMENT_ICON_SHARK = ITEMS.register("advancement_icon_shark", () -> new Item(new Item.Properties().setId(itemId("advancement_icon_shark"))));
    public static final RegistryObject<Item> ADVANCEMENT_ICON_LAMPREY = ITEMS.register("advancement_icon_lamprey", () -> new Item(new Item.Properties().setId(itemId("advancement_icon_lamprey"))));
    public static final RegistryObject<Item> ADVANCEMENT_ICON_SQUIRREL = ITEMS.register("advancement_icon_squirrel", () -> new Item(new Item.Properties().setId(itemId("advancement_icon_squirrel"))));
    public static final RegistryObject<Item> ADVANCEMENT_ICON_BADGER = ITEMS.register("advancement_icon_badger", () -> new Item(new Item.Properties().setId(itemId("advancement_icon_badger"))));
    public static final RegistryObject<Item> ADVANCEMENT_ICON_SUCCENING = ITEMS.register("advancement_icon_succening", () -> new Item(new Item.Properties().setId(itemId("advancement_icon_succening"))));
    public static final RegistryObject<Item> ADVANCEMENT_ICON_OCTOPUS = ITEMS.register("advancement_icon_octopus", () -> new Item(new Item.Properties().setId(itemId("advancement_icon_octopus"))));
    public static final RegistryObject<Item> WOLF_CAPE_CLASSIC = ITEMS.register("wolf_cape_classic", () -> new ItemCape(ModArmorMaterials.WOLF_CAPE_CLASSIC, new Item.Properties().setId(itemId("wolf_cape_classic"))));
    public static final RegistryObject<Item> WOLF_CAPE_TIMBER = ITEMS.register("wolf_cape_timber", () -> new ItemCape(ModArmorMaterials.WOLF_CAPE_TIMBER, new Item.Properties().setId(itemId("wolf_cape_timber"))));
    public static final RegistryObject<Item> WOLF_CAPE_BLACK = ITEMS.register("wolf_cape_black", () -> new ItemCape(ModArmorMaterials.WOLF_CAPE_BLACK, new Item.Properties().setId(itemId("wolf_cape_black"))));
    public static final RegistryObject<Item> WOLF_CAPE_ARCTIC = ITEMS.register("wolf_cape_arctic", () -> new ItemCape(ModArmorMaterials.WOLF_CAPE_ARCTIC, new Item.Properties().setId(itemId("wolf_cape_arctic"))));
    public static final RegistryObject<Item> WOLF_CAPE_BROWN = ITEMS.register("wolf_cape_brown", () -> new ItemCape(ModArmorMaterials.WOLF_CAPE_BROWN, new Item.Properties().setId(itemId("wolf_cape_brown"))));
    public static final RegistryObject<Item> WOLF_CAPE_RED = ITEMS.register("wolf_cape_red", () -> new ItemCape(ModArmorMaterials.WOLF_CAPE_RED, new Item.Properties().setId(itemId("wolf_cape_red"))));
    public static final RegistryObject<Item> BEAR_CAPE_BROWN = ITEMS.register("bear_cape_brown", () -> new ItemCape(ModArmorMaterials.BEAR_CAPE_BROWN, new Item.Properties().setId(itemId("bear_cape_brown"))));
    public static final RegistryObject<Item> BEAR_CAPE_BLACK = ITEMS.register("bear_cape_black", () -> new ItemCape(ModArmorMaterials.BEAR_CAPE_BLACK, new Item.Properties().setId(itemId("bear_cape_black"))));
    public static final RegistryObject<Item> BEAR_CAPE_KERMODE = ITEMS.register("bear_cape_kermode", () -> new ItemCape(ModArmorMaterials.BEAR_CAPE_KERMODE, new Item.Properties().setId(itemId("bear_cape_kermode"))));
    public static final RegistryObject<BlockItem> TRILLIUM = ITEMS.register("trillium", () -> new BlockItem(ModBlocks.TRILLIUM.get(), new Item.Properties().setId(itemId("trillium")).useBlockDescriptionPrefix()));
    public static final RegistryObject<BlockItem> TURKEY_RAW_BLOCK = ITEMS.register("turkey_raw", () -> new BlockItem(ModBlocks.TURKEY_RAW.get(), new Item.Properties().setId(itemId("turkey_raw")).useBlockDescriptionPrefix()));
    public static final RegistryObject<BlockItem> TURKEY_COOKED_BLOCK = ITEMS.register("turkey_cooked", () -> new BlockItem(ModBlocks.TURKEY_COOKED.get(), new Item.Properties().setId(itemId("turkey_cooked")).useBlockDescriptionPrefix()));

    public static void init(BusGroup bus) {
        ITEMS.register(bus);
    }

}
