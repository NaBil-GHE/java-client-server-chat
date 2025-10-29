package src.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

public class ChatClient {

    private String username;
    private BufferedReader in;
    private PrintWriter out;
    private ChatView chatView;
    private Socket socket;
    private ArrayList<String> onlineUsers = new ArrayList<>();

    public ChatClient(String serverAddress, int serverPort, String username) {
        this.username = username;

        try {
            socket = new Socket(serverAddress, serverPort);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            out.println(username);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error connecting to the server.");
        }
    }

    public void setChatView(ChatView chatView) {
        this.chatView = chatView;
    }

    public ArrayList<String> getUserOnline() {
        return new ArrayList<>(onlineUsers);
    }

    public void sendMessage(String message, String toUser) {
        out.println(username + ": " + message + " (to: " + toUser + ")");
        out.flush();
        chatView.appendMessage("Me: " + message + " (to: " + toUser + ")");

    }

    public void broadcastMessage(String message) {
        out.println(username + ": " + message + " (to: all)");
        out.flush();
        chatView.appendMessage("Me (broadcast): " + message);
    }

    public String getUsername() {
        return username;
    }

    public void sendMessageUserSelection(String message, String toUser[]) {
        String msg = username + ": " + message + " (to: ";
        for (String user : toUser) {
            msg += user + ",";
        }
        out.println(msg.substring(0, msg.length() - 1) + ")");
        out.flush();
    }

    public void receiveMessages() {
        new Thread(() -> {
            String message;
            try {
                while ((message = in.readLine()) != null) {
                    
                    if (message.startsWith("USERS:")) {
                        String usersStr = message.substring(6);
                        onlineUsers.clear();
                        if (!usersStr.isEmpty()) {
                            String[] usersArray = usersStr.split(",");
                            for (String user : usersArray) {
                                onlineUsers.add(user.trim());
                            }
                        }
                        
                        if (chatView != null) {
                            javax.swing.SwingUtilities.invokeLater(() -> {
                                chatView.updateUserListDisplay();
                            });
                        }
                    } else {
                        
                        if (chatView != null) {
                            final String msg = message.replace(" (to: all)", "");
                            javax.swing.SwingUtilities.invokeLater(() -> chatView.appendMessage(msg));
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error receiving messages.");
            }
        }).start();
    }
}
