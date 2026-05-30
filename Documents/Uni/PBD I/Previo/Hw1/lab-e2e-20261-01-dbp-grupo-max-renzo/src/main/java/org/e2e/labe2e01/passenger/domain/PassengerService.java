package org.e2e.labe2e01.passenger.domain;

import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.coordinate.domain.Coordinate;
import org.e2e.labe2e01.coordinate.infrastructure.CoordinateRepository;
import org.e2e.labe2e01.passenger.infrastructure.PassengerRepository;
import org.e2e.labe2e01.userLocations.domain.UserLocation;
import org.e2e.labe2e01.userLocations.infrastructure.UserLocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PassengerService {

    private final PassengerRepository passengerRepository;
    private final CoordinateRepository coordinateRepository;
    private final UserLocationRepository userLocationRepository;

    public Passenger findById(Long id) {
        return passengerRepository
            .findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Passenger not found")
            );
    }

    public void delete(Long id) {
        if (!passengerRepository.existsById(id)) {
            throw new IllegalArgumentException("Passenger not found");
        }
        passengerRepository.deleteById(id);
    }

    public Passenger updateLocation(Long id, Coordinate coordinate) {
        Passenger passenger = findById(id);
        coordinateRepository.save(coordinate);
        passenger.setCoordinate(coordinate);
        return passengerRepository.save(passenger);
    }

    public List<Coordinate> getPlaces(Long id) {
        Passenger passenger = findById(id);
        List<Coordinate> coordinates = new ArrayList<>();
        for (UserLocation place : passenger.getPlaces()) {
            coordinates.add(place.getCoordinate());
        }
        return coordinates;
    }

    public void deletePlace(Long passengerId, Long coordinateId) {
        UserLocation place = userLocationRepository
            .findByPassengerIdAndCoordinateId(passengerId, coordinateId)
            .orElseThrow(() -> new IllegalArgumentException("Place not found"));
        place.getPassenger().getPlaces().remove(place); // also passengerRepository.save(place.getPassenger());
    }
}
