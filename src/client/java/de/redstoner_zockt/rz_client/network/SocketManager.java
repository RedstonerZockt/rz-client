package de.redstoner_zockt.rz_client.network;

import java.io.IOException;
import java.net.Socket;

public class SocketManager {
    public static Socket createSocket(final String host, final int port) throws IOException {
        return new Socket(host, port);
    }

    public static Socket createRzSocket() throws IOException {
        return createSocket(NetworkConstants.RZ_SERVER_HOST, NetworkConstants.RZ_SERVER_PORT);
    }

    private static SocketHolder toHolder(Socket socket) {
        return new SocketHolder(socket);
    }

    public static SocketHolder createSocketAsHolder(final String host, final int port) throws IOException {
        return toHolder(createSocket(host, port));
    }

    public static SocketHolder createRzSocketAsHolder() throws IOException {
        return toHolder(createRzSocket());
    }

    public static SocketHolder tryConnectToServers() {
        try {
            return createRzSocketAsHolder();
        } catch (IOException e) {
            return new SocketHolder();
        }
    }

    public static boolean canConnectToServers() {
        try {
            SocketHolder holder = tryConnectToServers();
            if (holder.get() != null) {
                holder.close();
                return true;
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }
}
