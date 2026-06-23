package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.roadready.entity.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

}