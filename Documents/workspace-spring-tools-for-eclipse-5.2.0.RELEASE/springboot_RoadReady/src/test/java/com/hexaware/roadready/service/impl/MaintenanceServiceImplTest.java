package com.hexaware.roadready.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.MaintenanceDTO;
import com.hexaware.roadready.service.MaintenanceService;

@SpringBootTest
class MaintenanceServiceImplTest {

    @Autowired
    private MaintenanceService maintenanceService;

    @Test
    void testAddMaintenance() {

        MaintenanceDTO dto = new MaintenanceDTO();

        dto.setDescription("Engine Oil Change");
        dto.setCost(2500);
        dto.setMaintenanceDate(LocalDate.now());
        dto.setCarId(6L); // Make sure car_id = 1 exists

        MaintenanceDTO savedMaintenance = maintenanceService.addMaintenance(dto);

        assertNotNull(savedMaintenance);
        assertEquals("Engine Oil Change", savedMaintenance.getDescription());
        assertEquals(2500, savedMaintenance.getCost());
        assertEquals(6L, savedMaintenance.getCarId());
    }
}