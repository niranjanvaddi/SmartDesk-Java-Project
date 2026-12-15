import java.sql.Connection;
import java.sql.PreparedStatement;

public class App {

    public static void main(String[] args) {

        System.out.println("SMARTDESK APPLICATION");

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            String query =
                "UPDATE tickets SET status = ? WHERE ticket_id = ?";

            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setString(1, "IN_PROGRESS");
            ps.setInt(2, 1);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                    "Ticket ID 1 Updated Successfully!"
                );
                System.out.println("New Status: IN_PROGRESS");
            } else {
                System.out.println("Ticket ID 1 Not Found!");
            }

            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}