package com.example.parcialdbp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.TimeZoneColumn;

import java.time.ZonedDateTime;

@Entity
@Table(name = "clubs")
@Getter
@Setter
@NoArgsConstructor

public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "userId", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "eventId", nullable = false)
    private Event event;

    @TimeZoneColumn
    @Column(unique = true, nullable = false)
    private ZonedDateTime registeredAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusA status;


}
