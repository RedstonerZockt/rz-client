package de.redstoner_zockt.rz_client.module;

import de.redstoner_zockt.rz_client.registry.RegisteredObjects;

import java.util.ArrayList;
import java.util.List;

public enum ModuleCategory {
    ALL("all"),
    HUD("hud"),
    RENDER("render"),
    ;

    private final String name;

    public String getName() {
        return name;
    }

    ModuleCategory(String name) {
        this.name = name;
    }

    public List<Module> getModules() {
        if (this == ModuleCategory.ALL) {
            return RegisteredObjects.MODULES.values().stream().toList();
        }
        List<Module> modules = new ArrayList<>();
        for (Module module : RegisteredObjects.MODULES.values()) {
            if (module.getCategory() == this) {
                modules.add(module);
            }
        }
        return modules;
    }
}
