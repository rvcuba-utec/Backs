package com.example.project.config;

import com.example.project.security.JwtRequestFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@EnableAsync // <--- IMPORTANTE para procesamiento asíncrono
public class SecurityConfig {

    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth ->
                auth
                    .requestMatchers("/auth/**")
                    .permitAll()
                    .requestMatchers("/h2-console/**")
                    .permitAll() // para depuración
                    .anyRequest()
                    .authenticated()
            )
            .headers(headers -> headers.frameOptions(frame -> frame.disable())) // H2 console
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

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
