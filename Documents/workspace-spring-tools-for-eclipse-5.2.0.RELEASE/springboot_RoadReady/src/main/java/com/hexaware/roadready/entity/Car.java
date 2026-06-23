package com.hexaware.roadready.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long carId;

    private String model;

    @Column(unique=true)
    private String registrationNumber;

    private double pricePerDay;

    private String availabilityStatus;

    private String fuelType;

    private String transmission;

    @ManyToOne
    @JoinColumn(name="brand_id")
    private Brand brand;

    @ManyToOne
    @JoinColumn(name="location_id")
    private Location location;

    @OneToMany(mappedBy="car", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    @OneToMany(mappedBy="car", cascade = CascadeType.ALL)
    private List<Review> reviews;

    @OneToMany(mappedBy="car", cascade = CascadeType.ALL)
    private List<Maintenance> maintenances;
}

