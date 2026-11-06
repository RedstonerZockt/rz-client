package de.redstoner_zockt.rz_client.mixin.screen;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.screen.ClientScreen;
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

import java.util.Optional;

@Mixin(PauseScreen.class)
public abstract class PauseScreenMixin extends Screen {

    protected PauseScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void replaceButtons(CallbackInfo ci) {
        boolean found = false;


        String targetTranslationKeyClientButton = "gui.advancements";
        var optionalAbstractWidget = getButton(targetTranslationKeyClientButton);
        if (optionalAbstractWidget.isPresent()) {
            AbstractWidget advancementsButton = optionalAbstractWidget.get();

            String targetTranslationKeyModsButton = "modmenu.title";

            Optional<AbstractWidget> oldModsButtonOptional = getButton(targetTranslationKeyModsButton);

            if (oldModsButtonOptional.isPresent()) {
                found = true;

                AbstractWidget oldModsButton = oldModsButtonOptional.get();
                this.removeWidget(oldModsButton);

                AbstractWidget modsButton = oldModsButton;
                modsButton.setX(oldModsButton.getX() + advancementsButton.getWidth() + 8);
                modsButton.setSize(advancementsButton.getWidth(), advancementsButton.getHeight());

                this.addRenderableWidget(modsButton);
            }

            if (!found) {
                getButton("menu.sendFeedback").ifPresent(this::removeWidget);

            }

            Button clientButton = Button.builder(Component.literal("RZ client"), b -> {
                        Client.mc.get().setScreen(new ClientScreen(this));
                    }).size(advancementsButton.getWidth(), advancementsButton.getHeight())
                    .pos(advancementsButton.getX(), advancementsButton.getY() + 24).build();

            this.addRenderableWidget(clientButton);
        }
    }

    @Unique
    private Optional<AbstractWidget> getButton(String translationKey) {
        AbstractWidget button = null;

        for (GuiEventListener listener : this.children()) {
            if (listener instanceof AbstractWidget widget) {
                if (widget.getMessage().equals(Component.translatable(translationKey))) {
                    button = widget;
                    break;
                }
            }
        }

        return Optional.ofNullable(button);
    }

    @Unique
    private void replaceButton(String translationKey, Button replacement) {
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

            Button newButton = replacement;
            newButton.setPosition(x, y);
            newButton.setWidth(width);
            newButton.setHeight(height);

            this.addRenderableWidget(newButton);
        }
    }
}
