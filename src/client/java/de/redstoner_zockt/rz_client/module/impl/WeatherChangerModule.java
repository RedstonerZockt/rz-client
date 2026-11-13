package de.redstoner_zockt.rz_client.module.impl;

import de.redstoner_zockt.rz_client.module.ModuleCategory;
import de.redstoner_zockt.rz_client.config.setting.impl.ModeSetting;

@Module(
        id = "weather_changer_module",
        category = ModuleCategory.RENDER,
        load = false
)
public class WeatherChangerModule {
    public ModeSetting<Weather> weather = new ModeSetting<>("weather", Weather.CLEAR);
}