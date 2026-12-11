package de.redstoner_zockt.rz_client.plugin;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.plugin.resources.ResourceLoader;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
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
            loadPlugin(jar.getAbsoluteFile());
        }
        ResourceLoader.INSTANCE.reloadResourcePacks();
    }

    public static void load() {
        File folder = Client.gameDir.get().toPath().resolve("rzc").resolve("plugins").toFile();
        loadFromCustomFolder(folder);
    }

    private static void loadPlugin(File jarFile) {
        if (!jarFile.getName().endsWith(".jar")) {
            return;
        }
        Optional<PluginJson> pluginJson = PluginJson.fromJar(jarFile);
        if (pluginJson.isPresent()) {
            initFromJsonAndJar(pluginJson.get(), jarFile);
        }else {
            RZClient.LOGGER.warn("Plugin file " + jarFile.getName() + " has no plugin.json");
        }
    }

    private static void initFromJsonAndJar(PluginJson pluginJson, File jar) {
        String mainClassPath = pluginJson.entry();

        try {
            Path cacheDir = FabricLoader.getInstance().getGameDir().resolve("rzc/plugins/remapped");
            File jarNew = PluginRemapper.remapIfNeeded(jar, cacheDir);

            URLClassLoader loader = new URLClassLoader(
                    new URL[]{ jarNew.toURI().toURL() },
                    PluginManager.class.getClassLoader());

            Class<?> raw = loader.loadClass(mainClassPath);
            if (!Plugin.class.isAssignableFrom(raw)) {
                throw new IllegalStateException(mainClassPath + " does not implement Plugin");
            }
            Class<? extends Plugin> clazz = raw.asSubclass(Plugin.class);
            ResourceLoader.INSTANCE.loadResourcePack(jar.toPath());
            init(clazz, pluginJson);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void init(Class<? extends Plugin> pluginClazz, PluginJson pluginJson) {
        try {
            Plugin plugin = pluginClazz.getConstructor().newInstance();
            RZClient.LOGGER.info("initializing plugin : " + pluginJson.info());
            plugin.onInitialize();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
