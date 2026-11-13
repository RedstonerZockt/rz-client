package de.redstoner_zockt.rz_client.config;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.exception.config.LoadingException;
import de.redstoner_zockt.rz_client.exception.config.SavingException;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.module.Modules;
import de.redstoner_zockt.rz_client.config.setting.Setting;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.config.setting.impl.BooleanSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.IntegerSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.ModeSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.StringSetting;
import de.redstoner_zockt.rz_client.module.impl.templates.Positionable;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class ConfigManager {
    private static final File CONFIG_FILE = Client.gameDir.get().toPath().resolve("rzc/config.json").toFile();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();;

    public static void save() {
        try {
            ConfigData configData = new ConfigData();
            configData.modules = new ArrayList<>();

            for (Module module : RegisteredObjects.MODULES.values()) {
                ModuleConfig moduleConfig = new ModuleConfig();
                moduleConfig.id = module.getId();
                moduleConfig.toggled = module.isToggled();
                if (module.getInstance() instanceof Positionable positionable) {
                    moduleConfig.x = positionable.getX();
                    moduleConfig.y = positionable.getY();
                    moduleConfig.width = positionable.getWidth();
                    moduleConfig.height = positionable.getHeight();
                }
                moduleConfig.settings = new ArrayList<>();
                for (Setting setting : module.getSettings()) {
                    SettingConfig settingConfig = new SettingConfig();
                    settingConfig.id = setting.getId();
                    settingConfig.type = setting.getClass().getSimpleName();
                    if (setting instanceof IntegerSetting intSetting) {
                        settingConfig.value = intSetting.getValue();
                    }else if (setting instanceof BooleanSetting booleanSetting) {
                        settingConfig.value = booleanSetting.getValue();
                    }else if (setting instanceof ModeSetting<?> modeSetting) {
                        settingConfig.value = modeSetting.getValueName();
                    }else if (setting instanceof StringSetting stringSetting) {
                        settingConfig.value = stringSetting.getValue();
                    }
                    moduleConfig.settings.add(settingConfig);
                }
                configData.modules.add(moduleConfig);
            }

            FileWriter fileWriter = new FileWriter(CONFIG_FILE);
            GSON.toJson(configData, fileWriter);
            fileWriter.close();
        }catch(Exception e) {
            throw new SavingException(e.getMessage(),e);
        }
    }

    public static void load() {
        try {
            if (!CONFIG_FILE.exists()) {
                save();
                return;
            }
            FileReader fileReader = new FileReader(CONFIG_FILE);
            Type type = new TypeToken<ConfigData>(){}.getType();
            ConfigData configData = GSON.fromJson(fileReader, type);
            fileReader.close();

            for(ModuleConfig moduleConfig : configData.modules) {
                Module module = Modules.getModule(moduleConfig.id);
                if(module != null) {
                    module.setToggled(moduleConfig.toggled);
                    if (module.getInstance() instanceof Positionable positionable) {
                        positionable.setX(moduleConfig.x);
                        positionable.setY(moduleConfig.y);
                        positionable.setWidth(moduleConfig.width);
                        positionable.setHeight(moduleConfig.height);
                    }
                    for(SettingConfig settingConfig : moduleConfig.settings) {
                        Setting setting = module.getSettings().stream().filter(s -> s.getId().equals(settingConfig.id)).findFirst().orElse(null);
                        if(setting != null) {
                            if(setting instanceof IntegerSetting numberSetting && settingConfig.value instanceof Integer val) {
                                numberSetting.setValue(val);
                            }else if(setting instanceof BooleanSetting booleanSetting && settingConfig.value instanceof Boolean val) {
                                booleanSetting.setValue(val);
                            }else if(setting instanceof StringSetting booleanSetting && settingConfig.value instanceof String val) {
                                booleanSetting.setValue(val);
                            }else if(setting instanceof ModeSetting<?> modeSetting && settingConfig.value instanceof String val) {
                                modeSetting.setMode(val.toLowerCase());
                            }
                        }
                    }
                }
            }
        }catch(Exception e) {
            throw new LoadingException(e.getMessage(),e);
        }
    }
}
