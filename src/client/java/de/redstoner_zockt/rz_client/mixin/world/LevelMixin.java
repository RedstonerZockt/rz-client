package de.redstoner_zockt.rz_client.mixin.world;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.module.Modules;
import de.redstoner_zockt.rz_client.config.setting.impl.ModeSetting;
import de.redstoner_zockt.rz_client.module.impl.Weather;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Level.class)
public class LevelMixin {
    @Shadow protected float oRainLevel;
    @Shadow protected float rainLevel;
    @Shadow protected float oThunderLevel;
    @Shadow protected float thunderLevel;

    @Shadow
    public boolean canHaveWeather() {
        return false;
    }

    @Unique
    private float getOriginalRainLevel(float a) {
        return Mth.lerp(a, this.oRainLevel, this.rainLevel);
    }

    @Unique
    private float getOriginalThunderLevel(float a) {
        return Mth.lerp(a, this.oThunderLevel, this.thunderLevel) * this.getOriginalRainLevel(a);
    }

    @ModifyReturnValue(method = "getRainLevel", at = @At("RETURN"))
    private float getRainLevel(float original) {
        if (weatherChangerEnabled()) {
            return getWeather() == Weather.CLEAR ? 0 : 1F;
        }
        return original;
    }

    @ModifyReturnValue(method = "getThunderLevel", at = @At("RETURN"))
    private float getThunderLevel(float original) {
        if (weatherChangerEnabled()) {
            return getWeather() == Weather.THUNDER ? 1F : 0;
        }
        return original;
    }

    @ModifyReturnValue(method = "isRaining", at = @At("RETURN"))
    private boolean isRaining(boolean original) {
        if (weatherChangerEnabled() && this.canHaveWeather()) {
            return (double) this.getOriginalRainLevel(1.0f) > 0.2;
        }
        return original;
    }

    @ModifyReturnValue(method = "isThundering", at = @At("RETURN"))
    private boolean isThundering(boolean original) {
        if (weatherChangerEnabled() && this.canHaveWeather()) {
            return (double) this.getOriginalThunderLevel(1.0f) > 0.9;
        }
        return original;
    }

    @Unique
    Weather getWeather() {
        return ((ModeSetting<Weather>) Modules.getModule("weather_changer_module").getSetting("weather")).getValue();
    }

    @Unique
    boolean weatherChangerEnabled() {
        Module module = Modules.getModule("weather_changer_module");
        return module != null && module.isToggled();
    }
}
