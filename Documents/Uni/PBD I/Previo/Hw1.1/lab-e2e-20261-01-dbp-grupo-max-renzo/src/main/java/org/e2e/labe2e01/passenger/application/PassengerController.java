package org.e2e.labe2e01.passenger.application;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.coordinate.domain.Coordinate;
import org.e2e.labe2e01.passenger.domain.Passenger;
import org.e2e.labe2e01.passenger.domain.PassengerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/passenger")
@RequiredArgsConstructor
public class PassengerController {

    private final PassengerService passengerService;

    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getPassenger(@PathVariable Long id) {
        return ResponseEntity.ok(passengerService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePassenger(@PathVariable Long id) {
        passengerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Passenger> addPassengerPlace(
        @PathVariable Long id,
        @RequestBody Coordinate coordinate
    ) {
        return ResponseEntity.ok(passengerService.addPlace(id, coordinate));
    }

    @GetMapping("/{id}/places")
    public ResponseEntity<List<Coordinate>> getPassengerPlaces(
        @PathVariable Long id
    ) {
        return ResponseEntity.ok(passengerService.getPlaces(id));
    }

    @DeleteMapping("/{id}/places/{coordinateId}")
    public ResponseEntity<Void> deletePassengerPlace(
        @PathVariable Long id,
        @PathVariable Long coordinateId
    ) {
        passengerService.deletePlace(id, coordinateId);
        return ResponseEntity.noContent().build();
    }
}
