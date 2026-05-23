package com.lazerthings.prbarrel.block;

import com.lazerthings.prbarrel.PressurizedBarrelMod;
import com.lazerthings.prbarrel.menu.BreezePressurizedBarrelMenu;
import com.lazerthings.prbarrel.registry.ModBlockEntities;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class BreezePressurizedBarrelBlockEntity extends RandomizableContainerBlockEntity {
    public static final int CONTAINER_SIZE = BreezePressurizedBarrelMenu.CONTAINER_SIZE;

    private NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);

    private final ContainerOpenersCounter openersCounter = new ContainerOpenersCounter() {
        @Override
        protected void onOpen(Level level, BlockPos pos, BlockState state) {
            BreezePressurizedBarrelBlockEntity.this.playSound(state, SoundEvents.BARREL_OPEN);
            BreezePressurizedBarrelBlockEntity.this.updateBlockState(state, true);
        }

        @Override
        protected void onClose(Level level, BlockPos pos, BlockState state) {
            BreezePressurizedBarrelBlockEntity.this.playSound(state, SoundEvents.BARREL_CLOSE);
            BreezePressurizedBarrelBlockEntity.this.updateBlockState(state, false);
        }

        @Override
        protected void openerCountChanged(Level level, BlockPos pos, BlockState state, int prev, int now) {
        }

        @Override
        public boolean isOwnContainer(Player player) {
            if (player.containerMenu instanceof BreezePressurizedBarrelMenu menu) {
                return menu.getContainer() == BreezePressurizedBarrelBlockEntity.this;
            }
            return false;
        }
    };

    public BreezePressurizedBarrelBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.BREEZE_PRESSURIZED_BARREL.get(), pos, state);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        if (!this.trySaveLootTable(out)) {
            ContainerHelper.saveAllItems(out, this.items);
        }
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        this.items = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        if (!this.tryLoadLootTable(in)) {
            ContainerHelper.loadAllItems(in, this.items);
        }
    }

    @Override
    public int getContainerSize() {
        return CONTAINER_SIZE;
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container." + PressurizedBarrelMod.MODID + ".breeze_pressurized_barrel");
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new BreezePressurizedBarrelMenu(id, inventory, this);
    }

    @Override
    public void startOpen(ContainerUser user) {
        if (!this.remove && !user.getLivingEntity().isSpectator()) {
            this.openersCounter.incrementOpeners(
                user.getLivingEntity(), this.getLevel(), this.getBlockPos(), this.getBlockState(),
                user.getContainerInteractionRange()
            );
        }
    }

    @Override
    public void stopOpen(ContainerUser user) {
        if (!this.remove && !user.getLivingEntity().isSpectator()) {
            this.openersCounter.decrementOpeners(
                user.getLivingEntity(), this.getLevel(), this.getBlockPos(), this.getBlockState()
            );
        }
    }

    @Override
    public List<ContainerUser> getEntitiesWithContainerOpen() {
        return this.openersCounter.getEntitiesWithContainerOpen(this.getLevel(), this.getBlockPos());
    }

    public void recheckOpen() {
        if (!this.remove) {
            this.openersCounter.recheckOpeners(this.getLevel(), this.getBlockPos(), this.getBlockState());
        }
    }

    void updateBlockState(BlockState state, boolean open) {
        if (this.level != null) {
            this.level.setBlock(this.getBlockPos(), state.setValue(BarrelBlock.OPEN, open), 3);
        }
    }

    void playSound(BlockState state, SoundEvent sound) {
        if (this.level == null) return;
        Vec3i facing = state.getValue(BarrelBlock.FACING).getUnitVec3i();
        double x = (double) this.worldPosition.getX() + 0.5 + (double) facing.getX() / 2.0;
        double y = (double) this.worldPosition.getY() + 0.5 + (double) facing.getY() / 2.0;
        double z = (double) this.worldPosition.getZ() + 0.5 + (double) facing.getZ() / 2.0;
        this.level.playSound(null, x, y, z, sound, SoundSource.BLOCKS, 0.5F,
            this.level.getRandom().nextFloat() * 0.1F + 0.9F);
    }
}
