package de.redstoner_zockt.rz_client.module.impl.templates;

import de.redstoner_zockt.rz_client.module.util.Positionable;
import de.redstoner_zockt.rz_client.module.util.Sizeable;
import net.minecraft.client.gui.components.Renderable;

public abstract class HUDModule implements Renderable, Positionable, Sizeable  {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected float size;

    public HUDModule() {
        this.x = 0;
        this.y = 0;
        this.width = 0;
        this.height = 0;
        this.size = 1;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void setX(int x) {
        this.x = x;
    }

    @Override
    public void setY(int y) {
        this.y = y;
    }

    @Override
    public void setWidth(int width) {
        this.width = width;
    }

    @Override
    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public float getSize() {
        return size;
    }

    @Override
    public void setSize(float size) {
        this.size = size;
    }
}
