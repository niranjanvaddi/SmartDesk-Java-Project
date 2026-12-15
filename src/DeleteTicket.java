import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteTicket {

    public static void run(Scanner sc) {


        try {
            System.out.print("Enter Ticket ID to Delete: ");
            int ticketId = Integer.parseInt(sc.nextLine());

            String query =
                "DELETE FROM tickets WHERE ticket_id = ?";

            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, ticketId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Ticket Deleted Successfully!");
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
