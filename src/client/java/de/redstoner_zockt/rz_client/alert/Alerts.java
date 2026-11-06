package de.redstoner_zockt.rz_client.alert;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.registry.registrers.AlertRegister;
import de.redstoner_zockt.rz_client.registry.RegisterBus;

public class Alerts {
    public static final AlertRegister ALERTS = new AlertRegister();

    public static final Alert SAVED_CONFIG = ALERTS.register(() -> new Alert("config", "saved config"));
    public static final Alert LOADED_CONFIG = ALERTS.register(() -> new Alert("config", "loaded config"));

    public static final Alert TEST_ALERT = ALERTS.register(() -> new Alert("alert", "test alert"));

    public static void register(RegisterBus bus) {
        RZClient.LOGGER.info("Registering Alerts");
        ALERTS.register(bus);
    }
}