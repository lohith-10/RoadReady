package com.hexaware.roadready.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.MaintenanceDTO;
import com.hexaware.roadready.entity.Car;
import com.hexaware.roadready.entity.Maintenance;
import com.hexaware.roadready.repository.CarRepository;
import com.hexaware.roadready.repository.MaintenanceRepository;
import com.hexaware.roadready.service.MaintenanceService;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

	@Autowired
	private MaintenanceRepository maintenanceRepository;

	@Autowired
	private CarRepository carRepository;

	@Override
	public MaintenanceDTO addMaintenance(MaintenanceDTO dto) {

	    Car car = carRepository.findById(dto.getCarId())
	            .orElseThrow(() -> new RuntimeException("Car not found"));

	    Maintenance maintenance = new Maintenance();

	    maintenance.setDescription(dto.getDescription());
	    maintenance.setCost(dto.getCost());
	    maintenance.setMaintenanceDate(dto.getMaintenanceDate());

	    maintenance.setCar(car);

	    Maintenance savedMaintenance = maintenanceRepository.save(maintenance);

	    MaintenanceDTO responseDto = new MaintenanceDTO();

	    responseDto.setDescription(savedMaintenance.getDescription());
	    responseDto.setCost(savedMaintenance.getCost());
	    responseDto.setMaintenanceDate(savedMaintenance.getMaintenanceDate());
	    responseDto.setCarId(savedMaintenance.getCar().getCarId());

	    return responseDto;
	}

	@Override
	public MaintenanceDTO updateMaintenance(Long maintenanceId, MaintenanceDTO dto) {

	    Maintenance maintenance = maintenanceRepository.findById(maintenanceId)
	            .orElseThrow(() -> new RuntimeException("Maintenance not found"));

	    Car car = carRepository.findById(dto.getCarId())
	            .orElseThrow(() -> new RuntimeException("Car not found"));

	    maintenance.setDescription(dto.getDescription());
	    maintenance.setCost(dto.getCost());
	    maintenance.setMaintenanceDate(dto.getMaintenanceDate());

	    maintenance.setCar(car);

	    Maintenance updatedMaintenance = maintenanceRepository.save(maintenance);

	    MaintenanceDTO responseDto = new MaintenanceDTO();

	    responseDto.setDescription(updatedMaintenance.getDescription());
	    responseDto.setCost(updatedMaintenance.getCost());
	    responseDto.setMaintenanceDate(updatedMaintenance.getMaintenanceDate());
	    responseDto.setCarId(updatedMaintenance.getCar().getCarId());

	    return responseDto;
	}

	@Override
	public MaintenanceDTO getMaintenanceById(Long maintenanceId) {

	    Maintenance maintenance = maintenanceRepository.findById(maintenanceId)
	            .orElseThrow(() -> new RuntimeException("Maintenance not found"));

	    MaintenanceDTO dto = new MaintenanceDTO();

	    dto.setDescription(maintenance.getDescription());
	    dto.setCost(maintenance.getCost());
	    dto.setMaintenanceDate(maintenance.getMaintenanceDate());

	    if (maintenance.getCar() != null)
	        dto.setCarId(maintenance.getCar().getCarId());

	    return dto;
	}

	@Override
	public List<MaintenanceDTO> getAllMaintenances() {

	    List<Maintenance> maintenances = maintenanceRepository.findAll();

	    List<MaintenanceDTO> dtoList = new ArrayList<>();

	    for (Maintenance maintenance : maintenances) {

	        MaintenanceDTO dto = new MaintenanceDTO();

	        dto.setDescription(maintenance.getDescription());
	        dto.setCost(maintenance.getCost());
	        dto.setMaintenanceDate(maintenance.getMaintenanceDate());

	        if (maintenance.getCar() != null)
	            dto.setCarId(maintenance.getCar().getCarId());

	        dtoList.add(dto);
	    }

	    return dtoList;
	}

	@Override
	public void deleteMaintenance(Long maintenanceId) {

	    maintenanceRepository.deleteById(maintenanceId);

	}
}