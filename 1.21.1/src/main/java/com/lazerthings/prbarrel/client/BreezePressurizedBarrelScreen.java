package com.lazerthings.prbarrel.client;

import com.lazerthings.prbarrel.menu.BreezePressurizedBarrelMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class BreezePressurizedBarrelScreen extends AbstractContainerScreen<BreezePressurizedBarrelMenu> {
    private static final ResourceLocation BACKGROUND =
        ResourceLocation.withDefaultNamespace("textures/gui/container/generic_54.png");

    private static final int BUTTON_SIZE = 20;
    private static final int BUTTON_X_OFFSET = 4;     // gap between GUI and button column
    private static final int UP_BUTTON_Y = 20;        // relative to topPos
    private static final int LABEL_Y = 48;
    private static final int DOWN_BUTTON_Y = 60;

    private Button prevButton;
    private Button nextButton;

    public BreezePressurizedBarrelScreen(BreezePressurizedBarrelMenu menu, Inventory playerInv, Component title) {
        super(menu, playerInv, title);
        this.imageWidth = 176;
        this.imageHeight = 222;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void init() {
        super.init();

        int buttonX = this.leftPos + this.imageWidth + BUTTON_X_OFFSET;

        this.prevButton = Button.builder(Component.literal("<"), b -> this.changePage(-1))
            .bounds(buttonX, this.topPos + UP_BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE)
            .build();
        this.nextButton = Button.builder(Component.literal(">"), b -> this.changePage(1))
            .bounds(buttonX, this.topPos + DOWN_BUTTON_Y, BUTTON_SIZE, BUTTON_SIZE)
            .build();

        this.addRenderableWidget(this.prevButton);
        this.addRenderableWidget(this.nextButton);
        this.updateButtonState();
    }

    private void changePage(int delta) {
        int newPage = this.menu.currentPage + delta;
        if (newPage >= 0 && newPage < BreezePressurizedBarrelMenu.PAGE_COUNT) {
            this.menu.currentPage = newPage;
            this.updateButtonState();
        }
    }

    private void updateButtonState() {
        this.prevButton.active = this.menu.currentPage > 0;
        this.nextButton.active = this.menu.currentPage < BreezePressurizedBarrelMenu.PAGE_COUNT - 1;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        // Two-blit pattern matches vanilla ChestScreen exactly (avoids the 1px slot/inv misalignment
        // from blitting the whole 222px tall region contiguously).
        int xo = this.leftPos;
        int yo = this.topPos;
        int slotAreaHeight = BreezePressurizedBarrelMenu.ROWS_PER_PAGE * 18 + 17;
        g.blit(BACKGROUND, xo, yo, 0, 0, this.imageWidth, slotAreaHeight);
        g.blit(BACKGROUND, xo, yo + slotAreaHeight, 0, 126, this.imageWidth, 96);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g, mouseX, mouseY, partialTick);
        super.render(g, mouseX, mouseY, partialTick);
        this.renderTooltip(g, mouseX, mouseY);

        Component indicator = Component.literal(
            (this.menu.currentPage + 1) + " / " + BreezePressurizedBarrelMenu.PAGE_COUNT
        );
        int labelX = this.leftPos + this.imageWidth + BUTTON_X_OFFSET + BUTTON_SIZE / 2;
        int labelY = this.topPos + LABEL_Y;
        int textWidth = this.font.width(indicator);
        g.drawString(this.font, indicator, labelX - textWidth / 2, labelY, 0xFFFFFFFF, true);
    }
}
