package de.redstoner_zockt.rz_client.mixin.screen;

import de.redstoner_zockt.rz_client.ui.widget.ClientMenuButton;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PauseScreen.class)
public abstract class PauseScreenMixin extends Screen {

    protected PauseScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void addClientButton(CallbackInfo ci) {
        int w = 20;
        int h = 20;

        int x = (this.width - 10) - w;
        int y = 10;

        ClientMenuButton button = new ClientMenuButton(x, y, w, h, this);

        this.addRenderableWidget(button);
    }
}
