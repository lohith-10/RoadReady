package com.hexaware.roadready.dto;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceDTO {

    private String description;

    private double cost;

    private LocalDate maintenanceDate;

    private Long carId;

}