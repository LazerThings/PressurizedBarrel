package com.lazerthings.prbarrel;

import com.lazerthings.prbarrel.registry.ModBlockEntities;
import com.lazerthings.prbarrel.registry.ModBlocks;
import com.lazerthings.prbarrel.registry.ModItems;
import com.lazerthings.prbarrel.registry.ModMenuTypes;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(PressurizedBarrelMod.MODID)
public class PressurizedBarrelMod {
    public static final String MODID = "prbarrel";

    public PressurizedBarrelMod(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
        ModMenuTypes.MENU_TYPES.register(modEventBus);

        modEventBus.addListener(this::onBuildCreativeTabs);
    }

    private void onBuildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.insertAfter(
                new ItemStack(Items.BARREL),
                new ItemStack(ModItems.PRESSURIZED_BARREL.get()),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                new ItemStack(ModItems.PRESSURIZED_BARREL.get()),
                new ItemStack(ModItems.BREEZE_PRESSURIZED_BARREL.get()),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
    }
}
