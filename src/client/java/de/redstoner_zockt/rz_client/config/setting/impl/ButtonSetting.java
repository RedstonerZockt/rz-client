package de.redstoner_zockt.rz_client.config.setting.impl;

import de.redstoner_zockt.rz_client.config.setting.Setting;

public class ButtonSetting extends Setting<Runnable> {
    public ButtonSetting(String id, Runnable onClick) {
        super(id, onClick);
    }

    public void onClick() {
        value.run();
    }
}
