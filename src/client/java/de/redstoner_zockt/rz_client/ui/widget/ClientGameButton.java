package de.redstoner_zockt.rz_client.ui.widget;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.feture.game.Game;
import de.redstoner_zockt.rz_client.ui.screen.Screen;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;

public class ClientGameButton extends ClientButton {
    private final Game game;

    public ClientGameButton(int x, int y, int w, int h, Game game, Screen screen) {
        super(x, y, w, h, ComponentUtil.of(game.getId().getNamespace(), Type.GAME, game.getId().getPath()), (b) -> Client.get().setScreen(game.getScreen(screen)));
        this.game = game;
    }

    public Game getGame() {
        return game;
    }
}
