package de.redstoner_zockt.rz_client.screen;

import de.redstoner_zockt.rz_client.game.Game;
import de.redstoner_zockt.rz_client.game.Games;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import de.redstoner_zockt.rz_client.widget.ClientGameButton;

import java.util.List;

public class GamesScreen extends Screen {

    public GamesScreen(net.minecraft.client.gui.screens.Screen screen) {
        super(Component.of(Type.SCREEN, "games"), screen);
    }

    @Override
    public boolean shouldDisplayTitle() {
        return true;
    }

    @Override
    protected void init() {
        int width = 200;
        int height = 30;
        int startY = 50;
        int yOffset = height + 10;
        int x = (this.width / 2) - (width / 2);
        super.init();
        for (Game game : RegisteredObjects.GAMES) {
            int idx = RegisteredObjects.GAMES.indexOf(game);
            int y = startY + (yOffset * idx);
            ClientGameButton button = new ClientGameButton(x, y, width, height, game, this);
            this.addRenderableWidget(button);
        }
    }
}
