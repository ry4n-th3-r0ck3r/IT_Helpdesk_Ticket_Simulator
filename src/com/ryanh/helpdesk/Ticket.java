package com.ryanh.helpdesk;

import java.time.LocalDateTime;

public class Ticket {
    private int ticketId;
    private String title;
    private String description;
    private String requester;
    private Priority priority;
    private Status status;
    private LocalDateTime dateCreated;

    public Ticket(int ticketId, String title, String description, String requester) {
        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.requester = requester;
        this.priority = Priority.MEDIUM;
        this.status = Status.OPEN;
        this.dateCreated = LocalDateTime.now();
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getRequester() {
        return requester;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    //The ticket template
    @Override
    public String toString() {
        return """
                ------------------------------
                Ticket #%d
                Title: %s
                Requester: %s
                Priority: %s
                Status: %s
                Created: %s
                Description: %s
                ------------------------------
                """.formatted(ticketId, title, requester, priority, status, dateCreated, description);
    }
}
