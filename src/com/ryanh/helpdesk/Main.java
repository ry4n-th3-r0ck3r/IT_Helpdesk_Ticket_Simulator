import com.ryanh.helpdesk.FileManager;
import com.ryanh.helpdesk.Ticket;
import com.ryanh.helpdesk.TicketManager;

import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    TicketManager ticketManager = new TicketManager();

    boolean running = true;

    while (running == true) {

        printMenu();
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                scanner.nextLine(); // clears leftover newline after nextInt()

                System.out.print("Enter ticket title: ");
                String title = scanner.nextLine();

                System.out.print("Enter ticket description: ");
                String description = scanner.nextLine();

                System.out.print("Enter requester name: ");
                String requester = scanner.nextLine();

                Ticket newTicket = ticketManager.createTicket(title, description, requester);

                System.out.println();
                System.out.println("Ticket created successfully!");
                System.out.println("Ticket ID: " + newTicket.getTicketId());
                break;

            case 2:
                if (ticketManager.getTickets().isEmpty()) {
                    System.out.println("No tickets found.");
                }
                else {
                    for (Ticket ticket : ticketManager.getTickets()) {
                        System.out.println(ticket);
                    }
                }
                break;

            case 3:
                System.out.print("Enter Ticket ID: ");
                int ticketId = scanner.nextInt();

                Ticket ticket = ticketManager.getTicketById(ticketId);

                if (ticket == null) {
                    System.out.println("Ticket not found.");
                }
                else {
                    System.out.println(ticket);
                }
                break;

            case 4:
                FileManager.saveTickets(ticketManager.getTickets());
                break;

            case 5:
                ticketManager.setTickets(FileManager.loadTickets());

                System.out.println("Tickets loaded successfully.");
                break;

            case 6:
                running = false;
                break;

            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
}

public static void printMenu(){

    System.out.println("=========================================");
    System.out.println("      IT HELP DESK TICKET SIMULATOR");
    System.out.println("=========================================");
    System.out.println();
    System.out.println("1. Create Ticket");
    System.out.println("2. View All Tickets");
    System.out.println("3. Search Ticket");
    System.out.println("4. Save  Tickets");
    System.out.println("5. Load Tickets");
    System.out.println("6. Exit");
    System.out.println();
    System.out.println("=========================================");
    System.out.print("Enter your choice: ");

}