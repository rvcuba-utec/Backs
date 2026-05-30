package org.e2e.labe2e01.passenger.domain;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.coordinate.domain.Coordinate;
import org.e2e.labe2e01.passenger.infrastructure.PassengerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PassengerService {

    private final PassengerRepository passengerRepository;

    public Passenger getById(Long id) {
        return passengerRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Pasajero no encontrado"));
    }

    public void delete(Long id) {
        passengerRepository.deleteById(id);
    }

    public List<Coordinate> getPlaces(Long id) {
        Passenger passenger = getById(id);
        return passenger.getPlacesList();
    }

    @Transactional
    public Passenger addPlace(Long id, Coordinate coordinate) {
        Passenger passenger = getById(id);

        String defaultDescription = "Saved Place";

        passenger.addPlace(coordinate, defaultDescription);

        return passengerRepository.save(passenger);
    }

    @Transactional
    public void deletePlace(Long id, Long coordinateId) {
        Passenger passenger = getById(id);

        Coordinate tempCoordinate = new Coordinate();
        tempCoordinate.setId(coordinateId);

        passenger.removePlace(tempCoordinate);

        passengerRepository.save(passenger);
    }
}
