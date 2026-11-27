/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ticketbooking.ticketbookingsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BookingRequestTest {
    @Test
    void validRequestShouldReturnTrue() {

        BookingRequest request =
            new BookingRequest("C101", "E201", 2, 2500);

        assertTrue(request.isValid());
    }   
    @Test
    void emptyCustomerIdShouldReturnFalse() {
        BookingRequest request =
            new BookingRequest("", "E201", 2, 2500);

        assertFalse(request.isValid());
    }
    @Test
    void calculateTotalAmountShouldReturnCorrectValue() {
        BookingRequest request =
            new BookingRequest("C101", "E201", 2, 2500);

        assertEquals(5000, request.calculateTotalAmountInCents());
    }

}
