package de.redstoner_zockt.rz_client.network.task;

public abstract class ClientTask implements Runnable {
    public abstract boolean shouldRun();
}
