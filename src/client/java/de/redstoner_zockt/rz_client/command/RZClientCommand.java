package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

import java.util.function.Function;

public class RZClientCommand extends ClientCommand {
    public RZClientCommand(Command<FabricClientCommandSource> execute, String name) {
        super(execute, name);
    }

    @Override
    public void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        registerHelper(dispatcher, "rzc");
    }
}
