package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.cosmetic.Cosmetic;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;

import java.util.List;

public record CosmeticRegistryListener(List<Cosmetic> cosmetics, String modId) implements RegistryRegisterListener {
    @Override
    public void run() {
        cosmetics.forEach(cosmetic -> {
            cosmetic.setModId(modId);
            RegisteredObjects.COSMETICS.add(cosmetic);
        });
    }
}
