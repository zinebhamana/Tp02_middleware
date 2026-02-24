package partie01;

import java.net.*;

public class TCPServer1 {
    public static final int PORT = 22000;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Serveur TCP sur le port " + PORT);


            try (Socket clientSocket = serverSocket.accept()) {
                System.out.println("Client connecté : " + clientSocket.getInetAddress());


                String message = Middleware.receive(clientSocket);
                System.out.println("Message reçu : " + message);


                Middleware.send(clientSocket, "Salem");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }}
