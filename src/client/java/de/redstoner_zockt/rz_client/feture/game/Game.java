package de.redstoner_zockt.rz_client.feture.game;

import de.redstoner_zockt.rz_client.exception.registry.NotRegisteredObject;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.ui.screen.game.GameScreen;
import de.redstoner_zockt.rz_client.ui.screen.game.GameScreenConstructor;
import de.redstoner_zockt.rz_client.util.Idable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;

public class Game implements Idable {
    GameScreenConstructor screen;

    public Game(GameScreenConstructor screen) {
        this.screen = screen;
    }

    public GameScreen getScreen(Screen oldScreen) {
        if (!RegisteredObjects.GAMES.containsValue(this)) {
            throw new NotRegisteredObject("game \"" + getId() + "\" is not registered");
        }
        return screen.construct(oldScreen);
    }

    @Override
    public Identifier getId() {
        return RegisteredObjects.getIdentifier(RegisteredObjects.GAMES, this);
    }
}
