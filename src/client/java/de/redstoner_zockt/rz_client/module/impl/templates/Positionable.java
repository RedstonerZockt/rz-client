package de.redstoner_zockt.rz_client.module.impl.templates;

public interface Positionable {
    int getX();
    int getY();
    int getWidth();
    int getHeight();

    void setX(int x);
    void setY(int y);
    void setWidth(int width);
    void setHeight(int height);
}
