> It is a java class that represents a database table

```java
package com.example.project.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // It's a model
@Table(name = "student") // The name of the table, for the postgres
@Data // Getters and Setters
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    public Student(String _name, String _email) {
        this.name = _name;
        this.email = _email;
    }
}
```

- `@Entity` means "*treat this as a database named 'student'*"
- `@Id` means *primary key*
- `@GeneratedValue` it's the logic to fill the Id's