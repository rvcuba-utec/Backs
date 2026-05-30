package org.e2e.labe2e01.review.domain;

import lombok.RequiredArgsConstructor;
import org.e2e.labe2e01.review.infrastructure.ReviewRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public Review createReview(Review review) {
        if (review.getRating() < 0 || review.getRating() > 5) {
            throw new RuntimeException("La reseña debe de ser entre 0 o 5");
        }
        return reviewRepository.save(review);
    }

    public Review getReviewById(Long id) {
        return reviewRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Rating not found"));
    }

    public void deleteReview(Long id) {
        if (!reviewRepository.existsById(id)) {
            throw new IllegalArgumentException("Review not found");
        }
        reviewRepository.deleteById(id);
    }
}
