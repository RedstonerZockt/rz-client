package de.redstoner_zockt.rz_client.feture.cosmetic;

import de.redstoner_zockt.rz_client.RZClient;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class Cosmetics {
    public static final List<Cosmetic> COSMETICS = new ArrayList<>();

    //public static final Cosmetic HAT = COSMETICS.register(() -> new Cosmetic("hat"));
    public static final Cosmetic CROWN = register("crown");

    public static Cosmetic register(String id) {
        return register(Identifier.fromNamespaceAndPath(RZClient.MOD_ID, id));
    }

    public static Cosmetic register(Identifier id) {
        Cosmetic cosmetic = new Cosmetic(id);
        COSMETICS.add(cosmetic);
        return cosmetic;
    }
}
