package de.redstoner_zockt.rz_client.util;

public class TypeHolder <T> {
    private final Class<T> clazz;

    public TypeHolder(Class<T> clazz) {
        this.clazz = clazz;
    }

    public T cast(Object obj) {
        if (obj == null) {
            throw new NullPointerException("inserted object is null");
        }
        if (clazz.isInstance(obj)) {
            return clazz.cast(obj);
        }
        return (T) obj;
    }

    public Class<T> getClazz() {
        return clazz;
    }
}
