package partie03;

import java.io.*;
import java.net.*;

public class Middleware {

    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;

    public boolean connect(String ip, int port) {
        try {
            socket = new Socket(ip, port);
            out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);
            in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            System.out.println("[Middleware] Connected to " + ip + ":" + port);
            return true;
        } catch (IOException e) {
            System.err.println("[Middleware] Connection failed: " + e.getMessage());
            return false;
        }
    }

    public void send(String msg) {
        if (out != null) out.println(msg);
        else System.err.println("[Middleware] Not connected. Call connect() first.");
    }

    public String receive() {
        try {
            if (in != null) return in.readLine();
        } catch (IOException e) {
            System.err.println("[Middleware] Receive error: " + e.getMessage());
        }
        return null;
    }

    public void disconnect() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
                System.out.println("[Middleware] Disconnected.");
            }
        } catch (IOException e) {
            System.err.println("[Middleware] Error closing connection: " + e.getMessage());
        }
    }
}
