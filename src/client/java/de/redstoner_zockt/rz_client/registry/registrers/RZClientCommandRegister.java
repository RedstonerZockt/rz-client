package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.command.ClientCommand;
import de.redstoner_zockt.rz_client.command.RZClientCommand;
import de.redstoner_zockt.rz_client.registry.Register;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.RegistryList;
import de.redstoner_zockt.rz_client.registry.listeners.RZClientCommandRegistryListener;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class RZClientCommandRegister implements Register<ClientCommand> {
    private final RegistryList<ClientCommand> commands;
    private final List<Identifier> identifiers;
    private final String modId;

    public RZClientCommandRegister(String modId) {
        this.modId = modId;
        this.commands = new RegistryList<>();
        this.identifiers = new ArrayList<>();
    }

    @Override
    public ClientCommand register(String id, Supplier<ClientCommand> command) {
        identifiers.add(Identifier.fromNamespaceAndPath(modId, id));
        return commands.addAndReturn(command.get());
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new RZClientCommandRegistryListener(identifiers, commands));
    }
}
