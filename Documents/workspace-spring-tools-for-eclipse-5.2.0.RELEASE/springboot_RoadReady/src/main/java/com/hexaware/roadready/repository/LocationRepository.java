package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.roadready.entity.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {

}