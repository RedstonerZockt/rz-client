package de.redstoner_zockt.rz_client.ui.screen.game;

import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.minecraft.client.gui.screens.Screen;

public class TicTacToeGameScreen extends GameScreen {
    public TicTacToeGameScreen(Screen screen) {
        super(screen, Component.of(Type.GAME, "tic_tac_toe"));
    }
}