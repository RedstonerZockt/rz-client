package de.redstoner_zockt.rz_client.network;

import java.io.IOException;
import java.net.Socket;
import java.util.function.Supplier;

public class SocketHolder implements Supplier<Socket> {
    Socket socket;

    public SocketHolder(Socket socket) {
        this.socket = socket;
    }

    public SocketHolder() {}

    public void close() throws IOException {
        socket.close();
    }

    @Override
    public Socket get() {
        return socket;
    }
}
