package de.redstoner_zockt.rz_client.game;

import de.redstoner_zockt.rz_client.exception.registry.NotRegisteredObject;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.screen.game.GameScreen;
import de.redstoner_zockt.rz_client.screen.game.GameScreenConstructor;
import net.minecraft.client.gui.screens.Screen;

public class Game {
    String id;
    GameScreenConstructor screen;

    public Game(String id, GameScreenConstructor screen) {
        this.id = id;
        this.screen = screen;
    }

    public GameScreen getScreen(Screen oldScreen) {
        if (!RegisteredObjects.GAMES.contains(this)) {
            throw new NotRegisteredObject("game \"" + id + "\" is not registered");
        }
        return screen.construct(oldScreen);
    }

    public String getId() {
        if (!RegisteredObjects.GAMES.contains(this)) {
            throw new NotRegisteredObject("game \"" + id + "\" is not registered");
        }
        return id;
    }
}
