package com.finova.retirement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Authentication controller handling login and logout functionality
 * Based on the Finova Financial login page design from the UI screenshots
 */
@Controller
public class AuthController {

    /**
     * Display the login page
     * Matches the Finova Financial branded login form from screenshot 1
     */
    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                       @RequestParam(value = "logout", required = false) String logout,
                       Model model) {
        
        if (error != null) {
            model.addAttribute("error", "Invalid username or password");
        }
        
        if (logout != null) {
            model.addAttribute("message", "You have been logged out successfully");
        }
        
        return "login";
    }

    /**
     * Root path redirects to login for unauthenticated users or dashboard for authenticated
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }
}
