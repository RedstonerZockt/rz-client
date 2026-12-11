package de.redstoner_zockt.rz_client.plugin.resources;

import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.repository.Pack;

public class PluginPackResourcesSupplier implements Pack.ResourcesSupplier{
    private PackResources merged;

    public PluginPackResourcesSupplier(PackResources merged){
        this.merged = merged;
    }

    @Override
    public PackResources openPrimary(PackLocationInfo packLocationInfo) {
        return merged;
    }

    @Override
    public PackResources openFull(PackLocationInfo packLocationInfo, Pack.Metadata metadata) {
        return merged;
    }
}
