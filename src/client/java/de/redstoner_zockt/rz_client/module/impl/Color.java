package de.redstoner_zockt.rz_client.module.impl;

public enum Color {
    WHITE(-1),
    BLACK(0xff000000),
    RED(0xffFF0000),
    GREEN(0xff00FF00),
    BLUE(0xff0000FF),
    YELLOW(0xffFFFF00),
    ;

    private final int hex;

    Color(int hex) {
        this.hex = hex;
    }

    public int getHex() {
        return hex;
    }
}
