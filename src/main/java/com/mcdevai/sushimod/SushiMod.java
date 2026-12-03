package com.mcdevai.sushimod;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

// ここの値は META-INF/neoforge.mods.toml の modId と一致させる
@Mod(SushiMod.MODID)
public class SushiMod {
    public static final String MODID = "sushimod";
    public static final Logger LOGGER = LogUtils.getLogger();

    // アイテム登録用。PR 2 でまぐろ寿司を追加する
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public SushiMod(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        LOGGER.info("寿司MOD を読み込みました");
    }
}