import java.util.List;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Utility class for creating and managing JTable displays of volunteer data.
 */
public class VolunteerTable {

    private static final String[] COLUMN_NAMES = {
            "Volunteer ID", "Name", "Email", "Phone", "Interest", "Availability"
    };

    private VolunteerTable() {
        // Utility class - prevent instantiation
    }

    /**
     * Creates a non-editable JTable populated with the given volunteer list.
     */
    public static JTable createTable(List<Volunteer> volunteers) {
        DefaultTableModel model = new DefaultTableModel(COLUMN_NAMES, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Volunteer volunteer : volunteers) {
            model.addRow(new Object[]{
                    volunteer.getVolunteerId(),
                    volunteer.getName(),
                    volunteer.getEmail(),
                    volunteer.getPhone(),
                    volunteer.getInterest(),
                    volunteer.getAvailability()
            });
        }

        JTable table = new JTable(model);
        table.setAutoCreateRowSorter(true);
        table.setRowHeight(25);
        return table;
    }

    /**
     * Wraps the table in a scroll pane for display in frames and dialogs.
     */
    public static JScrollPane createScrollPane(List<Volunteer> volunteers) {
        return new JScrollPane(createTable(volunteers));
    }

    /**
     * Returns the volunteer ID of the currently selected row, or null if none selected.
     */
    public static String getSelectedVolunteerId(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);
        return (String) table.getModel().getValueAt(modelRow, 0);
    }
}
