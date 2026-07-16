import com.ryanh.helpdesk.*;

import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    TicketManager ticketManager = new TicketManager();
    int ticketId;

    Ticket ticket;

    Status statusChoice;

    Priority priorityChoice;

    boolean running = true;

    while (running == true) {

        printMenu();

        int choice;

        if (scanner.hasNextInt()) {
            choice = scanner.nextInt();
        } else {
            System.out.println("Please enter a valid number.");
            scanner.next(); // discard the invalid input
            continue;
        }

        switch (choice) {
            case 1:
                scanner.nextLine(); // clears leftover newline after nextInt()

                System.out.print("Enter ticket title: ");
                String title = scanner.nextLine();

                System.out.print("Enter ticket description: ");
                String description = scanner.nextLine();

                System.out.print("Enter requester name: ");
                String requester = scanner.nextLine();

                priorityChoice = promptForPriority(scanner);

                statusChoice = promptForStatus(scanner);

                Ticket newTicket = ticketManager.createTicket(title, description, requester, priorityChoice, statusChoice);

                System.out.println();
                System.out.println("Ticket created successfully!");
                System.out.println("Ticket ID: " + newTicket.getTicketId());
                break;

            case 2:
                if (ticketManager.getTickets().isEmpty()) {
                    System.out.println("No tickets found.");
                }
                else {
                    for (Ticket currentTicket : ticketManager.getTickets()) {
                        System.out.println(currentTicket);
                    }
                }
                break;

            case 3:
                System.out.print("Enter Ticket ID: ");
                    ticketId = scanner.nextInt();

                    ticket = ticketManager.getTicketById(ticketId);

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
                System.out.print("Enter Ticket ID: ");
                ticketId = scanner.nextInt();

                ticket = ticketManager.getTicketById(ticketId);

                if (ticket == null) {
                    System.out.println("Ticket not found.");
                    break;
                }

                System.out.println(ticket);

                scanner.nextLine(); // clear newline

                System.out.print("Delete this ticket? (Y/N): ");
                String answer = scanner.nextLine();

                if (answer.equalsIgnoreCase("Y")) {

                    if (ticketManager.deleteTicket(ticketId)) {
                        System.out.println("Ticket deleted successfully.");
                    }

                } else {

                    System.out.println("Deletion cancelled.");

                }

                break;

            case 7:
                //NOTE this case deletes ALL tickets and gives a firm warning.
                scanner.nextLine();

                System.out.println("=========================================");
                System.out.println("WARNING");
                System.out.println("=========================================");
                System.out.println("This will permanently delete ALL tickets.");
                System.out.println("This action cannot be undone unless");
                System.out.println("you have previously saved your tickets.");
                System.out.println();
                System.out.print("Type DELETE to continue: ");

                String confirmation = scanner.nextLine();

                if (ticketManager.getTickets().isEmpty()) {
                    System.out.println("No tickets to delete.");
                    break;
                }else {

                    if (confirmation.equalsIgnoreCase("DELETE")) {

                        ticketManager.deleteAllTickets();

                        System.out.println("All tickets deleted.");

                    } else {

                        System.out.println("Deletion cancelled.");

                    }
                }

                break;

            case 8:

                System.out.print("Enter Ticket ID: ");
                ticketId = scanner.nextInt();
                scanner.nextLine();

                ticket = ticketManager.getTicketById(ticketId);

                if (ticket == null) {
                    System.out.println("Ticket not found.");
                    break;
                }

                System.out.println(ticket);

                System.out.println();
                System.out.println("What would you like to edit?");
                System.out.println("1. Title");
                System.out.println("2. Description");
                System.out.println("3. Requester");
                System.out.println("4. Priority");
                System.out.println("5. Status");
                System.out.println("6. Cancel");
                System.out.print("Choice: ");

                int editChoice = scanner.nextInt();
                scanner.nextLine();

                switch (editChoice) {

                    case 1:
                        System.out.print("New Title: ");
                        ticket.setTitle(scanner.nextLine());
                        break;

                    case 2:
                        System.out.print("New Description: ");
                        ticket.setDescription(scanner.nextLine());
                        break;

                    case 3:
                        System.out.print("New Requester: ");
                        ticket.setRequester(scanner.nextLine());
                        break;

                    case 4:
                        System.out.print("New Priority: ");
                        ticket.setPriority(promptForPriority(scanner));
                        break;
                    case 5:
                        ticket.setStatus(promptForStatus(scanner));
                        break;
                    case 6:
                        System.out.println("Edit cancelled.");
                        break;

                    default:
                        System.out.println("Invalid selection.");
                        break;
                }

                System.out.println();
                System.out.println("Updated Ticket:");
                System.out.println(ticket);

                break;

            case 9:

                ticketManager.displayStatistics();

                break;

            case 10:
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
    System.out.println("6. Delete Ticket");
    System.out.println("7. Delete ALL Tickets");
    System.out.println("8. Edit Ticket");
    System.out.println("9. Display Statistics");
    System.out.println("10 Exit");
    System.out.println();
    System.out.println("=========================================");
    System.out.print("Enter your choice: ");

}

 private static Priority promptForPriority(Scanner scanner) {

     int priorityChoice;

     do {

         System.out.println();
         System.out.println("Select Priority");
         System.out.println("1. LOW");
         System.out.println("2. MEDIUM");
         System.out.println("3. HIGH");
         System.out.print("Choice: ");

         while (!scanner.hasNextInt()) {
             System.out.println("Invalid input. Please enter a number.");
             scanner.next();
             System.out.print("Choice: ");
         }

         priorityChoice = scanner.nextInt();

         if (priorityChoice < 1 || priorityChoice > 3) {
             System.out.println("Invalid priority. Please try again.");
         }

     } while (priorityChoice < 1 || priorityChoice > 3);

     switch (priorityChoice) {
         case 1:
             return Priority.LOW;
         case 2:
             return Priority.MEDIUM;
         case 3:
             return Priority.HIGH;
         default:
             throw new IllegalStateException("Unexpected priority choice.");
     }
 }

 private static Status promptForStatus(Scanner scanner) {

    int statusChoice;

    do {

        System.out.println();
        System.out.println("Select Status");
        System.out.println("1. OPEN");
        System.out.println("2. IN_PROGRESS");
        System.out.println("3. RESOLVED");
        System.out.println("4. CLOSED");
        System.out.print("Choice: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
            System.out.print("Choice: ");
        }

        statusChoice = scanner.nextInt();

        if (statusChoice < 1 || statusChoice > 4) {
            System.out.println("Invalid status. Please try again.");
        }

    } while (statusChoice < 1 || statusChoice > 4);

    switch (statusChoice) {
        case 1:
            return Status.OPEN;
        case 2:
            return Status.IN_PROGRESS;
        case 3:
            return Status.RESOLVED;
        case 4:
            return Status.CLOSED;
        default:
            throw new IllegalStateException("Unexpected status choice.");
    }
}