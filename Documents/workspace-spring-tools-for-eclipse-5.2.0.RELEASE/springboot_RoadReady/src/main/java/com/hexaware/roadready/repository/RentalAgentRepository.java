package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.roadready.entity.RentalAgent;

public interface RentalAgentRepository extends JpaRepository<RentalAgent, Long> {

}