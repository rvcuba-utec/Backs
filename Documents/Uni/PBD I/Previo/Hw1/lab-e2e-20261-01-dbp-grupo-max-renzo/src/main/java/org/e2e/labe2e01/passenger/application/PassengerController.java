package org.e2e.labe2e01.passenger.application;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.coordinate.domain.Coordinate;
import org.e2e.labe2e01.passenger.domain.Passenger;
import org.e2e.labe2e01.passenger.domain.PassengerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/passenger")
@RequiredArgsConstructor
public class PassengerController {

    private final PassengerService passengerService;

    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getById(@PathVariable Long id) {
        return ResponseEntity.ok(passengerService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        passengerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/location")
    public ResponseEntity<Passenger> updateLocation(
        @PathVariable Long id,
        @RequestBody Coordinate coordinate
    ) {
        return ResponseEntity.ok(
            passengerService.updateLocation(id, coordinate)
        );
    }

    @GetMapping("/{id}/places")
    public ResponseEntity<List<Coordinate>> getPlaces(@PathVariable Long id) {
        return ResponseEntity.ok(passengerService.getPlaces(id));
    }

    @DeleteMapping("/{id}/places/{coordinateId}")
    public ResponseEntity<Void> deletePlace(
        @PathVariable Long id,
        @PathVariable Long coordinateId
    ) {
        passengerService.deletePlace(id, coordinateId);
        return ResponseEntity.noContent().build();
    }
}
