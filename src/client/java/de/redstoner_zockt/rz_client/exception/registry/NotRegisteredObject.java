package de.redstoner_zockt.rz_client.exception.registry;

public class NotRegisteredObject extends RuntimeException {
    public NotRegisteredObject(String message) {
        super(message);
    }

    public NotRegisteredObject(String message, Throwable cause) {
        super(message, cause);
    }
}
