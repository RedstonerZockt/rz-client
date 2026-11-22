package de.redstoner_zockt.rz_client.module;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.module.impl.*;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class Modules {
    public static final List<Module> MODULES = new ArrayList<>();


    public static final Module<FPSModule> FPS = register("fps", FPSModule::new);

    public static final Module<PingModule> PING = register("ping", PingModule::new);

    public static final Module<IRLTimeModule> IRL_TIME = register("irl_time", IRLTimeModule::new);



    public static final Module<AlertsModule> ALERTS = register("alerts", AlertsModule::new);

    public static final Module<WeatherChangerModule> WEATHER_CHANGER_MODULE = register("weather_changer", WeatherChangerModule::new);


    public static <T> Module<T> register(String id, ModuleConstructor<T> constructor) {
        Module<T> toReturn = new Module<>(constructor.construct(), Identifier.fromNamespaceAndPath(RZClient.MOD_ID, id));
        MODULES.add(toReturn);
        return toReturn;
    }

    public static <T> Module<T> register(Identifier id, ModuleConstructor<T> constructor) {
        Module<T> toReturn = new Module<>(constructor.construct(), id);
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
