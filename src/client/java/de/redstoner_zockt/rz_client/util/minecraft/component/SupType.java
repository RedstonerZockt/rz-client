package de.redstoner_zockt.rz_client.util.minecraft.component;

public enum SupType {
    DESCRIPTION("description"),
    ;

    private final String id;

    SupType(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
