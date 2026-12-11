package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import de.redstoner_zockt.rz_client.module.Module;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

import java.util.HashMap;
import java.util.Map;

public class RZClientModuleCommand implements ClientCommandRegister{
    private Module module;

    RZClientModuleCommand(Module module) {
        this.module = module;
    }

    @Override
    public void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        Map<String, Command<FabricClientCommandSource>> commands = getCommands();

        for (String name : commands.keySet()) {
            Command<FabricClientCommandSource> command = commands.get(name);
            ClientCommandRegisterHelper.registerHelper(dispatcher, command, "rzc", "module", module.getId().getPath(), name);
        }
    }

    private Map<String, Command<FabricClientCommandSource>> getCommands() {
        Map<String, Command<FabricClientCommandSource>> commands = new HashMap<>();

        commands.put("toggle", context -> {
            module.toggle();
            return 1;
        });

        commands.put("on", context -> {
            module.setToggled(true);
            return 1;
        });

        commands.put("off", context -> {
            module.setToggled(false);
            return 1;
        });

        return commands;
    }
}
