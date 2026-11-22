package de.redstoner_zockt.rz_client.ui.screen;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.ui.widget.ClientButton;
import de.redstoner_zockt.rz_client.ui.widget.ClientTextField;
import de.redstoner_zockt.rz_client.util.minecraft.component.ComponentUtil;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

public class FriendsScreen extends de.redstoner_zockt.rz_client.ui.screen.Screen {

    private ClientTextField searchBox;
    private ClientButton addButton;

    public FriendsScreen(Screen screen) {
        super(ComponentUtil.of(RZClient.MOD_ID, Type.SCREEN, "client"), screen);
    }

    @Override
    protected void init() {
        super.init();

        int addButtonWidth = 50;
        int addButtonHeight = 20;
        int addButtonY = 50;

        int boxWidth = 200;
        int boxHeight = 20;
        int boxX = (this.width - ( boxWidth + addButtonWidth)) / 2;
        int addButtonX = boxX + (addButtonWidth * 4);
        int boxY = 50;

        searchBox = new ClientTextField(boxX, boxY, boxWidth, boxHeight, ComponentUtil.literal("Search..."));
        searchBox.setMaxLength(32);

        addButton = new ClientButton(addButtonX, addButtonY , addButtonWidth, addButtonHeight, ComponentUtil.literal("Add"), this::onAddButtonPressed);

        this.addRenderableWidget(searchBox);
        this.setInitialFocus(searchBox);
        this.addRenderableWidget(addButton);
    }

    private void onAddButtonPressed(ClientButton button) {

    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int enterKeyVal = GLFW.GLFW_KEY_ENTER;
        if (event.key() == enterKeyVal) {
            onAddButtonPressed(addButton);
        }
        return super.keyPressed(event);
    }
}
