package org.e2e.labe2e01.userLocations.infrastructure;

import java.util.Optional;
import org.e2e.labe2e01.userLocations.domain.PassengerCoordinateId;
import org.e2e.labe2e01.userLocations.domain.UserLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserLocationRepository
    extends JpaRepository<UserLocation, PassengerCoordinateId>
{
    Optional<UserLocation> findByPassengerIdAndCoordinateId(
        Long passengerId,
        Long coordinateId
    );
}
