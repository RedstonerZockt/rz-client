package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.feture.game.Game;
import de.redstoner_zockt.rz_client.registry.*;
import de.redstoner_zockt.rz_client.registry.listeners.GameRegistryListener;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class GameRegister implements Register<Game> {
    private final RegistryList<Game> games;
    private final List<Identifier> identifiers;
    private final String modId;

    public GameRegister(String modId) {
        this.games = new RegistryList<>();
        this.identifiers = new ArrayList<>();
        this.modId = modId;
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new GameRegistryListener(identifiers, games));
    }

    @Override
    public Game register(String id, Supplier<Game> game) {
        identifiers.add(Identifier.fromNamespaceAndPath(modId, id));
        return games.addAndReturn(game.get());
    }
}
