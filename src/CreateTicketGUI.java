import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class CreateTicketGUI {

    public static void showForm() {

        JTextField title = new JTextField(20);
        JTextArea description = new JTextArea(4, 20);
        JComboBox<String> category = new JComboBox<>(
            new String[]{"Technical", "Hardware", "Software", "Network", "Other"}
        );
        JComboBox<String> priority = new JComboBox<>(
            new String[]{"Low", "Medium", "High"}
        );
        JTextField createdBy = new JTextField("1", 10);

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));

        panel.add(new JLabel("Ticket Title:"));
        panel.add(title);

        panel.add(new JLabel("Description:"));
        panel.add(new JScrollPane(description));

        panel.add(new JLabel("Category:"));
        panel.add(category);

        panel.add(new JLabel("Priority:"));
        panel.add(priority);

        panel.add(new JLabel("Created By (User ID):"));
        panel.add(createdBy);

        int result = JOptionPane.showConfirmDialog(
            null, panel, "Create New Ticket",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        if (title.getText().trim().isEmpty()
                || description.getText().trim().isEmpty()
                || createdBy.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all fields.");
            return;
        }

        String sql = "INSERT INTO tickets "
            + "(title, description, category, priority, status, created_by) "
            + "VALUES (?, ?, ?, ?, 'Open', ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, title.getText().trim());
            pst.setString(2, description.getText().trim());
            pst.setString(3, category.getSelectedItem().toString());
            pst.setString(4, priority.getSelectedItem().toString());
            pst.setInt(5, Integer.parseInt(createdBy.getText().trim()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                null, "Ticket Created Successfully!"
            );

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Enter a valid User ID.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
        }
    }
}