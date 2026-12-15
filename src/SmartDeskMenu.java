import java.util.Scanner;

public class SmartDeskMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("       SMARTDESK SYSTEM");
            System.out.println("================================");

            System.out.println("1. View All Tickets");
            System.out.println("2. Create New Ticket");
            System.out.println("3. Update Ticket");
            System.out.println("4. Assign Ticket");
            System.out.println("5. Delete Ticket");
            System.out.println("6. View All Users");
            System.out.println("7. Exit");

            System.out.println("================================");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    ViewTickets.main(new String[]{});
                    break;

                case 2:
                    CreateTicket.run(sc);
                    break;

                case 3:
                    UpdateTicket.run(sc);
                    break;

                case 4:
                    AssignTicket.run(sc);
                    break;

                case 5:
                    DeleteTicket.run(sc);
                    break;

                case 6:
                    ViewUsers.main(new String[]{});
                    break;

                case 7:
                    System.out.println("Exiting SmartDesk...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}