package de.redstoner_zockt.rz_client.config.setting.impl;

import de.redstoner_zockt.rz_client.config.setting.Setting;

public class BooleanSetting extends Setting<Boolean> {
    private boolean state;

    public BooleanSetting(String id, boolean defaultState) {
        super(id, defaultState);
    }

    public void toggle() {
        state = !state;
    }
}
