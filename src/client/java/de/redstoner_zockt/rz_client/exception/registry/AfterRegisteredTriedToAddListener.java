package de.redstoner_zockt.rz_client.exception.registry;

public class AfterRegisteredTriedToAddListener extends IllegalStateException {
    public AfterRegisteredTriedToAddListener() {
        super("Cannot add more listeners after registered");
    }
}