package org.e2e.labe2e01.ride.domain;

import jakarta.persistence.*;
import java.time.ZonedDateTime;
import lombok.*;
import org.e2e.labe2e01.coordinate.domain.Coordinate;
import org.e2e.labe2e01.driver.domain.Driver;
import org.e2e.labe2e01.passenger.domain.Passenger;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.REQUESTED;

    private ZonedDateTime departureDate;
    private ZonedDateTime arrivalDate;

    @Column(nullable = false)
    private String destinationName;

    @Column(nullable = false)
    private String originName;

    @Column(nullable = false)
    private Double price;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Coordinate originCoordinates;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Coordinate destinationCoordinates;
}
