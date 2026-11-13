package de.redstoner_zockt.rz_client;

import de.redstoner_zockt.rz_client.feture.alert.Alerts;
import de.redstoner_zockt.rz_client.command.RZClientCommands;
import de.redstoner_zockt.rz_client.config.ConfigManager;
import de.redstoner_zockt.rz_client.feture.cosmetic.Cosmetics;
import de.redstoner_zockt.rz_client.event.ClientEvents;
import de.redstoner_zockt.rz_client.feture.game.Games;
import de.redstoner_zockt.rz_client.module.Modules;
import de.redstoner_zockt.rz_client.plugin.PluginManager;
import de.redstoner_zockt.rz_client.registry.ModRegisterBus;
import de.redstoner_zockt.rz_client.registry.RegisterBus;
import de.redstoner_zockt.rz_client.sound.ClientSounds;
import de.redstoner_zockt.rz_client.sound.SoundPlayer;
import net.fabricmc.api.ClientModInitializer;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class RZClient implements ClientModInitializer {
	public static final String MOD_ID = "rz_client";
	public static final String VERSION = "1.0-beta";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final SoundPlayer SOUND_PLAYER = new SoundPlayer();

	@Override
	public void onInitializeClient() {
		RegisterBus registerBus = new ModRegisterBus(MOD_ID);
		init(registerBus);
		registerBus.register();
		PluginManager.load();
		development();
		LOGGER.info("loading config");
		ConfigManager.load();
    }

	private void development() {
		try {
			Path rzcDir = Client.gameDir.get().toPath().resolve("rzc");
			File devModeFile = new File(rzcDir.toFile(), "devmode.txt");

			if (!devModeFile.exists()) {
				FileWriter writer = new FileWriter(devModeFile);
				writer.write("false");
				writer.close();
			}

			Scanner scanner = new Scanner(devModeFile);
			Client.devMode = scanner.nextBoolean();

			if (Client.devMode) {
				pluginDevelopment();
			}
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
	}

	private void pluginDevelopment() {
		LOGGER.info("Launched with development mode.");
		File libsFolder = Client.gameDir.get().toPath().getParent().resolve("build").resolve("libs").toFile();
		File projectFolder = Client.gameDir.get().toPath().getParent().toFile();
		ProcessBuilder processBuilder = new ProcessBuilder();
		processBuilder.directory(projectFolder).command("./gradle build");
		if (!libsFolder.exists()) return;
		PluginManager.loadFromCustomFolder(libsFolder);
	}

	private void init(RegisterBus bus) {
		prepareDirs();
		initGLFW();

		Modules.register(bus);
		Alerts.register(bus);
		Games.register(bus);

		RZClientCommands.register(bus);
		Cosmetics.register(bus);

		ClientEvents.register();
		ClientSounds.register();
	}

	private void initGLFW() {
		LOGGER.info("initializing GLFW");
		GLFW.glfwInit();
	}

	private void prepareDirs() {
		LOGGER.info("preparing directories");
		Path rzcDir = Client.gameDir.get().toPath().resolve("rzc");
		Path pluginsDir = rzcDir.resolve("plugins");
		try {
			if (!Files.exists(rzcDir)) {
				Files.createDirectories(rzcDir);
				Client.isFirstLaunch = true;
			}
			if (!Files.exists(pluginsDir)) {
				Files.createDirectories(pluginsDir);
			}
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
	}
}