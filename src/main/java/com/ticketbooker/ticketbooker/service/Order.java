package com.ticketbooker.ticketbooker.service;

public class Order {

    private Event event;
    private User user;
    private int ticketAmount;
    private double ticketPrice;
    private double totalPrice;

    public Order() {
    }

    public Order(Event event, User user, int ticketAmount, double ticketPrice) {
        this.event = event;
        this.user = user;
        this.ticketAmount = ticketAmount;
        this.ticketPrice = ticketPrice;
        this.totalPrice = this.ticketAmount * this.ticketPrice;
    }

    public Event getEvent() {
        return event;
    }

    public User getUser() {
        return user;
    }

    public int getTicketAmount() {
        return ticketAmount;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
