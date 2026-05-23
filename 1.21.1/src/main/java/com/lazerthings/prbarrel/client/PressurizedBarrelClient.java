package com.lazerthings.prbarrel.client;

import com.lazerthings.prbarrel.PressurizedBarrelMod;
import com.lazerthings.prbarrel.registry.ModBlocks;
import com.lazerthings.prbarrel.registry.ModItems;
import com.lazerthings.prbarrel.registry.ModMenuTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = PressurizedBarrelMod.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class PressurizedBarrelClient {
    // 0xDCB3B3 = 70% original + 30% darkred(#8B0000).
    private static final int PRESSURIZED_TINT = 0xFFDCB3B3;
    // 0x80B0FF — strong light-blue multiplier. Drops the red channel hard,
    // keeps blue at full so the wood reads clearly bluish (multiplication
    // tint can't add color, only shift the balance).
    private static final int BREEZE_TINT = 0xFF80B0FF;

    private PressurizedBarrelClient() {}

    @SubscribeEvent
    public static void onRegisterBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> PRESSURIZED_TINT, ModBlocks.PRESSURIZED_BARREL.get());
        event.register((state, level, pos, tintIndex) -> BREEZE_TINT, ModBlocks.BREEZE_PRESSURIZED_BARREL.get());
    }

    @SubscribeEvent
    public static void onRegisterItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> PRESSURIZED_TINT, ModItems.PRESSURIZED_BARREL.get());
        event.register((stack, tintIndex) -> BREEZE_TINT, ModItems.BREEZE_PRESSURIZED_BARREL.get());
    }

    @SubscribeEvent
    public static void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.BREEZE_PRESSURIZED_BARREL.get(), BreezePressurizedBarrelScreen::new);
    }
}
