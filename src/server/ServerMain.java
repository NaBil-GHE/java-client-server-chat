package src.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class ServerMain {

    private final int port = 8765;
    private ServerSocket serverSocket;
    private final ArrayList<ClientHandler> clients = new ArrayList<>();
    protected static ArrayList<String> userListM = new ArrayList<>();

    public void runServer(int port) throws Exception {
        serverSocket = new ServerSocket(port);
        System.out.println("Server is running on port: " + port);

        while (true) {
            Socket clientSocket = serverSocket.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String username = in.readLine();
            System.out.println("New client connected: " + username);
            userListM.add(username);
            ClientHandler clientHandler = new ClientHandler(clientSocket, clients, username);
            clients.add(clientHandler);
            new Thread(clientHandler).start();

        }

    }

    public static void main(String[] args) {

        ServerMain server = new ServerMain();
        try {
            server.runServer(server.port);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error occurred while running the server.");
        }
    }
}
