/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 1.21.1 in Fauna Plus. */
package com.skd.faunaplus.init;

import com.skd.faunaplus.FaunaPlus;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class ModArmorMaterials {

    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, FaunaPlus.MODID);

    private static final Map<String, ArmorMaterial> INSTANCES = new java.util.HashMap<>();
    private static final Map<String, Supplier<RegistryObject<Item>>> REPAIRS = new java.util.HashMap<>();

    private static final Map<ArmorItem.Type, Integer> CAPE_DEFENSE = Map.of(
            ArmorItem.Type.HELMET, 0,
            ArmorItem.Type.CHESTPLATE, 3,
            ArmorItem.Type.LEGGINGS, 0,
            ArmorItem.Type.BOOTS, 0
    );

    public static final RegistryObject<ArmorMaterial> WOLF_CAPE_CLASSIC = registerCape("wolf_cape_classic", () -> ModItems.WOLF_PELT_SNOWY);
    public static final RegistryObject<ArmorMaterial> WOLF_CAPE_TIMBER = registerCape("wolf_cape_timber", () -> ModItems.WOLF_PELT_TIMBER);
    public static final RegistryObject<ArmorMaterial> WOLF_CAPE_BLACK = registerCape("wolf_cape_black", () -> ModItems.WOLF_PELT_BLACK);
    public static final RegistryObject<ArmorMaterial> WOLF_CAPE_ARCTIC = registerCape("wolf_cape_arctic", () -> ModItems.WOLF_PELT_ARCTIC);
    public static final RegistryObject<ArmorMaterial> WOLF_CAPE_BROWN = registerCape("wolf_cape_brown", () -> ModItems.WOLF_PELT_BROWN);
    public static final RegistryObject<ArmorMaterial> WOLF_CAPE_RED = registerCape("wolf_cape_red", () -> ModItems.WOLF_PELT_RED);
    public static final RegistryObject<ArmorMaterial> BEAR_CAPE_BROWN = registerCape("bear_cape_brown", () -> ModItems.BEAR_SKIN_BROWN);
    public static final RegistryObject<ArmorMaterial> BEAR_CAPE_BLACK = registerCape("bear_cape_black", () -> ModItems.BEAR_SKIN_BLACK);
    public static final RegistryObject<ArmorMaterial> BEAR_CAPE_KERMODE = registerCape("bear_cape_kermode", () -> ModItems.BEAR_SKIN_KERMODE);

    // Items are registered before the armor material registry, so the instances are created eagerly here and shared
    // between the registry and the cape items (which are built with Holder.direct).

    private static RegistryObject<ArmorMaterial> registerCape(String id, Supplier<RegistryObject<Item>> repair) {
        REPAIRS.put(id, repair);
        return ARMOR_MATERIALS.register(id, () -> instance(id));
    }

    private static ArmorMaterial instance(String id) {
        Supplier<RegistryObject<Item>> repair = REPAIRS.get(id);
        return INSTANCES.computeIfAbsent(id, key -> new ArmorMaterial(CAPE_DEFENSE, 15, SoundEvents.ARMOR_EQUIP_LEATHER,
                () -> Ingredient.of(repair.get().get()),
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(FaunaPlus.MODID, id))),
                0.0F, 0.0F));
    }

    /** Holder usable at item construction time, before the material is registered. */
    public static net.minecraft.core.Holder<ArmorMaterial> holder(RegistryObject<ArmorMaterial> material) {
        return net.minecraft.core.Holder.direct(instance(material.getId().getPath()));
    }

    public static void init(IEventBus bus) {
        ARMOR_MATERIALS.register(bus);
    }

}
