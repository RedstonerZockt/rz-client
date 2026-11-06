package de.redstoner_zockt.rz_client.exception.module;

public class NoModuleAnnotation extends RuntimeException {
    public NoModuleAnnotation(String moduleName) {
        super(moduleName + " has no module annotation");
    }
}
