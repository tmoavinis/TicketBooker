package com.ticketbooker.ticketbooker.service;

import java.util.ArrayList;

public class Cart {

    private User user;
    private ArrayList<Order> orders;
    private double totalCartPrice;

    public Cart() {
    }

    public Cart(User user, ArrayList<Order> orders) {
        this.user = user;
        this.orders = orders;

        this.totalCartPrice = 0.0;
        for (Order o : this.orders) {
            this.totalCartPrice += o.getTotalPrice();
        }
    }

    public User getUser() {
        return user;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public double getTotalCartPrice() {
        return totalCartPrice;
    }

}
