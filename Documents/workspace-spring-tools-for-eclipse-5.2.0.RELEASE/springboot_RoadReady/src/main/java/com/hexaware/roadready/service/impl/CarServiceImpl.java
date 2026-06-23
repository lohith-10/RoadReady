package com.hexaware.roadready.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.CarDTO;
import com.hexaware.roadready.entity.Brand;
import com.hexaware.roadready.entity.Car;
import com.hexaware.roadready.entity.Location;
import com.hexaware.roadready.repository.BrandRepository;
import com.hexaware.roadready.repository.CarRepository;
import com.hexaware.roadready.repository.LocationRepository;
import com.hexaware.roadready.service.CarService;

@Service
public class CarServiceImpl implements CarService {

	@Autowired
	private CarRepository carRepository;

	@Autowired
	private BrandRepository brandRepository;

	@Autowired
	private LocationRepository locationRepository;

	@Override
	public CarDTO addCar(CarDTO dto) {

	    Brand brand = brandRepository.findById(dto.getBrandId())
	            .orElseThrow(() -> new RuntimeException("Brand not found"));

	    Location location = locationRepository.findById(dto.getLocationId())
	            .orElseThrow(() -> new RuntimeException("Location not found"));

	    Car car = new Car();

	    car.setModel(dto.getModel());
	    car.setRegistrationNumber(dto.getRegistrationNumber());
	    car.setPricePerDay(dto.getPricePerDay());
	    car.setAvailabilityStatus(dto.getAvailabilityStatus());
	    car.setFuelType(dto.getFuelType());
	    car.setTransmission(dto.getTransmission());

	    car.setBrand(brand);
	    car.setLocation(location);

	    Car savedCar = carRepository.save(car);

	    CarDTO responseDto = new CarDTO();

	    responseDto.setModel(savedCar.getModel());
	    responseDto.setRegistrationNumber(savedCar.getRegistrationNumber());
	    responseDto.setPricePerDay(savedCar.getPricePerDay());
	    responseDto.setAvailabilityStatus(savedCar.getAvailabilityStatus());
	    responseDto.setFuelType(savedCar.getFuelType());
	    responseDto.setTransmission(savedCar.getTransmission());

	    responseDto.setBrandId(savedCar.getBrand().getBrandId());
	    responseDto.setLocationId(savedCar.getLocation().getLocationId());

	    return responseDto;
	}

	@Override
	public CarDTO updateCar(Long carId, CarDTO dto) {

	    Car car = carRepository.findById(carId)
	            .orElseThrow(() -> new RuntimeException("Car not found"));

	    Brand brand = brandRepository.findById(dto.getBrandId())
	            .orElseThrow(() -> new RuntimeException("Brand not found"));

	    Location location = locationRepository.findById(dto.getLocationId())
	            .orElseThrow(() -> new RuntimeException("Location not found"));

	    car.setModel(dto.getModel());
	    car.setRegistrationNumber(dto.getRegistrationNumber());
	    car.setPricePerDay(dto.getPricePerDay());
	    car.setAvailabilityStatus(dto.getAvailabilityStatus());
	    car.setFuelType(dto.getFuelType());
	    car.setTransmission(dto.getTransmission());

	    car.setBrand(brand);
	    car.setLocation(location);

	    Car updatedCar = carRepository.save(car);

	    CarDTO responseDto = new CarDTO();

	    responseDto.setModel(updatedCar.getModel());
	    responseDto.setRegistrationNumber(updatedCar.getRegistrationNumber());
	    responseDto.setPricePerDay(updatedCar.getPricePerDay());
	    responseDto.setAvailabilityStatus(updatedCar.getAvailabilityStatus());
	    responseDto.setFuelType(updatedCar.getFuelType());
	    responseDto.setTransmission(updatedCar.getTransmission());

	    responseDto.setBrandId(updatedCar.getBrand().getBrandId());
	    responseDto.setLocationId(updatedCar.getLocation().getLocationId());

	    return responseDto;
	}

	@Override
	public CarDTO getCarById(Long carId) {

	    Car car = carRepository.findById(carId)
	            .orElseThrow(() -> new RuntimeException("Car not found"));

	    CarDTO dto = new CarDTO();

	    dto.setModel(car.getModel());
	    dto.setRegistrationNumber(car.getRegistrationNumber());
	    dto.setPricePerDay(car.getPricePerDay());
	    dto.setAvailabilityStatus(car.getAvailabilityStatus());
	    dto.setFuelType(car.getFuelType());
	    dto.setTransmission(car.getTransmission());

	    dto.setBrandId(car.getBrand().getBrandId());
	    dto.setLocationId(car.getLocation().getLocationId());

	    return dto;
	}

	@Override
	public List<CarDTO> getAllCars() {

	    List<Car> cars = carRepository.findAll();

	    List<CarDTO> dtoList = new ArrayList<>();

	    for (Car car : cars) {

	        CarDTO dto = new CarDTO();

	        dto.setModel(car.getModel());
	        dto.setRegistrationNumber(car.getRegistrationNumber());
	        dto.setPricePerDay(car.getPricePerDay());
	        dto.setAvailabilityStatus(car.getAvailabilityStatus());
	        dto.setFuelType(car.getFuelType());
	        dto.setTransmission(car.getTransmission());

	        dto.setBrandId(car.getBrand().getBrandId());
	        dto.setLocationId(car.getLocation().getLocationId());

	        dtoList.add(dto);
	    }

	    return dtoList;
	}

    @Override
    public void deleteCar(Long carId) {
        carRepository.deleteById(carId);
    }
}