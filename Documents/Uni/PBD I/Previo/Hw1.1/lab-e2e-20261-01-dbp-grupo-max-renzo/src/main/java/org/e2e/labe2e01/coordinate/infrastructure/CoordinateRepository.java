package org.e2e.labe2e01.coordinate.infrastructure;

import java.util.Optional;
import org.e2e.labe2e01.coordinate.domain.Coordinate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoordinateRepository extends JpaRepository<Coordinate, Long> {
    Optional<Coordinate> findByLatitudeAndLongitude(
        Double latitude,
        Double longitude
    );
}
