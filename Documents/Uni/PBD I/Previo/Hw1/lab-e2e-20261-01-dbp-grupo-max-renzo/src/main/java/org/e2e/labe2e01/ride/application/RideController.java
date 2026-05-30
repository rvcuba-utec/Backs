package org.e2e.labe2e01.ride.application;

import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.ride.domain.Ride;
import org.e2e.labe2e01.ride.domain.RideService;
import org.e2e.labe2e01.ride.domain.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ride")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PostMapping
    public ResponseEntity<Ride> create(@RequestBody Ride ride) {
        return ResponseEntity.status(201).body(rideService.create(ride));
    }

    @GetMapping("/{passengerId}")
    public ResponseEntity<Page<Ride>> getByPassenger(
        @PathVariable Long passengerId,
        Pageable pageable
    ) {
        return ResponseEntity.ok(
            rideService.getRidesByPassenger(passengerId, pageable)
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Ride> updateStatus(
        @PathVariable Long id,
        @RequestParam Status status
    ) {
        return ResponseEntity.ok(rideService.updateStatus(id, status));
    }

    @PatchMapping("/{id}/driver")
    public ResponseEntity<Ride> assignDriver(
        @PathVariable Long id,
        @RequestParam Long driverId
    ) {
        return ResponseEntity.ok(rideService.assignDriver(id, driverId));
    }
}
