import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class TicketTable {

    public static void showTickets() {

        JFrame frame = new JFrame("SmartDesk - All Tickets");

        String[] columns = {
            "Ticket ID", "Title", "Description",
            "Category", "Priority", "Status",
            "Created By", "Assigned To"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT ticket_id, title, description, category, " +
                         "priority, status, created_by, assigned_to FROM tickets";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("ticket_id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("category"),
                    rs.getString("priority"),
                    rs.getString("status"),
                    rs.getInt("created_by"),
                    rs.getInt("assigned_to")
                });
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
            return;
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setSize(1100, 450);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}