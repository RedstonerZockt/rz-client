package de.redstoner_zockt.rz_client.game;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.registrers.GameRegister;
import de.redstoner_zockt.rz_client.screen.game.TicTacToeGameScreen;

public class Games {
    public static final GameRegister GAMES = new GameRegister();

    public static final Game TIC_TAC_TOE = GAMES.register(() -> new Game("tic_tac_toe", TicTacToeGameScreen::new));

    public static void register(RegisterBus bus) {
        RZClient.LOGGER.info("Registering Games");
        GAMES.register(bus);
    }
}
