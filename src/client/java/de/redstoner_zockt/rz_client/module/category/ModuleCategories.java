package de.redstoner_zockt.rz_client.module.category;

import java.util.ArrayList;
import java.util.List;

public class ModuleCategories {
    public static final List<ModuleCategory> CATEGORIES = new ArrayList<>();

    public static final ModuleCategory ALL = registerAllCategory();
    public static final ModuleCategory HUD = register("hud");
    public static final ModuleCategory RENDER = register("render");


    public static ModuleCategory register(String id) {
        ModuleCategory category = new ModuleCategory(id);
        CATEGORIES.add(category);
        return category;
    }

    private static ModuleCategory registerAllCategory() {
        ModuleCategory category = new ModuleCategory("all", true);
        CATEGORIES.add(category);
        return category;
    }
}
