package de.redstoner_zockt.rz_client.widget;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.game.Game;
import de.redstoner_zockt.rz_client.screen.Screen;
import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;

public class ClientGameButton extends ClientButton {
    private final Game game;

    public ClientGameButton(int x, int y, int w, int h, Game game, Screen screen) {
        super(x, y, w, h, Component.of(Type.GAME, game.getId()), (b) -> Client.mc.get().setScreen(game.getScreen(screen)));
        this.game = game;
    }

    public Game getGame() {
        return game;
    }
}
