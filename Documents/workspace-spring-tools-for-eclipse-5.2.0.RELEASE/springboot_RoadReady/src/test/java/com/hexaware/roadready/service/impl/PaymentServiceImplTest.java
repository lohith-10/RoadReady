package com.hexaware.roadready.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.PaymentDTO;
import com.hexaware.roadready.service.PaymentService;

@SpringBootTest
class PaymentServiceImplTest {

    @Autowired
    private PaymentService paymentService;

    @Test
    void testAddPayment() {

        PaymentDTO dto = new PaymentDTO();

        dto.setAmount(5000);
        dto.setPaymentMethod("Credit Card");
        dto.setPaymentStatus("Completed");
        dto.setPaymentDate(LocalDate.now());
        dto.setReservationId(1L); // Make sure reservation_id = 1 exists

        PaymentDTO savedPayment = paymentService.addPayment(dto);

        assertNotNull(savedPayment);
        assertEquals(5000, savedPayment.getAmount());
        assertEquals("Credit Card", savedPayment.getPaymentMethod());
        assertEquals("Completed", savedPayment.getPaymentStatus());
        assertEquals(1L, savedPayment.getReservationId());
    }
}