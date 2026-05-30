package model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private LocalDate birthday;
    private Double hourlyWage;

    @Transient // Marked transient since connections are excluded for now
    private List<Course> courses;

    aprivate List<Armor> juan;

    // Constructors from UML
    public Teacher() {}

    public Teacher(
        String firstName,
        String lastName,
        Double hourlyWage,
        String email,
        LocalDate birthday
    ) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.hourlyWage = hourlyWage;
        this.email = email;
        this.birthday = birthday;
    }
}
