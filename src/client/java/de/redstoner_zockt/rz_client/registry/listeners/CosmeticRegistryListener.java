package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.feture.cosmetic.Cosmetic;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;
import net.minecraft.resources.Identifier;

import java.util.List;

public record CosmeticRegistryListener(List<Identifier> identifiers, List<Cosmetic> cosmetics) implements RegistryRegisterListener {
    @Override
    public void run() {
        for (int i = 0; i < cosmetics.size(); i++) {
            Cosmetic cosmetic = cosmetics.get(i);
            Identifier id = identifiers.get(i);
            RegisteredObjects.COSMETICS.put(id, cosmetic);
        }
    }
}
