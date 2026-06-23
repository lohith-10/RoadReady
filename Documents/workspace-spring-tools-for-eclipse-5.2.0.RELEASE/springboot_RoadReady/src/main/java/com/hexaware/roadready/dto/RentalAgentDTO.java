package com.hexaware.roadready.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RentalAgentDTO {

    private String agentName;

    private String email;

    private String phone;

    private int experience;
}