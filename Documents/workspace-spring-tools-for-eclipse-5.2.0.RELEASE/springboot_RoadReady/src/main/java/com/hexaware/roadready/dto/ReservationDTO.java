package com.hexaware.roadready.dto;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {

    private LocalDate pickupDate;

    private LocalDate dropoffDate;

    private String status;

    private Long userId;

    private Long carId;

    private Long agentId;
}