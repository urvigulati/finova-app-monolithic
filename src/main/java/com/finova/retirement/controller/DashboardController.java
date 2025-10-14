package com.finova.retirement.controller;

import com.finova.retirement.model.User;
import com.finova.retirement.model.RetirementAccount;
import com.finova.retirement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;

/**
 * Dashboard controller for the main retirement planning overview
 * Based on the dashboard UI showing retirement income projections, account balance, and status
 */
@Controller
public class DashboardController {

    @Autowired
    private UserRepository userRepository;

    /**
     * Display the main dashboard with retirement overview
     * Matches the dashboard design from screenshot 2 showing Chris Smith's retirement data
     */
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));

        // Get the primary retirement account (first one for simplicity)
        RetirementAccount primaryAccount = null;
        if (user.getAccounts() != null && !user.getAccounts().isEmpty()) {
            primaryAccount = user.getAccounts().get(0);
        } else {
            // Create a default account with sample data if none exists
            primaryAccount = createDefaultAccount(user);
        }

        // Add model attributes for the dashboard
        model.addAttribute("user", user);
        model.addAttribute("account", primaryAccount);
        model.addAttribute("estimatedMonthlyIncome", primaryAccount.getFormattedMonthlyIncome());
        model.addAttribute("estimatedMonthlyGoal", primaryAccount.getFormattedMonthlyGoal());
        model.addAttribute("currentBalance", primaryAccount.getFormattedBalance());
        model.addAttribute("status", primaryAccount.isOnTrack() ? "You are on track! ✓" : "Behind schedule");
        model.addAttribute("statusClass", primaryAccount.isOnTrack() ? "success" : "warning");

        return "dashboard";
    }

    /**
     * Create a default retirement account with sample data for demo purposes
     */
    private RetirementAccount createDefaultAccount(User user) {
        RetirementAccount account = new RetirementAccount();
        account.setAccountName("New York City Deferred Compensation 401(a) Plan");
        account.setAccountType("401a");
        account.setCurrentBalance(new BigDecimal("106965.67"));
        account.setEstimatedMonthlyIncome(new BigDecimal("6965"));
        account.setEstimatedMonthlyGoal(new BigDecimal("6210"));
        account.setStatus("on_track");
        account.setUser(user);
        
        return account;
    }
}
