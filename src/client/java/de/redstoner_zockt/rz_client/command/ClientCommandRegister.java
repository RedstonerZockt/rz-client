package de.redstoner_zockt.rz_client.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public interface ClientCommandRegister {
    void register(CommandDispatcher<FabricClientCommandSource> dispatcher);
}
