package de.redstoner_zockt.rz_client.module.impl;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.place_holder.Formatter;
import de.redstoner_zockt.rz_client.place_holder.Placeholder;
import de.redstoner_zockt.rz_client.module.ModuleCategory;
import de.redstoner_zockt.rz_client.module.impl.templates.HUDModule;
import de.redstoner_zockt.rz_client.config.setting.impl.ModeSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.StringSetting;
import de.redstoner_zockt.rz_client.module.impl.templates.Color;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;

@Module(
        id = "fps_module",
        category = ModuleCategory.HUD,
        toggled = true
)
public class FPSModule extends HUDModule {
    public ModeSetting<Color> color = new ModeSetting<>("color", Color.WHITE);
    public StringSetting format = new StringSetting("format", "FPS: {fps}");

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float tickDelta) {
        Formatter formatter = new Formatter(List.of(
                new Placeholder("fps", Client.fps)
        ));
        String fps = formatter.format(format.getValue());
        this.width = Client.font.get().width(fps);
        this.height = Client.font.get().lineHeight;
        guiGraphics.drawString(Client.font.get(), fps, x, y, color.getValue().getHex());
    }
}
