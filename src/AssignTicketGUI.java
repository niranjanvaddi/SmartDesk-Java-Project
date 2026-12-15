import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AssignTicketGUI {

    public static void showForm() {

        JTextField ticketId = new JTextField();
        JTextField userId = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        panel.add(new JLabel("Ticket ID:"));
        panel.add(ticketId);

        panel.add(new JLabel("Assign To User ID:"));
        panel.add(userId);

        int result = JOptionPane.showConfirmDialog(
            null, panel, "Assign Ticket",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        try {
            int tid = Integer.parseInt(ticketId.getText().trim());
            int uid = Integer.parseInt(userId.getText().trim());

            String sql = "UPDATE tickets SET assigned_to = ? WHERE ticket_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, uid);
                pst.setInt(2, tid);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(
                        null, "Ticket Assigned Successfully!"
                    );
                } else {
                    JOptionPane.showMessageDialog(
                        null, "Ticket ID not found."
                    );
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Enter valid IDs.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
        }
    }
}