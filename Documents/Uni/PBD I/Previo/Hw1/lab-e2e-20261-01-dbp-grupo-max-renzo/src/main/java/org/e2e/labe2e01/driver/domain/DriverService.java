package org.e2e.labe2e01.driver.domain;

import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.coordinate.domain.Coordinate;
import org.e2e.labe2e01.coordinate.infrastructure.CoordinateRepository;
import org.e2e.labe2e01.driver.infrastructure.DriverRepository;
import org.e2e.labe2e01.vehicle.domain.Vehicle;
import org.e2e.labe2e01.vehicle.infrastructure.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class DriverService {

    private final DriverRepository driverRepository;
    private final CoordinateRepository coordinateRepository;
    private final VehicleRepository vehicleRepository;

    public Driver getById(Long id) {
        return driverRepository
            .findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Driver not found")
            );
    }

    public Driver save(Driver driver) {
        return driverRepository.save(driver);
    }

    public void delete(Long id) {
        if (!driverRepository.existsById(id)) {
            throw new IllegalArgumentException("Driver not found");
        }
        driverRepository.deleteById(id);
    }

    public Driver update(Long id, Driver newDriver) {
        Driver driver = getById(id);
        driver.setFirstName(newDriver.getFirstName());
        driver.setLastName(newDriver.getLastName());
        driver.setPassword(newDriver.getPassword());
        driver.setPhoneNumber(newDriver.getPhoneNumber());
        driver.setEmail(newDriver.getEmail());
        driver.setCategory(newDriver.getCategory());
        driver.setVehicle(newDriver.getVehicle());
        return driverRepository.save(driver);
    }

    public Driver updateLocation(Long id, Double latitude, Double longitude) {
        Driver driver = getById(id);
        Coordinate coordinate = new Coordinate(latitude, longitude);
        coordinateRepository.save(coordinate);
        driver.setCoordinate(coordinate);
        return driverRepository.save(driver);
    }

    public Driver updateCar(Long id, Vehicle vehicle) {
        Driver driver = getById(id);
        driver.setVehicle(vehicle);
        return driverRepository.save(driver);
    }
}
