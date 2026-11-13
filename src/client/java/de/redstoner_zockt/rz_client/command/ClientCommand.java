package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public abstract class ClientCommand {
    Function<CommandContext<FabricClientCommandSource>, Integer> execute;
    String name;

    ClientCommand(Function<CommandContext<FabricClientCommandSource>, Integer> execute, String name) {
        this.execute = execute;
        this.name = name;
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
