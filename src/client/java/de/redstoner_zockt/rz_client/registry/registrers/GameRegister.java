package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.game.Game;
import de.redstoner_zockt.rz_client.registry.*;
import de.redstoner_zockt.rz_client.registry.listeners.GameRegistryListener;

import java.util.List;
import java.util.function.Supplier;

public class GameRegister implements Register<Game> {
    private final RegistryList<Game> games = new RegistryList<>();

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new GameRegistryListener(games));
    }

    @Override
    public Game register(Supplier<Game> game) {
        return games.addAndReturn(game.get());
    }
}
