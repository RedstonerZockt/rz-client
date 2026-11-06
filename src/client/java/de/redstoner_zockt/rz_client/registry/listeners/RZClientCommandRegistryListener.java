package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.command.RZClientCommand;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

import java.util.List;

public record RZClientCommandRegistryListener(List<RZClientCommand> commands) implements RegistryRegisterListener {
    @Override
    public void run() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            for (RZClientCommand command : commands) {
                command.register(dispatcher);
            }
        });
    }
}
