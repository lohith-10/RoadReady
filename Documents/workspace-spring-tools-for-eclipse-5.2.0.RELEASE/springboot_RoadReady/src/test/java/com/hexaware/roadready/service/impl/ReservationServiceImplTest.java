package com.hexaware.roadready.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.ReservationDTO;
import com.hexaware.roadready.service.ReservationService;

@SpringBootTest
class ReservationServiceImplTest {

    @Autowired
    private ReservationService reservationService;

    @Test
    void testAddReservation() {

        ReservationDTO dto = new ReservationDTO();

        dto.setPickupDate(LocalDate.now());
        dto.setDropoffDate(LocalDate.now().plusDays(3));
        dto.setStatus("Booked");

        dto.setUserId(1L);   // Existing user_id
        dto.setCarId(6L);    // Existing car_id
        dto.setAgentId(5L);  // Existing agent_id

        ReservationDTO savedReservation = reservationService.addReservation(dto);

        assertNotNull(savedReservation);
        assertEquals("Booked", savedReservation.getStatus());
        assertEquals(1L, savedReservation.getUserId());
        assertEquals(6L, savedReservation.getCarId());
        assertEquals(5L, savedReservation.getAgentId());
    }
}