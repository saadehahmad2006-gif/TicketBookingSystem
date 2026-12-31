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

import org.junit.jupiter.api.BeforeEach;

public class BookingManagerTest {

    private IPaymentGateway paymentGateway;
    private INotificationService notificationService;
    private IEventRepository eventRepository;
    private BookingManager manager;

    @BeforeEach
    void setUp() {
        paymentGateway = mock(IPaymentGateway.class);
        notificationService = mock(INotificationService.class);
        eventRepository = mock(IEventRepository.class);

        manager = new BookingManager(
                paymentGateway,
                notificationService,
                eventRepository
        );
    }

    @Test
    void successfulBookingShouldReturnTransactionId() {

        BookingRequest request
                = new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(false);
        when(paymentGateway.processPayment(4750)).thenReturn("TXN-123");

        BookingResult result = manager.book(request);

        assertTrue(result.isSuccessful());
        assertEquals("TXN-123", result.getTransactionId());

        verify(eventRepository).isSoldOut("E201");
        verify(paymentGateway).processPayment(4750);
        verify(eventRepository).saveBooking(request);
        verify(notificationService).sendConfirmation(request, "TXN-123");
    }

    @Test
    void blankTransactionIdShouldNotCompleteBooking() {

        BookingRequest request
                = new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(false);
        when(paymentGateway.processPayment(4750)).thenReturn("");

        BookingResult result = manager.book(request);

        assertFalse(result.isSuccessful());

        verify(eventRepository).isSoldOut("E201");
        verify(paymentGateway).processPayment(4750);
        verify(eventRepository, never()).saveBooking(request);
        verify(notificationService, never())
                .sendConfirmation(any(), any());
    }

    @Test
    void nullTransactionIdShouldNotCompleteBooking() {
        BookingRequest request
                = new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(false);
        when(paymentGateway.processPayment(4750)).thenReturn(null);

        BookingResult result = manager.book(request);

        assertFalse(result.isSuccessful());
        assertNull(result.getTransactionId());

        verify(eventRepository).isSoldOut("E201");
        verify(paymentGateway).processPayment(4750);
        verify(eventRepository, never()).saveBooking(any());
        verifyNoInteractions(notificationService);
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

        BookingRequest request
                = new BookingRequest(customerId, eventId, quantity, price);

        BookingResult result = manager.book(request);

        assertFalse(result.isSuccessful());

        verifyNoInteractions(
                paymentGateway,
                notificationService,
                eventRepository
        );
    }

    @Test
    void nullRequestShouldBeRejectedWithoutUsingDependencies() {
        BookingResult result = manager.book(null);

        assertFalse(result.isSuccessful());
        assertNull(result.getTransactionId());

        verifyNoInteractions(
                paymentGateway,
                notificationService,
                eventRepository
        );
    }

    @Test
    void soldOutEventShouldNotCompleteBooking() {

        BookingRequest request
                = new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(true);

        BookingResult result = manager.book(request);

        assertFalse(result.isSuccessful());

        verify(eventRepository, times(1)).isSoldOut("E201");

        verifyNoInteractions(paymentGateway, notificationService);

        verify(eventRepository, never()).saveBooking(any());
    }

    @Test
    void failedPaymentShouldNotSaveBookingOrSendConfirmation() {

        BookingRequest request
                = new BookingRequest("C101", "E201", 2, 2500);

        when(eventRepository.isSoldOut("E201")).thenReturn(false);

        when(paymentGateway.processPayment(4750))
                .thenThrow(new RuntimeException("Payment failed"));

        assertThrows(RuntimeException.class, () -> manager.book(request));

        verify(eventRepository, times(1)).isSoldOut("E201");
        verify(paymentGateway, times(1)).processPayment(4750);

        verify(eventRepository, never()).saveBooking(any());
        verifyNoInteractions(notificationService);
    }

    @Test
    void successfulBookingShouldApplyDiscountBeforePayment() {

        BookingRequest request = new BookingRequest(
                "C101",
                "E201",
                2,
                2500,
                CustomerType.REGULAR,
                0,
                false
        );

        when(eventRepository.isSoldOut("E201")).thenReturn(false);
        when(paymentGateway.processPayment(4600)).thenReturn("TXN-456");

        BookingResult result = manager.book(request);

        assertTrue(result.isSuccessful());
        assertEquals("TXN-456", result.getTransactionId());
        verify(eventRepository, times(1)).isSoldOut("E201");

        verify(paymentGateway).processPayment(4600);
        verify(eventRepository).saveBooking(request);
        verify(notificationService).sendConfirmation(request, "TXN-456");
    }

    @Test
    void unrepresentableSubtotalShouldStopBeforePayment() {
        BookingRequest request = new BookingRequest(
                "C101", "E201", 2, Integer.MAX_VALUE);

        assertThrows(
                ArithmeticException.class,
                () -> manager.book(request)
        );

        verifyNoInteractions(paymentGateway, notificationService);
        verify(eventRepository, never()).saveBooking(any());
    }

    @Test
    void largeSubtotalShouldCalculateDiscountWithoutOverflow() {
        BookingRequest request = new BookingRequest(
                "C101", "E201", 1, 400000000,
                CustomerType.NEW, 0, true
        );

        when(eventRepository.isSoldOut("E201")).thenReturn(false);
        when(paymentGateway.processPayment(372000000)).thenReturn("TXN-7");

        BookingResult result = manager.book(request);

        assertTrue(result.isSuccessful());

        verify(eventRepository).isSoldOut("E201");
        verify(paymentGateway).processPayment(372000000);
        verify(eventRepository).saveBooking(request);
        verify(notificationService).sendConfirmation(request, "TXN-7");
    }

    @Test
    void discountShouldDiscardFractionalCents() {
        BookingRequest request = new BookingRequest(
                "C101", "E201", 1, 505,
                CustomerType.NEW, 0, true);

        when(eventRepository.isSoldOut("E201")).thenReturn(false);
        when(paymentGateway.processPayment(470)).thenReturn("TXN-8");

        assertTrue(manager.book(request).isSuccessful());
        verify(paymentGateway).processPayment(470);
    }
}
