package de.redstoner_zockt.rz_client.registry.registrers;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.registry.*;
import de.redstoner_zockt.rz_client.registry.listeners.ModuleRegistryListener;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;

public class ModuleRegister implements SimpleRegister {
    private Reflections reflections;

    public ModuleRegister(String modulesPackage) {
        create(modulesPackage);
    }

    public ModuleRegister(Class<?> modulesClass, String childPackage) {
        String packageName = modulesClass.getPackage().getName();
        RZClient.LOGGER.info("Loading Module Register for " + packageName + "." + childPackage);
        create(packageName + "." + childPackage);
    }

    private void create(String modulesPackage) {
        this.reflections = new Reflections(modulesPackage, Scanners.TypesAnnotated);
    }

    @Override
    public void register(RegisterBus bus) {
        bus.addListener(new ModuleRegistryListener(reflections));
    }
}
