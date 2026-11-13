package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.registry.*;
import de.redstoner_zockt.rz_client.registry.listeners.ModuleRegistryListener;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;

public class ModuleRegister implements SimpleRegister {
    private final Reflections reflections;
    private final String modId;

    public ModuleRegister(String modulesPackage, String modId) {
        this.reflections = new Reflections(modulesPackage, Scanners.TypesAnnotated);
        this.modId = modId;
    }

    public ModuleRegister(Class<?> modulesClass, String childPackage, String modId) {
        this.modId = modId;
        String packageName = modulesClass.getPackage().getName();
        RZClient.LOGGER.info("Loading Module Register for " + packageName + "." + childPackage);
        this.reflections = new Reflections(packageName + "." + childPackage, Scanners.TypesAnnotated);
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new ModuleRegistryListener(reflections, modId));
    }
}
