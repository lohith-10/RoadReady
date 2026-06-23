package com.hexaware.roadready.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RentalAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long agentId;

    private String agentName;

    private String email;

    private String phone;

    private int experience;

    @OneToMany(mappedBy="rentalAgent", cascade = CascadeType.ALL)
    private List<Reservation> reservations;
}