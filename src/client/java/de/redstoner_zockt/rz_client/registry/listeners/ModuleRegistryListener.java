package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public record ModuleRegistryListener(Reflections reflections) implements RegistryRegisterListener {
    @Override
    public void run() {
        List<Module> modules = new ArrayList<>();
        RZClient.LOGGER.info("registering modules");
        Set<Class<?>> moduleClasses = reflections.get(Scanners.TypesAnnotated.of(de.redstoner_zockt.rz_client.module.impl.Module.class).asClass());

        for (Class<?> moduleClass : moduleClasses) {
            de.redstoner_zockt.rz_client.module.impl.Module annotation = moduleClass.getDeclaredAnnotation(
                    de.redstoner_zockt.rz_client.module.impl.Module.class
            );
            if (annotation == null) {
                continue;
            }
            try {
                Object instance = moduleClass.getDeclaredConstructor().newInstance();
                modules.add(new de.redstoner_zockt.rz_client.module.Module(instance));
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }

        RegisteredObjects.MODULES.addAll(modules);
    }
}
