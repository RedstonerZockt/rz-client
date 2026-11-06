package de.redstoner_zockt.rz_client.place_holder;

import java.util.function.Supplier;

public class Placeholder {
    String toReplace;
    Supplier<?> toPutIn;

    public Placeholder(String toReplace, Supplier<?> toPutIn) {
        this.toReplace = toReplace;
        this.toPutIn = toPutIn;
    }

    public Placeholder(String toReplace, String toPutIn) {
        this.toReplace = toReplace;
        this.toPutIn = () -> toPutIn;
    }

    public String apply(String string) {
        return string.replace("{" + toReplace + "}", toPutIn.get().toString());
    }
}
