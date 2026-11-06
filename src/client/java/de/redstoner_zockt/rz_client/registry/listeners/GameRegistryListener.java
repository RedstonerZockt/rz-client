package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.game.Game;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;

import java.util.List;

public record GameRegistryListener(List<Game> games) implements RegistryRegisterListener {
    @Override
    public void run() {
        RegisteredObjects.GAMES.addAll(games);
    }
}
