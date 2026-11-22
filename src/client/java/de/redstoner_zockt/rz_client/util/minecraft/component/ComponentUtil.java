package de.redstoner_zockt.rz_client.util.minecraft.component;

public class ComponentUtil {
    public static net.minecraft.network.chat.Component of(String namespace, Type type, String name) {
        return net.minecraft.network.chat.Component.translatable(format(namespace, type.getId(), name));
    }

    public static net.minecraft.network.chat.Component of(String namespace, Type type, String name, SupType supType) {
        return net.minecraft.network.chat.Component.translatable(format(namespace, type.getId(), name, supType.getId()));
    }

    public static net.minecraft.network.chat.Component literal(String text) {
        return net.minecraft.network.chat.Component.literal(text);
    }

    private static String format(String... strings) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (String s : strings) {
            if (!first) {
                sb.append(".");
            }
            sb.append(s);
            first = false;
        }
        return sb.toString();
    }
}
