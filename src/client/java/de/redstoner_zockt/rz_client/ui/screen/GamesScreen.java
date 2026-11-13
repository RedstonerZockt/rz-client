package de.redstoner_zockt.rz_client.ui.screen;

import de.redstoner_zockt.rz_client.feture.game.Game;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import de.redstoner_zockt.rz_client.ui.widget.ClientGameButton;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;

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
        for (Game game : RegisteredObjects.GAMES.values()) {
            int idx = RegisteredObjects.GAMES.values().stream().toList().indexOf(game);
            int y = startY + (yOffset * idx);
            ClientGameButton button = new ClientGameButton(x, y, width, height, game, getId(game), this);
            this.addRenderableWidget(button);
        }
    }

    private String getId(Game game) {
        Map<Game, Identifier> reversed = new HashMap<>();
        RegisteredObjects.GAMES.forEach((id, g) -> reversed.put(g, id));
        String id = reversed.get(game).getPath();
        return id;
    }
}
