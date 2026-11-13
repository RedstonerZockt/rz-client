package de.redstoner_zockt.rz_client.plugin.assets;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class PluginAssets {
    private JarEntry assetsEntry;
    private JarFile jar;
    private File jarFile;

    public PluginAssets(File jarFile) {
        try {
            this.jarFile = jarFile;
            this.jar = new JarFile(jarFile);
            JarEntry assetsEntry = jar.getJarEntry("assets");
            if (assetsEntry != null) {
                this.assetsEntry = assetsEntry;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public JarEntry getAssetsEntry() {
        return assetsEntry;
    }

    public JarFile getJar() {
        return jar;
    }

    public void exportAssetsEntryAsFileTo(File file) {
        try {
            extractEntry(assetsEntry, file.toPath());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void extractEntry(JarEntry entry, Path targetDir) throws IOException {
        if (entry == null) {
            throw new IllegalArgumentException("asset entry not found");
        }
        Path destination = targetDir.resolve(entry.getName()).normalize();
        if (!destination.startsWith(targetDir.normalize())) {
            throw new SecurityException("Bad zip entry: " + entry.getName());
        }
        Files.createDirectories(destination.getParent());
        try (InputStream in = jar.getInputStream(entry)) {
            Files.copy(in, destination, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
