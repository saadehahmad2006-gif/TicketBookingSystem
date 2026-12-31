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

    private CustomerType customerType;
    private int totalOrdersInLastYear;
    private boolean subscribedToNewsletter;

    // Old constructor - kept for M1 compatibility
    public BookingRequest(String customerId, String eventId,
            int ticketQuantity, int pricePerTicketInCents) {

        this(customerId, eventId, ticketQuantity,
                pricePerTicketInCents, CustomerType.NEW, 0, false);
    }

    // New constructor for M2
    public BookingRequest(String customerId, String eventId,
            int ticketQuantity, int pricePerTicketInCents,
            CustomerType customerType,
            int totalOrdersInLastYear,
            boolean subscribedToNewsletter) {

        this.customerId = customerId;
        this.eventId = eventId;
        this.ticketQuantity = ticketQuantity;
        this.pricePerTicketInCents = pricePerTicketInCents;
        this.customerType = customerType;
        this.totalOrdersInLastYear = totalOrdersInLastYear;
        this.subscribedToNewsletter = subscribedToNewsletter;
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

    public CustomerType getCustomerType() {
        return customerType;
    }

    public int getTotalOrdersInLastYear() {
        return totalOrdersInLastYear;
    }

    public boolean isSubscribedToNewsletter() {
        return subscribedToNewsletter;
    }

    public boolean isValid() {
        return customerId != null && !customerId.isBlank()
                && eventId != null && !eventId.isBlank()
                && ticketQuantity >= 1 && ticketQuantity <= 5
                && pricePerTicketInCents > 0;
    }

    public int calculateTotalAmountInCents() {
        return Math.multiplyExact(ticketQuantity, pricePerTicketInCents);
    }
}
