package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.roadready.entity.Car;

public interface CarRepository extends JpaRepository<Car, Long> {

}