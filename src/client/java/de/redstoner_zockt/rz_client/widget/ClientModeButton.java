package de.redstoner_zockt.rz_client.widget;

import de.redstoner_zockt.rz_client.setting.impl.ModeSetting;
import net.minecraft.network.chat.Component;

public class ClientModeButton<T extends Enum<T>> extends ClientButton {
    private ModeSetting<T> modeSetting;

    public ClientModeButton(int x, int y, int w, int h, ModeSetting<T> setting) {
        super(x, y, w, h, Component.literal(setting.getCurrentModeName()), button -> {
            setting.nextMode();
            button.setMessage(Component.literal(setting.getCurrentModeName()));
        });
    }
}
