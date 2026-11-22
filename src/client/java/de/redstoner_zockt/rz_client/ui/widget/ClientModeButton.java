package de.redstoner_zockt.rz_client.ui.widget;

import de.redstoner_zockt.rz_client.config.setting.impl.ModeSetting;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class ClientModeButton<T extends Enum<T>> extends ClientButton {
    private ModeSetting<T> modeSetting;
    private Consumer<T> onNextMode;

    public ClientModeButton(int x, int y, int w, int h, ModeSetting<T> setting) {
        super(x, y, w, h);
        this.modeSetting = setting;
        onNextMode = mode -> {};
        setMessage(Component.literal(modeSetting.getValueName()));
    }

    public void setOnNextMode(Consumer<T> onNextMode) {
        this.onNextMode = onNextMode;
    }

    @Override
    public void onClick(MouseButtonEvent mouseButtonEvent, boolean bl) {
        System.out.println("clicked, before: " + modeSetting.getValueName());
        modeSetting.nextMode();
        System.out.println("after: " + modeSetting.getValueName());
        setMessage(Component.literal(modeSetting.getValueName()));
        onNextMode.accept(modeSetting.getValue());
        super.onClick(mouseButtonEvent, bl);
    }
}
