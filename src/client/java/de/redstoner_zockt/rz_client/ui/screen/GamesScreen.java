package de.redstoner_zockt.rz_client.ui.screen;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.feture.game.Game;
import de.redstoner_zockt.rz_client.feture.game.Games;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import de.redstoner_zockt.rz_client.ui.widget.ClientGameButton;

public class GamesScreen extends Screen {

    public GamesScreen(net.minecraft.client.gui.screens.Screen screen) {
        super(ComponentUtil.of(RZClient.MOD_ID, Type.SCREEN, "games"), screen);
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
        for (Game game : Games.GAMES) {
            int idx = Games.GAMES.indexOf(game);
            int y = startY + (yOffset * idx);
            ClientGameButton button = new ClientGameButton(x, y, width, height, game, this);
            this.addRenderableWidget(button);
        }
    }
}
