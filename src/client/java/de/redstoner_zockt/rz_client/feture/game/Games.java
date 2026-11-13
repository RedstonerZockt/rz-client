package de.redstoner_zockt.rz_client.feture.game;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.registrers.GameRegister;
import de.redstoner_zockt.rz_client.ui.screen.game.TicTacToeGameScreen;

public class Games {
    public static final GameRegister GAMES = new GameRegister(RZClient.MOD_ID);

    public static final Game TIC_TAC_TOE = GAMES.register("tic_tac_toe_game", () -> new Game(TicTacToeGameScreen::new));

    public static void register(RegisterBus bus) {
        RZClient.LOGGER.info("Registering Games");
        GAMES.register(bus);
    }
}
