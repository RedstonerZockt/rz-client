package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public abstract class ClientCommand implements ClientCommandRegister {
    Command<FabricClientCommandSource> execute;
    String name;

    ClientCommand(Command<FabricClientCommandSource> execute, String name) {
        this.execute = execute;
        this.name = name;
    }

    protected void registerHelper(CommandDispatcher<FabricClientCommandSource> dispatcher, String namespace) {
        ClientCommandRegisterHelper.registerHelper(dispatcher, execute, namespace, name);
    }

    protected void registerHelper(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        ClientCommandRegisterHelper.registerHelper(dispatcher, execute, name);
    }
}
