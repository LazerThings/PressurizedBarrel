package com.lazerthings.prbarrel.registry;

import com.lazerthings.prbarrel.PressurizedBarrelMod;
import com.lazerthings.prbarrel.menu.BreezePressurizedBarrelMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
        DeferredRegister.create(Registries.MENU, PressurizedBarrelMod.MODID);

    public static final Supplier<MenuType<BreezePressurizedBarrelMenu>> BREEZE_PRESSURIZED_BARREL =
        MENU_TYPES.register(
            "breeze_pressurized_barrel",
            () -> IMenuTypeExtension.create((id, inv, data) -> new BreezePressurizedBarrelMenu(id, inv))
        );

    private ModMenuTypes() {}
}
