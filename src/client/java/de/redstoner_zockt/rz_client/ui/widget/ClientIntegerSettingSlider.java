package de.redstoner_zockt.rz_client.ui.widget;

import de.redstoner_zockt.rz_client.config.setting.impl.IntegerSetting;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.util.Mth;

public class ClientIntegerSettingSlider extends AbstractSliderButton {
    IntegerSetting setting;

    public ClientIntegerSettingSlider(int x, int y, int w, int h, IntegerSetting integerSetting) {
        super(x, y, w, h, ComponentUtil.literal(String.valueOf(integerSetting.getValue())), integerSetting.getValue());
        setting = integerSetting;

    }

    @Override
    protected void setValue(double d) {
        double e = this.value;
        this.value = Mth.clamp(d, setting.getMinValue(), setting.getMaxValue());
        if (e != this.value) {
            this.applyValue();
        }
        this.updateMessage();
    }

    @Override
    protected void updateMessage() {
        this.message = ComponentUtil.literal(String.valueOf((int) value));
    }

    @Override
    protected void applyValue() {
        setting.setValue((int) value);
    }
}
