package de.redstoner_zockt.rz_client.module.impl;

import de.redstoner_zockt.rz_client.module.ModuleCategory;
import de.redstoner_zockt.rz_client.setting.impl.ModeSetting;

@Module(
        id = "weather_changer",
        category = ModuleCategory.RENDER
)
public class WeatherChangerModule {
    public ModeSetting<Weather> weather = new ModeSetting<>("weather", Weather.CLEAR);
}