package de.redstoner_zockt.rz_client.setting.impl;

import de.redstoner_zockt.rz_client.setting.Setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ModeSetting<T extends Enum<T>> extends Setting<T> {
    private T currentMode;
    private List<T> modes;

    private int modeIndex;

    public ModeSetting(String id, T defaultValue) {
        super(id, defaultValue);
        this.modes = new ArrayList<>();
        modes.addAll(Arrays.asList((T[]) defaultValue.getClass().getEnumConstants()));
        this.modeIndex = this.modes.indexOf(defaultValue);
        this.currentMode = defaultValue;
    }

    public T getCurrentMode() {
        return currentMode;
    }

    public String getCurrentModeName() {
        return currentMode.toString().toLowerCase();
    }

    public void nextMode() {
        this.modeIndex++;
        if (modeIndex >= modes.size()) modeIndex = 0;
        currentMode = modes.get(modeIndex);
    }

    public void setMode(T mode) {
        this.currentMode = mode;
    }

    public void setMode(String modeName) {
        for (T mode : modes) {
            if (mode.toString().toLowerCase().equals(modeName)) {
                this.currentMode = mode;
            }
        }
    }

    public void previousMode() {
        this.modeIndex--;
        if (modeIndex >= modes.size()) modeIndex = 0;
        currentMode = modes.get(modeIndex);
    }
}
