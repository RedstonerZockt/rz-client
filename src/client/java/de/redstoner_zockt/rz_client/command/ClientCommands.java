package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.Command;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.module.Modules;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

import java.util.ArrayList;
import java.util.List;

public class ClientCommands {
    public static final List<ClientCommandRegister> COMMANDS = new ArrayList<>();

    public static final ClientCommand VERSION = register("version", context -> {
        context.getSource().sendFeedback(ComponentUtil.literal("current version: " + RZClient.VERSION));
        return 1;
    });

    public static final ClientCommand MODULES = register("modules", context -> {
        List<Module> activated = Modules.MODULES.stream().filter(Module.ON).toList();
        List<Module> deactivated = Modules.MODULES.stream().filter(Module.OFF).toList();
        if (!activated.isEmpty()) {
            context.getSource().sendFeedback(ComponentUtil.literal("activated:"));
            for (Module module : activated) {
                context.getSource().sendFeedback(ComponentUtil.of(module.getId().getNamespace(), Type.MODULE, module.getId().getPath()));
            }
        }
        if (!deactivated.isEmpty()) {
            context.getSource().sendFeedback(ComponentUtil.literal("deactivated:"));
            for (Module module : deactivated) {
                context.getSource().sendFeedback(ComponentUtil.of(module.getId().getNamespace(), Type.MODULE, module.getId().getPath()));
            }
        }
        return 1;
    });

    public static <T extends ClientCommandRegister> T registerAbstract(T command) {
        COMMANDS.add(command);
        return command;
    }

    public static RZClientCommand register(String name, Command<FabricClientCommandSource> command) {
        return registerAbstract(new RZClientCommand(command, name));
    }

    public static void register() {
        RZClient.LOGGER.info("registering commands");

        for (Module module : Modules.MODULES) {
            registerAbstract(new RZClientModuleCommand(module));
        }
    }
}
