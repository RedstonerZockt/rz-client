package de.redstoner_zockt.rz_client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;

import java.awt.*;
import java.io.File;
import java.util.function.Supplier;

public class Client {
    public static Supplier<Minecraft> mc = Minecraft::getInstance;
    public static Supplier<LocalPlayer> player = () -> mc.get().player;
    public static Supplier<ClientLevel> level = () -> mc.get().level;
    public static Supplier<Font> font = () -> mc.get().font;
    public static Supplier<File> gameDir = () -> mc.get().gameDirectory;
    public static Supplier<Screen> screen = () -> mc.get().screen;

    public static Supplier<Integer> fps = () -> mc.get().getFps();
    public static Supplier<Integer> ping = () -> {
        Minecraft client = Minecraft.getInstance();
        if (client.getConnection() != null && client.player != null) {
            ClientPacketListener connection = client.getConnection();
            PlayerInfo info = connection.getPlayerInfo(client.player.getUUID());
            if (info != null) {
                return info.getLatency();
            }
        }
        return 0;
    };

    public static Dimension lastGetedScreenSize = new Dimension(0, 0);

    public static boolean isFirstLaunch = false;
    public static boolean hasSeenIntroduction = false;
}
