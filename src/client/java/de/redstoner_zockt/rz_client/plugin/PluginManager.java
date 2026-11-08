package de.redstoner_zockt.rz_client.plugin;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.registry.PluginRegisterBus;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class PluginManager {
    public static void loadFromCustomFolder(File folder) {
        List<File> pluginJars = new ArrayList<>();
        for (File file : folder.listFiles()) {
            if (file.isFile() && file.getName().endsWith(".jar")) {
                pluginJars.add(file);
            }
        }
        for (File jar : pluginJars) {
            loadPlugin(jar);
        }
    }

    public static void load() {
        File folder = Client.gameDir.get().toPath().resolve("rzc").resolve("plugins").toFile();
        List<File> pluginJars = new ArrayList<>();
        for (File file : folder.listFiles()) {
            if (file.isFile() && file.getName().endsWith(".jar")) {
                pluginJars.add(file);
            }
        }
        for (File jar : pluginJars) {
            loadPlugin(jar);
        }
    }

    private static void loadPlugin(File jarFile) {
        if (!jarFile.getName().endsWith(".jar")) {
            return;
        }
        try {
            JarFile jar = new JarFile(jarFile);
            JarEntry entry = jar.getJarEntry("plugin.json");
            if (entry == null) {
                return;
            }
            try (var in = jar.getInputStream(entry)) {
                String content = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                JsonObject json = JsonParser.parseString(content).getAsJsonObject();
                initFromJsonAndJar(json, jarFile);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void initFromJsonAndJar(JsonObject json, File jar) {
        Gson gson = new Gson();
        PluginJson pluginJson = gson.fromJson(json, PluginJson.class);
        if (pluginJson == null) {
            return;
        }

        String mainClassPath = pluginJson.mainClassPath();

        try {
            URLClassLoader loader = new URLClassLoader(
                    new URL[]{ jar.toURI().toURL() },
                    PluginManager.class.getClassLoader()); // <- Knot loader

            Class<?> raw = loader.loadClass(mainClassPath);
            if (!Plugin.class.isAssignableFrom(raw)) {
                throw new IllegalStateException(mainClassPath + " does not implement Plugin");
            }
            Class<? extends Plugin> clazz = raw.asSubclass(Plugin.class);
            init(clazz, pluginJson);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void init(Class<? extends Plugin> pluginClazz, PluginJson pluginJson) {
        try {
            Plugin plugin = pluginClazz.getConstructor().newInstance();
            PluginRegisterBus bus = new PluginRegisterBus(plugin.getId());
            RZClient.LOGGER.info("initializing plugin : " + pluginJson.info());
            plugin.onInitialize(bus);
            bus.register();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
