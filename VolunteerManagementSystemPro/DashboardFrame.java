import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Main dashboard providing access to all volunteer management features.
 */
public class DashboardFrame extends JFrame {

    private final VolunteerManager manager;

    public DashboardFrame() {
        manager = VolunteerManager.getInstance();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Volunteer Management System Pro - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 380);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel welcomeLabel = new JLabel("Welcome, Admin", JLabel.CENTER);
        welcomeLabel.setFont(welcomeLabel.getFont().deriveFont(18f));
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 12, 12));

        JButton addButton = new JButton("Add Volunteer");
        addButton.addActionListener(e -> new VolunteerForm(this).setVisible(true));

        JButton viewButton = new JButton("View Volunteers");
        viewButton.addActionListener(e -> showViewVolunteersDialog());

        JButton searchButton = new JButton("Search Volunteer");
        searchButton.addActionListener(e -> showSearchVolunteerDialog());

        JButton deleteButton = new JButton("Delete Volunteer");
        deleteButton.addActionListener(e -> showDeleteVolunteerDialog());

        JButton reportButton = new JButton("Generate Reports");
        reportButton.addActionListener(e -> ReportGenerator.showReport(manager));

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> handleLogout());

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(reportButton);
        buttonPanel.add(logoutButton);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    private void showViewVolunteersDialog() {
        List<Volunteer> volunteers = manager.getAllVolunteers();

        if (volunteers.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No volunteers found. Add volunteers to view them here.",
                    "View Volunteers",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        JScrollPane scrollPane = VolunteerTable.createScrollPane(volunteers);
        scrollPane.setPreferredSize(new java.awt.Dimension(700, 300));

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "All Volunteers",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    private void showSearchVolunteerDialog() {
        JPanel searchPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        searchPanel.add(new JLabel("Volunteer ID:"));
        JTextField idField = new JTextField();
        searchPanel.add(idField);

        searchPanel.add(new JLabel("Name:"));
        JTextField nameField = new JTextField();
        searchPanel.add(nameField);

        int option = JOptionPane.showConfirmDialog(
                this,
                searchPanel,
                "Search Volunteer",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        String idQuery = idField.getText().trim();
        String nameQuery = nameField.getText().trim();

        if (idQuery.isEmpty() && nameQuery.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a Volunteer ID or Name to search.",
                    "Search Volunteer",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<Volunteer> results = new ArrayList<>();

        if (!idQuery.isEmpty()) {
            results.addAll(manager.searchById(idQuery));
        }
        if (!nameQuery.isEmpty()) {
            for (Volunteer volunteer : manager.searchByName(nameQuery)) {
                boolean alreadyListed = false;
                for (Volunteer existing : results) {
                    if (existing.getVolunteerId().equals(volunteer.getVolunteerId())) {
                        alreadyListed = true;
                        break;
                    }
                }
                if (!alreadyListed) {
                    results.add(volunteer);
                }
            }
        }

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No matching volunteers found.",
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        JScrollPane scrollPane = VolunteerTable.createScrollPane(results);
        scrollPane.setPreferredSize(new java.awt.Dimension(700, 250));

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Search Results (" + results.size() + " found)",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    private void showDeleteVolunteerDialog() {
        List<Volunteer> volunteers = manager.getAllVolunteers();

        if (volunteers.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No volunteers available to delete.",
                    "Delete Volunteer",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        JTable table = VolunteerTable.createTable(volunteers);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new java.awt.Dimension(700, 250));

        int option = JOptionPane.showConfirmDialog(
                this,
                scrollPane,
                "Select a volunteer to delete",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        String selectedId = VolunteerTable.getSelectedVolunteerId(table);
        if (selectedId == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a volunteer from the table.",
                    "Delete Volunteer",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete volunteer " + selectedId + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (manager.deleteVolunteer(selectedId)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Volunteer deleted successfully.",
                        "Delete Volunteer",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete volunteer.",
                        "Delete Volunteer",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    /**
     * Closes the dashboard and returns to the login screen.
     */
    private void handleLogout() {
        dispose();
        new LoginFrame().setVisible(true);
    }
}
