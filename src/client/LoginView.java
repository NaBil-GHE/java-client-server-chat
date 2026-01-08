package src.client;

import java.awt.*;
import javax.swing.*;

public class LoginView extends JFrame {

    private JTextField usernameField;
    private JButton loginButton;
    private JLabel welcomeLabel;
    private JButton randomUserButton;

    public String getRandomUser() {
        String valuerPosible = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            int index = (int) (Math.random() * valuerPosible.length());
            sb.append(valuerPosible.charAt(index));
        }
        return sb.toString();
    }

    public LoginView() {
        setTitle("Chat Login");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        
        Color primaryColor = new Color(37, 211, 102);
        Color backgroundColor = new Color(18, 18, 18);
        Color chatBgColor = new Color(30, 30, 30);
        Color textColor = Color.WHITE;

        
        getContentPane().setBackground(backgroundColor);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(backgroundColor);
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        welcomeLabel = new JLabel("Hi, Friend! Please enter your name to join the chat.");
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setForeground(textColor);
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(welcomeLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(textColor);
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(userLabel, gbc);

        gbc.gridx = 1;
        usernameField = new JTextField(15);
        usernameField.setBackground(chatBgColor);
        usernameField.setForeground(textColor);
        usernameField.setCaretColor(textColor);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(primaryColor, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        panel.add(usernameField, gbc);

        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 5, 10, 5);

        gbc.gridx = 0;
        randomUserButton = new JButton("Random");
        randomUserButton.setBackground(chatBgColor);
        randomUserButton.setForeground(textColor);
        randomUserButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        randomUserButton.setFocusPainted(false);
        randomUserButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(primaryColor, 1),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        randomUserButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(randomUserButton, gbc);
        randomUserButton.addActionListener(e -> {
            String randomUsername = getRandomUser();
            usernameField.setText(randomUsername);
        });

        gbc.gridx = 1;
        loginButton = new JButton("Login ");
        loginButton.setBackground(primaryColor);
        loginButton.setForeground(Color.BLACK);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(loginButton, gbc);

        add(panel, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        setVisible(true);

        loginButton.addActionListener(e -> login());
        usernameField.addActionListener(e -> login());

    }

    private void login() {
        String username = usernameField.getText().trim();
        if (!username.isEmpty()) {
            try {
                ChatClient client = new ChatClient("localhost", 8765, username);
                ChatView chatView = new ChatView(client);



                chatView.setVisible(true);
                client.receiveMessages();
                this.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Cannot connect to server!\n" + ex.getMessage(),
                        "Connection Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Username cannot be empty.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
