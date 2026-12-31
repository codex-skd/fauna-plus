/* Ported from Better Animals Plus (c) itsmeow, CC BY-NC-SA 4.0. Adapted for Forge 26.1.2 in Fauna Plus. */
package com.skd.faunaplus;

import com.mojang.logging.LogUtils;
import com.skd.faunaplus.imdlib.IMDLib;
import com.skd.faunaplus.imdlib.entity.EntityTypeContainer;
import com.skd.faunaplus.imdlib.util.registry.CreativeTabRegistry;
import com.skd.faunaplus.init.ModArmorMaterials;
import com.skd.faunaplus.init.ModAttachments;
import com.skd.faunaplus.init.ModBlockEntities;
import com.skd.faunaplus.init.ModBlocks;
import com.skd.faunaplus.init.ModEntities;
import com.skd.faunaplus.init.ModItems;
import com.skd.faunaplus.init.ModTriggers;
import com.skd.faunaplus.init.ModSounds;
import com.skd.faunaplus.event.AdvancementEvents;
import com.skd.faunaplus.network.ModNetwork;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import com.skd.faunaplus.client.FaunaPlusClient;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

@Mod(FaunaPlus.MODID)
public class FaunaPlus {
    public static final String MODID = "fauna_plus";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    private static final RegistryObject<CreativeModeTab> TAB = TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + MODID + ".main"))
            .icon(() -> new ItemStack(ModEntities.PHEASANT.getEggItem().get()))
            .displayItems((params, output) -> {
                ModEntities.getEntities().values().stream()
                        .filter(EntityTypeContainer::hasEgg)
                        .forEach(c -> output.accept(c.getEggItem().get()));
                output.accept(ModItems.VENISON_RAW.get());
                output.accept(ModItems.VENISON_COOKED.get());
                output.accept(ModItems.ANTLER.get());
                output.accept(ModItems.BLUBBER.get());
                output.accept(ModItems.PHEASANT_RAW.get());
                output.accept(ModItems.PHEASANT_COOKED.get());
                output.accept(ModItems.CRAB_MEAT_RAW.get());
                output.accept(ModItems.CRAB_MEAT_COOKED.get());
                output.accept(ModItems.CRAYFISH_RAW.get());
                output.accept(ModItems.CRAYFISH_COOKED.get());
                output.accept(ModItems.CRAYFISH_BLUE.get());
                output.accept(ModItems.TURKEY_LEG_RAW.get());
                output.accept(ModItems.TURKEY_LEG_COOKED.get());
                output.accept(ModItems.EEL_MEAT_RAW.get());
                output.accept(ModItems.EEL_MEAT_COOKED.get());
                output.accept(ModItems.FRIED_EGG.get());
                output.accept(ModItems.CALAMARI_RAW.get());
                output.accept(ModItems.CALAMARI_COOKED.get());
                output.accept(ModItems.HORSESHOE_CRAB_BLOOD.get());
                output.accept(ModItems.WOLF_PELT_SNOWY.get());
                output.accept(ModItems.WOLF_PELT_TIMBER.get());
                output.accept(ModItems.WOLF_PELT_BLACK.get());
                output.accept(ModItems.WOLF_PELT_ARCTIC.get());
                output.accept(ModItems.WOLF_PELT_BROWN.get());
                output.accept(ModItems.WOLF_PELT_RED.get());
                output.accept(ModItems.BEAR_SKIN_BROWN.get());
                output.accept(ModItems.BEAR_SKIN_BLACK.get());
                output.accept(ModItems.BEAR_SKIN_KERMODE.get());
                output.accept(ModItems.WOLF_CAPE_CLASSIC.get());
                output.accept(ModItems.WOLF_CAPE_TIMBER.get());
                output.accept(ModItems.WOLF_CAPE_BLACK.get());
                output.accept(ModItems.WOLF_CAPE_ARCTIC.get());
                output.accept(ModItems.WOLF_CAPE_BROWN.get());
                output.accept(ModItems.WOLF_CAPE_RED.get());
                output.accept(ModItems.BEAR_CAPE_BROWN.get());
                output.accept(ModItems.BEAR_CAPE_BLACK.get());
                output.accept(ModItems.BEAR_CAPE_KERMODE.get());
                output.accept(ModItems.QUETZAL_FEATHER.get());
                output.accept(ModItems.PHEASANT_EGG.get());
                output.accept(ModItems.TURKEY_EGG.get());
                output.accept(ModItems.GOOSE_EGG.get());
                output.accept(ModItems.GOLDEN_GOOSE_EGG.get());
                output.accept(ModItems.TRILLIUM.get());
                output.accept(ModItems.TURKEY_RAW_BLOCK.get());
                output.accept(ModItems.TURKEY_COOKED_BLOCK.get());
            })
            .build());
    public static final CreativeTabRegistry.TabSupplier TAB_SUPPLIER = () -> TAB.get();

    public FaunaPlus(FMLJavaModLoadingContext context) {
        BusGroup modBus = context.getModBusGroup();
        IMDLib.setRegistry(MODID);
        ModEntities.init();
        ModNetwork.init(modBus);
        AdvancementEvents.init();
        ModBlocks.init(modBus);
        ModBlockEntities.init(modBus);
        ModSounds.init(modBus);
        ModItems.init(modBus);
        ModTriggers.init(modBus);
        ModAttachments.init(modBus);
        TABS.register(modBus);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            FaunaPlusClient.init(modBus);
        }
        LOGGER.info("Fauna Plus loading");
    }
}
