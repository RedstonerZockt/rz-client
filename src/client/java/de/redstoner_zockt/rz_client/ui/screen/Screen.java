package de.redstoner_zockt.rz_client.ui.screen;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.config.ConfigManager;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public abstract class Screen extends net.minecraft.client.gui.screens.Screen {
    public net.minecraft.client.gui.screens.Screen screen;

    protected Screen(Component component, net.minecraft.client.gui.screens.Screen screen) {
        super(component);
        this.screen = screen;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    public boolean shouldDisplayTitle() {
        return false;
    }

    @Override
    protected void init() {
        super.init();
        if (shouldDisplayTitle()) {
            int middle = this.width / 2;
            int titleWidth = this.font.width(this.title);
            StringWidget title = new StringWidget(this.title,this.font);
            title.setPosition(middle - titleWidth / 2, 30);
            this.addRenderableWidget(title);
        }
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (!shouldCloseOnEsc()) {
            int escKeyVal = GLFW.GLFW_KEY_ESCAPE;
            if (event.key() == escKeyVal) {
                ConfigManager.save();
                beforeClose();
                Client.get().setScreen(screen);
            }
        }
        return super.keyPressed(event);
    }

    protected void beforeClose() {}
}
