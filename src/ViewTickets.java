import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewTickets {

    public static void main(String[] args) {

        String query = "SELECT * FROM tickets";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                System.out.println("Ticket ID: "
                    + rs.getInt("ticket_id"));

                System.out.println("Title: "
                    + rs.getString("title"));

                System.out.println("Description: "
                    + rs.getString("description"));

                System.out.println("Category: "
                    + rs.getString("category"));

                System.out.println("Priority: "
                    + rs.getString("priority"));

                System.out.println("Status: "
                    + rs.getString("status"));

                System.out.println("-------------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}