package org.e2e.labe2e01.ride.domain;

import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.driver.domain.Driver;
import org.e2e.labe2e01.driver.infrastructure.DriverRepository;
import org.e2e.labe2e01.ride.infrastructure.RideRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class RideService {

    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;

    public Ride create(Ride ride) {
        return rideRepository.save(ride);
    }

    public Page<Ride> getRidesByPassenger(Long passengerId, Pageable pageable) {
        return rideRepository.findByPassengerId(passengerId, pageable);
    }

    public Ride updateStatus(Long id, Status status) {
        Ride ride = rideRepository
            .findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Ride not found"));
        ride.setStatus(status);
        return rideRepository.save(ride);
    }

    public Ride assignDriver(Long rideId, long driverId) {
        Ride ride = rideRepository
            .findById(rideId)
            .orElseThrow(() -> new IllegalArgumentException("Ride not found"));
        Driver driver = driverRepository
            .findById(driverId)
            .orElseThrow(() ->
                new IllegalArgumentException("Driver not found")
            );
        ride.setDriver(driver);
        return rideRepository.save(ride);
    }
}
