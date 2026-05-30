package com.example.project.model;

import com.example.project.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Collection;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    @Enumerated(EnumType.STRING)
    private Role role;

    private String branch;

    // 1. Este es el método que te está dando el error
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Spring Security necesita los roles con el prefijo "ROLE_"
        return List.of(new SimpleGrantedAuthority("ROLE_" + this.role.name()));
    }

    // 2. ¿La cuenta ha expirado? (True = No)
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    // 3. ¿La cuenta está bloqueada? (True = No)
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    // 4. ¿La contraseña ha expirado? (True = No)
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    // 5. ¿El usuario está activo? (True = Sí)
    @Override
    public boolean isEnabled() {
        return true;
    }
}
