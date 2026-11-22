package de.redstoner_zockt.rz_client.ui.widget;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.MouseButtonEvent;

import java.util.function.Consumer;

public class ClientToggleButton extends ClientButton{
    private boolean toggled;
    private Consumer<Boolean> onToggle;

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float tickDelta) {
        super.renderWidget(guiGraphics, mouseX, mouseY, tickDelta);
    }

    public ClientToggleButton(int x, int y, int w, int h, boolean toggled) {
        super(x, y, w, h);
        this.toggled = toggled;
        message = ComponentUtil.of(RZClient.MOD_ID, Type.TEXT, toggled ? "on" : "off");
    }

    public void toggle() {
        this.toggled = !this.toggled;
        message = ComponentUtil.of(RZClient.MOD_ID, Type.TEXT, toggled ? "on" : "off");
    }

    public void setOnToggle(Consumer<Boolean> onToggle) {
        this.onToggle = onToggle;
    }

    @Override
    public void onClick(MouseButtonEvent mouseButtonEvent, boolean bl) {
        toggle();
        onToggle.accept(toggled);
        super.onClick(mouseButtonEvent, bl);
    }
}
