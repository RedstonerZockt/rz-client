package de.redstoner_zockt.rz_client.ui.widget;

import de.redstoner_zockt.rz_client.Client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class ClientTextField extends EditBox {
    private static final int outlineWith = 1;

    private int rTick = 0;

    public ClientTextField(int x, int y, int w, int h, Component component) {
        super(Client.font.get(), x, y, w, h, component);
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int  mouseX, int mouseY, float tickDelta) {
        rTick++;
        renderBg(guiGraphics);
        renderOutline(guiGraphics);
        if (getValue().isEmpty()) {
            renderText(guiGraphics, getMessage().getString(), true);
        }else {
            renderText(guiGraphics, getValue(), false);
        }
        if (((rTick % 60) < 31) && isFocused()) {
            renderCurser(guiGraphics, Client.font.get().width(de.redstoner_zockt.rz_client.util.formating.TextFormatter.setLength(getValue(), getCursorPosition())));
        }
    }

    private void renderOutline(GuiGraphics guiGraphics) {
        int x = getX();
        int y = getY();
        int width = getWidth();
        int height = getHeight();

        int color = -1;

        if (!active) {
            color = 0xff4a4a4a;
        }
        if (isHovered) {
            color = 0xffFF0000;
        }

        guiGraphics.fill(x, y, x + width, y + outlineWith, color);

        guiGraphics.fill(x, y, x + outlineWith, y + height, color);

        guiGraphics.fill(x, y + height - outlineWith, x + width, y + height, color);

        guiGraphics.fill(x + width - outlineWith, y, x + width, y + height, color);
    }

    private void renderBg(GuiGraphics guiGraphics) {
        int x1 = getX();
        int y1 = getY();
        int x2 = getX() + getWidth();
        int y2 = getY() + getHeight();

        guiGraphics.fill(x1, y1, x2, y2, 0xff000000);
    }

    private void renderText(GuiGraphics guiGraphics, String text, boolean gray) {
        int color = gray ? 0xff4a4a4a : -1;
        int x = getX() + 5;
        int yOffset = (getHeight() - Client.font.get().lineHeight) / 2;
        int y = getY() + yOffset;

        guiGraphics.drawString(Client.font.get(), text, x, y, color);
    }

    private void renderCurser(GuiGraphics guiGraphics, int x) {
        x += 5 + getX();
        int y1Offset = (getHeight() - Client.font.get().lineHeight) / 2;
        int y1 = getY() + y1Offset;
        int y2Offset = (getHeight() + Client.font.get().lineHeight) / 2;
        int y2 = getY() + y2Offset;

        guiGraphics.fill(x, y1, x + 2, y2, -1);
    }
}
