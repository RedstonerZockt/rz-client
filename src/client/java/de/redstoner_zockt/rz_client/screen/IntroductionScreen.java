package de.redstoner_zockt.rz_client.screen;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import de.redstoner_zockt.rz_client.widget.ClientButton;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

public class IntroductionScreen extends Screen{
    public IntroductionScreen() {
        super(Component.of(Type.SCREEN, "introduction"), new ClientScreen(null));
    }

    private ClientButton nextButton;
    private ClientButton previousButton;

    private MultiLineTextWidget text;

    private int textIndex = 0;
    private int numOfTexts = 2;

    @Override
    protected void init() {
        super.init();
        int middle = this.width / 2;
        int buttonWidth = 200;
        int buttonHeight = 20;
        int buttonDistanceFromMiddle = 10;
        int buttonY = this.height - (buttonHeight * 2);
        int button1X = middle - (buttonWidth + buttonDistanceFromMiddle);
        int button2X = middle + buttonDistanceFromMiddle;

        previousButton = new ClientButton(button1X, buttonY, buttonWidth, buttonHeight, Component.of(Type.TEXT, "previous"), this::previous);
        nextButton = new ClientButton(button2X, buttonY, buttonWidth, buttonHeight, Component.of(Type.TEXT, "next"), this::next);

        text = new MultiLineTextWidget(middle - (middle / 2), 50, Component.of(Type.TEXT, "introduction_" + textIndex), Client.font.get());

        this.addRenderableWidget(previousButton);
        this.addRenderableWidget(nextButton);

        this.addRenderableWidget(text);
    }

    private void updateWidgets() {
        text.setMessage(Component.of(Type.TEXT, "introduction_" + textIndex));
        previousButton.active = textIndex != 0;
    }

    private void next(ClientButton button) {
        if (textIndex != (numOfTexts - 1)) {
            textIndex++;
            if (textIndex == (numOfTexts - 1)) {
                nextButton.setMessage(Component.of(Type.TEXT, "finish"));
            }
        }else {
            int escKeyVal = GLFW.GLFW_KEY_ESCAPE;
            keyPressed(new KeyEvent(escKeyVal, 0, 0));
        }
        updateWidgets();
    }

    private void previous(ClientButton button) {
        if (textIndex != 0) {
            textIndex--;
        }
        updateWidgets();
    }

    @Override
    public boolean shouldDisplayTitle() {
        return true;
    }
}
