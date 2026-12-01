package de.redstoner_zockt.rz_client.ui.widget;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class SelectableClientButton extends ClientButton{
    private static final int outlineWith = 1;

    private boolean selected;

    public SelectableClientButton(int x, int y, int w, int h, Component component, OnClick onClick, boolean selected) {
        super(x, y, w, h, component, onClick);
        this.selected = selected;
    }

    @Override
    public void renderOutline(GuiGraphics guiGraphics) {
        int x = getX();
        int y = getY();
        int width = getWidth();
        int height = getHeight();

        int color = -1;

        if (!active) {
            color = 0xff4a4a4a;
        }
        if (selected) {
            color = 0xffFF0000;
        }

        guiGraphics.fill(x, y, x + width, y + outlineWith, color);

        guiGraphics.fill(x, y, x + outlineWith, y + height, color);

        guiGraphics.fill(x, y + height - outlineWith, x + width, y + height, color);

        guiGraphics.fill(x + width - outlineWith, y, x + width, y + height, color);
    }
}
