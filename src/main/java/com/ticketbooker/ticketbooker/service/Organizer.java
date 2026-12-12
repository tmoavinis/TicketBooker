package com.ticketbooker.ticketbooker.service;

import java.util.ArrayList;

public class Organizer {

    private String taxRegistryNumber;
    private String companyName;
    private String emailAdress;

    // PROOF OF CONCEPT - DO NOT LEAVE THIS WAY
    private String password;

    private ArrayList<Event> events;

    public Organizer() {
    }

    public Organizer(String taxRegistryNumber, String companyName, String emailAdress, String password,
            ArrayList<Event> events) {
        this.taxRegistryNumber = taxRegistryNumber;
        this.companyName = companyName;
        this.emailAdress = emailAdress;
        this.password = password;
        this.events = events;
    }

    public String getTaxRegistryNumber() {
        return taxRegistryNumber;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getEmailAdress() {
        return emailAdress;
    }

    // PROOF OF CONCEPT - DO NOT LEAVE THIS WAY
    public String getPassword() {
        return password;
    }

    public ArrayList<Event> getEvents() {
        return events;
    }

    
}
