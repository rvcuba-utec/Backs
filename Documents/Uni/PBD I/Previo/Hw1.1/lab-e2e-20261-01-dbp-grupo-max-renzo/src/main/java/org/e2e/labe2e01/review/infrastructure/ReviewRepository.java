package org.e2e.labe2e01.review.infrastructure;

import java.util.List;
import org.e2e.labe2e01.review.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByRating(Integer rating);

    List<Review> findByAuthorId(Long authorId);

    Long countByAuthorId(Long authorId);
}
