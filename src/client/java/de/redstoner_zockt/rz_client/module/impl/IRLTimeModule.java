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

import java.time.LocalTime;

@Module(
        id = "irl_time_module",
        category = ModuleCategory.HUD
)
public class IRLTimeModule extends HUDModule {
    public ModeSetting<Color> color = new ModeSetting<>("color", Color.WHITE);
    public StringSetting format = new StringSetting("format", "Time: {h}:{m}:{s}");

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float tickDelta) {
        LocalTime localTime = LocalTime.now();
        Formatter formatter = new Formatter(
                new Placeholder("h", localTime::getHour),
                new Placeholder("m", localTime::getMinute),
                new Placeholder("s", localTime::getSecond)
        );

        final String time = formatter.format(this.format.getValue());

        this.width = Client.font.get().width(time);
        this.height = Client.font.get().lineHeight;
        guiGraphics.drawString(Client.font.get(), time, x, y, color.getValue().getHex());
    }
}
