package de.redstoner_zockt.rz_client.config.setting.impl;

import de.redstoner_zockt.rz_client.config.setting.Setting;

public class IntegerSetting extends Setting<Integer> {
    private int minValue, maxValue, increment;

    public IntegerSetting(String id, int defaultValue, int minValue, int maxValue, int increment) {
        super(id, defaultValue);
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.increment = increment;
    }

    public int getMinValue() {
        return minValue;
    }

    public void setMinValue(int minValue) {
        this.minValue = minValue;
    }

    public int getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(int maxValue) {
        this.maxValue = maxValue;
    }

    public int getIncrement() {
        return increment;
    }

    public void setIncrement(int increment) {
        this.increment = increment;
    }
}
