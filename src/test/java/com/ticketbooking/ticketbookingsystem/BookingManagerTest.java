/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ticketbooking.ticketbookingsystem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.*;

import org.junit.jupiter.params.ParameterizedTest;

import org.junit.jupiter.params.provider.CsvSource;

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
    
    
    @ParameterizedTest
    @CsvSource(
        value = {
            "NULL,E201,2,2500",
            "'',E201,2,2500",
            "C101,NULL,2,2500",
            "C101,'',2,2500",
            "C101,E201,0,2500",
            "C101,E201,6,2500",
            "C101,E201,2,0",
            "'   ',E201,2,2500",
            "C101,'   ',2,2500",
            "C101,E201,2,-100"
        },
        nullValues = "NULL"
    )
    void invalidRequestShouldBeRejectedWithoutUsingDependencies(
            String customerId,
            String eventId,
            int quantity,
            int price) {

        IPaymentGateway paymentGateway = mock(IPaymentGateway.class);
        INotificationService notificationService = mock(INotificationService.class);
        IEventRepository eventRepository = mock(IEventRepository.class);

        BookingRequest request =
                new BookingRequest(customerId, eventId, quantity, price);

        BookingManager manager = new BookingManager(
                paymentGateway,
                notificationService,
                eventRepository
        );

        BookingResult result = manager.book(request);

        assertFalse(result.isSuccessful());

        verifyNoInteractions(
                paymentGateway,
                notificationService,
                eventRepository
        );
    }
    
    @Test
    void soldOutEventShouldNotCompleteBooking() {

        IPaymentGateway paymentGateway = mock(IPaymentGateway.class);
        INotificationService notificationService = mock(INotificationService.class);
        IEventRepository eventRepository = mock(IEventRepository.class);

        BookingRequest request =
                new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(true);

        BookingManager manager = new BookingManager(
                paymentGateway,
                notificationService,
                eventRepository
        );

        BookingResult result = manager.book(request);

        assertFalse(result.isSuccessful());

        verify(eventRepository, times(1)).isSoldOut("E201");

        verifyNoInteractions(paymentGateway, notificationService);

        verify(eventRepository, never()).saveBooking(any());
    }
    
    @Test
    void failedPaymentShouldNotSaveBookingOrSendConfirmation() {

        IPaymentGateway paymentGateway = mock(IPaymentGateway.class);
        INotificationService notificationService = mock(INotificationService.class);
        IEventRepository eventRepository = mock(IEventRepository.class);

        BookingRequest request =
                new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(false);

        when(paymentGateway.processPayment(5000))
                .thenThrow(new RuntimeException("Payment failed"));

        BookingManager manager = new BookingManager(
                paymentGateway,
                notificationService,
                eventRepository
        );

        assertThrows(RuntimeException.class, () -> manager.book(request));

        verify(eventRepository, times(1)).isSoldOut("E201");
        verify(paymentGateway, times(1)).processPayment(5000);

        verify(eventRepository, never()).saveBooking(any());
        verifyNoInteractions(notificationService);
    }
    
}
