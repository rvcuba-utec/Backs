package com.example.project.config;

import com.example.project.security.JwtRequestFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity // Importante para habilitar la seguridad web
@EnableMethodSecurity // ESTA ES LA CLAVE: Permite usar @PreAuthorize en tus controllers
public class SecurityConfig {

    @Bean
    @Lazy
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Correcto para APIs con JWT
            .authorizeHttpRequests(
                auth ->
                    auth
                        .requestMatchers("/auth/**")
                        .permitAll() // Público
                        .anyRequest()
                        .authenticated() // Protegido
            )
            .sessionManagement(
                session ->
                    session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS
                    ) //
            );

        // Tu filtro debe ir aquí para interceptar el token antes de que Spring pida usuario/pass
        http.addFilterBefore(
            jwtRequestFilter,
            UsernamePasswordAuthenticationFilter.class
        );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(
        com.example.project.repository.UserRepository userRepository
    ) {
        return username ->
            userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                    new org.springframework.security.core.userdetails.UsernameNotFoundException(
                        "Usuario no encontrado: " + username
                    )
                );
    }
}
