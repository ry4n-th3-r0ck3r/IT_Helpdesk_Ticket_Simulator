package com.ryanh.helpdesk;
import java.util.ArrayList;

public class TicketManager {

    private ArrayList<Ticket> tickets;
    private int nextTicketId;


    public TicketManager() {
        tickets = new ArrayList<>();
        nextTicketId = 1001;
    }

    //Creates a ticket
    public Ticket createTicket(String title,
                               String description,
                               String requester,
                               Priority priorityChoice,
                               Status statusChoice) {

        Ticket ticket = new Ticket(
                nextTicketId,
                title,
                description,
                requester,
                priorityChoice,
                statusChoice
        );

        tickets.add(ticket);

        nextTicketId++;

        return ticket;
    }
    //Get tickets
    public ArrayList<Ticket> getTickets() {
        return tickets;
    }

    //Set tickets method
    public void setTickets(ArrayList<Ticket> tickets) {
        this.tickets = tickets;
    }

    /* Memo:
    Replace this linear search with a binary search after implementing
    a ticket sorting method. Binary search requires the collection
    to remain sorted by ticket ID.*/

    public Ticket getTicketById(int ticketId){

        for (Ticket ticket : tickets) {

            if (ticket.getTicketId() == ticketId) {
                return ticket;
            }

        }

        return null;
    }

    //Delete single ticket
    public boolean deleteTicket(int ticketId){
        Ticket ticket = getTicketById(ticketId);

        if (ticket == null) {
            return false;
        }

        tickets.remove(ticket);

        return true;
    }

    //Delete ALL tickets
    public void deleteAllTickets(){
        tickets.clear();
    }

    //View Ticket Statistics
    public void displayStatistics(){
        //Variables for the ticket stats
        int totalTickets = tickets.size();

        int open = 0;
        int inProgress = 0;
        int resolved = 0;
        int closed = 0;

        int low = 0;
        int medium = 0;
        int high = 0;

        for (Ticket ticket : tickets) {

            // Count status
            switch (ticket.getStatus()) {

                case OPEN:
                    open++;
                    break;

                case IN_PROGRESS:
                    inProgress++;
                    break;

                case RESOLVED:
                    resolved++;
                    break;

                case CLOSED:
                    closed++;
                    break;
            }

            // Count priority
            switch (ticket.getPriority()) {

                case LOW:
                    low++;
                    break;

                case MEDIUM:
                    medium++;
                    break;

                case HIGH:
                    high++;
                    break;
            }

            //Display of the Statistics.
            System.out.println();
            System.out.println("=========================================");
            System.out.println("         TICKET STATISTICS");
            System.out.println("=========================================");
            System.out.println();

            System.out.println("Total Tickets : " + totalTickets);

            System.out.println();
            System.out.println("Status");
            System.out.println("------");
            System.out.println("Open        : " + open);
            System.out.println("In Progress : " + inProgress);
            System.out.println("Resolved    : " + resolved);
            System.out.println("Closed      : " + closed);

            System.out.println();
            System.out.println("Priority");
            System.out.println("--------");
            System.out.println("High        : " + high);
            System.out.println("Medium      : " + medium);
            System.out.println("Low         : " + low);

        }
    }

}


