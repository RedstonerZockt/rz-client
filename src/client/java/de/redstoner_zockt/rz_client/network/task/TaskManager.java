package de.redstoner_zockt.rz_client.network.task;

import de.redstoner_zockt.rz_client.Client;

public class TaskManager {
    public void addTask(ClientTask clientTask) {
        Thread.startVirtualThread(() -> {
            while (Client.playing && clientTask.shouldRun()) {
                clientTask.run();
            }
        });
    }
}
