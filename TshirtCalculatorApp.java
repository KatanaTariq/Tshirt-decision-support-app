package app;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * Main application class for the T-Shirt Production Optimizer
 * Handles application initialization and look-and-feel setup
 */
public class TshirtCalculatorApp {
    /**
     * Main method to start the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Set the look and feel to match the system
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | 
                IllegalAccessException | UnsupportedLookAndFeelException e) {
            System.err.println("Warning: Could not set system look and feel. Using default.");
        }

        // Start the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                GUI gui = new GUI();
                gui.setVisible(true);
            } catch (Exception e) {
                System.err.println("Error starting application: " + e.getMessage());
                e.printStackTrace();
                System.exit(1);
            }
        });
    }
}