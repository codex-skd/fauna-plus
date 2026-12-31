/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.20.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;

import java.util.Map;
import java.util.function.Supplier;

/**
 * 1.20.1 ArmorMaterial is a plain interface (no Holder, no registry): cape materials are
 * ordinary instances, kept as fields with the same ids as the 1.21.1 version.
 */
public class ModArmorMaterials {

    private static final Map<ArmorItem.Type, Integer> CAPE_DEFENSE = Map.of(
            ArmorItem.Type.HELMET, 0,
            ArmorItem.Type.CHESTPLATE, 3,
            ArmorItem.Type.LEGGINGS, 0,
            ArmorItem.Type.BOOTS, 0
    );

    /** Same base durability table vanilla uses (boots 13, leggings 15, chestplate 16, helmet 11). */
    private static final Map<ArmorItem.Type, Integer> CAPE_DURABILITY = Map.of(
            ArmorItem.Type.HELMET, 11,
            ArmorItem.Type.CHESTPLATE, 16,
            ArmorItem.Type.LEGGINGS, 15,
            ArmorItem.Type.BOOTS, 13
    );

    public static final ArmorMaterial WOLF_CAPE_CLASSIC = registerCape("wolf_cape_classic", () -> ModItems.WOLF_PELT_SNOWY);
    public static final ArmorMaterial WOLF_CAPE_TIMBER = registerCape("wolf_cape_timber", () -> ModItems.WOLF_PELT_TIMBER);
    public static final ArmorMaterial WOLF_CAPE_BLACK = registerCape("wolf_cape_black", () -> ModItems.WOLF_PELT_BLACK);
    public static final ArmorMaterial WOLF_CAPE_ARCTIC = registerCape("wolf_cape_arctic", () -> ModItems.WOLF_PELT_ARCTIC);
    public static final ArmorMaterial WOLF_CAPE_BROWN = registerCape("wolf_cape_brown", () -> ModItems.WOLF_PELT_BROWN);
    public static final ArmorMaterial WOLF_CAPE_RED = registerCape("wolf_cape_red", () -> ModItems.WOLF_PELT_RED);
    public static final ArmorMaterial BEAR_CAPE_BROWN = registerCape("bear_cape_brown", () -> ModItems.BEAR_SKIN_BROWN);
    public static final ArmorMaterial BEAR_CAPE_BLACK = registerCape("bear_cape_black", () -> ModItems.BEAR_SKIN_BLACK);
    public static final ArmorMaterial BEAR_CAPE_KERMODE = registerCape("bear_cape_kermode", () -> ModItems.BEAR_SKIN_KERMODE);

    private static ArmorMaterial registerCape(String id, Supplier<RegistryObject<Item>> repair) {
        return new CapeMaterial(id, () -> Ingredient.of(repair.get().get()));
    }

    /** No-op on 1.20.1: there is no armor material registry to register with. */
    public static void init(IEventBus bus) {
    }

    private static class CapeMaterial implements ArmorMaterial {

        private final String id;
        private final Supplier<Ingredient> repair;

        CapeMaterial(String id, Supplier<Ingredient> repair) {
            this.id = id;
            this.repair = repair;
        }

        @Override
        public int getDurabilityForType(ArmorItem.Type type) {
            // Multiplier 5, matching the 1.21.1 item durability (chestplate = 16 * 5 = 80)
            return (int) (CAPE_DURABILITY.get(type) * 5);
        }

        @Override
        public int getDefenseForType(ArmorItem.Type type) {
            return CAPE_DEFENSE.get(type);
        }

        @Override
        public int getEnchantmentValue() {
            return 15;
        }

        @Override
        public SoundEvent getEquipSound() {
            return SoundEvents.ARMOR_EQUIP_LEATHER;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return this.repair.get();
        }

        @Override
        public String getName() {
            // Namespace included so HumanoidArmorLayer resolves
            // fauna_plus:textures/models/armor/<id>_layer_1.png
            return FaunaPlus.MODID + ":" + this.id;
        }

        @Override
        public float getToughness() {
            return 0.0F;
        }

        @Override
        public float getKnockbackResistance() {
            return 0.0F;
        }
    }

}
