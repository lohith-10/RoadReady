package com.hexaware.roadready.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CarDTO {

    private String model;

    private String registrationNumber;

    private double pricePerDay;

    private String availabilityStatus;

    private String fuelType;

    private String transmission;

    private Long brandId;

    private Long locationId;
}