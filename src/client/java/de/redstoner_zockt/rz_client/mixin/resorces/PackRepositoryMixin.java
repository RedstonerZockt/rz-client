package de.redstoner_zockt.rz_client.mixin.resorces;

import com.google.common.collect.ImmutableSet;
import de.redstoner_zockt.rz_client.plugin.resources.ResourceLoader;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.RepositorySource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;

@Mixin(PackRepository.class)
public abstract class PackRepositoryMixin {
    @Shadow
    @Mutable
    @Final
    private Set<RepositorySource> sources;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void rz$addSource(RepositorySource[] repositorySources, CallbackInfo ci) {
        this.sources = ImmutableSet.<RepositorySource>builder()
                .addAll(this.sources)
                .add(ResourceLoader.INSTANCE)
                .build();
    }
}