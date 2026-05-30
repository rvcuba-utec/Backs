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

## Relations between other classes

### Unidirectional Relations

- `fetch = FetchType.LAZY` means that if there is not necessity to find the other part of the relation, don’t find it.
- `JoinColumn(name = “user_id“)` means that the entity that gets the connection will have as a foreign key the `“user_id"`, with the Id of the model.

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "user_id")
private User seller;
```

### Bidirectional Relations

- `mappedBy` means who mapped the relation (who has the `user_id`, or who has the one in the relation), also that `seller`
- `cascade = CascadeType.ALL` means that wathever happens to the parent happens to the kid
  - **PERSIST**: Si guardas un `User` nuevo que tiene una lista de `Sales`, JPA guardará automáticamente todas esas ventas en la base de datos.
  - **REMOVE**: Si borras al `User`, **se borran todas sus ventas** automáticamente. (Ten cuidado con esto en un sistema contable; ¡podrías borrar el historial financiero por error!).
  - **MERGE**: Si actualizas los datos del `User`, también se actualizan los cambios realizados en sus `Sales`.

```java
@OneToMany(mappedBy = "seller", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
private List<Sale> sales = new ArrayList<>();
```