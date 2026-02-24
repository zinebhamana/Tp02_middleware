package partie02;
import java.io.*;
import java.net.*;

public class Client {
    public static final String HOST = "localhost";
    public static final int PORT = 22000;

    public static void main(String[] args) throws Exception {
        Socket socket = Middleware.connect(HOST, PORT);
        BufferedReader clavier = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            System.out.print("> ");
            String msg = clavier.readLine();
            Middleware.send(socket, msg);

            String reponse = Middleware.receive(socket);
            System.out.println("Réponse : " + reponse);

            if (msg.equals("end")) break;
        }
        socket.close();
    }
}