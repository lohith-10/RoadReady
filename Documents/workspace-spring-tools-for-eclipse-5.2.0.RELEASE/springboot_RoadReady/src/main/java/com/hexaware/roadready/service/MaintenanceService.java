package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.MaintenanceDTO;

public interface MaintenanceService {

    MaintenanceDTO addMaintenance(MaintenanceDTO dto);

    MaintenanceDTO updateMaintenance(Long maintenanceId, MaintenanceDTO dto);

    MaintenanceDTO getMaintenanceById(Long maintenanceId);

    List<MaintenanceDTO> getAllMaintenances();

    void deleteMaintenance(Long maintenanceId);

}