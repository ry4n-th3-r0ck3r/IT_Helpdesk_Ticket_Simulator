package com.ryanh.helpdesk;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_PATH = "data/tickets.csv";

    //Function that saves tickets
    public static void saveTickets(ArrayList<Ticket> tickets) {
        File file = new File(FILE_PATH);
        file.getParentFile().mkdirs();

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (Ticket ticket : tickets) {
                writer.println(ticket.toCsv());
            }

            System.out.println("Tickets saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving tickets: " + e.getMessage());
        }
    }

    //Function that loads tickets from existing csv file.
    public static ArrayList<Ticket> loadTickets() {
        ArrayList<Ticket> tickets = new ArrayList<>();
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                int ticketId = Integer.parseInt(values[0]);

                String title = values[1];

                String description = values[2];

                String requester = values[3];

                Priority priority = Priority.valueOf(values[4]);

                Status status = Status.valueOf(values[5]);

                LocalDateTime dateCreated =
                        LocalDateTime.parse(values[6]);

                Ticket ticket = new Ticket(
                        ticketId,
                        title,
                        description,
                        requester,
                        priority,
                        status,
                        dateCreated
                );

                tickets.add(ticket);
            }
        }catch (IOException e) {
            System.out.println("Error loading tickets: " + e.getMessage());
        }
        return tickets;
    }

}