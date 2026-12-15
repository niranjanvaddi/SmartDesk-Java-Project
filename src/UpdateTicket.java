import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateTicket {

    public static void run(Scanner sc) {

        

        try {
            System.out.print("Enter Ticket ID: ");
            int ticketId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter New Status (Open/In Progress/Closed): ");
            String status = sc.nextLine();

            String query = "UPDATE tickets SET status = ? WHERE ticket_id = ?";

            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, ticketId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Ticket Status Updated Successfully!");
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