package de.redstoner_zockt.rz_client.datagen;

import de.redstoner_zockt.rz_client.sound.ClientSounds;
import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.concurrent.CompletableFuture;

public class ClientSoundProvider extends FabricSoundsProvider {
    public ClientSoundProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
        for (SoundEvent soundEvent : ClientSounds.SOUNDS) {
            Identifier id = soundEvent.location();
            exporter.add(id,
                    SoundTypeBuilder.of()
                            .subtitle("rz_client.sounds." + id.getPath())
                            .sound(SoundTypeBuilder.EntryBuilder.ofFile(id))
            );
        }
    }

    @Override
    public String getName() {
        return "RZ client sounds";
    }
}
