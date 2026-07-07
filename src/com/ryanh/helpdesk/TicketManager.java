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
                               String requester) {

        Ticket ticket = new Ticket(
                nextTicketId,
                title,
                description,
                requester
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
}


