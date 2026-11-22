package de.redstoner_zockt.rz_client.feture.game;

import de.redstoner_zockt.rz_client.ui.screen.game.GameScreen;
import de.redstoner_zockt.rz_client.ui.screen.game.GameScreenConstructor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.Identifier;

public class Game {
    private final GameScreenConstructor screen;
    private final Identifier id;

    public Game(Identifier id, GameScreenConstructor screen) {
        this.screen = screen;
        this.id = id;
    }

    public GameScreen getScreen(Screen oldScreen) {
        return screen.construct(oldScreen);
    }

    public GameScreenConstructor getScreen() {
        return screen;
    }

    public Identifier getId() {
        return id;
    }
}
