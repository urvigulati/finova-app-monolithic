package com.finova.retirement.config;

import com.finova.retirement.model.User;
import com.finova.retirement.model.RetirementAccount;
import com.finova.retirement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Data initialization component that creates sample users and retirement accounts
 * for demonstration purposes when the application starts
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if users already exist to avoid duplicates
        if (userRepository.count() == 0) {
            initializeUsers();
        }
    }

    private void initializeUsers() {
        // Create demo user (similar to login screenshot)
        User demoUser = new User();
        demoUser.setUsername("demo");
        demoUser.setPassword(passwordEncoder.encode("password"));
        demoUser.setFirstName("Demo");
        demoUser.setLastName("User");
        demoUser.setEmail("demo@example.com");
        userRepository.save(demoUser);

        // Create Chris Smith user (similar to dashboard screenshot)
        User chrisSmith = new User();
        chrisSmith.setUsername("chris.smith");
        chrisSmith.setPassword(passwordEncoder.encode("password"));
        chrisSmith.setFirstName("Chris");
        chrisSmith.setLastName("Smith");
        chrisSmith.setEmail("chris.smith@example.com");
        userRepository.save(chrisSmith);

        // Create sample retirement account for Chris Smith
        RetirementAccount chrisAccount = new RetirementAccount();
        chrisAccount.setAccountName("New York City Deferred Compensation 401(a) Plan");
        chrisAccount.setAccountType("401a");
        chrisAccount.setCurrentBalance(new BigDecimal("106965.67"));
        chrisAccount.setEstimatedMonthlyIncome(new BigDecimal("6965"));
        chrisAccount.setEstimatedMonthlyGoal(new BigDecimal("6210"));
        chrisAccount.setStatus("on_track");
        chrisAccount.setAsOfDate(LocalDate.of(2025, 1, 30));
        chrisAccount.setUser(chrisSmith);
        
        // Note: We would normally save this through a RetirementAccountRepository
        // For simplicity, we'll let the dashboard controller create it on-the-fly

        System.out.println("=================================================");
        System.out.println("Sample users created for Finova Retirement App:");
        System.out.println("Username: demo, Password: password");
        System.out.println("Username: chris.smith, Password: password");
        System.out.println("=================================================");
        System.out.println("Access the application at: http://localhost:8080");
        System.out.println("=================================================");
    }
}
