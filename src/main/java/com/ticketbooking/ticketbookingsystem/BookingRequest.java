/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ticketbooking.ticketbookingsystem;

/**
 *
 * @author User
 */
public class BookingRequest {
    private String customerId;
    private String eventId;
    private int ticketQuantity;
    private int pricePerTicketInCents;
    
    public BookingRequest(String customerId, String eventId, int ticketQuantity, int pricePerTicketInCents) {

    this.customerId = customerId;
    this.eventId = eventId; 
    this.ticketQuantity = ticketQuantity;
    this.pricePerTicketInCents = pricePerTicketInCents;
}

    public String getCustomerId() {
        return customerId;
    }

    public String getEventId() {
        return eventId;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public int getPricePerTicketInCents() {
        return pricePerTicketInCents;
    }
    
    public boolean isValid() {

    return customerId != null && !customerId.isBlank()
            && eventId != null && !eventId.isBlank()
            && ticketQuantity >= 1 && ticketQuantity <= 5
            && pricePerTicketInCents > 0;
}  
    public int calculateTotalAmountInCents() {
    return ticketQuantity * pricePerTicketInCents;
}
    
    
    
    
}
