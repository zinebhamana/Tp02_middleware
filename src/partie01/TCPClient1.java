package partie01;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TCPClient1 {
    public static final String HOST = "localhost";
    public static final int PORT = 22000;

    public static void main(String[] args) {
        try (BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in))) {

            String message = "salem";


            try (var socket = Middleware.connect(HOST, PORT)) {

                Middleware.send(socket, message);

                String response = Middleware.receive(socket);
                System.out.println("Réponse du serveur : " + response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}