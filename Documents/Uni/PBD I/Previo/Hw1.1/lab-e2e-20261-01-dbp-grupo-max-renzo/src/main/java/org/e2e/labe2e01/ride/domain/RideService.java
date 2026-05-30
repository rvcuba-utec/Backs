package org.e2e.labe2e01.ride.domain;

import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.driver.domain.Driver;
import org.e2e.labe2e01.driver.domain.DriverService;
import org.e2e.labe2e01.ride.infrastructure.RideRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final DriverService driverService;

    public Ride save(Ride ride) {
        return rideRepository.save(ride);
    }

    @Transactional
    public Ride assignDriver(Long rideId, Long driverId) {
        Ride ride = rideRepository
            .findById(rideId)
            .orElseThrow(() -> new RuntimeException("Ride not found"));
        Driver driver = driverService.getById(driverId);
        ride.setDriver(driver);
        ride.setStatus(Status.ACCEPTED);
        return rideRepository.save(ride);
    }

    @Transactional
    public void deleteRide(Long id) {
        if (!rideRepository.existsById(id)) {
            throw new RuntimeException("Ride not found");
        }
        rideRepository.deleteById(id);
    }

    @Transactional
    public Ride updateRide(Long id) {
        Ride ride = rideRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Ride not found"));
        ride.setStatus(Status.CANCELLED);
        return rideRepository.save(ride);
    }

    public Page<Ride> getRidesByPassenger(Long passengerId, Pageable pageable) {
        // Asegúrate de que tu RideRepository tenga el método findByPassengerId
        return rideRepository.findByPassengerId(passengerId, pageable);
    }
}
