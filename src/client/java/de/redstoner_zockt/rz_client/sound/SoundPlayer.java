package de.redstoner_zockt.rz_client.sound;

import de.redstoner_zockt.rz_client.Client;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;

public class SoundPlayer {
    private Minecraft client;
    private float volume;

    private SoundPlayer() {
        this.client = Client.mc.get();
        this.volume = 1f;
    }

    public Minecraft getClient() {
        return client;
    }

    public float getVolume() {
        return volume;
    }

    public void play(SoundEvent soundEvent) {
        client.getSoundManager().play(SimpleSoundInstance.forUI(soundEvent, volume));
    }

    public void play(SoundEvent soundEvent, float volume) {
        if (volume != 0f) {
            client.getSoundManager().play(SimpleSoundInstance.forUI(soundEvent, volume));
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final SoundPlayer soundPlayer;

        private Builder() {
            this.soundPlayer = new SoundPlayer();
        }

        public Builder volume(float volume) {
            this.soundPlayer.volume = volume;
            return this;
        }

        public Builder client(Minecraft client) {
            this.soundPlayer.client = client;
            return this;
        }

        public SoundPlayer build() {
            return this.soundPlayer;
        }
    }
}
