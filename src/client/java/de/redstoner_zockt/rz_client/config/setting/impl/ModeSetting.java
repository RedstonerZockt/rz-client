package de.redstoner_zockt.rz_client.config.setting.impl;

import de.redstoner_zockt.rz_client.config.setting.Setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ModeSetting<T extends Enum<T>> extends Setting<T> {
    private List<T> modes;

    private int modeIndex;

    public ModeSetting(String id, T defaultValue) {
        super(id, defaultValue);
        this.modes = new ArrayList<>();
        modes.addAll(Arrays.asList((T[]) defaultValue.getClass().getEnumConstants()));
        this.modeIndex = this.modes.indexOf(defaultValue);
    }

    public String getValueName() {
        return getValue().name().toLowerCase();
    }

    public void nextMode() {
        this.modeIndex++;
        if (modeIndex >= modes.size()) modeIndex = 0;
        value = modes.get(modeIndex);
    }

    public void setMode(T mode) {
        this.value = mode;
    }

    public void setMode(String modeName) {
        for (T mode : modes) {
            if (mode.toString().equalsIgnoreCase(modeName)) {
                this.value = mode;
            }
        }
    }

    public void previousMode() {
        this.modeIndex--;
        if (modeIndex >= modes.size()) modeIndex = 0;
        value = modes.get(modeIndex);
    }
}
