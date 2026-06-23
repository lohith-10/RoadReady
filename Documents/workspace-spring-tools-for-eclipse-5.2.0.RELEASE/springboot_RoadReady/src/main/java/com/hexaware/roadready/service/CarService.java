package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.CarDTO;

public interface CarService {

    CarDTO addCar(CarDTO dto);

    CarDTO updateCar(Long carId, CarDTO dto);

    CarDTO getCarById(Long carId);

    List<CarDTO> getAllCars();

    void deleteCar(Long carId);

}