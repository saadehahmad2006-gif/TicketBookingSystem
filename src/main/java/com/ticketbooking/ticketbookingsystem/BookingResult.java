package com.ticketbooking.ticketbookingsystem;

public class BookingResult {

    private final boolean successful;
    private final String transactionId;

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