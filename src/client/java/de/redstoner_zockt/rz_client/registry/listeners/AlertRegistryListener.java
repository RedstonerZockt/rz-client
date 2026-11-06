package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.alert.Alert;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;

import java.util.List;

public record AlertRegistryListener(List<Alert> alerts) implements RegistryRegisterListener {
    @Override
    public void run() {
        RegisteredObjects.ALERTS.addAll(alerts);
    }
}
