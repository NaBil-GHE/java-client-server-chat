package src.server;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler extends Thread {

    private Socket clientSocket;
    private BufferedReader in;
    private PrintWriter out;
    private String username;

    private final ArrayList<ClientHandler> client;

    public ClientHandler(Socket socket, ArrayList<ClientHandler> clients, String username) {
        this.clientSocket = socket;
        this.client = clients;
        this.username = username;
        try {
            in = new BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {

            System.out.println(username + " joined the chat!");

            broadcastUserList();

            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("msg:  " + username + ": " + message);

                if (message.equals("/users")) {
                    sendUserList();
                } else if (message.contains("(to:")) {
                    int toIndex = message.indexOf("(to:");
                    String actualMessage = message.substring(0, toIndex).trim();
                    String recipientPart = message.substring(toIndex + 5, message.length() - 1).trim();

                    if (recipientPart.equals("all")) {
                        broadcastMessage(actualMessage);
                    } else {
                        String[] recipients = recipientPart.split(",");
                        for (String recipient : recipients) {
                            sendMessage(actualMessage, recipient.trim());
                        }
                    }
                } else if (message.contains("(to:") && message.contains(",")) 
                {
                    String msgSend = message.substring(0, message.indexOf("(to:")).trim();
                    String recipientPart = message.substring(message.indexOf("(to:") + 5, message.length() - 1).trim();
                    String[] recipients = recipientPart.split(",");
                    for (String recipient : recipients) {
                        sendMessage(msgSend, recipient.trim());
                    }
                } else {
                    broadcastMessage(message);
                }
            }
        } catch (Exception e) {
            System.out.println("err" + username);
            e.printStackTrace();
        } finally {
            closeConnection();
        }
    }

    private void broadcastMessage(String message) {
        synchronized (this.client) {
            for (ClientHandler clientHandler : client) {
                if (clientHandler != this) {
                    clientHandler.out.println(message);
                }
            }
        }
    }

    private void sendMessage(String message, String recipient) {
        synchronized (this.client) {
            for (ClientHandler clientHandler : client) {
                if (clientHandler.username.equals(recipient)) {
                    clientHandler.out.println(message);
                    break;
                }
            }
        }
    }

    private void sendUserList() {
        StringBuilder userList = new StringBuilder();
        synchronized (this.client) {
            for (ClientHandler clientHandler : this.client) {
                if (clientHandler.username != null) {
                    userList.append(clientHandler.username).append(",");
                }
            }
        }

        if (userList.length() > 0) {
            userList.setLength(userList.length() - 1);
        }
        out.println("USERS:" + userList.toString());
    }

    private void broadcastUserList() {
        synchronized (this.client) {
            for (ClientHandler clientHandler : this.client) {
                clientHandler.sendUserList();
            }
        }
    }

    public boolean checkUsrFound(String usrName) {
        synchronized (this.client) {
            for (ClientHandler clientHandler : this.client) {
                if (clientHandler.username.equals(usrName)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void closeConnection() {
        try {
            System.out.println(username + " left the chat!");
            synchronized (this.client) {
                client.remove(this);
            }
            broadcastUserList();
            if (in != null) {
                in.close();
            }
            if (out != null) {
                out.close();
            }
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
