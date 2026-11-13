package de.redstoner_zockt.rz_client.mixin.screen;

import de.redstoner_zockt.rz_client.util.NotRenderBranding;
import de.redstoner_zockt.rz_client.util.minecraft.EmptyInputWithModifiers;
import de.redstoner_zockt.rz_client.ui.widget.ClientButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(TitleScreen.class)
@NotRenderBranding
public class TitleScreenMixin extends Screen {
    protected TitleScreenMixin(Component component) {
        super(component);
    }

    @Inject(method = "init", at = @At("TAIL"))
    public void init(CallbackInfo info) {
        for (GuiEventListener listener : new ArrayList<>(children())) {
            if (listener instanceof AbstractWidget widget) {
                if (hasTranslationKey(widget.getMessage(), "Singleplayer", "Multiplayer", "Minecraft Realms", "Options...", "Quit Game")) {
                    replaceWithClientWidget(widget);
                }else {
                    removeWidget(widget);
                }
            }
        }
    }

    @Unique
    public boolean hasTranslationKey(Component component, String... translationKeys) {
        boolean found = false;
        for (String key : translationKeys) {
            found = component.getString().equalsIgnoreCase(key);
            if (found) break;
        }
        return found;
    }

    @Unique
    public void replaceWithClientWidget(AbstractWidget widget) {
        if (widget instanceof Button button) {
            ClientButton clientButton = new ClientButton(button.getX(), button.getY(), button.getWidth(), button.getHeight(), button.getMessage(), b -> {
                button.onPress(new EmptyInputWithModifiers());
            });
            removeWidget(button);
            addRenderableWidget(clientButton);
        }
    }
}
