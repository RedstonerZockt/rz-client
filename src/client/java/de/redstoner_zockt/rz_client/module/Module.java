package de.redstoner_zockt.rz_client.module;

import de.redstoner_zockt.rz_client.event.custom.RZClientModuleEvents;
import de.redstoner_zockt.rz_client.exception.module.NoModuleAnnotation;
import de.redstoner_zockt.rz_client.exception.registry.NotRegisteredObject;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.config.setting.Setting;
import de.redstoner_zockt.rz_client.util.Flag;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Module {
    public Module(Object instance) {
        de.redstoner_zockt.rz_client.module.impl.Module annotation = instance.getClass().getAnnotation(de.redstoner_zockt.rz_client.module.impl.Module.class);
        if (annotation == null) {
            throw new NoModuleAnnotation(instance.getClass().getSimpleName());
        }
        this.annotation = annotation;
        this.toggled = annotation.toggled();
        this.instance = instance;
        for (Field field : instance.getClass().getDeclaredFields()) {
            try {
                if (field.get(instance) instanceof Setting setting) {
                    field.setAccessible(true);
                    settings.add(setting);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public Module(List<Setting> settings, boolean toggled, de.redstoner_zockt.rz_client.module.impl.Module module) {
        this.toggled = toggled;
        this.settings = settings;
        this.instance = null;
        this.annotation = module;
    }

    private de.redstoner_zockt.rz_client.module.impl.Module annotation;
    private boolean toggled;
    private List<Setting> settings = new ArrayList<>();
    private final Object instance;

    public boolean isToggled() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        return toggled;
    }

    public boolean isNotToggled() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        return !toggled;
    }

    public void setToggled(boolean toggled) {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        this.toggled = toggled;
    }

    public void toggle() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        if (RZClientModuleEvents.ALLOW_TOGGLE.invoker().call(this, true)) {
            this.toggled = !this.toggled;
            RZClientModuleEvents.ON_TOGGLE_MODULE.invoker().call(this);
            if (this.toggled) {
                RZClientModuleEvents.ON_ENABLE_MODULE.invoker().call(this);
            }else {
                RZClientModuleEvents.ON_DISABLE_MODULE.invoker().call(this);
            }
        }
    }

    public List<Setting> getSettings() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        return settings;
    }

    public Setting getSetting(String settingId) {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        for (Setting setting : settings) {
            if (setting.getId().equals(settingId)) {
                return setting;
            }
        }
        return null;
    }

    public String getId() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        return annotation.id();
    }

    public String getIdUnsafe() {
        return annotation.id();
    }

    public ModuleCategory getCategory() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        return annotation.category();
    }

    public Flag getFlag() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        return annotation.flag();
    }

    public de.redstoner_zockt.rz_client.module.impl.Module getModuleAnnotation() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        return annotation;
    }

    public Object getInstance() {
        if (!RegisteredObjects.MODULES.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + annotation.id() + "\" is not registered");
        }
        return instance;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Module module) {
            return (module.getIdUnsafe().equals(this.getIdUnsafe()));
        }
        return false;
    }
}
