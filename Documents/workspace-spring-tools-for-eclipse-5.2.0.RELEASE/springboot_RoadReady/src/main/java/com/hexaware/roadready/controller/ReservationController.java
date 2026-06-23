package com.hexaware.roadready.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.roadready.dto.ReservationDTO;
import com.hexaware.roadready.service.ReservationService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/add")
    public ReservationDTO addReservation(@RequestBody ReservationDTO dto) {

        return reservationService.addReservation(dto);
    }

    @PutMapping("/update/{reservationId}")
    public ReservationDTO updateReservation(@PathVariable Long reservationId,
                                            @RequestBody ReservationDTO dto) {

        return reservationService.updateReservation(reservationId, dto);
    }

    @GetMapping("/{reservationId}")
    public ReservationDTO getReservationById(@PathVariable Long reservationId) {

        return reservationService.getReservationById(reservationId);
    }

    @GetMapping("/all")
    public List<ReservationDTO> getAllReservations() {

        return reservationService.getAllReservations();
    }

    @DeleteMapping("/delete/{reservationId}")
    public void deleteReservation(@PathVariable Long reservationId) {

        reservationService.deleteReservation(reservationId);
    }

}