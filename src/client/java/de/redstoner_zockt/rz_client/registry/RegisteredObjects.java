package de.redstoner_zockt.rz_client.registry;

import de.redstoner_zockt.rz_client.feture.alert.Alert;
import de.redstoner_zockt.rz_client.command.ClientCommand;
import de.redstoner_zockt.rz_client.feture.cosmetic.Cosmetic;
import de.redstoner_zockt.rz_client.exception.registry.NotRegisteredObject;
import de.redstoner_zockt.rz_client.feture.game.Game;
import de.redstoner_zockt.rz_client.module.Module;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;

public class RegisteredObjects {
    public static final Map<Identifier, Alert> ALERTS = new HashMap<>();
    public static final Map<Identifier, Game> GAMES = new HashMap<>();
    public static final Map<Identifier, Module> MODULES = new HashMap<>();

    public static final Map<Identifier, Cosmetic> COSMETICS = new HashMap<>();

    public static final Map<Identifier, ClientCommand> COMMANDS = new HashMap<>();

    public static <T> Identifier getIdentifier(Map<Identifier, T> map, T obj) {
        if (!map.containsValue(obj)) {
            throw new NotRegisteredObject(obj.getClass().getSimpleName().toLowerCase() + " " + obj + "is not registered");
        }
        Map<T, Identifier> reversedMap = new HashMap<>();
        map.forEach((key, value) -> reversedMap.put(value, key));
        return reversedMap.get(obj);
    }
}
