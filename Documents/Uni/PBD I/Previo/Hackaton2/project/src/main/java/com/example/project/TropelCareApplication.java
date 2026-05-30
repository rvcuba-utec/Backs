package com.example.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class TropelCareApplication {

    public static void main(String[] args) {
        SpringApplication.run(TropelCareApplication.class, args);
    }
}
