package com.lazerthings.prbarrel.client;

import com.lazerthings.prbarrel.menu.BreezePressurizedBarrelMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class BreezePressurizedBarrelScreen extends AbstractContainerScreen<BreezePressurizedBarrelMenu> {
    private static final Identifier BACKGROUND =
        Identifier.withDefaultNamespace("textures/gui/container/generic_54.png");

    private static final int BUTTON_SIZE = 20;
    private static final int BUTTON_X_OFFSET = 4;
    private static final int UP_BUTTON_Y = 20;
    private static final int LABEL_Y = 48;
    private static final int DOWN_BUTTON_Y = 60;

    private Button prevButton;
    private Button nextButton;

    public BreezePressurizedBarrelScreen(BreezePressurizedBarrelMenu menu, Inventory playerInv, Component title) {
        super(menu, playerInv, title, 176, 222);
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
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int xo = (this.width - this.imageWidth) / 2;
        int yo = (this.height - this.imageHeight) / 2;
        int slotAreaHeight = BreezePressurizedBarrelMenu.ROWS_PER_PAGE * 18 + 17;
        graphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, xo, yo, 0.0F, 0.0F, this.imageWidth, slotAreaHeight, 256, 256);
        graphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, xo, yo + slotAreaHeight, 0.0F, 126.0F, this.imageWidth, 96, 256, 256);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int xm, int ym) {
        super.extractLabels(graphics, xm, ym);
        Component indicator = Component.literal(
            (this.menu.currentPage + 1) + " / " + BreezePressurizedBarrelMenu.PAGE_COUNT
        );
        int labelXRel = this.imageWidth + BUTTON_X_OFFSET + BUTTON_SIZE / 2;
        graphics.centeredText(this.font, indicator, labelXRel, LABEL_Y, 0xFFFFFFFF);
    }
}
