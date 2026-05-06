package library;

import javax.swing.*;

/**
 * Entry point for the Library Management System.
 */
public class Launcher {
    public static void main(String[] args) {
        // Set System Look and Feel for a native feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Start with the Login Screen
        SwingUtilities.invokeLater(() -> {
            new LoginGUI().setVisible(true);
        });
    }
}
