package de.redstoner_zockt.rz_client.plugin;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.impl.launch.FabricLauncher;
import net.fabricmc.loader.impl.launch.FabricLauncherBase;
import net.fabricmc.loader.impl.lib.mappingio.tree.MappingTree;
import net.fabricmc.tinyremapper.IMappingProvider;
import net.fabricmc.tinyremapper.OutputConsumerPath;
import net.fabricmc.tinyremapper.TinyRemapper;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public final class PluginRemapper {
    public static File remapIfNeeded(File inputFile, Path cacheDir) throws IOException {
        Path input = inputFile.toPath();
        if (!FabricLoader.getInstance().isDevelopmentEnvironment()) {
            return input.toFile();
        }

        Files.createDirectories(cacheDir);
        Path outputPath = cacheDir.resolve(input.getFileName().toString().replace(".jar", "-named.jar"));
        File output = outputPath.toFile();

        if (Files.exists(outputPath)
                && Files.getLastModifiedTime(outputPath).compareTo(Files.getLastModifiedTime(input)) >= 0) {
            return output;
        }
        Files.deleteIfExists(outputPath);

        FabricLauncher launcher = FabricLauncherBase.getLauncher();
        MappingTree tree = launcher.getMappingConfiguration().getMappings();
        String target = FabricLoader.getInstance().getMappingResolver().getCurrentRuntimeNamespace();

        TinyRemapper remapper = TinyRemapper.newRemapper()
                .withMappings(provider(tree, "intermediary", target))
                .renameInvalidLocals(false)
                .build();

        try (OutputConsumerPath out = new OutputConsumerPath.Builder(outputPath).build()) {
            out.addNonClassFiles(input);
            remapper.readClassPathAsync(remapClasspath());
            remapper.readInputs(input);
            remapper.apply(out);
        } finally {
            remapper.finish();
        }
        return output;
    }

    private static Path[] remapClasspath() throws IOException {
        String file = System.getProperty("fabric.remapClasspathFile");
        if (file == null) return new Path[0];
        String content = Files.readString(Paths.get(file), StandardCharsets.UTF_8);
        return Arrays.stream(content.split(File.pathSeparator))
                .filter(s -> !s.isBlank())
                .map(Paths::get)
                .toArray(Path[]::new);
    }

    private static IMappingProvider provider(MappingTree tree, String from, String to) {
        int src = tree.getNamespaceId(from);
        int dst = tree.getNamespaceId(to);

        return acceptor -> {
            for (MappingTree.ClassMapping c : tree.getClasses()) {
                String cn = c.getName(src);
                String cd = c.getName(dst);
                if (cn == null || cd == null) continue;
                acceptor.acceptClass(cn, cd);

                for (MappingTree.FieldMapping f : c.getFields()) {
                    String fn = f.getName(src), fd = f.getName(dst), desc = f.getDesc(src);
                    if (fn != null && fd != null && desc != null) {
                        acceptor.acceptField(new IMappingProvider.Member(cn, fn, desc), fd);
                    }
                }
                for (MappingTree.MethodMapping m : c.getMethods()) {
                    String mn = m.getName(src), md = m.getName(dst), desc = m.getDesc(src);
                    if (mn != null && md != null && desc != null) {
                        acceptor.acceptMethod(new IMappingProvider.Member(cn, mn, desc), md);
                    }
                }
            }
        };
    }
}