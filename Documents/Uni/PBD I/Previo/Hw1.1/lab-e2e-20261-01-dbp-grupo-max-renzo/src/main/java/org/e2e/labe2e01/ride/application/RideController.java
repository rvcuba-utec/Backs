package org.e2e.labe2e01.ride.application;

import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.ride.domain.Ride;
import org.e2e.labe2e01.ride.domain.RideService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ride")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PostMapping
    public ResponseEntity<Ride> bookRide(@RequestBody Ride ride) {
        Ride saved = rideService.save(ride);
        return ResponseEntity.status(201).body(saved);
    }

    @PatchMapping("/{rideId}/assign/{driverId}")
    public ResponseEntity<Ride> assignDriver(
        @PathVariable Long rideId,
        @PathVariable Long driverId
    ) {
        Ride updated = rideService.assignDriver(rideId, driverId);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRide(@PathVariable Long id) {
        rideService.deleteRide(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{passengerId}")
    public ResponseEntity<Page<Ride>> getRidesByUser(
        @PathVariable Long passengerId,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        Page<Ride> rides = rideService.getRidesByPassenger(
            passengerId,
            PageRequest.of(page, size)
        );
        return ResponseEntity.ok(rides);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Ride> updateRide(@PathVariable Long id) {
        Ride updated = rideService.updateRide(id);
        return ResponseEntity.ok(updated);
    }
}
