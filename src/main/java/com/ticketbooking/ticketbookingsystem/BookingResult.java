package com.ticketbooking.ticketbookingsystem;

public class BookingResult {

    private boolean successful;
    private String transactionId;

    public BookingResult(boolean successful, String transactionId) {
        this.successful = successful;
        this.transactionId = transactionId;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public String getTransactionId() {
        return transactionId;
    }
}