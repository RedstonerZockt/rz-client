package de.redstoner_zockt.rz_client.config.setting.impl;

import de.redstoner_zockt.rz_client.config.setting.Setting;

public class StringSetting extends Setting<String> {
    String defaultValue;

    public StringSetting(String id, String defaultValue) {
        super(id, defaultValue);
        this.defaultValue = defaultValue;
    }

    public String getDefaultValue() {
        return defaultValue;
    }
}
