package com.lazerthings.prbarrel.registry;

import com.lazerthings.prbarrel.PressurizedBarrelMod;
import com.lazerthings.prbarrel.block.BreezePressurizedBarrelBlockEntity;
import com.lazerthings.prbarrel.block.PressurizedBarrelBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
        DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, PressurizedBarrelMod.MODID);

    public static final Supplier<BlockEntityType<PressurizedBarrelBlockEntity>> PRESSURIZED_BARREL =
        BLOCK_ENTITY_TYPES.register(
            "pressurized_barrel",
            () -> BlockEntityType.Builder
                .of(PressurizedBarrelBlockEntity::new, ModBlocks.PRESSURIZED_BARREL.get())
                .build(null)
        );

    public static final Supplier<BlockEntityType<BreezePressurizedBarrelBlockEntity>> BREEZE_PRESSURIZED_BARREL =
        BLOCK_ENTITY_TYPES.register(
            "breeze_pressurized_barrel",
            () -> BlockEntityType.Builder
                .of(BreezePressurizedBarrelBlockEntity::new, ModBlocks.BREEZE_PRESSURIZED_BARREL.get())
                .build(null)
        );

    private ModBlockEntities() {}
}
