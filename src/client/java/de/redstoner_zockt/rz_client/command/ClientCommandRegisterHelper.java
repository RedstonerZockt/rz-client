package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public class ClientCommandRegisterHelper {
    public static void registerHelper(CommandDispatcher<FabricClientCommandSource> dispatcher, Command<FabricClientCommandSource> command, String namespace, String... path) {
        LiteralArgumentBuilder<FabricClientCommandSource> curr = ClientCommandManager.literal(namespace);
        for (String s : path) {
            curr = curr.then(ClientCommandManager.literal(s));
        }
        dispatcher.register(curr.executes(command));
    }
}
