package com.hexaware.roadready.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locationId;

    private String city;

    private String state;

    private String address;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL)
    private List<Car> cars;
}