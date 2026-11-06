package de.redstoner_zockt.rz_client.place_holder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Formatter {
    public List<Placeholder> getPlaceholders() {
        return placeholders;
    }

    private List<Placeholder> placeholders;

    public Formatter(List<Placeholder> placeholders) {
        this.placeholders = placeholders;
    }

    public Formatter(Placeholder... placeholders) {
        this.placeholders = new ArrayList<>();
        this.placeholders.addAll(Arrays.asList(placeholders));
    }

    public String format(String string) {
        for (Placeholder placeholder : placeholders) {
            string = placeholder.apply(string);
        }
        return string;
    }
}
