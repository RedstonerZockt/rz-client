package de.redstoner_zockt.rz_client.plugin.resources;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.plugin.PluginJson;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.*;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.world.flag.FeatureFlagSet;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public class ResourceLoader implements RepositorySource {
    public static final ResourceLoader INSTANCE = new ResourceLoader();

    private final List<PackResources> plugins = new ArrayList<>();
    private final List<FileSystem> fileSystems = new ArrayList<>(); // offen lassen!

    private final PackLocationInfo info = new PackLocationInfo(
            "rz_client_plugins",
            Component.literal("RZ Client Plugins"),
            PackSource.BUILT_IN,
            Optional.empty());

    public void loadResourcePack(Path modJarFilePath) {
        try {
            FileSystem fs = FileSystems.newFileSystem(modJarFilePath);
            fileSystems.add(fs);

            Optional<PluginJson> pluginJson = PluginJson.fromJar(modJarFilePath.toFile());
            if (pluginJson.isEmpty()) {
                RZClient.LOGGER.warn("Plugin file " + modJarFilePath + " has no plugin.json");
                return;
            }
            String pluginId = pluginJson.get().id();

            PackLocationInfo pluginInfo = new PackLocationInfo(
                    "rzc/plugins/" + modJarFilePath.toFile().getName(),
                    Component.literal(pluginId),
                    PackSource.BUILT_IN,
                    Optional.empty());

            plugins.add(new PathPackResources(pluginInfo, fs.getPath("/")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void loadPacks(Consumer<Pack> consumer) {
        if (plugins.isEmpty()) return;
        MergedPackResources merged = new MergedPackResources(info, plugins);
        Pack.ResourcesSupplier supplier = new PluginPackResourcesSupplier(merged);

        Pack.Metadata metadata = new Pack.Metadata(
                Component.literal("RZ Client Plugin resources"),
                PackCompatibility.COMPATIBLE,
                FeatureFlagSet.of(),
                List.of()
        );

        Pack pack = new Pack(
                info,
                supplier,
                metadata,
                new PackSelectionConfig(true, Pack.Position.TOP, false)
        );

        consumer.accept(pack);
    }

    public void reloadResourcePacks() {
        Minecraft mc = Client.get();
        mc.execute(() -> {
            mc.getResourcePackRepository().reload();
            mc.reloadResourcePacks();
        });
    }
}