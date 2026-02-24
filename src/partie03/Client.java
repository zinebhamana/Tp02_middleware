package partie03;

import java.util.Scanner;

public class Client {

    private static final String HOST = "localhost";
    private static final int PORT = 22011;

    public static void main(String[] args) {

        Middleware middleware = new Middleware();

        if (!middleware.connect(HOST, PORT)) {
            System.err.println("Connection failed. Exiting...");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Connected! Type words to translate. Type 'exit' to disconnect.");

        while (true) {
            System.out.print(">> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;

            middleware.send(input);

            String response = middleware.receive();
            if (response != null) System.out.println("Server reply: " + response);
            else {
                System.out.println("Server closed connection.");
                break;
            }

            if (input.equalsIgnoreCase("exit")) break;
        }

        middleware.disconnect();
        scanner.close();
    }
}
