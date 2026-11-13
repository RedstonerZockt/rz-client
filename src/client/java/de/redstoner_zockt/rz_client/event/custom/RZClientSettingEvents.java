package de.redstoner_zockt.rz_client.event.custom;

import de.redstoner_zockt.rz_client.config.setting.Setting;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

public class RZClientSettingEvents {
    public static final Event<SettingListener> ON_CHANGE_VALUE = EventFactory.createArrayBacked(SettingListener.class, callbacks -> (setting) -> {
        for (SettingListener callback : callbacks) {
            callback.call(setting);
        }
    });

    @FunctionalInterface
    public interface SettingListener<T> {
        void call(Setting<T> setting);
    }
}
