package com.mcdevai.sushimod;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(SushiMod.MODID)
public class SushiMod {
    public static final String MODID = "sushimod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public SushiMod(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
