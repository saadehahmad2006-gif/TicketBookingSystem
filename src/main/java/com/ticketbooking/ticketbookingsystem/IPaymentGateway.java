/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ticketbooking.ticketbookingsystem;

/**
 *
 * @author User
 */
public interface IPaymentGateway {
    
    /**
     * Processes a payment using the specified amount.
     *
     * @param amountInCents the payment amount in cents
     * @return a nonblank transaction ID if payment succeeds
     * @throws RuntimeException if payment fails
     */
    String processPayment(int amountInCents);
    
}
