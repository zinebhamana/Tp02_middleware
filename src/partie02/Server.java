package partie02;
import java.net.*;

public class Server {
    public static final int PORT = 22000;

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(PORT);
        System.out.println("Serveur active");
        Socket client = ss.accept();
        System.out.println("Client connecté");

        while (true) {
            String msg = Middleware.receive(client);
            if (msg == null) break;
            System.out.println("Reçu : " + msg);

            if (msg.equals("end")) {
                Middleware.send(client, "Bye");
                break;
            } else {
                Middleware.send(client, "done");
            }
        }
        client.close();
        ss.close();
    }
}