package com.hexaware.roadready.service.impl;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.LocationDTO;
import com.hexaware.roadready.service.LocationService;

@SpringBootTest
class LocationServiceImplTest {

    @Autowired
    private LocationService locationService;

    @Test
    void testAddLocation() {

        LocationDTO dto = new LocationDTO();

        dto.setCity("Chennai");
        dto.setState("Tamil Nadu");
        dto.setAddress("Anna Nagar");

        LocationDTO savedLocation = locationService.addLocation(dto);

        assertNotNull(savedLocation);
    }
}