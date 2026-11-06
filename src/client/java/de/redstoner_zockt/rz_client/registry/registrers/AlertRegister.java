package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.alert.Alert;
import de.redstoner_zockt.rz_client.registry.*;
import de.redstoner_zockt.rz_client.registry.listeners.AlertRegistryListener;

import java.util.function.Supplier;

public class AlertRegister implements Register<Alert> {
    private final RegistryList<Alert> alerts;

    public AlertRegister() {
        this.alerts = new RegistryList<>();
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new AlertRegistryListener(alerts));
    }

    @Override
    public Alert register(Supplier<Alert> alert) {
        return alerts.addAndReturn(alert.get());
    }
}
