package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.feture.alert.Alert;
import de.redstoner_zockt.rz_client.registry.*;
import de.redstoner_zockt.rz_client.registry.listeners.AlertRegistryListener;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class AlertRegister implements Register<Alert> {
    private final RegistryList<Alert> alerts;
    private final List<Identifier> identifiers;
    private final String modId;

    public AlertRegister(String modId) {
        this.alerts = new RegistryList<>();
        this.identifiers = new ArrayList<>();
        this.modId = modId;
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new AlertRegistryListener(identifiers, alerts));
    }

    @Override
    public Alert register(String name, Supplier<Alert> alert) {
        identifiers.add(Identifier.fromNamespaceAndPath(modId, name));
        return alerts.addAndReturn(alert.get());
    }
}
