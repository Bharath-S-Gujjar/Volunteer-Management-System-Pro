import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Form for adding new volunteers to the system.
 */
public class VolunteerForm extends JFrame {

    private final VolunteerManager manager;
    private final JFrame parentFrame;

    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField interestField;
    private JTextField availabilityField;

    public VolunteerForm(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        this.manager = VolunteerManager.getInstance();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Volunteer Management System Pro - Add Volunteer");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(480, 320);
        setLocationRelativeTo(parentFrame);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("Add New Volunteer", JLabel.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(16f));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Area of Interest:"));
        interestField = new JTextField();
        formPanel.add(interestField);

        formPanel.add(new JLabel("Availability:"));
        availabilityField = new JTextField();
        formPanel.add(availabilityField);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> handleSave());

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearFields());

        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    /**
     * Validates input, generates ID, saves volunteer, and shows confirmation.
     */
    private void handleSave() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String interest = interestField.getText().trim();
        String availability = availabilityField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()
                || interest.isEmpty() || availability.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields before saving.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String volunteerId = manager.generateNextVolunteerId();
        Volunteer volunteer = new Volunteer(volunteerId, name, email, phone, interest, availability);

        if (manager.addVolunteer(volunteer)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Volunteer saved successfully!\nVolunteer ID: " + volunteerId,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            clearFields();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to save volunteer. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        interestField.setText("");
        availabilityField.setText("");
        nameField.requestFocus();
    }
}
