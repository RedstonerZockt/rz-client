package de.redstoner_zockt.rz_client.plugin;

public record PluginJson(String id, String version, String mainClassPath) {
    public String info() {
        return id + " (" + version + ")";
    }
}
