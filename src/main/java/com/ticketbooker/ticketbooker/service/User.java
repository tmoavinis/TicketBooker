package com.ticketbooker.ticketbooker.service;

//import java.util.ArrayList;

public class User {

    private String taxRegistryNumber;
    private String firstName;
    private String lastName;
    private String emailAdress;

    // PROOF OF CONCEPT - DO NOT LEAVE THIS WAY
    private String password;

    private Cart cart;

    public User() {
    }

    public User(String taxRegistryNumber, String firstName, String lastName, String emailAdress, String password,
            Cart cart) {
        this.taxRegistryNumber = taxRegistryNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAdress = emailAdress;
        // PROOF OF CONCEPT - DO NOT LEAVE THIS WAY
        this.password = password;
        this.cart = cart;
    }

    public String getTaxRegistryNumber() {
        return taxRegistryNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmailAdress() {
        return emailAdress;
    }

    // PROOF OF CONCEPT - DO NOT LEAVE THIS WAY
    public String getPassword() {
        return password;
    }

    public Cart getCart() {
        return cart;
    }

}
