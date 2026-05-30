package org.e2e.labe2e01.vehicle.infrastructure;

import java.util.List;
import java.util.Optional;
import org.e2e.labe2e01.vehicle.domain.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Optional<Vehicle> findByLicensePlate(String licensePlate);

    List<Vehicle> findAllByBrand(String brand);
}
