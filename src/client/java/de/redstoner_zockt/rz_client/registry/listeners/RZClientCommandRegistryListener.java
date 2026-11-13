package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.command.ClientCommand;
import de.redstoner_zockt.rz_client.command.RZClientCommand;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.resources.Identifier;

import java.util.List;

public record RZClientCommandRegistryListener(List<Identifier> identifiers, List<ClientCommand> commands) implements RegistryRegisterListener {
    @Override
    public void run() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            for (ClientCommand command : commands) {
                int i = commands.indexOf(command);
                command.register(dispatcher);
                RegisteredObjects.COMMANDS.put(identifiers.get(i), command);
            }
        });
    }
}
