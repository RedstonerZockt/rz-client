package de.redstoner_zockt.rz_client.feture.alert;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.event.custom.RZClientAlertEvents;
import de.redstoner_zockt.rz_client.module.Modules;
import de.redstoner_zockt.rz_client.config.setting.impl.IntegerSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.ModeSetting;
import de.redstoner_zockt.rz_client.module.impl.Color;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;

public class DisplayedAlert implements Renderable {
    private final Alert alert;
    private static int ticksUntilGoAway;
    private static final int outlineWith = 1;
    private static final int margin = 10;
    private int tick;
    
    private int y, x, width, height;
    
    public DisplayedAlert(Alert alert, int idx) {
        ticksUntilGoAway = 20 * Modules.ALERTS.get().secondsBeforeAlertGoesAway.getValue();
        this.tick = 0;
        this.alert = alert;

        this.width = 150;
        this.height = 30;

        this.x = Client.lastGetedScreenSize.width - (margin + width);
        this.y = ((margin + height) * (idx + 1)) - height;
    }
    
    public Alert getAlert() {
        return alert;
    }

    public void tick() {
        tick++;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float tickDelta) {
        if (tick >= ticksUntilGoAway) {
            AlertManager.removeAlertToDisplay(this);
            RZClientAlertEvents.AFTER_ALERT.invoker().call(alert);
            return;
        }
        renderBg(guiGraphics);
        renderOutline(guiGraphics);
        renderText(guiGraphics);
    }

    private void renderBg(GuiGraphics guiGraphics) {
        int x2 = x + width;
        int y2 = y + height;
        guiGraphics.fill(x, y, x2, y2, Color.BLACK.getHex());
    }

    private void renderOutline(GuiGraphics guiGraphics) {
        int color = Color.RED.getHex();

        guiGraphics.fill(x, y, x + width, y + outlineWith, color);

        guiGraphics.fill(x, y, x + outlineWith, y + height, color);

        guiGraphics.fill(x, y + height - outlineWith, x + width, y + height, color);

        guiGraphics.fill(x + width - outlineWith, y, x + width, y + height, color);
    }

    private void renderText(GuiGraphics guiGraphics) {
        Font font = Client.font.get();
        int x = this.x + (margin / 2);
        int color = Color.WHITE.getHex();

        //title
        guiGraphics.drawString(font, alert.getName(), x, y + (margin / 2), color);

        //description
        guiGraphics.drawString(font, alert.getMessage(), x, y + (margin + (margin / 2)), color);
    }

    protected void updateY(int idx) {
        this.y = ((margin + height) * (idx + 1)) - height;
    }
}
