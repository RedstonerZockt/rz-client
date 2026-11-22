package de.redstoner_zockt.rz_client.feture.game;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.ui.screen.game.GameScreenConstructor;
import de.redstoner_zockt.rz_client.ui.screen.game.TicTacToeGameScreen;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class Games {
    public static final List<Game> GAMES = new ArrayList<>();

    public static final Game TIC_TAC_TOE = register("tac_tac_toe", TicTacToeGameScreen::new);

    public static Game register(String id, GameScreenConstructor gameScreenConstructor) {
        return register(Identifier.fromNamespaceAndPath(RZClient.MOD_ID, id), gameScreenConstructor);
    }

    public static Game register(Identifier id, GameScreenConstructor gameScreenConstructor) {
        Game game = new Game(id, gameScreenConstructor);
        GAMES.add(game);
        return game;
    }
}
