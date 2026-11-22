package de.redstoner_zockt.rz_client.module;

import de.redstoner_zockt.rz_client.event.custom.RZClientModuleEvents;
import de.redstoner_zockt.rz_client.config.setting.Setting;
import de.redstoner_zockt.rz_client.util.Flag;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.SupType;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Module<T> {
    public Module(T instance, Identifier id) {
        this.id = id;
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

    public Module(List<Setting<?>> settings, boolean toggled, de.redstoner_zockt.rz_client.module.impl.Module module, Identifier id) {
        this.toggled = toggled;
        this.settings = settings;
        this.id = id;
        this.instance = null;
        this.annotation = module;
    }

    private de.redstoner_zockt.rz_client.module.impl.Module annotation;
    private boolean toggled;
    private List<Setting<?>> settings = new ArrayList<>();
    private final T instance;
    private final Identifier id;

    public boolean isToggled() {
        return toggled;
    }

    public boolean isNotToggled() {
        return !toggled;
    }

    public void setToggled(boolean toggled) {
        this.toggled = toggled;
    }

    public void toggle() {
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

    public List<Setting<?>> getSettings() {
        return settings;
    }

    public Setting<?> getSetting(String settingId) {
        for (Setting<?> setting : settings) {
            if (setting.getId().equals(settingId)) {
                return setting;
            }
        }
        return null;
    }

    public Identifier getId() {
        return id;
    }

    public ModuleCategory getCategory() {
        return annotation.category();
    }

    public Flag getFlag() {
        return annotation.flag();
    }

    public de.redstoner_zockt.rz_client.module.impl.Module getModuleAnnotation() {
        return annotation;
    }

    public T get() {
        return instance;
    }

    public Component getName() {
        return ComponentUtil.of(getId().getNamespace(), Type.MODULE, getId().getPath());
    }

    public Component getDescription() {
        return ComponentUtil.of(getId().getNamespace(), Type.MODULE, getId().getPath(), SupType.DESCRIPTION);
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
            return (module.instance.equals(this.instance));
        }
        return false;
    }
}
