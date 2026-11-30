package de.redstoner_zockt.rz_client.module.category;

import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.module.Modules;

import java.util.ArrayList;
import java.util.List;

public class ModuleCategory {
    private final boolean all;
    private final String id;
    private List<Module> modules;

    public ModuleCategory(String id) {
        this.id = id;
        this.modules = new ArrayList<>();
        this.all = false;
    }

    public ModuleCategory(String id, boolean all) {
        this.id = id;
        this.all = all;
    }

    public String getId() {
        return id;
    }

    public List<Module> getModules() {
        if (all) return Modules.MODULES;
        return modules;
    }

    public void addModule(Module module) {
        modules.add(module);
    }
}
