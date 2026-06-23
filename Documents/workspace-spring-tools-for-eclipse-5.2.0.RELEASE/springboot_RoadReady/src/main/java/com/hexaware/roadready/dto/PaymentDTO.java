package com.hexaware.roadready.dto;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDTO {

    private double amount;

    private String paymentMethod;

    private String paymentStatus;

    private LocalDate paymentDate;

    private Long reservationId;

}