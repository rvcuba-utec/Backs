package com.example.parcialdbp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.TimeZoneColumn;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.ZonedDateTime;
import java.util.Date;

@Entity
@Table(name = "clubs")
@Getter
@Setter
@NoArgsConstructor
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "club_id", nullable = false)
    private Club club_;

    @Column(unique = true, nullable = false)
    private String title;

    @Column(unique = true, nullable = false)
    private String description;

    @TimeZoneColumn
    @Column(unique = true, nullable = false)
    private ZonedDateTime EventDate;

    @Column(unique = true, nullable = false)
    private String location;

    @Column(unique = true, nullable = false)
    private Integer capacity = 0;

    @Column(unique = true, nullable = false)
    private Integer registeredCount = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusE status;








}
