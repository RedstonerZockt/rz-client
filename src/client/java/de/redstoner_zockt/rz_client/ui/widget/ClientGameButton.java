package de.redstoner_zockt.rz_client.ui.widget;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.feture.game.Game;
import de.redstoner_zockt.rz_client.ui.screen.Screen;
import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;

public class ClientGameButton extends ClientButton {
    private final Game game;

    public ClientGameButton(int x, int y, int w, int h, Game game, String id, Screen screen) {
        super(x, y, w, h, Component.of(Type.GAME, id), (b) -> Client.get().setScreen(game.getScreen(screen)));
        this.game = game;
    }

    public Game getGame() {
        return game;
    }
}
