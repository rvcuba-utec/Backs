package org.e2e.labe2e01.driver.domain;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.coordinate.domain.Coordinate;
import org.e2e.labe2e01.coordinate.infrastructure.CoordinateRepository;
import org.e2e.labe2e01.driver.infrastructure.DriverRepository;
import org.e2e.labe2e01.vehicle.domain.Vehicle;
import org.e2e.labe2e01.vehicle.infrastructure.VehicleRepository;
import org.springframework.stereotype.Service;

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
            .orElseThrow(() -> new RuntimeException("Conductor no encontrado"));
    }

    public Driver save(Driver driver) {
        return driverRepository.save(driver);
    }

    public void delete(Long id) {
        driverRepository.deleteById(id);
    }

    public Driver update(Long id, Driver driverDetails) {
        Driver driver = getById(id);
        driver.setFirstName(driverDetails.getFirstName());
        driver.setLastName(driverDetails.getLastName());
        driver.setEmail(driverDetails.getEmail());
        return driverRepository.save(driver);
    }

    public Driver updateLocation(Long id, Double latitude, Double longitude) {
        Driver driver = getById(id);

        Coordinate coordinate = new Coordinate();
        coordinate.setLatitude(latitude);
        coordinate.setLongitude(longitude);

        coordinate = coordinateRepository.save(coordinate);

        driver.setCoordinate(coordinate);
        return driverRepository.save(driver);
    }

    public Driver updateCar(Long id, Vehicle vehicle) {
        Driver driver = getById(id);

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        driver.setVehicle(savedVehicle);
        return driverRepository.save(driver);
    }
}
