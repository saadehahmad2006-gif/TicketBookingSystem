/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ticketbooking.ticketbookingsystem;

/**
 *
 * @author User
 */
public interface IEventRepository {
    
    boolean isSoldOut(String eventId);

    void saveBooking(BookingRequest request);
}
