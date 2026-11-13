package de.redstoner_zockt.rz_client.event.custom;

import de.redstoner_zockt.rz_client.feture.alert.Alert;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

public class RZClientAlertEvents {
    public static final Event<AlertListener> ON_ALERT = EventFactory.createArrayBacked(RZClientAlertEvents.AlertListener.class, callbacks -> (alert) -> {
        for (RZClientAlertEvents.AlertListener callback : callbacks) {
            callback.call(alert);
        }
    });

    public static final Event<AlertListener> AFTER_ALERT = EventFactory.createArrayBacked(AlertListener.class, callbacks -> (alert) -> {
        for (AlertListener callback : callbacks) {
            callback.call(alert);
        }
    });

    @FunctionalInterface
    public interface AlertListener {
        void call(Alert alert);
    }
}
