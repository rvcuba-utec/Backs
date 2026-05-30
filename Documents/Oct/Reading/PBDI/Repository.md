> The *bridge* between the java code and the database (*The SQL queries*)

## Example Code

```java
package com.example.project.repository;

import com.example.project.model.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);

    Optional<Student> findById(Long id);
}
```

## JPA Repository

### Alternative Prefixes (What the method *does*)

```java
long countByName(String name);
boolean existsByEmail(String email);

// Deletes matching records (needs @Modifying + @Transactional in exams)
@Modifying @Transactional
int deleteByName(String name);
// ✅ Spring generates: DELETE FROM student WHERE name = ?
```

**Exam Tip:** `existsByEmail(...)` is heavily tested. It’s the clean way to validate duplicates before saving.

### Condition Keywords (How you *filter*)

```java
// AND / OR logic
List<Student> findByNameAndEmail(String name, String email);

// String matching
List<Student> findByNameContaining(String keyword);     // LIKE '%keyword%'
List<Student> findByNameStartingWith(String prefix);    // LIKE 'prefix%'
List<Student> findByNameEndingWith(String suffix);      // LIKE '%suffix'

// Numeric/Date comparisons
List<Student> findByIdGreaterThan(Long id);
List<Student> findByIdBetween(Long start, Long end);

// Null checks
List<Student> findByNameIsNull();
List<Student> findByNameIsNotNull();

// Collection matching
List<Student> findByIdIn(List<Long> ids);
```

**Exam Tip:** Keywords are **case-sensitive**. `Containing` works, `contains` or `CONTAINING` will fail at startup.

### When Naming Isn't Enough: `@Query`

If the query gets too long or requires `JOIN`, `GROUP BY`, or custom SQL, use `@Query`:

```java
import org.springframework.data.jpa.repository.Query;

@Query("SELECT s FROM Student s WHERE s.name LIKE %:keyword%")
List<Student> searchByName(@Param("keyword") String keyword);

// Native SQL (bypasses JPA, uses exact DB syntax)
@Query(value = "SELECT * FROM student WHERE email LIKE %?1%", nativeQuery = true)
List<Student> nativeSearchByEmail(String email);
```

### Your Updated Repository (Exam-Ready)

```java
public interface StudentRepository extends JpaRepository<Student, Long> {
    // You don't need findById(Long id) → JpaRepository already provides it
    
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
    List<Student> findByNameContainingIgnoreCase(String keyword);
}
```

**Why this matters for your exam:**

- Professors test if you know `existsBy...` for validation.
- They test if you know `Containing/StartingWith` for search features.
- They deduct points if you write `findById` when it’s already inherited.

## Auto-declared methods

When you extend `JpaRepository<Student, Long>`, you automatically inherit **all methods** from the Spring Data JPA inheritance chain. You **never** declare these in your exam. Spring generates them at runtime.

Here’s exactly what you get out-of-the-box, grouped by what you’ll actually use:

### CREATE / UPDATE

```java
Student save(Student entity)                // INSERT if id=null, UPDATE if id exists
List<Student> saveAll(Iterable<Student> e)  // Batch create/update
```

**Exam Tip:** `save()` handles both INSERT and UPDATE automatically. You don't need separate `create()` and `update()` methods.

### READ

```java
Optional<Student> findById(Long id)         // Fetch by primary key
List<Student> findAll()                     // Fetch all records
List<Student> findAll(Sort sort)            // Fetch all with ordering
Page<Student> findAll(Pageable pageable)    // Fetch with pagination (offset/limit)
List<Student> findAllById(Iterable<Long> ids) // Fetch multiple by IDs
```

**Exam Tip:** `findAll()` returns a `List` (not `Iterable`) in modern Spring Boot 3. Use `Pageable` when the exam asks for "pagination".

### EXISTS / COUNT

```java
boolean existsById(Long id)   // Returns true/false
long count()                  // Total row count
```

**Exam Tip:** `existsById()` is heavily tested for quick validation checks before expensive operations.

### DELETE

```java
void deleteById(Long id)              // Remove by primary key
void delete(Student entity)           // Remove by object
void deleteAll()                      // Clear entire table
void deleteAllInBatch()               // Efficient bulk delete
```

**Exam Tip:** `deleteAllInBatch()` is faster than `deleteAll()` because it uses a single `DELETE FROM` query instead of loading entities first.

### WHAT YOU **NEVER** DECLARE IN YOUR EXAM

```java
// ❌ WRONG: Redundant, causes warnings, loses points
Optional<Student> findById(Long id);
List<Student> findAll();
void deleteById(Long id);
```

If you write these, professors will deduct points because it shows you don't understand what `JpaRepository`already provides.

### WHEN TO DECLARE YOUR OWN METHODS

Only add methods for **business-specific queries** that don't match the list above:

```java
// Custom by naming convention
Optional<Student> findByEmail(String email);
boolean existsByEmail(String email);
List<Student> findByNameContainingIgnoreCase(String keyword);

// Custom by @Query (for complex logic)
@Query("SELECT s FROM Student s WHERE s.email = :email AND s.name IS NOT NULL")
Optional<Student> findActiveByEmail(@Param("email") String email);
```

---

📝 **Exam Reality:** You'll only ever write 2-4 custom methods per repository. The rest come free with `JpaRepository`.

Does this clarify exactly which methods are pre-declared so you can focus only on the custom ones?

When you're ready, say `"Next: Controller"` and we'll build the HTTP layer with `ResponseEntity`, status codes, and DTO validation using the same step-by-step format.