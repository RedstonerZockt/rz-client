package de.redstoner_zockt.rz_client.exception.config;

public class LoadingException extends RuntimeException {
    public LoadingException(String message) {
        super(message);
    }
    public LoadingException(String message, Throwable cause) {
        super(message, cause);
    }
    public LoadingException(Throwable cause) {
        super(cause);
    }
}
