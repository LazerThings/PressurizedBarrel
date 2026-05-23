package com.lazerthings.prbarrel.registry;

import com.lazerthings.prbarrel.PressurizedBarrelMod;
import com.lazerthings.prbarrel.block.BreezePressurizedBarrelBlock;
import com.lazerthings.prbarrel.block.PressurizedBarrelBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(PressurizedBarrelMod.MODID);

    public static final DeferredBlock<PressurizedBarrelBlock> PRESSURIZED_BARREL = BLOCKS.registerBlock(
        "pressurized_barrel",
        PressurizedBarrelBlock::new,
        () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL)
    );

    public static final DeferredBlock<BreezePressurizedBarrelBlock> BREEZE_PRESSURIZED_BARREL = BLOCKS.registerBlock(
        "breeze_pressurized_barrel",
        BreezePressurizedBarrelBlock::new,
        () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL)
    );

    private ModBlocks() {}
}
