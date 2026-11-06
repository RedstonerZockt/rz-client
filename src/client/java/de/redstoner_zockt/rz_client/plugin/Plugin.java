package de.redstoner_zockt.rz_client.plugin;

import de.redstoner_zockt.rz_client.registry.PluginRegisterBus;

public interface Plugin {
    String getId();
    void onInitialize(PluginRegisterBus bus);
}
