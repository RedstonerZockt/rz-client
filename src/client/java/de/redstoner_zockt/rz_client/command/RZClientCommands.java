package de.redstoner_zockt.rz_client.command;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.registrers.RZClientCommandRegister;
import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;

import java.util.List;

public class RZClientCommands {
    public static final RZClientCommandRegister COMMANDS = new RZClientCommandRegister();

    public static final RZClientCommand VERSION = COMMANDS.register(() -> new RZClientCommand("version", context -> {
        context.getSource().sendFeedback(Component.literal("current version: " + RZClient.VERSION));
        return 1;
    }));

    public static final RZClientCommand MODULES = COMMANDS.register(() -> new RZClientCommand("modules", context -> {
        List<de.redstoner_zockt.rz_client.module.Module> activated = RegisteredObjects.MODULES.stream().filter(de.redstoner_zockt.rz_client.module.Module::isToggled).toList();
        List<de.redstoner_zockt.rz_client.module.Module> deactivated = RegisteredObjects.MODULES.stream().filter(de.redstoner_zockt.rz_client.module.Module::isNotToggled).toList();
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
    }));

    public static void register(RegisterBus bus) {
        RZClient.LOGGER.info("Registering commands");
        COMMANDS.register(bus);
    }
}
