package de.redstoner_zockt.rz_client.feture.cosmetic;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.registrers.CosmeticRegister;
import net.minecraft.resources.Identifier;

public class Cosmetics {
    public static final CosmeticRegister COSMETICS = new CosmeticRegister(RZClient.MOD_ID);

    //public static final Cosmetic HAT = COSMETICS.register(() -> new Cosmetic("hat"));
    public static final Cosmetic CROWN = registerCosmetic("crown");

    public static void register(RegisterBus bus) {
        COSMETICS.register(bus);
    }

    public static Cosmetic registerCosmetic(String id) {
        Identifier identifier = Identifier.fromNamespaceAndPath(RZClient.MOD_ID, id);
        return COSMETICS.register(id, () -> new Cosmetic(identifier));
    }
}
