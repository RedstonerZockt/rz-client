package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public abstract class ClientCommand {
    Command<FabricClientCommandSource> execute;
    String name;

    ClientCommand(Command<FabricClientCommandSource> execute, String name) {
        this.execute = execute;
        this.name = name;
    }

    protected void registerHelper(CommandDispatcher<FabricClientCommandSource> dispatcher, String namespace) {
        dispatcher.register(ClientCommandManager.literal(namespace)
                .then(ClientCommandManager.literal(name).executes(execute)));
    }

    protected void registerHelper(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommandManager.literal(name).executes(execute));
    }

    public abstract void register(CommandDispatcher<FabricClientCommandSource> dispatcher);
}
