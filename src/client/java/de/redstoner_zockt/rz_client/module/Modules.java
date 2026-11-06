package de.redstoner_zockt.rz_client.module;

import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.registrers.ModuleRegister;

public class Modules {

    public static final ModuleRegister MODULES = new ModuleRegister("de.redstoner_zockt.rz_client.module.impl");


    public static Module getModule(String moduleId) {
        for(Module module : RegisteredObjects.MODULES) {
            if(module.getId().equals(moduleId)) {
                return module;
            }
        }
        return null;
    }

    public static void register(RegisterBus bus) {
        MODULES.register(bus);
    }
}
