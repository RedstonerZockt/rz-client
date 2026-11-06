package de.redstoner_zockt.rz_client.util;

public enum Flag {
    NONE("",""),
    NEW("new","this is a new module"),
    BETA("beta","this module is in beta"),
    ALPHA("alpha","this module is in alpha"),
    PLUGIN("plugin","this module is from an plugin"),

    ;

    private final String name;
    private final String description;

    Flag(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
