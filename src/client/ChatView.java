package src.client;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ChatView extends JFrame {

    private ChatClient chatClient;
    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;
    private JButton usersButton;
    private JTextArea onlineUsersArea;
    private JComboBox<String> typeMsgSend;

    public ChatView(ChatClient client) {
        this.chatClient = client;
        client.setChatView(this);

        setTitle("💬 Chat - " + client.getUsername());
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color primaryColor = new Color(37, 211, 102);
        Color backgroundColor = new Color(18, 18, 18);
        Color chatBgColor = new Color(30, 30, 30);
        Color textColor = Color.WHITE;

        getContentPane().setBackground(backgroundColor);
        setLayout(new BorderLayout(10, 10));

        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBackground(backgroundColor);
        leftPanel.setBorder(new EmptyBorder(10, 10, 10, 5));
        leftPanel.setPreferredSize(new Dimension(200, 0));

        JLabel usersLabel = new JLabel("👥 Online Users");
        usersLabel.setForeground(primaryColor);
        usersLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        usersLabel.setBorder(new EmptyBorder(0, 0, 10, 0));

        onlineUsersArea = new JTextArea();
        onlineUsersArea.setEditable(false);
        onlineUsersArea.setBackground(chatBgColor);
        onlineUsersArea.setForeground(textColor);
        onlineUsersArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        onlineUsersArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane usersScrollPane = new JScrollPane(onlineUsersArea);
        usersScrollPane.setBorder(BorderFactory.createLineBorder(primaryColor, 1));

        usersButton = new JButton("Refresh");
        usersButton.setBackground(primaryColor);
        usersButton.setForeground(Color.BLACK);
        usersButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        usersButton.setFocusPainted(false);
        usersButton.setBorder(new EmptyBorder(8, 15, 8, 15));
        usersButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        usersButton.addActionListener(e -> updateUserList());

        leftPanel.add(usersLabel, BorderLayout.NORTH);
        leftPanel.add(usersScrollPane, BorderLayout.CENTER);
        leftPanel.add(usersButton, BorderLayout.SOUTH);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(backgroundColor);
        centerPanel.setBorder(new EmptyBorder(10, 5, 10, 5));

        JLabel chatLabel = new JLabel("Messages");
        chatLabel.setForeground(primaryColor);
        chatLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        chatLabel.setBorder(new EmptyBorder(0, 0, 10, 0));

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(chatBgColor);
        chatArea.setForeground(textColor);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane chatScrollPane = new JScrollPane(chatArea);
        chatScrollPane.setBorder(BorderFactory.createLineBorder(primaryColor, 1));

        centerPanel.add(chatLabel, BorderLayout.NORTH);
        centerPanel.add(chatScrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 0));
        bottomPanel.setBackground(backgroundColor);
        bottomPanel.setBorder(new EmptyBorder(5, 10, 10, 10));

        messageField = new JTextField();
        messageField.setBackground(chatBgColor);
        messageField.setForeground(textColor);
        messageField.setCaretColor(textColor);
        messageField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(primaryColor, 1),
                new EmptyBorder(10, 15, 10, 15)
        ));
        messageField.addActionListener(e -> sendMessage());

        sendButton = new JButton("Send");
        sendButton.setBackground(primaryColor);
        sendButton.setForeground(Color.BLACK);
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setFocusPainted(false);
        sendButton.setBorder(new EmptyBorder(10, 25, 10, 25));
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sendButton.addActionListener(e -> sendMessage());

        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(leftPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        updateUserList();

        setVisible(true);
        messageField.requestFocus();
    }

    public void appendMessage(String message) {
        chatArea.append(message + "\n");
        
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    public void updateUserListDisplay() {
        java.util.ArrayList<String> users = chatClient.getUserOnline();
        onlineUsersArea.setText("");
        for (String user : users) {
            onlineUsersArea.append("• " + user + "\n");
        }
    }

    private void sendMessage() {
        String message = messageField.getText().trim();
        if (!message.isEmpty()) {
            chatClient.broadcastMessage(message);
            messageField.setText("");
            messageField.requestFocus();
        }
    }

    private void updateUserList() {
        updateUserListDisplay();
    }
}
