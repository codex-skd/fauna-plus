// T0 skeleton. The original 1.21.1 registration code is in git history (commit cfdad13)
// and in the sibling 1.21.1 checkout; it is ported back tanda by tanda.
package com.skd.faunaplus;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(FaunaPlus.MODID)
public class FaunaPlus {
    public static final String MODID = "fauna_plus";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FaunaPlus(IEventBus modBus, ModContainer container) {
        LOGGER.info("Fauna Plus loading (26.1.2 skeleton)");
    }
}
