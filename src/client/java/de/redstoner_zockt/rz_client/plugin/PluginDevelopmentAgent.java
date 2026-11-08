package de.redstoner_zockt.rz_client.plugin;

import de.redstoner_zockt.rz_client.Client;

//only use in development of plugins!
public class PluginDevelopmentAgent {
    static void main() {
        Client.pluginInDevelopment = true;
        Client.devMode = true;
    }
}
