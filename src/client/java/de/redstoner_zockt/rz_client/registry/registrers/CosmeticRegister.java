package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.feture.cosmetic.Cosmetic;
import de.redstoner_zockt.rz_client.registry.Register;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.RegistryList;
import de.redstoner_zockt.rz_client.registry.listeners.CosmeticRegistryListener;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class CosmeticRegister implements Register<Cosmetic> {
    private final RegistryList<Cosmetic> cosmetics;
    private final List<Identifier> identifiers;
    private final String modId;

    public CosmeticRegister(String modId) {
        this.identifiers = new ArrayList<>();
        this.cosmetics = new RegistryList<>();
        this.modId = modId;
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new CosmeticRegistryListener(identifiers, cosmetics));
    }

    @Override
    public Cosmetic register(String id, Supplier<Cosmetic> cosmetic) {
        identifiers.add(Identifier.fromNamespaceAndPath(modId, id));
        return cosmetics.addAndReturn(cosmetic.get());
    }
}
