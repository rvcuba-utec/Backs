package org.e2e.labe2e01.vehicle.domain;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.vehicle.infrastructure.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public Vehicle create(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public Vehicle getById(Long id) {
        return vehicleRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
    }

    public List<Vehicle> getAll() {
        return vehicleRepository.findAll();
    }

    public void delete(Long id) {
        vehicleRepository.deleteById(id);
    }
}
