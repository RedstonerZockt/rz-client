package de.redstoner_zockt.rz_client.widget;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.sound.ClientSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class ClientButton extends AbstractWidget {
    private static final int outlineWith = 1;

    protected OnClick onClick;

    public ClientButton(int x, int y, int w, int h, Component component, OnClick onClick) {
        super(x, y, w, h, component);
        this.onClick = onClick;
    }

    public ClientButton(int x, int y, int w, int h, OnClick onClick) {
        super(x, y, w, h, Component.literal(""));
        this.onClick = onClick;
    }

    public ClientButton(int x, int y, int w, int h, Component component) {
        super(x, y, w, h, component);
        this.onClick = button -> {};
    }

    public ClientButton(int x, int y, int w, int h) {
        super(x, y, w, h, Component.literal(""));
        this.onClick = button -> {};
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int  mouseX, int mouseY, float tickDelta) {
        renderBg(guiGraphics);
        renderOutline(guiGraphics);
        renderText(guiGraphics);
    }

    @Override
    public void onClick(MouseButtonEvent mouseButtonEvent, boolean bl) {
        onClick.onClick(this);
        super.onClick(mouseButtonEvent, bl);
    }

    void renderOutline(GuiGraphics guiGraphics) {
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

    void renderBg(GuiGraphics guiGraphics) {
        int x1 = getX();
        int y1 = getY();
        int x2 = getX() + getWidth();
        int y2 = getY() + getHeight();

        guiGraphics.fill(x1, y1, x2, y2, 0xff000000);
    }

    void renderText(GuiGraphics guiGraphics) {
        String text = message.getString();
        int x = getX() + (getWidth() / 2) - (Client.font.get().width(text) / 2);
        int yOffset = (getHeight() - Client.font.get().lineHeight) / 2;
        int y = getY() + yOffset;

        guiGraphics.drawString(Client.font.get(), text, x, y, -1);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }

    public interface OnClick {
        void onClick(ClientButton button);
    }
}
