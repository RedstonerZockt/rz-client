package de.redstoner_zockt.rz_client.registry;

import java.util.function.Supplier;

public interface Register<T> extends SimpleRegister {
    T register(String name, Supplier<T> t);
}
