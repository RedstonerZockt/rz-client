package de.redstoner_zockt.rz_client.feture.alert;

import de.redstoner_zockt.rz_client.RZClient;
import de.redstoner_zockt.rz_client.event.custom.RZClientAlertEvents;
import de.redstoner_zockt.rz_client.exception.registry.NotRegisteredObject;
import de.redstoner_zockt.rz_client.module.Modules;
import de.redstoner_zockt.rz_client.registry.RegisteredObjects;
import de.redstoner_zockt.rz_client.config.setting.impl.BooleanSetting;
import de.redstoner_zockt.rz_client.sound.ClientSounds;

import java.util.Random;

public class Alert {
    private final String name;
    private String message;
    private final long uid;

    public Alert(String name, String message) {
        this.name = name;
        this.message = message;
        this.uid = new Random().nextLong(8999999) + 1000000;
    }

    public String getName() {
        if (!RegisteredObjects.ALERTS.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + name + "\" is not registered");
        }
        return name;
    }

    public String getMessage() {
        if (!RegisteredObjects.ALERTS.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + name + "\" is not registered");
        }
        return message;
    }

    public long getUID() {
        if (!RegisteredObjects.ALERTS.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + name + "\" is not registered");
        }
        return uid;
    }

    public long getUIDUnsafe() {
        return uid;
    }

    public void trigger() {
        helpTrigger(message);
    }

    protected final void helpTrigger(String customMessage) {
        if (!RegisteredObjects.ALERTS.containsValue(this)) {
            throw new NotRegisteredObject("alert \"" + name + "\" is not registered");
        }
        String oldMessage = message;
        message = customMessage;
        if (Modules.getModule("alerts").isToggled()) {
            AlertManager.displayAlert(this);
            boolean playSound = ((BooleanSetting) Modules.getModule("alerts").getSetting("sound")).getValue();
            RZClient.SOUND_PLAYER.play(ClientSounds.ALERT, playSound ? 1f : 0f);
        }
        RZClientAlertEvents.ON_ALERT.invoker().call(this);
        message = oldMessage;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!getClass().getName().equals(obj.getClass().getName())) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Alert alert) {
            Long uidAlert = alert.getUIDUnsafe();
            Long uidThis = getUIDUnsafe();
            return uidAlert.equals(uidThis);
        }
        return false;
    }
}
