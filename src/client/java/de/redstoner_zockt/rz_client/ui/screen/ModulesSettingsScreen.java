package de.redstoner_zockt.rz_client.ui.screen;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.config.setting.Setting;
import de.redstoner_zockt.rz_client.config.setting.impl.*;
import de.redstoner_zockt.rz_client.util.RenderModulesInScreen;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import de.redstoner_zockt.rz_client.ui.widget.*;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;

import java.util.HashMap;
import java.util.Map;

@RenderModulesInScreen
public class ModulesSettingsScreen extends de.redstoner_zockt.rz_client.ui.screen.Screen {
    private final Module<?> module;

    private Map<String, Setting> settings = new HashMap<>();

    public ModulesSettingsScreen(Module<?> module, Screen screen) {
        super(ComponentUtil.literal(ComponentUtil.of(RZClient.MOD_ID, Type.MODULE, module.getId().getPath()).getString() + " " + ComponentUtil.of(RZClient.MOD_ID, Type.TEXT, "settings").getString()) , screen);
        this.module = module;
    }

    private final int boxHeight = 20;
    private final int boxWidth = 150;

    private final int startY = 70;
    private final int yOffset = boxHeight + 10;

    @Override
    public boolean shouldDisplayTitle() {
        return true;
    }

    @Override
    protected void init() {
        super.init();
        int middle = this.width / 2;
        for(Setting<?> abstractSetting : module.getSettings()) {
            settings.put(abstractSetting.getId(), abstractSetting);

            int idx = module.getSettings().indexOf(abstractSetting);
            int y = startY + (idx * yOffset);
            int settingX = middle + boxHeight;
            int nameX = middle - boxWidth - boxHeight;

            StringWidget text = new StringWidget(
                    nameX,
                    y,
                    ComponentUtil.of(module.getId().getNamespace(), Type.SETTING, abstractSetting.getId()),
                    this.font
            );
            text.setWidth(boxWidth);
            text.setHeight(boxHeight);
            text.setPosition(nameX, y);

            this.addRenderableWidget(text);

            if(abstractSetting instanceof BooleanSetting setting) {
                ClientToggleButton toggleButton = new ClientToggleButton(settingX, y, boxWidth, boxHeight, setting.getValue());
                toggleButton.setOnToggle(setting::setValue);
                this.addRenderableWidget(toggleButton);
            }
            else if(abstractSetting instanceof ModeSetting<?> setting) {
                ClientModeButton<?> modeButton = new ClientModeButton<>(settingX, y, boxWidth, boxHeight, setting);
                this.addRenderableWidget(modeButton);
            }
            else if(abstractSetting instanceof StringSetting setting) {
                ClientTextField textField = new ClientTextField(settingX, y, boxWidth, boxHeight, ComponentUtil.literal(setting.getDefaultValue()));
                textField.setValue(setting.getValue());
                textField.setResponder(setting::setValue);
                this.addRenderableWidget(textField);
            }
            else if(abstractSetting instanceof IntegerSetting setting) {
                ClientIntegerSettingSlider slider = new ClientIntegerSettingSlider(settingX, y, boxWidth, boxHeight, setting);
                this.addRenderableWidget(slider);
            }
            else if(abstractSetting instanceof ButtonSetting setting) {
                ClientButton modeButton = new ClientButton(settingX, y, boxWidth, boxHeight, ComponentUtil.of(module.getId().getNamespace(), Type.SETTING, setting.getId()), (button) -> setting.onClick());
                this.addRenderableWidget(modeButton);
                this.removeWidget(text);
            }
        }
    }
}