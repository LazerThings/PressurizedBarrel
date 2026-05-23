package com.lazerthings.prbarrel.registry;

import com.lazerthings.prbarrel.PressurizedBarrelMod;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PressurizedBarrelMod.MODID);

    public static final DeferredItem<BlockItem> PRESSURIZED_BARREL =
        ITEMS.registerSimpleBlockItem(ModBlocks.PRESSURIZED_BARREL);

    public static final DeferredItem<BlockItem> BREEZE_PRESSURIZED_BARREL =
        ITEMS.registerSimpleBlockItem(ModBlocks.BREEZE_PRESSURIZED_BARREL);

    private ModItems() {}
}
