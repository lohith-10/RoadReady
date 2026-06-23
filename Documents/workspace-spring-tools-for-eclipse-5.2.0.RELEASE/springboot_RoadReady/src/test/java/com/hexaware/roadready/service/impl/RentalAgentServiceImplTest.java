package com.hexaware.roadready.service.impl;

import com.hexaware.roadready.service.RentalAgentService;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.RentalAgentDTO;


@SpringBootTest
class RentalAgentServiceImplTest {

    @Autowired
    private RentalAgentService rentalAgentService;

    @Test
    void testAddAgent() {

        RentalAgentDTO dto = new RentalAgentDTO();

        dto.setAgentName("Ramesh Kumar");
        dto.setEmail("ramesh@gmail.com");
        dto.setPhone("9876543210");
        dto.setExperience(5);

        RentalAgentDTO savedAgent = rentalAgentService.addAgent(dto);

        assertNotNull(savedAgent);
    }
}