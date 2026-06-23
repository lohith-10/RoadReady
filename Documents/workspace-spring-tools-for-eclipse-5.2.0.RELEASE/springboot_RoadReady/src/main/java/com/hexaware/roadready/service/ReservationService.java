package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.ReservationDTO;

public interface ReservationService {

    ReservationDTO addReservation(ReservationDTO dto);

    ReservationDTO updateReservation(Long reservationId, ReservationDTO dto);

    ReservationDTO getReservationById(Long reservationId);

    List<ReservationDTO> getAllReservations();

    void deleteReservation(Long reservationId);

}