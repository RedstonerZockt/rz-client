package de.redstoner_zockt.rz_client.feture.alert;

import java.util.ArrayList;
import java.util.List;

public class AlertManager {
    public static List<DisplayedAlert> alertsToDisplay = new ArrayList<>();

    protected static void displayAlert(Alert alert) {
        alertsToDisplay.add(new DisplayedAlert(alert, alertsToDisplay.size()));
        updateAlerts();
    }

    protected static void displayAlert(DisplayedAlert displayedAlert) {
        alertsToDisplay.add(displayedAlert);
        updateAlerts();
    }

    protected static void removeAlertToDisplay(DisplayedAlert alert) {
        alertsToDisplay.remove(alert);
        updateAlerts();
    }

    private static void updateAlerts() {
        for (DisplayedAlert alert : alertsToDisplay) {
            int i = alertsToDisplay.indexOf(alert);
            alert.updateY(i);
        }
    }
}
