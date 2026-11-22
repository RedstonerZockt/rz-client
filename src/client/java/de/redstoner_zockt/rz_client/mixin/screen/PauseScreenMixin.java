package de.redstoner_zockt.rz_client.mixin.screen;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.ui.screen.ClientScreen;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PauseScreen.class)
public abstract class PauseScreenMixin extends Screen {

    protected PauseScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void replaceButtons(CallbackInfo ci) {
        Button button = Button.builder(ComponentUtil.of(RZClient.MOD_ID, Type.TEXT, "title"), (b) -> {
            Client.get().setScreen(new ClientScreen(this));
        }).build();
        replaceButton("menu.shareToLan", button);
    }

    @Unique
    private void replaceButton(String translationKey, AbstractWidget replacement) {
        AbstractWidget button = null;

        for (GuiEventListener listener : this.children()) {
            if (listener instanceof AbstractWidget widget) {
                if (widget.getMessage().equals(Component.translatable(translationKey))) {
                    button = widget;
                    this.removeWidget(widget);
                    break;
                }
            }
        }

        if (button != null) {
            int x = button.getX();
            int y = button.getY();
            int width = button.getWidth();
            int height = button.getHeight();

            AbstractWidget newButton = replacement;
            newButton.setPosition(x, y);
            newButton.setWidth(width);
            newButton.setHeight(height);

            this.addRenderableWidget(newButton);
        }
    }
}
