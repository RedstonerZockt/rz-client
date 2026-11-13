package de.redstoner_zockt.rz_client.ui.widget;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.ui.screen.ModulesSettingsScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class ClientModuleButton extends ClientButton {
    private static final int outlineWith = 1;

    protected final Module module;

    private final int settingsButtonX = getX() + getWidth() - getHeight();
    private final int settingsButtonY = getY();
    private final int settingsButtonWidth = getHeight();
    private final int settingsButtonHeight = getHeight();

    public ClientModuleButton(int x, int y, int w, int h, Component component, Module module) {
        super(x, y, w, h, component);
        this.module = module;
    }

    private boolean mouseIsOver(int mouseX, int mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    @Override
    public void onClick(MouseButtonEvent event, boolean bl) {
        if (mouseIsOver((int) event.x(), (int) event.y(), settingsButtonX, settingsButtonY, settingsButtonWidth, settingsButtonHeight)) {
            Client.get().setScreen(new ModulesSettingsScreen(module, Client.screen.get()));
        }else {
            module.toggle();
        }
        super.onClick(event, bl);
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float tickDelta) {
        super.renderWidget(guiGraphics, mouseX, mouseY, tickDelta);
        renderSettingsButton(guiGraphics, mouseIsOver(mouseX, mouseY, settingsButtonX, settingsButtonY, settingsButtonWidth, settingsButtonHeight));
    }

    private void renderSettingsButton(GuiGraphics guiGraphics, boolean mouseOver) {
        int dot_size = outlineWith * 2;

        int x1 = (getX() + getWidth()) - (getHeight() / 2) - (dot_size / 2);
        int x2 = x1 + dot_size;

        int color = -1;

        if (!active || mouseOver) {
            color = 0xff4a4a4a;
        }

        for (int i = 0; i < 3; i++) {
            int y1 = (getY() + ((getHeight() / 5) * (i + 1))) + (dot_size / 2);
            int y2 = y1 + dot_size;
            guiGraphics.fill(x1, y1, x2, y2, color);
        }
    }

    @Override
    void renderOutline(GuiGraphics guiGraphics) {
        int x = getX();
        int y = getY();
        int width = getWidth();
        int height = getHeight();

        int color = -1;

        if (!active) {
            color = 0xff4a4a4a;
        }
        if (this.module.isToggled()) {
            color = 0xffFF0000;
        }

        guiGraphics.fill(x, y, x + width, y + outlineWith, color);

        guiGraphics.fill(x, y, x + outlineWith, y + height, color);

        guiGraphics.fill(x, y + height - outlineWith, x + width, y + height, color);

        guiGraphics.fill(x + width - outlineWith, y, x + width, y + height, color);
    }
}
