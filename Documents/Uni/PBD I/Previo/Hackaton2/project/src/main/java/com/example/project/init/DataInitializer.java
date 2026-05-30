package com.example.project.init;

import com.example.project.entity.Guardian;
import com.example.project.repository.GuardianRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final GuardianRepository guardianRepository;

    @Value("${app.admin.display-name}")
    private String adminName;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.notification-email}")
    private String adminNotificationEmail;

    @Override
    public void run(String... args) {
        if (!guardianRepository.existsByEmail(adminEmail)) {
            Guardian admin = Guardian.builder()
                .displayName(adminName)
                .email(adminEmail)
                .notificationEmail(adminNotificationEmail)
                .build();
            guardianRepository.save(admin);
            log.info("✅ Admin guardian creado: {}", adminEmail);
        } else {
            log.info("ℹ️ Admin guardian ya existe.");
        }
    }
}
