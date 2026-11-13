package de.redstoner_zockt.rz_client.feture.alert.custom;

import de.redstoner_zockt.rz_client.feture.alert.Alert;

import java.util.function.Function;

public class AlertWithInput<I> extends Alert {
    private final Function<I, String> function;

    public AlertWithInput(String name, String message, Function<I, String> function) {
        super(name, message);
        this.function = function;
    }

    public void trigger(I input) {
        helpTrigger(function.apply(input));
    }
}
