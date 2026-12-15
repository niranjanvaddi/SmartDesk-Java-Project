import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class CreateTicket {

    public static void run(Scanner sc) {


        try {
            System.out.print("Enter Ticket Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Description: ");
            String description = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Priority: ");
            String priority = sc.nextLine();

            String query = "INSERT INTO tickets "
                + "(title, description, category, priority, status, created_by, assigned_to) "
                + "VALUES (?, ?, ?, ?, 'Open', 1, 2)";

            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, title);
            ps.setString(2, description);
            ps.setString(3, category);
            ps.setString(4, priority);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Ticket Created Successfully!");
            }

            ps.close();
            con.close();
           
         

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}