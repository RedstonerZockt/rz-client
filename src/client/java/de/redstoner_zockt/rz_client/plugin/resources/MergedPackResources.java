package de.redstoner_zockt.rz_client.plugin.resources;

import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.resources.IoSupplier;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MergedPackResources implements PackResources {
    private final PackLocationInfo info;
    private final List<PackResources> delegates;

    public MergedPackResources(PackLocationInfo info, List<PackResources> delegates) {
        this.info = info;
        this.delegates = delegates;
    }

    @Override
    public IoSupplier<InputStream> getRootResource(String... elements) {
        for (PackResources d : delegates) {
            IoSupplier<InputStream> s = d.getRootResource(elements);
            if (s != null) return s;
        }
        return null;
    }

    @Override
    public IoSupplier<InputStream> getResource(PackType type, Identifier id) {
        for (PackResources d : delegates) {
            IoSupplier<InputStream> s = d.getResource(type, id);
            if (s != null) return s;
        }
        return null;
    }

    @Override
    public void listResources(PackType type, String namespace, String path, ResourceOutput out) {
        for (PackResources d : delegates) d.listResources(type, namespace, path, out);
    }

    @Override
    public Set<String> getNamespaces(PackType type) {
        Set<String> all = new HashSet<>();
        for (PackResources d : delegates) all.addAll(d.getNamespaces(type));
        return all;
    }

    @Override
    public <T> T getMetadataSection(MetadataSectionType<T> type) throws IOException {
        for (PackResources d : delegates) {
            T t = d.getMetadataSection(type);
            if (t != null) return t;
        }
        return null;
    }

    @Override
    public PackLocationInfo location() { return info; }

    @Override
    public void close() {
        delegates.forEach(PackResources::close);
    }
}