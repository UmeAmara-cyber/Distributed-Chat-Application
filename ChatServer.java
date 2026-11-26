
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChatServer {

    private static final int PORT = 5000;

    private static final CopyOnWriteArrayList<ClientHandler> clients =
            new CopyOnWriteArrayList<>();

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   DISTRIBUTED CHAT SERVER");
        System.out.println("================================");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server started on port: " + PORT);
            System.out.println("Waiting for clients...\n");

            while (true) {

                Socket clientSocket = serverSocket.accept();

                ClientHandler client = new ClientHandler(
                        clientSocket, clients
                );

                clients.add(client);

                Thread clientThread = new Thread(client);
                clientThread.start();
            }

        } catch (IOException e) {

            System.out.println("Server Error: " + e.getMessage());

        } finally {

            System.out.println("Server stopped.");
        }
    }
}
