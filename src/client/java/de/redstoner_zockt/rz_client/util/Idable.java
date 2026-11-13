package de.redstoner_zockt.rz_client.util;

import net.minecraft.resources.Identifier;

public interface Idable {
    Identifier getId();

    default String getNamespace() {
        return getId().getNamespace();
    }

    default String getPath() {
        return getId().getPath();
    }
}
