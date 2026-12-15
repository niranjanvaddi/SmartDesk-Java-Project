import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UpdateTicketGUI {

    public static void showForm() {

        JTextField ticketId = new JTextField();
        JComboBox<String> status = new JComboBox<>(
            new String[]{"Open", "In Progress", "Closed"}
        );

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        panel.add(new JLabel("Ticket ID:"));
        panel.add(ticketId);

        panel.add(new JLabel("New Status:"));
        panel.add(status);

        int result = JOptionPane.showConfirmDialog(
            null, panel, "Update Ticket",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        try {
            int id = Integer.parseInt(ticketId.getText().trim());

            String sql = "UPDATE tickets SET status = ? WHERE ticket_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, status.getSelectedItem().toString());
                pst.setInt(2, id);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(
                        null, "Ticket Updated Successfully!"
                    );
                } else {
                    JOptionPane.showMessageDialog(
                        null, "Ticket ID not found."
                    );
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Enter a valid Ticket ID.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
        }
    }
}