package de.redstoner_zockt.rz_client.event;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.command.ClientCommand;
import de.redstoner_zockt.rz_client.command.ClientCommandRegister;
import de.redstoner_zockt.rz_client.command.ClientCommands;
import de.redstoner_zockt.rz_client.feture.alert.AlertManager;
import de.redstoner_zockt.rz_client.feture.alert.DisplayedAlert;
import de.redstoner_zockt.rz_client.feture.cosmetic.Cosmetic;
import de.redstoner_zockt.rz_client.feture.cosmetic.Cosmetics;
import de.redstoner_zockt.rz_client.feture.cosmetic.render.CosmeticLayer;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.module.Modules;
import de.redstoner_zockt.rz_client.module.impl.Color;
import de.redstoner_zockt.rz_client.ui.screen.ClientScreen;
import de.redstoner_zockt.rz_client.util.RenderModulesInScreen;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import org.lwjgl.glfw.GLFW;

import java.awt.*;
import java.util.ArrayList;

public class ClientEvents {
    public static void register() {
        RZClient.LOGGER.info("Registering Events");

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, ctx) -> {
            if (renderer instanceof AvatarRenderer<?> pr) {
                for (Cosmetic cosmetic : Cosmetics.COSMETICS) {
                    helper.register(new CosmeticLayer(pr, cosmetic, s -> true));
                }
            }
        });

        HudRenderCallback.EVENT.register((guiGraphics, tickCounter) -> {
            for (Module module : Modules.MODULES) {
                if (module.isToggled() && module.get() instanceof Renderable renderable) {
                    Screen screen = Client.screen.get();
                    if (screen != null) {
                        if (!(screen.getClass().isAnnotationPresent(RenderModulesInScreen.class))) {
                            renderable.render(guiGraphics, 0, 0, 0);
                        }
                    }else {
                        renderable.render(guiGraphics, 0, 0, 0);
                    }
                }
            }

            if (Client.screen.get() == null) {
                for (DisplayedAlert alert : new ArrayList<>(AlertManager.alertsToDisplay)) {
                    alert.render(guiGraphics, 0, 0, 0);
                }
            }
        });



        ScreenEvents.AFTER_INIT.register((client, s, scaledWidth, scaledHeight) -> {
            ScreenEvents.afterRender(s).register((screen, guiGraphics, mouseX, mouseY, tickDelta) -> {
                for (DisplayedAlert alert : new ArrayList<>(AlertManager.alertsToDisplay)) {
                    alert.render(guiGraphics, mouseX, mouseY, tickDelta);
                }
            });

            if (Client.screen.get().getClass().isAnnotationPresent(RenderModulesInScreen.class)) {
                ScreenEvents.afterRender(s).register(((screen, guiGraphics, mouseX, mouseY, tickDelta) -> {
                    for (Module module : Modules.MODULES) {
                        if (module.isToggled() && module.get() instanceof Renderable renderable){
                            renderable.render(guiGraphics, mouseX, mouseY, tickDelta);
                        }
                    }
                }));
            }

            if (!(s instanceof de.redstoner_zockt.rz_client.ui.screen.Screen)) {
                ScreenEvents.afterRender(s).register((screen, guiGraphics, mouseX, mouseY, tickDelta) -> {
                    Font font = Client.font.get();
                    String text = ComponentUtil.of(RZClient.MOD_ID, Type.TEXT, "title").getString();
                    int x = screen.width - (font.width(text) + 10);
                    int y = screen.height - (font.lineHeight + 10);
                    guiGraphics.drawString(font, text, x, y, Color.RED.getHex());
                });
            }

            Client.lastGetedScreenSize = new Dimension(s.width, s.height);
        });



        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) {
                return;
            }
            Window window = client.getWindow();
            if (client.screen == null && InputConstants.isKeyDown(window, GLFW.GLFW_KEY_RIGHT_SHIFT)) {
                client.setScreen(new ClientScreen(null));
            }
            for (DisplayedAlert alert : new ArrayList<>(AlertManager.alertsToDisplay)) {
                alert.tick();
            }
        });



        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> Client.playing = false);



        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            for (ClientCommandRegister command : ClientCommands.COMMANDS) {
                command.register(dispatcher);
            }
        });
    }
}
