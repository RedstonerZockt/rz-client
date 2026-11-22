package de.redstoner_zockt.rz_client.ui.screen;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.util.RenderModulesInScreen;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import de.redstoner_zockt.rz_client.ui.widget.ClientButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import java.util.List;

@RenderModulesInScreen
public class ClientScreen extends MovingScreen {
    public ClientScreen(Screen screen) {
        super(ComponentUtil.of(RZClient.MOD_ID, Type.SCREEN, "client"), screen);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return screen == null;
    }

    public final List<ScreenHolder> screens = List.of(
            new ScreenHolder(ModulesScreen::new,"mods",true),
            new ScreenHolder(GamesScreen::new ,"games",true)
    );

    @Override
    protected void init() {
        if (Client.isFirstLaunch && !Client.hasSeenIntroduction) {
            Client.hasSeenIntroduction = true;
            minecraft.setScreen(new IntroductionScreen());
        }

        super.init();

        final int buttonWidth = 200;
        final int buttonHeight = 20;
        final int middle = this.width / 2;
        final int buttonStartY = this.height / 3;
        final int buttonYOffset = buttonHeight + 10;

        for (ScreenHolder screenHolder : screens) {
            int i = screens.indexOf(screenHolder);
            Screen screen = screenHolder.screen().construct(Client.screen.get());
            String name = screenHolder.id();
            boolean available = screenHolder.available();


            int buttonX = middle - (buttonWidth / 2);
            int buttonY = buttonStartY + (i * buttonYOffset);

            ClientButton button = new ClientButton(buttonX, buttonY, buttonWidth, buttonHeight, ComponentUtil.of(RZClient.MOD_ID, Type.TEXT, name), b -> Client.get().setScreen(screen));

            button.active = available;

            this.addRenderableWidget(button);
        }
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int rShiftKeyVal = GLFW.GLFW_KEY_RIGHT_SHIFT;
        if (event.key() == rShiftKeyVal) {
            ScreenConstructor modulesScreen = ModulesScreen::new;
            Client.get().setScreen(modulesScreen.construct(Client.screen.get()));
            return true;
        }
        return super.keyPressed(event);
    }
}