/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ticketbooking.ticketbookingsystem;

/**
 *
 * @author User
 */
public class BookingManager {

    private final IPaymentGateway paymentGateway;
    private final INotificationService notificationService;
    private final IEventRepository eventRepository;
    private final DiscountCalculator discountCalculator;

    public BookingManager(
            IPaymentGateway paymentGateway,
            INotificationService notificationService,
            IEventRepository eventRepository) {

        this(paymentGateway, notificationService, eventRepository,
                new DiscountCalculator());
    }

    public BookingManager(
            IPaymentGateway paymentGateway,
            INotificationService notificationService,
            IEventRepository eventRepository,
            DiscountCalculator discountCalculator) {

        this.paymentGateway = paymentGateway;
        this.notificationService = notificationService;
        this.eventRepository = eventRepository;
        this.discountCalculator = discountCalculator;
    }

    public BookingResult book(BookingRequest request) {

        if (request == null || !request.isValid()) {
            return new BookingResult(false, null);
        }

        if (eventRepository.isSoldOut(request.getEventId())) {
            return new BookingResult(false, null);
        }

        int subtotal = request.calculateTotalAmountInCents();

        int discountPercentage = discountCalculator.calculateDiscount(
                request.getCustomerType(),
                request.getTotalOrdersInLastYear(),
                request.isSubscribedToNewsletter()
        );

        int discountAmount = (int) ((long) subtotal * discountPercentage / 100);

        int finalAmount = subtotal - discountAmount;

        String transactionId
                = paymentGateway.processPayment(finalAmount);

        if (transactionId == null || transactionId.isBlank()) {
            return new BookingResult(false, null);
        }

        eventRepository.saveBooking(request);

        notificationService.sendConfirmation(request, transactionId);

        return new BookingResult(true, transactionId);
    }
}
