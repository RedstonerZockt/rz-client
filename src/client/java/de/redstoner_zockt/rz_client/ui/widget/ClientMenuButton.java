package de.redstoner_zockt.rz_client.ui.widget;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.ui.screen.ClientScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ClientMenuButton extends ClientButton {
    public ClientMenuButton(int x, int y, int w, int h, Screen screen) {
        super(x, y, w, h, Component.literal("R"), button -> {
            Client.get().setScreen(new ClientScreen(screen));
        });
    }
}
