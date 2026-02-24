package partie03;

import java.io.*;
import java.net.*;

public class Server {

    private static final int PORT = 22011;

    public static void main(String[] args) {

        // Annuaire lit le CSV dans le même dossier
        partie03.Annuaire annuaire = new partie03.Annuaire("C:\\Users\\zineb\\IdeaProjects\\middleware02\\src\\partie03\\data.csv");

        System.out.println("Dictionary Server started on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {
                System.out.println("Waiting for client...");
                Socket socket = serverSocket.accept();
                System.out.println("Client connected: " + socket.getInetAddress());

                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                String word;
                while ((word = in.readLine()) != null) {
                    word = word.trim();
                    if (word.equalsIgnoreCase("exit")) {
                        out.println("Goodbye!");
                        break;
                    }

                    String translation = annuaire.search(word);
                    if (translation != null) out.println("Translation: " + translation);
                    else out.println("Word not found.");
                }

                socket.close();
                System.out.println("Client disconnected.\n");
            }

        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}
