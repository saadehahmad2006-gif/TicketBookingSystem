/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ticketbooking.ticketbookingsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class DiscountCalculatorTest {

    private final DiscountCalculator calculator = new DiscountCalculator();

    @Test
    void newCustomerWithoutNewsletterGetsFivePercent() {
        int discount = calculator.calculateDiscount(
                CustomerType.NEW, 0, false
        );

        assertEquals(5, discount);
    }

    @Test
    void newCustomerWithNewsletterGetsSevenPercent() {
        int discount = calculator.calculateDiscount(
                CustomerType.NEW, 0, true
        );

        assertEquals(7, discount);
    }

    @Test
    void regularCustomerGetsEightPercent() {
        int discount = calculator.calculateDiscount(
                CustomerType.REGULAR, 0, false
        );

        assertEquals(8, discount);
    }

    @Test
    void regularCustomerWithTenOrdersGetsThirteenPercent() {
        int discount = calculator.calculateDiscount(
                CustomerType.REGULAR, 10, false
        );

        assertEquals(13, discount);
    }

    @Test
    void negativeOrderCountThrowsException() {
        assertThrows(IllegalArgumentException.class, ()
                -> calculator.calculateDiscount(
                        CustomerType.REGULAR, -1, false
                )
        );
    }

    @Test
    void nullCustomerTypeThrowsException() {
        assertThrows(IllegalArgumentException.class, ()
                -> calculator.calculateDiscount(
                        null, 0, false
                )
        );
    }

    @Test
    void newCustomerWithTenOrdersThrowsException() {
        assertThrows(IllegalArgumentException.class, ()
                -> calculator.calculateDiscount(
                        CustomerType.NEW, 10, false
                )
        );
    }

    @ParameterizedTest
    @CsvSource({
        "NEW, 0, false, 5",
        "NEW, 0, true, 7",
        "REGULAR, 0, false, 8",
        "REGULAR, 10, true, 15",
        "PREMIUM, 0, true, 12",
        "PREMIUM, 10, false, 15"
    })
    void pairwiseDiscountTest(
            CustomerType customerType,
            int orders,
            boolean newsletter,
            int expectedDiscount) {

        int actualDiscount = calculator.calculateDiscount(
                customerType, orders, newsletter
        );

        assertEquals(expectedDiscount, actualDiscount);
    }

    @Test
    void discountCannotExceedFifteenPercent() {
        int discount = calculator.calculateDiscount(
                CustomerType.PREMIUM, 10, true
        );

        assertEquals(15, discount);
    }
}
