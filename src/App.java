package src;



public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            src.client.LoginView loginView = new src.client.LoginView();
            loginView.setVisible(true);
        });
    }
    
}
