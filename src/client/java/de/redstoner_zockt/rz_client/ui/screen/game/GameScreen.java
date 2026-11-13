package de.redstoner_zockt.rz_client.ui.screen.game;

import de.redstoner_zockt.rz_client.ui.screen.Screen;
import net.minecraft.network.chat.Component;

public abstract class GameScreen extends Screen {
    public GameScreen(net.minecraft.client.gui.screens.Screen screen, Component component) {
        super(component, screen);
    }
}
