package com.example.parcialdbp.repository;

import com.example.parcialdbp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findUserById(Long UserId, Pageable p);

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    java.util.Optional<User> findByUsername(String username);
}
