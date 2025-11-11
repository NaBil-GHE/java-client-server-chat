package src.client;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;

public class LoginView extends JFrame {

    private JTextField usernameField;
    private JButton loginButton;
    private JLabel welcomeLabel;
    private JLabel randomUserLabel;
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
        setTitle("Login");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        welcomeLabel = new JLabel("Hi, Friend! Please enter your name to join the chat.");
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(welcomeLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        usernameField = new JTextField(15);
        panel.add(usernameField, gbc);

        
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 5, 10, 5);

        gbc.gridx = 0;
        randomUserButton = new JButton("Generate Random Username");
        panel.add(randomUserButton, gbc);
        randomUserButton.addActionListener(e -> {
            String randomUsername = getRandomUser();
            usernameField.setText(randomUsername);
        });

        gbc.gridx = 1;
        loginButton = new JButton("Login for Chat");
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
