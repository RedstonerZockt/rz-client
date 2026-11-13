package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.feture.alert.Alert;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;
import net.minecraft.resources.Identifier;

import java.util.List;

public record AlertRegistryListener(List<Identifier> identifiers,  List<Alert> alerts) implements RegistryRegisterListener {
    @Override
    public void run() {
        for (int i = 0; i < alerts.size(); i++) {
            Alert alert = alerts.get(i);
            Identifier id = identifiers.get(i);
            RegisteredObjects.ALERTS.put(id, alert);
        }

    }
}
