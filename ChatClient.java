
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {

        try (
            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);

            BufferedReader serverInput = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter serverOutput = new PrintWriter(
                socket.getOutputStream(), true
            );

            BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in)
            )
        ) {

            System.out.println("================================");
            System.out.println("   DISTRIBUTED CHAT CLIENT");
            System.out.println("================================");

            System.out.println("Connected to chat server!");

            Thread receiveThread = new Thread(() -> {

                try {

                    String message;

                    while ((message = serverInput.readLine()) != null) {

                        System.out.println(message);
                    }

                } catch (IOException e) {

                    System.out.println("Connection closed.");
                }
            });

            receiveThread.start();

            String message;

            while ((message = keyboard.readLine()) != null) {

                serverOutput.println(message);

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }
            }

        } catch (IOException e) {

            System.out.println("Unable to connect to server.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
