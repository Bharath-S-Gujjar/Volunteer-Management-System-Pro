import java.util.Map;

import javax.swing.JOptionPane;

/**
 * Generates and displays volunteer summary reports using JOptionPane.
 */
public class ReportGenerator {

    private ReportGenerator() {
        // Utility class - prevent instantiation
    }

    /**
     * Shows a report dialog with total volunteers and counts grouped by interest.
     */
    public static void showReport(VolunteerManager manager) {
        StringBuilder report = new StringBuilder();
        report.append("Total Volunteers: ").append(manager.getTotalVolunteerCount()).append("\n");

        Map<String, Integer> interestCounts = manager.getVolunteersByInterest();
        if (interestCounts.isEmpty()) {
            report.append("\nNo volunteers registered yet.");
        } else {
            for (Map.Entry<String, Integer> entry : interestCounts.entrySet()) {
                report.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
        }

        JOptionPane.showMessageDialog(
                null,
                report.toString(),
                "Volunteer Report",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
