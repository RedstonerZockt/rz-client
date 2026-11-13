package de.redstoner_zockt.rz_client.module.impl;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.place_holder.Formatter;
import de.redstoner_zockt.rz_client.place_holder.Placeholder;
import de.redstoner_zockt.rz_client.module.ModuleCategory;
import de.redstoner_zockt.rz_client.module.impl.templates.HUDModule;
import de.redstoner_zockt.rz_client.config.setting.impl.BooleanSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.ModeSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.StringSetting;
import de.redstoner_zockt.rz_client.module.impl.templates.Color;
import net.minecraft.client.gui.GuiGraphics;

@Module(
        id = "ping_module",
        category = ModuleCategory.HUD
)
public class PingModule extends HUDModule {
    public BooleanSetting dynamicColor = new BooleanSetting("dynamic_color", true);
    public ModeSetting<Color> color = new ModeSetting<>("color", Color.WHITE);
    public StringSetting format = new StringSetting("format", "ping: {ping}ms");

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float tickDelta) {
        Formatter formatter = new Formatter(
                new Placeholder("ping", Client.ping)
        );
        String ping = formatter.format(format.getValue());
        this.width = Client.font.get().width(ping);
        this.height = Client.font.get().lineHeight;
        if (dynamicColor.getValue()) {
            int pingNum = Client.ping.get();
            int color = 0xffFF0000;
            if (pingNum < 101) {
                color = 0xffFF8F00;
            }
            if (pingNum < 21) {
                color = 0xff00FF00;
            }

            guiGraphics.drawString(Client.font.get(), ping, x, y, color);
        }else {
            guiGraphics.drawString(Client.font.get(), ping, x, y, color.getValue().getHex());
        }

    }
}
