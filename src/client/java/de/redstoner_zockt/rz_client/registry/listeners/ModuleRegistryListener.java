package de.redstoner_zockt.rz_client.registry.listeners;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.registry.RegistryRegisterListener;
import net.minecraft.resources.Identifier;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public record ModuleRegistryListener(Reflections reflections, String modId) implements RegistryRegisterListener {
    @Override
    public void run() {
        List<Identifier> identifiers = new ArrayList<>();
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
                if (annotation.load()) {
                    Object instance = moduleClass.getDeclaredConstructor().newInstance();
                    modules.add(new de.redstoner_zockt.rz_client.module.Module(instance));
                    identifiers.add(Identifier.fromNamespaceAndPath(modId, annotation.id()));
                }
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }

        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            Identifier id = identifiers.get(i);
            RegisteredObjects.MODULES.put(id, module);
        }
    }
}
