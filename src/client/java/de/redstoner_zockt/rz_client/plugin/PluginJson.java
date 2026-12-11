package de.redstoner_zockt.rz_client.plugin;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public record PluginJson(String id, String version, String entry) {
    public String info() {
        return id + " (" + version + ")";
    }

    public static Optional<PluginJson> fromJar(File file) {
        try (JarFile jar = new JarFile(file)) {
            JarEntry entry = jar.getJarEntry("plugin.json");
            if (entry == null) {
                return Optional.empty();
            }
            try (var in = jar.getInputStream(entry)) {
                String content = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                JsonObject json = JsonParser.parseString(content).getAsJsonObject();

                Gson gson = new Gson();
                PluginJson pluginJson = gson.fromJson(json, PluginJson.class);
                return Optional.ofNullable(pluginJson);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
