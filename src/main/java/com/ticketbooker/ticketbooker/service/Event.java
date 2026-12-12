package com.ticketbooker.ticketbooker.service;

public class Event {
    private String title;
    private String type;
    private String description;
    private String location;
    // Strings for the time being. Change later
    private String date;
    private String time;

    private double ticketPrice;
    private int availableTickets;
    private Organizer organizer;

    public Event() {
    }

    public Event(String title, String type, String description, String location, String date, String time,
            double ticketPrice, int availableTickets, Organizer organizer) {
        this.title = title;
        this.type = type;
        this.description = description;
        this.location = location;
        this.date = date;
        this.time = time;
        this.ticketPrice = ticketPrice;
        this.availableTickets = availableTickets;
        this.organizer = organizer;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public Organizer getOrganizer() {
        return organizer;
    }

}
