package de.redstoner_zockt.rz_client.registry;

import java.util.ArrayList;

public class RegistryList<T> extends ArrayList<T> {
    public T addAndReturn(T t) {
        super.add(t);
        return t;
    }
}
