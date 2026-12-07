package de.redstoner_zockt.rz_client;

import de.redstoner_zockt.rz_client.config.ConfigManager;
import de.redstoner_zockt.rz_client.event.ClientEvents;
import de.redstoner_zockt.rz_client.network.SocketHolder;
import de.redstoner_zockt.rz_client.network.SocketManager;
import de.redstoner_zockt.rz_client.plugin.PluginManager;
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

	public static SocketHolder SERVER_CONNECTION;

	@Override
	public void onInitializeClient() {
		prepareDirs();
		initGLFW();

		ClientEvents.register();
		ClientSounds.register();

		PluginManager.load();
		development();

		LOGGER.info("loading config");
		ConfigManager.load();

		connectToServers();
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
		try {
			ProcessBuilder processBuilder = new ProcessBuilder().directory(projectFolder).command("cmd", "/c", "gradlew.bat", "build");
			Process process = processBuilder.start();
			LOGGER.info("Starting gradle build.");
			int exitcode = process.waitFor();
			if (exitcode != 0) {
                LOGGER.warn("plugin build failed with exit code: {}", exitcode);
			}
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        if (!libsFolder.exists()) return;
		PluginManager.loadFromCustomFolder(libsFolder);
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

	private void connectToServers() {
		SERVER_CONNECTION = SocketManager.tryConnectToServers();
		if (SERVER_CONNECTION.get() == null) {
			Client.offlineMode = true;
		}
	}
}