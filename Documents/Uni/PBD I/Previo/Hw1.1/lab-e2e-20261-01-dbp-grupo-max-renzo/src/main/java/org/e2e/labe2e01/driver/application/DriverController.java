package org.e2e.labe2e01.driver.application;

import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.driver.domain.Driver;
import org.e2e.labe2e01.driver.domain.DriverService;
import org.e2e.labe2e01.vehicle.domain.Vehicle;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/driver")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @GetMapping("/{id}")
    public Driver getDriver(@PathVariable Long id) {
        return driverService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Driver createDriver(@RequestBody Driver driver) {
        return driverService.save(driver);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDriver(@PathVariable Long id) {
        driverService.delete(id);
    }

    @PutMapping("/{id}")
    public Driver updateDriver(
        @PathVariable Long id,
        @RequestBody Driver driver
    ) {
        return driverService.update(id, driver);
    }

    @PatchMapping("/{id}/location")
    public Driver updateLocation(
        @PathVariable Long id,
        @RequestParam Double latitude,
        @RequestParam Double longitude
    ) {
        return driverService.updateLocation(id, latitude, longitude);
    }

    @PatchMapping("/{id}/car")
    public Driver updateCar(
        @PathVariable Long id,
        @RequestBody Vehicle vehicle
    ) {
        return driverService.updateCar(id, vehicle);
    }
}
