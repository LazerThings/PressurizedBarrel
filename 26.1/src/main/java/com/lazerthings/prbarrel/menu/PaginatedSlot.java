package com.lazerthings.prbarrel.menu;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;

// A Slot that belongs to a specific page of a paginated menu.
// Multiple PaginatedSlots can share the same screen coordinates;
// only the one whose page == menu.currentPage is active for hover/render/click.
public class PaginatedSlot extends Slot {
    private final BreezePressurizedBarrelMenu menu;
    public final int page;

    public PaginatedSlot(BreezePressurizedBarrelMenu menu, Container container, int index, int x, int y, int page) {
        super(container, index, x, y);
        this.menu = menu;
        this.page = page;
    }

    @Override
    public boolean isActive() {
        return this.page == this.menu.currentPage;
    }
}
