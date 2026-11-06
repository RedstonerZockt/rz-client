package de.redstoner_zockt.rz_client.util.minecraft;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.input.InputWithModifiers;

public class EmptyInputWithModifiers implements InputWithModifiers {
    @Override
    public @InputConstants.Value int input() {
        return 0;
    }

    @Override
    public @Modifiers int modifiers() {
        return 0;
    }
}
