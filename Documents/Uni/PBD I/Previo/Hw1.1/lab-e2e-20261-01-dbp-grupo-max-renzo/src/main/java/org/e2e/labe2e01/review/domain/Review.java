package org.e2e.labe2e01.review.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.e2e.labe2e01.ride.domain.Ride;
import org.e2e.labe2e01.user.domain.User;
import lombok.RequiredArgsConstructor;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
@Table(name = "review")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Integer rating;

    @ManyToOne
    @JoinColumn(name="author_id")
    private User author;

    @OneToOne
    @JoinColumn(name="ride_id", unique = true, nullable = false)
    private Ride ride;

    @ManyToOne
    @JoinColumn(name="target_id")
    private User target;

    @Column(nullable = false)
    private String comment;
}

