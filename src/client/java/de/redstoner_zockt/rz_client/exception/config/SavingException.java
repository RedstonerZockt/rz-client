package de.redstoner_zockt.rz_client.exception.config;

public class SavingException extends RuntimeException {
    public SavingException(String message) {
        super(message);
    }
    public SavingException(String message, Throwable cause) {
        super(message, cause);
    }
    public SavingException(Throwable cause) {
        super(cause);
    }
}
