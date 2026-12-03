package com.mcdevai.sushimod;

import java.util.List;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(SushiMod.MODID)
public class SushiMod {
    public static final String MODID = "sushimod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    // まぐろ寿司: 満腹度 +6、隠し満腹度 +10、移動速度上昇（10秒・レベル1）、幸運（10秒・レベル1）
    // 隠し満腹度は「栄養 × 係数 × 2」で決まるため、係数は 10 / (6 × 2)。
    // 効果は、26.1.2 の書き方（Item.Properties.food の第2引数に Consumable を渡す）で付ける。
    // 10秒 = 200 tick。レベル1 = 増幅 0。
    public static final DeferredItem<Item> MAGURO_SUSHI = ITEMS.registerSimpleItem("maguro_sushi", p -> p.food(
            new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(10f / 12f)
                    .build(),
            Consumable.builder()
                    .onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
                            new MobEffectInstance(MobEffects.SPEED, 200, 0),
                            new MobEffectInstance(MobEffects.LUCK, 200, 0)), 1.0f))
                    .build()));

    public SushiMod(IEventBus modEventBus) {
        ITEMS.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    // 食べ物のタブにまぐろ寿司を入れる
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(MAGURO_SUSHI);
        }
    }
}
