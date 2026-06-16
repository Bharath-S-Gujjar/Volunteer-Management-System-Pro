import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point for the Volunteer Management System Pro application.
 */
public class Main {

    public static void main(String[] args) {
        // Use the system look and feel for a cleaner native appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fall back to default look and feel if system L&F is unavailable
        }

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
