package de.redstoner_zockt.rz_client.plugin;

import de.redstoner_zockt.rz_client.Client;

import java.lang.instrument.Instrumentation;

//only use in development of plugins!
public class PluginDevelopmentAgent {
    public static void premain(String args, Instrumentation inst) {
        Client.pluginInDevelopment = true;
        Client.devMode = true;
    }
}
