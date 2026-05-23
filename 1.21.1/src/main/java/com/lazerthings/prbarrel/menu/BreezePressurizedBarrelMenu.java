package com.lazerthings.prbarrel.menu;

import com.lazerthings.prbarrel.registry.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class BreezePressurizedBarrelMenu extends AbstractContainerMenu {
    public static final int CONTAINER_SIZE = 162;
    public static final int PAGE_COUNT = 3;
    public static final int SLOTS_PER_PAGE = 54;
    public static final int ROWS_PER_PAGE = 6;
    public static final int COLS = 9;

    private final Container container;
    public int currentPage = 0;

    public BreezePressurizedBarrelMenu(int id, Inventory playerInv, Container container) {
        super(ModMenuTypes.BREEZE_PRESSURIZED_BARREL.get(), id);
        checkContainerSize(container, CONTAINER_SIZE);
        this.container = container;
        container.startOpen(playerInv.player);

        // 3 pages × 6 rows × 9 cols, all sharing the same on-screen positions per page.
        for (int page = 0; page < PAGE_COUNT; page++) {
            for (int row = 0; row < ROWS_PER_PAGE; row++) {
                for (int col = 0; col < COLS; col++) {
                    int slotIndex = page * SLOTS_PER_PAGE + row * COLS + col;
                    int x = 8 + col * 18;
                    int y = 18 + row * 18;
                    this.addSlot(new PaginatedSlot(this, container, slotIndex, x, y, page));
                }
            }
        }

        // Player inventory placement matches vanilla 6-row chest layout.
        int invStartY = 139;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, invStartY + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 197));
        }
    }

    public BreezePressurizedBarrelMenu(int id, Inventory playerInv) {
        this(id, playerInv, new SimpleContainer(CONTAINER_SIZE));
    }

    public Container getContainer() {
        return this.container;
    }

    @Override
    public boolean stillValid(Player player) {
        return this.container.stillValid(player);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.container.stopOpen(player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        ItemStack carried = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        if (slot.hasItem()) {
            ItemStack inSlot = slot.getItem();
            carried = inSlot.copy();
            if (slotIndex < CONTAINER_SIZE) {
                if (!this.moveItemStackTo(inSlot, CONTAINER_SIZE, CONTAINER_SIZE + 36, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.moveItemStackTo(inSlot, 0, CONTAINER_SIZE, false)) {
                    return ItemStack.EMPTY;
                }
            }
            if (inSlot.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return carried;
    }
}
