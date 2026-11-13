package de.redstoner_zockt.rz_client.feture.alert;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.registry.registrers.AlertRegister;
import de.redstoner_zockt.rz_client.registry.RegisterBus;

public class Alerts {
    public static final AlertRegister ALERTS = new AlertRegister(RZClient.MOD_ID);

    public static final Alert SAVED_CONFIG_ALERT = ALERTS.register("saved_config_alet", () -> new Alert("config", "saved config"));

    public static final Alert LOADED_CONFIG_ALERT = ALERTS.register("loaded_config_alert", () -> new Alert("config", "loaded config"));

    public static final Alert TEST_ALERT = ALERTS.register("test_alert", () -> new Alert("alert", "test alert"));

    public static void register(RegisterBus bus) {
        RZClient.LOGGER.info("Registering Alerts");
        ALERTS.register(bus);
    }
}