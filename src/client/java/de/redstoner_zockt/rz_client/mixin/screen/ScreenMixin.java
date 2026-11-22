package de.redstoner_zockt.rz_client.mixin.screen;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.util.NotRenderBranding;
import de.redstoner_zockt.rz_client.module.impl.Color;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

@Mixin(Screen.class)
public abstract class ScreenMixin extends AbstractContainerEventHandler implements Renderable {
    @Shadow public int width;
    @Shadow public int height;


    @Shadow @Final protected Font font;

    @Inject(method = "init()V", at = @At("HEAD"))
    public void init(CallbackInfo ci) {
        Client.lastGetedScreenSize = new Dimension(width, height);
    }

    @Inject(method = "renderPanorama", at = @At("TAIL"))
    public void renderBg(GuiGraphics guiGraphics, float tickDelta, CallbackInfo ci) {
        guiGraphics.fillGradient(0, 0, this.width, this.height, 0xff7d3e00, 0xff400000);
    }

    @Inject(method = "render", at = @At("TAIL"))
    public void renderBranding(GuiGraphics guiGraphics, int i, int j, float f, CallbackInfo ci) {
        if (!this.getClass().isAnnotationPresent(NotRenderBranding.class)) {
            Font font = Client.font.get();
            String text = ComponentUtil.of(RZClient.MOD_ID, Type.TEXT, "title").getString();
            int x = this.width - (font.width(text) + 10);
            int y = this.height - (font.lineHeight + 10);
            guiGraphics.drawString(font, text, x, y, Color.RED.getHex());
        }
    }
}
