package src.client;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ChatView extends JFrame {

    private ChatClient chatClient;
    private JPanel chatPanel;
    private JScrollPane chatScrollPane;
    private JTextField messageField;
    private JButton sendButton;
    private JButton usersButton;
    private JTextArea onlineUsersArea;
    private JComboBox<String> typeMsgSend;
    private JComboBox<String> userSelectionBox;
    private JPanel groupUsersPanel;
    private JScrollPane groupUsersScrollPane;

    public ChatView(ChatClient client) {
        this.chatClient = client;
        client.setChatView(this);

        setTitle("Chat - " + client.getUsername());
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

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(backgroundColor);
        headerPanel.setBorder(new EmptyBorder(0, 0, 10, 0));

        headerPanel.add(chatLabel, BorderLayout.WEST);

        chatPanel = new JPanel();
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));
        chatPanel.setBackground(chatBgColor);
        chatPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        chatScrollPane = new JScrollPane(chatPanel);
        chatScrollPane.setBorder(BorderFactory.createLineBorder(primaryColor, 1));
        chatScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        chatScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        centerPanel.add(headerPanel, BorderLayout.NORTH);
        centerPanel.add(chatScrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 5));
        bottomPanel.setBackground(backgroundColor);
        bottomPanel.setBorder(new EmptyBorder(5, 10, 10, 10));

        JPanel topBottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        topBottomPanel.setBackground(backgroundColor);

        JLabel typeLabel = new JLabel("Send to:");
        typeLabel.setForeground(textColor);
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));

        typeMsgSend = new JComboBox<>();
        typeMsgSend.addItem("Broadcast");
        typeMsgSend.addItem("Private");
        typeMsgSend.addItem("Group");
        typeMsgSend.setBackground(chatBgColor);
        typeMsgSend.setForeground(textColor);
        typeMsgSend.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        typeMsgSend.setBorder(BorderFactory.createLineBorder(primaryColor, 1));
        typeMsgSend.setPreferredSize(new Dimension(130, 30));

        userSelectionBox = new JComboBox<>();
        userSelectionBox.setBackground(chatBgColor);
        userSelectionBox.setForeground(textColor);
        userSelectionBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        userSelectionBox.setBorder(BorderFactory.createLineBorder(primaryColor, 1));
        userSelectionBox.setPreferredSize(new Dimension(150, 30));
        userSelectionBox.setVisible(false);

        groupUsersPanel = new JPanel();
        groupUsersPanel.setLayout(new BoxLayout(groupUsersPanel, BoxLayout.Y_AXIS));
        groupUsersPanel.setBackground(chatBgColor);
        groupUsersPanel.setBorder(new EmptyBorder(5, 10, 5, 10));

        groupUsersScrollPane = new JScrollPane(groupUsersPanel);
        groupUsersScrollPane.setBorder(BorderFactory.createLineBorder(primaryColor, 1));
        groupUsersScrollPane.setPreferredSize(new Dimension(220, 100));
        groupUsersScrollPane.setVisible(false);

        typeMsgSend.addActionListener(e -> {
            String selected = (String) typeMsgSend.getSelectedItem();
            if (selected.equals("Private")) {

                userSelectionBox.removeAllItems();
                for (String user : chatClient.getUserOnline()) {
                    if (!user.equals(chatClient.getUsername())) {
                        userSelectionBox.addItem(user);
                    }
                }
                userSelectionBox.setVisible(true);
                groupUsersScrollPane.setVisible(false);
            } else if (selected.equals("Group")) {

                groupUsersPanel.removeAll();
                for (String user : chatClient.getUserOnline()) {
                    if (!user.equals(chatClient.getUsername())) {
                        JCheckBox userCheckBox = new JCheckBox(user);
                        userCheckBox.setBackground(chatBgColor);
                        userCheckBox.setForeground(textColor);
                        userCheckBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                        userCheckBox.setFocusPainted(false);
                        groupUsersPanel.add(userCheckBox);
                    }
                }
                groupUsersScrollPane.setVisible(true);
                userSelectionBox.setVisible(false);
            } else {

                userSelectionBox.setVisible(false);
                groupUsersScrollPane.setVisible(false);
            }
            topBottomPanel.revalidate();
            topBottomPanel.repaint();
        });

        topBottomPanel.add(typeLabel);
        topBottomPanel.add(typeMsgSend);
        topBottomPanel.add(userSelectionBox);
        topBottomPanel.add(groupUsersScrollPane);

        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        inputPanel.setBackground(backgroundColor);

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

        sendButton = new JButton("Send ");
        sendButton.setBackground(primaryColor);
        sendButton.setForeground(Color.BLACK);
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setFocusPainted(false);
        sendButton.setBorder(new EmptyBorder(10, 25, 10, 25));
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sendButton.addActionListener(e -> sendMessage());

        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        bottomPanel.add(topBottomPanel, BorderLayout.NORTH);
        bottomPanel.add(inputPanel, BorderLayout.CENTER);

        add(leftPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        updateUserList();

        setVisible(true);
        messageField.requestFocus();
    }

    public void appendMessage(String message) {
        Color primaryColor = new Color(37, 211, 102);
        Color chatBgColor = new Color(30, 30, 30);
        Color myMessageColor = new Color(37, 211, 102);
        Color otherMessageColor = new Color(50, 50, 50);
        Color textColor = Color.WHITE;
        Color myTextColor = Color.BLACK;

        boolean isMyMessage = message.startsWith("Me") || message.startsWith(chatClient.getUsername() + ":");

        JPanel messagePanel = new JPanel(new BorderLayout());
        messagePanel.setBackground(chatBgColor);
        messagePanel.setBorder(new EmptyBorder(3, 10, 3, 10));
        messagePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        String messageType = null;
        String displayMessage = message;
        if (isMyMessage) {
            if (message.contains("(broadcast)")) {
                messageType = "Broadcast";
                displayMessage = displayMessage.replaceFirst("^Me \\(broadcast\\):\\s*", "");
            } else if (message.matches("^Me:\\s*.+\\(to:\\s*.+\\)$")) {
                int toIndex = message.indexOf("(to:");
                String actualMessage = message.substring(3, toIndex).trim(); 
                String recipient = message.substring(message.indexOf("(to:") + 4, message.lastIndexOf(")")).trim();
                messageType = "Private → " + recipient;
                displayMessage = actualMessage;
            } else if (message.contains("(to ") && !message.contains("(to:")) {
                String recipients = message.substring(message.indexOf("(to ") + 4, message.indexOf(")"));
                messageType = "Group → " + recipients;
                displayMessage = displayMessage.replaceFirst("^Me\\s*\\(to\\s+[^)]+\\):\\s*", "");
            } else if (message.startsWith("Me:")) {
                messageType = "Broadcast";
                displayMessage = displayMessage.replaceFirst("^Me:\\s*", "");
            } else {
                displayMessage = displayMessage.replaceFirst("^" + chatClient.getUsername() + ":\\s*", "");
            }
        }

        JPanel bubble = new JPanel(new BorderLayout());
        bubble.setBackground(isMyMessage ? myMessageColor : otherMessageColor);
        bubble.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(isMyMessage ? primaryColor : new Color(70, 70, 70), isMyMessage ? 2 : 1),
                new EmptyBorder(10, 15, 10, 15)
        ));

        if (messageType != null) {
            JLabel typeLabel = new JLabel(messageType);
            typeLabel.setForeground(new Color(0, 0, 0, 180));
            typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            typeLabel.setBorder(new EmptyBorder(0, 0, 5, 0));
            bubble.add(typeLabel, BorderLayout.NORTH);
        }

        JTextArea msgText = new JTextArea(displayMessage);
        msgText.setEditable(false);
        msgText.setBackground(isMyMessage ? myMessageColor : otherMessageColor);
        msgText.setForeground(isMyMessage ? myTextColor : textColor);
        msgText.setFont(new Font("Segoe UI", isMyMessage ? Font.BOLD : Font.PLAIN, 14));
        msgText.setLineWrap(true);
        msgText.setWrapStyleWord(true);
        msgText.setBorder(null);

        bubble.add(msgText, BorderLayout.CENTER);

        int maxWidth = isMyMessage ? 400 : 500;
        bubble.setMaximumSize(new Dimension(maxWidth, Integer.MAX_VALUE));

        JPanel alignPanel = new JPanel(new FlowLayout(isMyMessage ? FlowLayout.RIGHT : FlowLayout.LEFT, 0, 0));
        alignPanel.setBackground(chatBgColor);
        alignPanel.add(bubble);

        messagePanel.add(alignPanel, BorderLayout.CENTER);

        chatPanel.add(messagePanel);
        chatPanel.revalidate();

        SwingUtilities.invokeLater(() -> {
            JScrollBar vertical = chatScrollPane.getVerticalScrollBar();
            vertical.setValue(vertical.getMaximum());
        });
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
            String messageType = (String) typeMsgSend.getSelectedItem();

            if (messageType.equals("Broadcast")) {

                chatClient.broadcastMessage(message);
            } else if (messageType.equals("Private")) {

                String selectedUser = (String) userSelectionBox.getSelectedItem();
                if (selectedUser != null && !selectedUser.isEmpty()) {
                    chatClient.sendMessage(message, selectedUser);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No Users Selected!",
                            "No User Selected",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } else if (messageType.equals("Group")) {
                java.util.List<String> selectedUsers = new java.util.ArrayList<>();
                for (Component comp : groupUsersPanel.getComponents()) {
                    if (comp instanceof JCheckBox) {
                        JCheckBox checkBox = (JCheckBox) comp;
                        if (checkBox.isSelected()) {
                            selectedUsers.add(checkBox.getText());
                        }
                    }
                }

                if (!selectedUsers.isEmpty()) {
                    String[] usersArray = selectedUsers.toArray(new String[selectedUsers.size()]);
                    chatClient.sendMessageUserSelection(message, usersArray);

                    String recipients = String.join(", ", selectedUsers);
                    appendMessage("Me (to " + recipients + "): " + message);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Please select at least one user!",
                            "No Users Selected",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }

            messageField.setText("");
            messageField.requestFocus();
        }
    }

    private void updateUserList() {
        updateUserListDisplay();
    }
}
