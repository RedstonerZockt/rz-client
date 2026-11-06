package de.redstoner_zockt.rz_client.sound;

import de.redstoner_zockt.rz_client.RZClient;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.ArrayList;
import java.util.List;

public class ClientSounds {
    public static final List<SoundEvent> SOUNDS = new ArrayList<>();

    public static final SoundEvent ALERT = register("alert");

    private static SoundEvent register(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(RZClient.MOD_ID, name);
        SoundEvent toReturn = Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
        SOUNDS.add(toReturn);
        return toReturn;
    }

    public static void register() {
        RZClient.LOGGER.info("Registering Sounds");
    }
}
