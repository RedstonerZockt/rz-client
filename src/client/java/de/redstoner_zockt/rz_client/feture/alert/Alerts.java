package de.redstoner_zockt.rz_client.feture.alert;

import java.util.ArrayList;
import java.util.List;

public class Alerts {
    public static final List<Alert> ALERTS = new ArrayList<>();

    public static final Alert SAVED_CONFIG_ALERT = register(new Alert("config", "saved config"));

    public static final Alert LOADED_CONFIG_ALERT = register(new Alert("config", "loaded config"));

    public static final Alert TEST_ALERT = register(new Alert("alert", "test alert"));

    public static <T extends Alert> T register(T alert) {
        ALERTS.add(alert);
        return alert;
    }
}