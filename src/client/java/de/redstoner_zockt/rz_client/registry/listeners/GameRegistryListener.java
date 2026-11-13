package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.feture.game.Game;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;
import net.minecraft.resources.Identifier;

import java.util.List;

public record GameRegistryListener(List<Identifier> identifiers, List<Game> games) implements RegistryRegisterListener {
    @Override
    public void run() {
        for (int i = 0; i < games.size(); i++) {
            Game game = games.get(i);
            Identifier id = identifiers.get(i);
            RegisteredObjects.GAMES.put(id, game);
        }
    }
}
