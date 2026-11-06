package de.redstoner_zockt.rz_client.mixin.screen;

import de.redstoner_zockt.rz_client.util.IgnoreMoveButton;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CreativeModeInventoryScreen.class)
@IgnoreMoveButton
public class CreativeModeInventoryScreenMixin {
}
