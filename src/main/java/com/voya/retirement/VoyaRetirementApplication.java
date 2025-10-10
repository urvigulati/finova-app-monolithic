package com.voya.retirement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class for Finova Retirement Planning Application
 * 
 * This application provides a comprehensive retirement planning platform with:
 * - User authentication and session management
 * - Dashboard with retirement income projections
 * - Contribution management tools
 * - Multiple retirement income source tracking
 * - Retirement planning calculators and tools
 */
@SpringBootApplication
public class VoyaRetirementApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoyaRetirementApplication.class, args);
    }
}
