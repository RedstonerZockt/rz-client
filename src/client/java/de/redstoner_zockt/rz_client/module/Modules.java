package de.redstoner_zockt.rz_client.module;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.module.category.ModuleCategories;
import de.redstoner_zockt.rz_client.module.category.ModuleCategory;
import de.redstoner_zockt.rz_client.module.impl.*;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class Modules {
    public static final List<Module> MODULES = new ArrayList<>();


    public static final Module<FPSModule> FPS = register("fps", FPSModule::new, ModuleCategories.HUD);

    public static final Module<PingModule> PING = register("ping", PingModule::new, ModuleCategories.HUD);

    public static final Module<IRLTimeModule> IRL_TIME = register("irl_time", IRLTimeModule::new, ModuleCategories.HUD);



    public static final Module<AlertsModule> ALERTS = register("alerts", AlertsModule::new, ModuleCategories.HUD);

    public static final Module<WeatherChangerModule> WEATHER_CHANGER_MODULE = register("weather_changer", WeatherChangerModule::new, ModuleCategories.RENDER);


    public static <T> Module<T> register(String id, ModuleConstructor<T> constructor, ModuleCategory category) {
        return register(Identifier.fromNamespaceAndPath(RZClient.MOD_ID, id), constructor, category);
    }

    public static <T> Module<T> register(Identifier id, ModuleConstructor<T> constructor, ModuleCategory category) {
        Module<T> toReturn = new Module<>(constructor.construct(), id, category);
        MODULES.add(toReturn);
        return toReturn;
    }
    
    public static Module getModule(Identifier id) {
        for (Module module : MODULES) {
            if (module.getId().equals(id)) {
                return module;
            }
        }
        return null;
    }
}
