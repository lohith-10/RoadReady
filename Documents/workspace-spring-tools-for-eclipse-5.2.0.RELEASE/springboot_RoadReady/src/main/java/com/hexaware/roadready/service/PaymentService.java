package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.PaymentDTO;

public interface PaymentService {

    PaymentDTO addPayment(PaymentDTO dto);

    PaymentDTO updatePayment(Long paymentId, PaymentDTO dto);

    PaymentDTO getPaymentById(Long paymentId);

    List<PaymentDTO> getAllPayments();

    void deletePayment(Long paymentId);

}