package com.hexaware.roadready.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.roadready.dto.CarDTO;
import com.hexaware.roadready.service.CarService;

@RestController
@RequestMapping("/cars")
public class CarController {
	
	@Autowired
	private CarService carService;
	
	@PostMapping("/add")
	public CarDTO addCar(@RequestBody CarDTO dto) {

	    return carService.addCar(dto);
	}

	@PutMapping("/update/{carId}")
	public CarDTO updateCar(@PathVariable Long carId,
	                        @RequestBody CarDTO dto) {

	    return carService.updateCar(carId, dto);
	}

	@GetMapping("/{carId}")
	public CarDTO getCarById(@PathVariable Long carId) {

	    return carService.getCarById(carId);
	}

	@GetMapping("/all")
	public List<CarDTO> getAllCars() {

	    return carService.getAllCars();
	}

	@DeleteMapping("/delete/{carId}")
	public void deleteCar(@PathVariable Long carId) {

	    carService.deleteCar(carId);
	}

}
