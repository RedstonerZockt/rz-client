package de.redstoner_zockt.rz_client.event.custom;

import de.redstoner_zockt.rz_client.module.Module;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

public class RZClientModuleEvents {
    public static final Event<ModuleListener> ON_TOGGLE_MODULE = EventFactory.createArrayBacked(ModuleListener.class, callbacks -> (module) -> {
        for (ModuleListener callback : callbacks) {
            callback.call(module);
        }
    });

    public static final Event<ModuleListener> ON_ENABLE_MODULE = EventFactory.createArrayBacked(ModuleListener.class, callbacks -> (module) -> {
        for (ModuleListener callback : callbacks) {
            callback.call(module);
        }
    });

    public static final Event<ModuleListener> ON_DISABLE_MODULE = EventFactory.createArrayBacked(ModuleListener.class, callbacks -> (module) -> {
        for (ModuleListener callback : callbacks) {
            callback.call(module);
        }
    });

    public static final Event<ModuleAllowToggleListener> ALLOW_TOGGLE = EventFactory.createArrayBacked(ModuleAllowToggleListener.class, callbacks -> (module, allow) -> {
        boolean b = allow;
        for (ModuleAllowToggleListener callback : callbacks) {
            b = callback.call(module, b);
        }
        return b;
    });

    @FunctionalInterface
    public interface ModuleListener {
        void call(Module module);
    }

    @FunctionalInterface
    public interface ModuleAllowToggleListener {
        boolean call(Module module, boolean allow);
    }
}
