package de.redstoner_zockt.rz_client.registry;

import de.redstoner_zockt.rz_client.alert.Alert;
import de.redstoner_zockt.rz_client.cosmetic.Cosmetic;
import de.redstoner_zockt.rz_client.game.Game;
import de.redstoner_zockt.rz_client.module.Module;
import net.minecraft.client.gui.components.Renderable;

import java.util.ArrayList;
import java.util.List;

public class RegisteredObjects {
    public static final List<Alert> ALERTS = new ArrayList<>();
    public static final List<Game> GAMES = new ArrayList<>();
    public static final List<Module> MODULES = new ArrayList<>();

    public static final List<Cosmetic> COSMETICS = new ArrayList<>();
}
