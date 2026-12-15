import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewUsers {

    public static void main(String[] args) {

        String query =
            "SELECT user_id, name, email, role FROM users";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return;
            }

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n========== ALL USERS ==========");

            while (rs.next()) {

                System.out.println("User ID: "
                    + rs.getInt("user_id"));

                System.out.println("Name: "
                    + rs.getString("name"));

                System.out.println("Email: "
                    + rs.getString("email"));

                System.out.println("Role: "
                    + rs.getString("role"));

                System.out.println("------------------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
