package de.redstoner_zockt.rz_client.ui.screen;

import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.module.Modules;
import de.redstoner_zockt.rz_client.util.RenderModulesInScreen;
import de.redstoner_zockt.rz_client.module.util.Positionable;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

@RenderModulesInScreen
public abstract class MovingScreen extends Screen {
    public MovingScreen(Component component, net.minecraft.client.gui.screens.Screen screen) {
        super(component, screen);
    }

    @Override
    protected void init() {
        super.init();
        modules.clear();
        modules.addAll(Modules.MODULES.stream().filter(Module::isToggled)
                .filter(module -> module.get() instanceof Renderable && module.get() instanceof Positionable).toList());
    }

    private List<Module> modules = new ArrayList<>();
    private Module currentMovingModule;
    private double dragOffsetX;
    private double dragOffsetY;

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float f) {
        if (currentMovingModule == null) {
            super.render(guiGraphics, mouseX, mouseY, f);
        }
        for (Module module : Modules.MODULES.stream().filter(de.redstoner_zockt.rz_client.module.Module::isToggled).toList()) {
            if (module.get() instanceof Renderable && module.get() instanceof Positionable positionable) {
                renderOutline(guiGraphics, positionable);
                if (mouseIsOver(mouseX, mouseY, positionable)) {
                    renderBg(guiGraphics, positionable);
                }
            }
        }
    }

    private void renderOutline(GuiGraphics guiGraphics, Positionable positionable) {
        int x = positionable.getX();
        int y = positionable.getY();
        int width = positionable.getWidth();
        int height = positionable.getHeight();
        int thickness = 1;

        guiGraphics.fill(x, y, x + width, y + thickness, -1);

        guiGraphics.fill(x, y, x + thickness, y + height, -1);

        guiGraphics.fill(x, y + height - thickness, x + width, y + height, -1);

        guiGraphics.fill(x + width - thickness, y, x + width, y + height, -1);
    }


    private void renderBg(GuiGraphics guiGraphics, Positionable positionable) {
        guiGraphics.fill(positionable.getX(), positionable.getY(), positionable.getX() + positionable.getWidth(), positionable.getY() + positionable.getHeight(), 0x40FFFFFF);
    }


    private boolean mouseIsOver(int mouseX, int mouseY, Positionable positionable) {
        int x = positionable.getX();
        int y = positionable.getY();
        int width = positionable.getWidth();
        int height = positionable.getHeight();

        return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int mouseX = (int) event.x();
        int mouseY = (int) event.y();

        for (Module module : modules) {
            Object instance = module.get();
            if (instance instanceof Positionable positionable && mouseIsOver(mouseX, mouseY, positionable)) {
                currentMovingModule = module;

                dragOffsetX = mouseX - positionable.getX();
                dragOffsetY = mouseY - positionable.getY();

                return true;
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (currentMovingModule == null) {
            return super.mouseDragged(event, dragX, dragY);
        }

        Object instance = currentMovingModule.get();

        if (instance instanceof Positionable positionable) {
            int newX = (int) Math.round(event.x() - dragOffsetX);
            int newY = (int) Math.round(event.y() - dragOffsetY);

            newX = Math.clamp(newX, 0, this.width - positionable.getWidth());
            newY = Math.clamp(newY, 0, this.height - positionable.getHeight());

            positionable.setX(newX);
            positionable.setY(newY);

            return true;
        }

        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        currentMovingModule = null;
        return super.mouseReleased(event);
    }
}
