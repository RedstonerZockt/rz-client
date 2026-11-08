package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.cosmetic.Cosmetic;
import de.redstoner_zockt.rz_client.registry.Register;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.RegistryList;
import de.redstoner_zockt.rz_client.registry.listeners.CosmeticRegistryListener;

import java.util.function.Supplier;

public class CosmeticRegister implements Register<Cosmetic> {
    private final RegistryList<Cosmetic> cosmetics;

    public CosmeticRegister() {
        this.cosmetics = new RegistryList<>();
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new CosmeticRegistryListener(cosmetics, bus.getId()));
    }

    @Override
    public Cosmetic register(Supplier<Cosmetic> cosmetic) {
        return cosmetics.addAndReturn(cosmetic.get());
    }
}
