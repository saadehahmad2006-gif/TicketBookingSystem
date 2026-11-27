/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ticketbooking.ticketbookingsystem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookingManagerTest {
    @Test
    void successfulBookingShouldReturnTransactionId() {

        IPaymentGateway paymentGateway = mock(IPaymentGateway.class);
        INotificationService notificationService = mock(INotificationService.class);
        IEventRepository eventRepository = mock(IEventRepository.class);
        
        BookingRequest request =
            new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(false);
        when(paymentGateway.processPayment(5000)).thenReturn("TXN-123");

        BookingManager manager = new BookingManager(
            paymentGateway,
            notificationService,
            eventRepository
        );

        BookingResult result = manager.book(request);

        assertTrue(result.isSuccessful());
        assertEquals("TXN-123", result.getTransactionId());

        verify(eventRepository).isSoldOut("E201");
        verify(paymentGateway).processPayment(5000);
        verify(eventRepository).saveBooking(request);
        verify(notificationService).sendConfirmation(request, "TXN-123");
    }
    @Test
    void blankTransactionIdShouldNotCompleteBooking() {

        IPaymentGateway paymentGateway = mock(IPaymentGateway.class);
        INotificationService notificationService = mock(INotificationService.class);
        IEventRepository eventRepository = mock(IEventRepository.class);

        BookingRequest request =
                new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(false);
        when(paymentGateway.processPayment(5000)).thenReturn("");

        BookingManager manager = new BookingManager(
                paymentGateway,
                notificationService,
                eventRepository
        );

        BookingResult result = manager.book(request);

        assertFalse(result.isSuccessful());

        verify(eventRepository).isSoldOut("E201");
        verify(paymentGateway).processPayment(5000);
        verify(eventRepository, never()).saveBooking(request);
        verify(notificationService, never())
                .sendConfirmation(any(), any());
    }
    
}
