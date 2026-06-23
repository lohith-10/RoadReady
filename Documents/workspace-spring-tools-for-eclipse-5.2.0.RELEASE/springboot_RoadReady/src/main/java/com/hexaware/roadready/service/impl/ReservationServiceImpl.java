package com.hexaware.roadready.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.ReservationDTO;
import com.hexaware.roadready.entity.Car;
import com.hexaware.roadready.entity.RentalAgent;
import com.hexaware.roadready.entity.Reservation;
import com.hexaware.roadready.entity.User;
import com.hexaware.roadready.repository.CarRepository;
import com.hexaware.roadready.repository.RentalAgentRepository;
import com.hexaware.roadready.repository.ReservationRepository;
import com.hexaware.roadready.repository.UserRepository;
import com.hexaware.roadready.service.ReservationService;

@Service
public class ReservationServiceImpl implements ReservationService {

	@Autowired
	private ReservationRepository reservationRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CarRepository carRepository;

	@Autowired
	private RentalAgentRepository rentalAgentRepository;

	@Override
	public ReservationDTO addReservation(ReservationDTO dto) {

	    User user = userRepository.findById(dto.getUserId())
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    Car car = carRepository.findById(dto.getCarId())
	            .orElseThrow(() -> new RuntimeException("Car not found"));

	    RentalAgent agent = rentalAgentRepository.findById(dto.getAgentId())
	            .orElseThrow(() -> new RuntimeException("Agent not found"));

	    Reservation reservation = new Reservation();

	    reservation.setPickupDate(dto.getPickupDate());
	    reservation.setDropoffDate(dto.getDropoffDate());
	    reservation.setStatus(dto.getStatus());

	    reservation.setUser(user);
	    reservation.setCar(car);
	    reservation.setRentalAgent(agent);

	    Reservation savedReservation = reservationRepository.save(reservation);

	    ReservationDTO responseDto = new ReservationDTO();

	    responseDto.setPickupDate(savedReservation.getPickupDate());
	    responseDto.setDropoffDate(savedReservation.getDropoffDate());
	    responseDto.setStatus(savedReservation.getStatus());

	    responseDto.setUserId(savedReservation.getUser().getUserId());
	    responseDto.setCarId(savedReservation.getCar().getCarId());
	    responseDto.setAgentId(savedReservation.getRentalAgent().getAgentId());

	    return responseDto;
	}

	@Override
	public ReservationDTO updateReservation(Long reservationId, ReservationDTO dto) {

	    Reservation reservation = reservationRepository.findById(reservationId)
	            .orElseThrow(() -> new RuntimeException("Reservation not found"));

	    User user = userRepository.findById(dto.getUserId())
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    Car car = carRepository.findById(dto.getCarId())
	            .orElseThrow(() -> new RuntimeException("Car not found"));

	    RentalAgent agent = rentalAgentRepository.findById(dto.getAgentId())
	            .orElseThrow(() -> new RuntimeException("Agent not found"));

	    reservation.setPickupDate(dto.getPickupDate());
	    reservation.setDropoffDate(dto.getDropoffDate());
	    reservation.setStatus(dto.getStatus());

	    reservation.setUser(user);
	    reservation.setCar(car);
	    reservation.setRentalAgent(agent);

	    Reservation updatedReservation = reservationRepository.save(reservation);

	    ReservationDTO responseDto = new ReservationDTO();

	    responseDto.setPickupDate(updatedReservation.getPickupDate());
	    responseDto.setDropoffDate(updatedReservation.getDropoffDate());
	    responseDto.setStatus(updatedReservation.getStatus());
	    responseDto.setUserId(updatedReservation.getUser().getUserId());
	    responseDto.setCarId(updatedReservation.getCar().getCarId());
	    responseDto.setAgentId(updatedReservation.getRentalAgent().getAgentId());

	    return responseDto;
	}

	@Override
	public ReservationDTO getReservationById(Long reservationId) {

	    Reservation reservation = reservationRepository.findById(reservationId)
	            .orElseThrow(() -> new RuntimeException("Reservation not found"));

	    ReservationDTO dto = new ReservationDTO();

	    dto.setPickupDate(reservation.getPickupDate());
	    dto.setDropoffDate(reservation.getDropoffDate());
	    dto.setStatus(reservation.getStatus());

	    dto.setUserId(reservation.getUser().getUserId());
	    dto.setCarId(reservation.getCar().getCarId());
	    dto.setAgentId(reservation.getRentalAgent().getAgentId());

	    return dto;
	}

	@Override
	public List<ReservationDTO> getAllReservations() {

	    List<Reservation> reservations = reservationRepository.findAll();

	    List<ReservationDTO> dtoList = new ArrayList<>();

	    for (Reservation reservation : reservations) {

	        ReservationDTO dto = new ReservationDTO();

	        dto.setPickupDate(reservation.getPickupDate());
	        dto.setDropoffDate(reservation.getDropoffDate());
	        dto.setStatus(reservation.getStatus());

	        if (reservation.getUser() != null)
	            dto.setUserId(reservation.getUser().getUserId());

	        if (reservation.getCar() != null)
	            dto.setCarId(reservation.getCar().getCarId());

	        if (reservation.getRentalAgent() != null)
	            dto.setAgentId(reservation.getRentalAgent().getAgentId());

	        dtoList.add(dto);
	    }

	    return dtoList;
	}

	@Override
	public void deleteReservation(Long reservationId) {

	    reservationRepository.deleteById(reservationId);

	}
}