import javax.swing.*;
import java.awt.*;

public class SmartDeskDashboard {

    public static void main(String[] args) {

        JFrame frame = new JFrame("SmartDesk - Helpdesk System");

        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel header = new JPanel();
        header.setBackground(new Color(23, 43, 77));

        JLabel title = new JLabel("SmartDesk - Helpdesk Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        header.add(title);

        JPanel buttons = new JPanel(new GridLayout(3, 2, 15, 15));
        buttons.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        String[] options = {
            "View Tickets",
            "Create Ticket",
            "Update Ticket",
            "Assign Ticket",
            "Delete Ticket",
            "View Users"
        };

        for (String option : options) {

            JButton button = new JButton(option);
             button.setFont(new Font("Arial", Font.BOLD, 16));

       button.addActionListener(e -> {

       if (option.equals("View Tickets")) {
        TicketTable.showTickets();
       }

       if (option.equals("Create Ticket")) {
        CreateTicketGUI.showForm();
       }

       if (option.equals("Update Ticket")) {
        UpdateTicketGUI.showForm();
       }

      if (option.equals("Assign Ticket")) {
        AssignTicketGUI.showForm();
       }
      
       if (option.equals("Delete Ticket")) {
         DeleteTicketGUI.showForm();
       }
       if (option.equals("View Users")) {
         UserTable.showUsers();
       }
       

     });
    

    buttons.add(button);
}

        frame.setLayout(new BorderLayout());
        frame.add(header, BorderLayout.NORTH);
        frame.add(buttons, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}