import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AssignTicket {

    public static void run(Scanner sc) {


        try {
            System.out.print("Enter Ticket ID: ");
            int ticketId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter User ID to Assign: ");
            int userId = Integer.parseInt(sc.nextLine());

            String query =
                "UPDATE tickets SET assigned_to = ? WHERE ticket_id = ?";

            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, ticketId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Ticket Assigned Successfully!");
            } else {
                System.out.println("Ticket ID Not Found!");
            }

            ps.close();
            con.close();
        

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}