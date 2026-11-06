package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.command.RZClientCommand;
import de.redstoner_zockt.rz_client.registry.Register;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.RegistryList;
import de.redstoner_zockt.rz_client.registry.listeners.RZClientCommandRegistryListener;

import java.util.function.Supplier;

public class RZClientCommandRegister implements Register<RZClientCommand> {
    private final RegistryList<RZClientCommand> commands;

    public RZClientCommandRegister() {
        this.commands = new RegistryList<>();
    }

    @Override
    public RZClientCommand register(Supplier<RZClientCommand> command) {
        return commands.addAndReturn(command.get());
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new RZClientCommandRegistryListener(commands));
    }
}
