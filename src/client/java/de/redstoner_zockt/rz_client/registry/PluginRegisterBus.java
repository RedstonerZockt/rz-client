package de.redstoner_zockt.rz_client.registry;

import de.redstoner_zockt.rz_client.exception.registry.AfterRegisteredTriedToAddListener;

import java.util.ArrayList;
import java.util.List;

public class PluginRegisterBus implements RegisterBus {
    private final List<RegistryListener> listeners;
    private final String plugin_id;
    private boolean registered;

    public PluginRegisterBus(String plugin_id) {
        this.plugin_id = plugin_id;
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
        return plugin_id;
    }
}
