package com.hexaware.roadready.service.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.CarDTO;
import com.hexaware.roadready.service.CarService;

@SpringBootTest
class CarServiceImplTest {

    @Autowired
    private CarService carService;

    @Test
    void testAddCar() {

        CarDTO dto = new CarDTO();

        dto.setModel("BMW");
        dto.setRegistrationNumber("TN01AB12345");
        dto.setPricePerDay(5500);
        dto.setAvailabilityStatus("Available");
        dto.setFuelType("Petrol");
        dto.setTransmission("Automatic");

        // Existing Brand ID and Location ID in DB
        dto.setBrandId(1L);
        dto.setLocationId(1L);

        CarDTO savedCar = carService.addCar(dto);

        assertNotNull(savedCar);
    }
}