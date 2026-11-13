package de.redstoner_zockt.rz_client.ui.screen;

import de.redstoner_zockt.rz_client.Client;
import de.redstoner_zockt.rz_client.module.Module;
import de.redstoner_zockt.rz_client.module.ModuleCategory;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.util.IgnoreMoveButton;
import de.redstoner_zockt.rz_client.util.RenderModulesInScreen;
import de.redstoner_zockt.rz_client.util.minecraft.component.Component;
import de.redstoner_zockt.rz_client.util.minecraft.component.SupType;
import de.redstoner_zockt.rz_client.util.minecraft.component.Type;
import de.redstoner_zockt.rz_client.ui.widget.ClientButton;
import de.redstoner_zockt.rz_client.ui.widget.ClientModuleButton;
import de.redstoner_zockt.rz_client.ui.widget.ClientTextField;
import de.redstoner_zockt.rz_client.ui.widget.SelectableClientButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;

import java.util.Arrays;

@IgnoreMoveButton
@RenderModulesInScreen
public class ModulesScreen extends de.redstoner_zockt.rz_client.ui.screen.Screen {

    private EditBox searchBox;

    private ClientModuleButton[] buttons;

    private static ModuleCategory category = ModuleCategory.ALL;

    public ModulesScreen(Screen screen) {
        super(Component.of(Type.SCREEN, "modules"), screen);
    }

    @Override
    protected void init() {
        super.init();

        int categoriesCount = ModuleCategory.values().length;

        int categoriesY = 40;
        int categoryWidth = 70;
        int categoryHeight = 20;
        int categoryXDistance = categoryWidth + 12;
        int categoriesXStart = this.width / 2 - ((categoriesCount * categoryWidth) / 2 + ((categoriesCount - 1) * 6));

        for(ModuleCategory c : ModuleCategory.values()) {
            int i = Arrays.stream(ModuleCategory.values()).toList().indexOf(c);

            SelectableClientButton button = new SelectableClientButton(categoriesXStart + (i * categoryXDistance), categoriesY, categoryWidth,categoryHeight, Component.of(Type.MODULE_CATEGORY, c.getName()), b-> {
                category = c;
                Client.get().setScreen(new ModulesScreen(screen));
            }, c == category);

            this.addRenderableWidget(button);
        }

        buttons = new ClientModuleButton[category.getModules().size()];

        int boxWidth = 200;
        int boxHeight = 20;
        int boxX = (this.width - (boxWidth + boxHeight)) / 2;
        int boxY = categoriesY + 30;
        int buttonY = boxY + 30;

        searchBox = new ClientTextField(
                (this.width - boxWidth) / 2,
                boxY,
                boxWidth,
                boxHeight,
                Component.literal("Search...")
        );

        searchBox.setMaxLength(32);
        searchBox.setResponder(this::onSearchQueryChanged);

        this.addRenderableWidget(searchBox);
        this.setInitialFocus(searchBox);

        for (int i = 0; i < category.getModules().size(); i++) {
            Module module = category.getModules().get(i);

            buttons[i] = new ClientModuleButton(boxX, buttonY + (25 * i), boxWidth + boxHeight, boxHeight, Component.of(Type.MODULE, module.getId()), module);

            ClientButton b = buttons[i];

            net.minecraft.network.chat.Component tooltip = Component.of(Type.MODULE, module.getId(), SupType.DESCRIPTION);
            if (!tooltip.getString().isEmpty()) {
                b.setTooltip(Tooltip.create(tooltip));
            }

            this.addRenderableWidget(buttons[i]);
        }
    }

    private void onSearchQueryChanged(String currentText) {
        int invisibleButtons = 0;
        currentText = currentText.toLowerCase();
        for (int i = 0; i < category.getModules().size(); i++) {
            String moduleId = RegisteredObjects.MODULES.get(i).getId();
            boolean visible = (moduleId.toLowerCase().contains(currentText) || Component.of(Type.MODULE, moduleId).getString().toLowerCase().contains(currentText));
            buttons[i].visible = visible;
            if (!visible) {
                invisibleButtons++;
            }
            int y = 100 + (25 * (i - invisibleButtons));
            buttons[i].setY(y);
        }
    }
}