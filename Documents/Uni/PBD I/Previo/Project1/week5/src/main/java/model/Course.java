package model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Integer creditNumber;
    private Integer weeklyHours;

    @Transient
    private Teacher teacher;

    @Transient
    private List<Student> students;

    // Constructors from UML
    public Course() {}

    public Course(String name, Integer creditNumber, Integer weeklyHours) {
        this.name = name;
        this.creditNumber = creditNumber;
        this.weeklyHours = weeklyHours;
    }
}
