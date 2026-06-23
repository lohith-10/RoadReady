package com.hexaware.roadready.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.PaymentDTO;
import com.hexaware.roadready.entity.Payment;
import com.hexaware.roadready.entity.Reservation;
import com.hexaware.roadready.repository.PaymentRepository;
import com.hexaware.roadready.repository.ReservationRepository;
import com.hexaware.roadready.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Override
    public PaymentDTO addPayment(PaymentDTO dto) {

        Reservation reservation = reservationRepository.findById(dto.getReservationId())
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        Payment payment = new Payment();

        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setPaymentStatus(dto.getPaymentStatus());
        payment.setPaymentDate(dto.getPaymentDate());

        payment.setReservation(reservation);

        Payment savedPayment = paymentRepository.save(payment);

        PaymentDTO responseDto = new PaymentDTO();

        responseDto.setAmount(savedPayment.getAmount());
        responseDto.setPaymentMethod(savedPayment.getPaymentMethod());
        responseDto.setPaymentStatus(savedPayment.getPaymentStatus());
        responseDto.setPaymentDate(savedPayment.getPaymentDate());
        responseDto.setReservationId(savedPayment.getReservation().getReservationId());

        return responseDto;
    }

    @Override
    public PaymentDTO updatePayment(Long paymentId, PaymentDTO dto) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        Reservation reservation = reservationRepository.findById(dto.getReservationId())
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setPaymentStatus(dto.getPaymentStatus());
        payment.setPaymentDate(dto.getPaymentDate());

        payment.setReservation(reservation);

        Payment updatedPayment = paymentRepository.save(payment);

        PaymentDTO responseDto = new PaymentDTO();

        responseDto.setAmount(updatedPayment.getAmount());
        responseDto.setPaymentMethod(updatedPayment.getPaymentMethod());
        responseDto.setPaymentStatus(updatedPayment.getPaymentStatus());
        responseDto.setPaymentDate(updatedPayment.getPaymentDate());
        responseDto.setReservationId(updatedPayment.getReservation().getReservationId());

        return responseDto;
    }

    @Override
    public PaymentDTO getPaymentById(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        PaymentDTO dto = new PaymentDTO();

        dto.setAmount(payment.getAmount());
        dto.setPaymentMethod(payment.getPaymentMethod());
        dto.setPaymentStatus(payment.getPaymentStatus());
        dto.setPaymentDate(payment.getPaymentDate());

        if (payment.getReservation() != null) {
            dto.setReservationId(payment.getReservation().getReservationId());
        }

        return dto;
    }

    @Override
    public List<PaymentDTO> getAllPayments() {

        List<Payment> payments = paymentRepository.findAll();

        List<PaymentDTO> dtoList = new ArrayList<>();

        for (Payment payment : payments) {

            PaymentDTO dto = new PaymentDTO();

            dto.setAmount(payment.getAmount());
            dto.setPaymentMethod(payment.getPaymentMethod());
            dto.setPaymentStatus(payment.getPaymentStatus());
            dto.setPaymentDate(payment.getPaymentDate());

            if (payment.getReservation() != null) {
                dto.setReservationId(payment.getReservation().getReservationId());
            }

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public void deletePayment(Long paymentId) {

        paymentRepository.deleteById(paymentId);

    }

}