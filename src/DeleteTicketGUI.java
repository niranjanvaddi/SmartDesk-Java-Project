import javax.swing.*;
import java.sql.*;

public class DeleteTicketGUI {

    public static void showForm() {

        String input = JOptionPane.showInputDialog(
            null, "Enter Ticket ID to delete:",
            "Delete Ticket", JOptionPane.WARNING_MESSAGE
        );

        if (input == null) return;

        try {
            int id = Integer.parseInt(input.trim());

            int confirm = JOptionPane.showConfirmDialog(
                null,
                "Are you sure you want to delete Ticket ID " + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) return;

            String sql = "DELETE FROM tickets WHERE ticket_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, id);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(
                        null, "Ticket Deleted Successfully!"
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