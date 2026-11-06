package de.redstoner_zockt.rz_client.util.minecraft.component;

public enum Type {
    GAME("game"),
    TEXT("text"),
    MODULE("module"),
    ALERT("alert"),
    MODULE_CATEGORY("module_category"),
    SETTING("setting"),
    SCREEN("screen"),
    ;


    private final String id;

    Type(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
