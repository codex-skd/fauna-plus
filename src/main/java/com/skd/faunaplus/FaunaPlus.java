package com.skd.faunaplus;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(FaunaPlus.MODID)
public class FaunaPlus {
    public static final String MODID = "fauna_plus";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FaunaPlus() {
        LOGGER.info("Fauna Plus loading");
    }
}
