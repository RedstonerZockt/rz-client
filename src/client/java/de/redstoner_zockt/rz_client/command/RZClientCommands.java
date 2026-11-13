package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.context.CommandContext;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.registrers.RZClientCommandRegister;
import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

import java.util.List;
import java.util.function.Function;

public class RZClientCommands {
    public static final RZClientCommandRegister COMMANDS = new RZClientCommandRegister(RZClient.MOD_ID);

    public static final ClientCommand VERSION = registerCommand("version", context -> {
        context.getSource().sendFeedback(Component.literal("current version: " + RZClient.VERSION));
        return 1;
    });

    public static final ClientCommand MODULES = registerCommand("modules", context -> {
        List<de.redstoner_zockt.rz_client.module.Module> activated = RegisteredObjects.MODULES.values().stream().filter(de.redstoner_zockt.rz_client.module.Module::isToggled).toList();
        List<de.redstoner_zockt.rz_client.module.Module> deactivated = RegisteredObjects.MODULES.values().stream().filter(de.redstoner_zockt.rz_client.module.Module::isNotToggled).toList();
        if (!activated.isEmpty()) {
            context.getSource().sendFeedback(Component.literal("activated:"));
            for (de.redstoner_zockt.rz_client.module.Module module : activated) {
                context.getSource().sendFeedback(Component.of(Type.MODULE, module.getId()));
            }
        }
        if (!deactivated.isEmpty()) {
            context.getSource().sendFeedback(Component.literal("deactivated:"));
            for (Module module : deactivated) {
                context.getSource().sendFeedback(Component.of(Type.MODULE, module.getId()));
            }
        }
        return 1;
    });

    public static void register(RegisterBus bus) {
        RZClient.LOGGER.info("Registering commands");
        COMMANDS.register(bus);
    }

    public static ClientCommand registerCommand(String id, Function<CommandContext<FabricClientCommandSource>, Integer> execute) {
        return COMMANDS.register(id, () -> new RZClientCommand(execute, id));
    }
}
