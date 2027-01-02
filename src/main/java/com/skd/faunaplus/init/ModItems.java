/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for NeoForge 1.21.1 in Fauna Plus. */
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
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.RecipeType;

import java.util.List;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FaunaPlus.MODID);

    public static final DeferredItem<Item> VENISON_RAW = ITEMS.registerItem("venisonraw", p -> new ItemBetterFood(4, 0F, 32, true));
    public static final DeferredItem<Item> VENISON_COOKED = ITEMS.registerItem("venisoncooked", p -> new ItemBetterFood(8, 1.2F, 32, true));
    public static final DeferredItem<Item> ANTLER = ITEMS.registerItem("antler", Item::new);
    public static final DeferredItem<Item> BLUBBER = ITEMS.registerItem("blubber", p -> new ItemBetterFood(1, 2.0F, 32, false) {
        @Override
        public int getBurnTime(ItemStack stack, RecipeType<?> recipeType) {
            return 800;
        }
    });
    public static final DeferredItem<Item> PHEASANT_RAW = ITEMS.registerItem("pheasantraw", p -> new ItemBetterFood(3, 0F, 32, true));
    public static final DeferredItem<Item> PHEASANT_COOKED = ITEMS.registerItem("pheasantcooked", p -> new ItemBetterFood(7, 1.2F, 32, true));
    public static final DeferredItem<Item> CRAB_MEAT_RAW = ITEMS.registerItem("crab_meat_raw", p -> new ItemBetterFood(2, 1F, 16, true));
    public static final DeferredItem<Item> CRAB_MEAT_COOKED = ITEMS.registerItem("crab_meat_cooked", p -> new ItemBetterFood(5, 1.2F, 16, true));
    public static final DeferredItem<Item> CRAYFISH_RAW = ITEMS.registerItem("crayfish_raw", p -> new ItemBetterFood(1, 1F, 16, true));
    public static final DeferredItem<Item> CRAYFISH_COOKED = ITEMS.registerItem("crayfish_cooked", p -> new ItemBetterFood(3, 1.2F, 16, true));
    public static final DeferredItem<Item> CRAYFISH_BLUE = ITEMS.registerItem("crayfish_blue", p -> new ItemBetterFood(1, 1F, 16, true));
    public static final DeferredItem<Item> TURKEY_LEG_RAW = ITEMS.registerItem("turkey_leg_raw", p -> new ItemBetterFood(2, 0F, 16, true));
    public static final DeferredItem<Item> TURKEY_LEG_COOKED = ITEMS.registerItem("turkey_leg_cooked", p -> new ItemBetterFood(4, 1.2F, 16, true));
    public static final DeferredItem<Item> EEL_MEAT_RAW = ITEMS.registerItem("eel_meat_raw", p -> new ItemBetterFood(1, 0F, 32, true));
    public static final DeferredItem<Item> EEL_MEAT_COOKED = ITEMS.registerItem("eel_meat_cooked", p -> new ItemBetterFood(4, 0.7F, 32, true));
    public static final DeferredItem<Item> FRIED_EGG = ITEMS.registerItem("fried_egg", p -> new ItemBetterFood(5, 1.5F, 16, true));
    public static final DeferredItem<Item> CALAMARI_RAW = ITEMS.registerItem("calamari_raw", p -> new ItemBetterFood(2, 0.25F, 32, true));
    public static final DeferredItem<Item> CALAMARI_COOKED = ITEMS.registerItem("calamari_cooked", p -> new ItemBetterFood(7, 0.65F, 32, true));
    public static final DeferredItem<Item> HORSESHOE_CRAB_BLOOD = ITEMS.registerItem("horseshoe_crab_blood", p -> new ItemHorseshoeCrabBlood(p.stacksTo(1).craftRemainder(Items.GLASS_BOTTLE)));
    public static final DeferredItem<Item> QUETZAL_FEATHER = ITEMS.registerItem("quetzal_feather", Item::new);
    public static final DeferredItem<Item> PHEASANT_EGG = ITEMS.registerItem("pheasant_egg", p -> new ItemThrowableCustomEgg<>(p, () -> ModEntities.PROJECTILE_PHEASANT_EGG.get(), EntityPheasantEgg::new, EntityPheasantEgg::new));
    public static final DeferredItem<Item> TURKEY_EGG = ITEMS.registerItem("turkey_egg", p -> new ItemThrowableCustomEgg<>(p, () -> ModEntities.PROJECTILE_TURKEY_EGG.get(), EntityTurkeyEgg::new, EntityTurkeyEgg::new));
    public static final DeferredItem<Item> GOOSE_EGG = ITEMS.registerItem("goose_egg", p -> new ItemThrowableCustomEgg<>(p, () -> ModEntities.PROJECTILE_GOOSE_EGG.get(), EntityGooseEgg::new, EntityGooseEgg::new));
    public static final DeferredItem<Item> GOLDEN_GOOSE_EGG = ITEMS.registerItem("golden_goose_egg", p -> new ItemThrowableCustomEgg<>(p, () -> ModEntities.PROJECTILE_GOLDEN_GOOSE_EGG.get(), EntityGoldenGooseEgg::new, EntityGoldenGooseEgg::new) {
        @Override
        public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("tooltip.fauna_plus.golden_goose_egg").withStyle(ChatFormatting.YELLOW).withStyle(ChatFormatting.BOLD));
        }
    });
    public static final DeferredItem<Item> WOLF_PELT_SNOWY = ITEMS.registerItem("wolf_pelt_snowy", Item::new);
    public static final DeferredItem<Item> WOLF_PELT_TIMBER = ITEMS.registerItem("wolf_pelt_timber", Item::new);
    public static final DeferredItem<Item> WOLF_PELT_BLACK = ITEMS.registerItem("wolf_pelt_black", Item::new);
    public static final DeferredItem<Item> WOLF_PELT_ARCTIC = ITEMS.registerItem("wolf_pelt_arctic", Item::new);
    public static final DeferredItem<Item> WOLF_PELT_BROWN = ITEMS.registerItem("wolf_pelt_brown", Item::new);
    public static final DeferredItem<Item> WOLF_PELT_RED = ITEMS.registerItem("wolf_pelt_red", Item::new);
    public static final DeferredItem<Item> BEAR_SKIN_BROWN = ITEMS.registerItem("bear_skin_brown", Item::new);
    public static final DeferredItem<Item> BEAR_SKIN_BLACK = ITEMS.registerItem("bear_skin_black", Item::new);
    public static final DeferredItem<Item> BEAR_SKIN_KERMODE = ITEMS.registerItem("bear_skin_kermode", Item::new);
    public static final DeferredItem<Item> ADVANCEMENT_ICON_JELLYFISH = ITEMS.registerItem("advancement_icon_jellyfish", Item::new);
    public static final DeferredItem<Item> ADVANCEMENT_ICON_JELLYFISH_CROSS = ITEMS.registerItem("advancement_icon_jellyfish_cross", Item::new);
    public static final DeferredItem<Item> ADVANCEMENT_ICON_SHARK = ITEMS.registerItem("advancement_icon_shark", Item::new);
    public static final DeferredItem<Item> ADVANCEMENT_ICON_LAMPREY = ITEMS.registerItem("advancement_icon_lamprey", Item::new);
    public static final DeferredItem<Item> ADVANCEMENT_ICON_SQUIRREL = ITEMS.registerItem("advancement_icon_squirrel", Item::new);
    public static final DeferredItem<Item> ADVANCEMENT_ICON_BADGER = ITEMS.registerItem("advancement_icon_badger", Item::new);
    public static final DeferredItem<Item> ADVANCEMENT_ICON_SUCCENING = ITEMS.registerItem("advancement_icon_succening", Item::new);
    public static final DeferredItem<Item> ADVANCEMENT_ICON_OCTOPUS = ITEMS.registerItem("advancement_icon_octopus", Item::new);
    public static final DeferredItem<Item> WOLF_CAPE_CLASSIC = ITEMS.registerItem("wolf_cape_classic", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_CLASSIC, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<Item> WOLF_CAPE_TIMBER = ITEMS.registerItem("wolf_cape_timber", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_TIMBER, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<Item> WOLF_CAPE_BLACK = ITEMS.registerItem("wolf_cape_black", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_BLACK, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<Item> WOLF_CAPE_ARCTIC = ITEMS.registerItem("wolf_cape_arctic", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_ARCTIC, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<Item> WOLF_CAPE_BROWN = ITEMS.registerItem("wolf_cape_brown", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_BROWN, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<Item> WOLF_CAPE_RED = ITEMS.registerItem("wolf_cape_red", p -> new ItemCape(ModArmorMaterials.WOLF_CAPE_RED, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<Item> BEAR_CAPE_BROWN = ITEMS.registerItem("bear_cape_brown", p -> new ItemCape(ModArmorMaterials.BEAR_CAPE_BROWN, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<Item> BEAR_CAPE_BLACK = ITEMS.registerItem("bear_cape_black", p -> new ItemCape(ModArmorMaterials.BEAR_CAPE_BLACK, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<Item> BEAR_CAPE_KERMODE = ITEMS.registerItem("bear_cape_kermode", p -> new ItemCape(ModArmorMaterials.BEAR_CAPE_KERMODE, p.durability(ArmorItem.Type.CHESTPLATE.getDurability(5))));
    public static final DeferredItem<BlockItem> TRILLIUM = ITEMS.registerSimpleBlockItem(ModBlocks.TRILLIUM);
    public static final DeferredItem<BlockItem> TURKEY_RAW_BLOCK = ITEMS.registerSimpleBlockItem(ModBlocks.TURKEY_RAW);
    public static final DeferredItem<BlockItem> TURKEY_COOKED_BLOCK = ITEMS.registerSimpleBlockItem(ModBlocks.TURKEY_COOKED);

    public static void init(IEventBus bus) {
        ITEMS.register(bus);
    }

}
