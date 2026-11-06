package de.redstoner_zockt.rz_client.util.formating;

public class TextFormatter {
    public static String setLength(String text, int length) {
        char[] textChars = text.toCharArray();
        char[] newChars = new char[length];
        for(int i = 0; i < length; i++) {
            newChars[i] = textChars[i];
        }
        StringBuilder sb = new StringBuilder();
        for (char c : newChars) {
            sb.append(c);
        }
        return sb.toString();
    }
}
