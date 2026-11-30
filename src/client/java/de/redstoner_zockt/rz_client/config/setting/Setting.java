package de.redstoner_zockt.rz_client.config.setting;

import de.redstoner_zockt.rz_client.event.custom.RZClientSettingEvents;

public abstract class Setting<T> {
    private final String id;
    protected T value;
    public Setting(String id, T value) {
        this.id = id;
        this.value = value;
    }

    public String getId() {
        return id;
    }

    public void setValue(T value) {
        this.value = value;
        RZClientSettingEvents.ON_CHANGE_VALUE.invoker().call(this);
    }

    public T getValue() {
        return value;
    }
}
