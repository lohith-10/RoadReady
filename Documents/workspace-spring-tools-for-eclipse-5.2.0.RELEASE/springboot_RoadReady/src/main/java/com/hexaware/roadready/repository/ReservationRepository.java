package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.roadready.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

}