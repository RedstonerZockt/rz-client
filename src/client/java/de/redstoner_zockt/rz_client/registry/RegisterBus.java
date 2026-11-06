package de.redstoner_zockt.rz_client.registry;

public interface RegisterBus {
    void addListener(RegistryListener listener);

    void register();

    String getId();
}
