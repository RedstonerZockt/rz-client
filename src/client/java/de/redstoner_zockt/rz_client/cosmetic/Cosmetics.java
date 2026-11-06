package de.redstoner_zockt.rz_client.cosmetic;

import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.registrers.CosmeticRegister;

public class Cosmetics {
    public static final CosmeticRegister COSMETICS = new CosmeticRegister();

    //public static final Cosmetic HAT = COSMETICS.register(() -> new Cosmetic("hat"));
    public static final Cosmetic CROWN = COSMETICS.register(() -> new Cosmetic("crown"));

    public static void register(RegisterBus bus) {
        COSMETICS.register(bus);
    }
}
