package org.e2e.labe2e01.vehicle.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;
    private Integer fabricationYear;
    private Integer capacity;

    @Column(nullable = false, unique = true)
    private String licensePlate;
}
