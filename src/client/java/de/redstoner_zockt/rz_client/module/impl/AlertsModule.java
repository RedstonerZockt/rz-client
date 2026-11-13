package de.redstoner_zockt.rz_client.module.impl;

import de.redstoner_zockt.rz_client.feture.alert.Alerts;
import de.redstoner_zockt.rz_client.module.ModuleCategory;
import de.redstoner_zockt.rz_client.config.setting.impl.BooleanSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.ButtonSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.IntegerSetting;
import de.redstoner_zockt.rz_client.config.setting.impl.ModeSetting;
import de.redstoner_zockt.rz_client.module.impl.templates.Color;

@Module(
        id = "alerts_module",
        category = ModuleCategory.HUD,
        toggled = true
)
public class AlertsModule {
    public ModeSetting<Color> color = new ModeSetting<>("color", Color.WHITE);
    public BooleanSetting sound = new BooleanSetting("sound", true);
    public IntegerSetting secondsBeforeAlertGoesAway = new IntegerSetting("seconds_before_alert_goes_away", 5, 1, 20, 1);

    public ButtonSetting testAlert = new ButtonSetting("test_alert", Alerts.TEST_ALERT::trigger);
}