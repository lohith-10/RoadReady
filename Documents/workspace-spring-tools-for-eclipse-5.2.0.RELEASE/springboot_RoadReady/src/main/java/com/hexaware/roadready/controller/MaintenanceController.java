package com.hexaware.roadready.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.roadready.dto.MaintenanceDTO;
import com.hexaware.roadready.service.MaintenanceService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    @Autowired
    private MaintenanceService maintenanceService;

    @PostMapping("/add")
    public MaintenanceDTO addMaintenance(@RequestBody MaintenanceDTO dto) {

        return maintenanceService.addMaintenance(dto);
    }

    @PutMapping("/update/{maintenanceId}")
    public MaintenanceDTO updateMaintenance(@PathVariable Long maintenanceId,
                                            @RequestBody MaintenanceDTO dto) {

        return maintenanceService.updateMaintenance(maintenanceId, dto);
    }

    @GetMapping("/{maintenanceId}")
    public MaintenanceDTO getMaintenanceById(@PathVariable Long maintenanceId) {

        return maintenanceService.getMaintenanceById(maintenanceId);
    }

    @GetMapping("/all")
    public List<MaintenanceDTO> getAllMaintenances() {

        return maintenanceService.getAllMaintenances();
    }

    @DeleteMapping("/delete/{maintenanceId}")
    public void deleteMaintenance(@PathVariable Long maintenanceId) {

        maintenanceService.deleteMaintenance(maintenanceId);
    }
}