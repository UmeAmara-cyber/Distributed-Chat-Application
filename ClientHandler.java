
import java.io.*;
import java.net.Socket;
import java.util.concurrent.CopyOnWriteArrayList;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private final CopyOnWriteArrayList<ClientHandler> clients;

    private PrintWriter output;
    private String username;

    public ClientHandler(Socket socket,
                         CopyOnWriteArrayList<ClientHandler> clients) {

        this.socket = socket;
        this.clients = clients;
    }

    @Override
    public void run() {

        try (
            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            )
        ) {

            output = new PrintWriter(socket.getOutputStream(), true);

            while (true) {

                output.println("Enter your username:");
                username = input.readLine();

                if (username == null) {
                    return;
                }

                username = username.trim();

                if (username.isEmpty()) {
                    output.println("Username cannot be empty.");
                    continue;
                }

                boolean exists = clients.stream()
                    .anyMatch(client ->
                        client != this &&
                        username.equalsIgnoreCase(client.username)
                    );

                if (exists) {
                    output.println("Username already taken. Try another.");
                    continue;
                }

                break;
            }

            output.println("Welcome " + username + "!");
            broadcast(username + " joined the chat!");

            String message;

            while ((message = input.readLine()) != null) {

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }

                if (message.equalsIgnoreCase("/users")) {
                    showUsers();
                    continue;
                }

                if (!message.trim().isEmpty()) {
                    broadcast(username + ": " + message);
                }
            }

        } catch (IOException e) {

            System.out.println("Client disconnected.");

        } finally {

            clients.remove(this);

            if (username != null) {
                broadcast(username + " left the chat!");
                System.out.println(username + " disconnected.");
            }

            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Error closing socket.");
            }
        }
    }

    private void broadcast(String message) {

        for (ClientHandler client : clients) {

            if (client.output != null) {
                client.output.println(message);
            }
        }
    }

    private void showUsers() {

        output.println("===== ONLINE USERS =====");

        for (ClientHandler client : clients) {

            if (client.username != null) {
                output.println("- " + client.username);
            }
        }

        output.println("========================");
    }
}
