package de.redstoner_zockt.rz_client.registry;

import de.redstoner_zockt.rz_client.exception.registry.AfterRegisteredTriedToAddListener;

import java.util.ArrayList;
import java.util.List;

public class ModRegisterBus implements RegisterBus {
    private final List<RegistryListener> listeners;
    private final String mod_id;
    private boolean registered;

    public ModRegisterBus(String modId) {
        mod_id = modId;
        this.listeners = new ArrayList<>();
    }

    @Override
    public void addListener(RegistryListener listener) {
        if (registered) {
            throw new AfterRegisteredTriedToAddListener();
        }
        listeners.add(listener);
    }

    @Override
    public void register() {
        for (RegistryListener listener : listeners) {
            if (listener instanceof RegistryRegisterListener) {
                listener.run();
            }
        }
        registered = true;
    }

    @Override
    public String getId() {
        return mod_id;
    }
}
