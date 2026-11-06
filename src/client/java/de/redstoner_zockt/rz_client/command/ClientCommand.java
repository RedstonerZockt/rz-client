package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

import java.util.function.Function;

public abstract class ClientCommand {
    String name;
    Function<CommandContext<FabricClientCommandSource>, Integer> execute;

    ClientCommand(String name, Function<CommandContext<FabricClientCommandSource>, Integer> execute) {
        this.name = name;
        this.execute = execute;
    }

    protected void registerHelper(CommandDispatcher<FabricClientCommandSource> dispatcher, String namespace) {
        dispatcher.register(ClientCommandManager.literal(namespace)
                .then(ClientCommandManager.literal(name).executes(execute::apply)));
    }

    protected void registerHelper(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommandManager.literal(name).executes(execute::apply));
    }

    public abstract void register(CommandDispatcher<FabricClientCommandSource> dispatcher);
}
