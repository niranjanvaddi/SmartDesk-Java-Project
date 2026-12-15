import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class UserTable {

    public static void showUsers() {

        JFrame frame = new JFrame("SmartDesk - All Users");

        String[] columns = {
            "User ID", "Name", "Email", "Role"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        String sql = "SELECT user_id, name, email, role FROM users";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("role")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
            return;
        }

        JTable table = new JTable(model);

        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.setSize(750, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}