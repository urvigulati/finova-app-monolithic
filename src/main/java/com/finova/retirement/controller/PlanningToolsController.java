package com.finova.retirement.controller;

import com.finova.retirement.model.User;
import com.finova.retirement.model.RetirementAccount;
import com.finova.retirement.model.Contribution;
import com.finova.retirement.model.IncomeSource;
import com.finova.retirement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller for retirement planning tools and pages
 * Handles contributions management, income sources, and planning tools
 */
@Controller
public class PlanningToolsController {

    @Autowired
    private UserRepository userRepository;

    /**
     * Display retirement planning tools overview page
     * Based on screenshot 3 showing various planning tool icons
     */
    @GetMapping("/tools")
    public String planningTools(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        return "planning-tools";
    }

    /**
     * Display contributions management page
     * Based on screenshot 4 showing current and adjustable contributions
     */
    @GetMapping("/contributions")
    public String contributions(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));

        // Get or create sample contributions data
        List<Contribution> contributions = getSampleContributions();
        BigDecimal totalMonthly = contributions.stream()
            .map(Contribution::getMonthlyAmount)
            .filter(amount -> amount != null)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal totalAnnual = totalMonthly.multiply(new BigDecimal("12"));
        
        model.addAttribute("user", user);
        model.addAttribute("contributions", contributions);
        model.addAttribute("totalMonthly", String.format("$%,.0f", totalMonthly));
        model.addAttribute("totalAnnual", String.format("$%,.0f", totalAnnual));
        
        return "contributions";
    }

    /**
     * Handle contributions update
     */
    @PostMapping("/contributions/update")
    public String updateContributions(@RequestParam("preTaxPercentage") BigDecimal preTaxPercentage,
                                    @RequestParam("rothPercentage") BigDecimal rothPercentage,
                                    @RequestParam("effectiveDate") String effectiveDate,
                                    Authentication authentication,
                                    RedirectAttributes redirectAttributes) {
        // In a real application, you would save these to the database
        redirectAttributes.addFlashAttribute("message", "Contributions updated successfully!");
        return "redirect:/contributions";
    }

    /**
     * Display other retirement income sources page
     * Based on screenshot 5 showing various income sources like 401k, IRA, Pension
     */
    @GetMapping("/income-sources")
    public String incomeSources(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));

        // Get or create sample income sources
        List<IncomeSource> incomeSources = getSampleIncomeSources();
        BigDecimal totalProjectedIncome = incomeSources.stream()
            .map(IncomeSource::getProjectedMonthlyIncome)
            .filter(amount -> amount != null)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        model.addAttribute("user", user);
        model.addAttribute("incomeSources", incomeSources);
        model.addAttribute("totalProjectedIncome", String.format("$%,.0f", totalProjectedIncome));
        
        return "income-sources";
    }

    /**
     * Display retirement planning page with timeline and financial goals
     * Based on screenshot 6 showing Plan Your Retirement with timeline and goals forms
     */
    @GetMapping("/retirement-planner")
    public String retirementPlanner(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        model.addAttribute("currentAge", 42);
        model.addAttribute("targetRetirementAge", 65);
        model.addAttribute("yearsUntilRetirement", 23);
        model.addAttribute("expectedRetirementDuration", 25);
        model.addAttribute("desiredMonthlyIncome", 6200);
        model.addAttribute("expectedInflationRate", 3.0);
        model.addAttribute("expectedInvestmentReturn", 7.0);
        model.addAttribute("projectedBalance", "$1,847,320");
        model.addAttribute("projectedMonthlyIncome", "$6,965");
        
        return "retirement-planner";
    }

    /**
     * Handle retirement plan calculation
     */
    @PostMapping("/retirement-planner/calculate")
    public String calculateRetirementPlan(@RequestParam("currentAge") int currentAge,
                                         @RequestParam("targetRetirementAge") int targetRetirementAge,
                                         @RequestParam("expectedRetirementDuration") int expectedRetirementDuration,
                                         @RequestParam("desiredMonthlyIncome") BigDecimal desiredMonthlyIncome,
                                         @RequestParam("expectedInflationRate") BigDecimal expectedInflationRate,
                                         @RequestParam("expectedInvestmentReturn") BigDecimal expectedInvestmentReturn,
                                         Authentication authentication,
                                         RedirectAttributes redirectAttributes) {
        // In a real application, you would perform complex retirement calculations here
        redirectAttributes.addFlashAttribute("message", "Retirement plan calculated successfully!");
        return "redirect:/retirement-planner";
    }

    /**
     * Display Social Security Benefits Estimator
     * Based on screenshot 7 showing Social Security estimator with benefit amounts
     */
    @GetMapping("/social-security")
    public String socialSecurityEstimator(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        model.addAttribute("dateOfBirth", "15-05-1983");
        model.addAttribute("currentSalary", 78000);
        model.addAttribute("yearsOfWorkHistory", 20);
        model.addAttribute("claimAge", "Age 67 (Full Retirement Age)");
        
        // Sample benefit amounts at different ages
        model.addAttribute("benefitAt62", "$1,680");
        model.addAttribute("benefitAt67", "$2,400");
        model.addAttribute("benefitAt70", "$2,976");
        
        return "social-security";
    }

    /**
     * Handle Social Security benefits calculation
     */
    @PostMapping("/social-security/calculate")
    public String calculateSocialSecurityBenefits(@RequestParam("dateOfBirth") String dateOfBirth,
                                                  @RequestParam("currentSalary") BigDecimal currentSalary,
                                                  @RequestParam("yearsOfWorkHistory") int yearsOfWorkHistory,
                                                  @RequestParam("claimAge") String claimAge,
                                                  Authentication authentication,
                                                  RedirectAttributes redirectAttributes) {
        // In a real application, you would calculate SS benefits based on earnings history
        redirectAttributes.addFlashAttribute("message", "Social Security benefits calculated successfully!");
        return "redirect:/social-security";
    }

    /**
     * Display Investment Strategy page
     * Based on screenshot 8 showing portfolio allocation and investment strategy
     */
    @GetMapping("/investment-strategy")
    public String investmentStrategy(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        model.addAttribute("portfolioValue", "$106,965");
        model.addAttribute("currentStrategy", "Moderate Growth");
        model.addAttribute("riskLevel", "Moderate");
        
        // Asset allocation
        model.addAttribute("stocksPercentage", 65);
        model.addAttribute("stocksAmount", "$69,528");
        model.addAttribute("bondsPercentage", 30);
        model.addAttribute("bondsAmount", "$32,090");
        model.addAttribute("cashPercentage", 5);
        model.addAttribute("cashAmount", "$5,348");
        
        // Performance data
        model.addAttribute("returnPercentage", "+8.4%");
        model.addAttribute("contributions", "$7,800");
        model.addAttribute("totalGain", "$8,973");
        
        return "investment-strategy";
    }

    /**
     * Display Retirement Calculator with scenarios
     * Based on screenshot 9 showing calculator with what-if scenarios
     */
    @GetMapping("/retirement-calculator")
    public String retirementCalculator(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        
        // Current scenario data
        model.addAttribute("currentAge", 42);
        model.addAttribute("retirementAge", 65);
        model.addAttribute("currentSavings", 106965);
        model.addAttribute("monthlyContribution", 650);
        model.addAttribute("employerMatch", 325);
        model.addAttribute("expectedReturn", 7.0);
        
        // Current projection
        model.addAttribute("yearsToRetirement", 23);
        model.addAttribute("projectedBalance", "$1.85M");
        model.addAttribute("monthlyIncome", "$6,965");
        model.addAttribute("status", "On Track");
        
        // What-if scenarios
        model.addAttribute("scenarioA_contribution", "$780");
        model.addAttribute("scenarioA_balance", "$2,015,230");
        model.addAttribute("scenarioB_age", "63");
        model.addAttribute("scenarioB_balance", "$1,420,450");
        model.addAttribute("scenarioC_age", "67");
        model.addAttribute("scenarioC_balance", "$2,145,890");
        
        return "retirement-calculator";
    }

    /**
     * Display About Me profile page
     * Based on screenshot 10 showing personal and financial profile information
     */
    @GetMapping("/profile")
    public String profilePage(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        model.addAttribute("fullName", user.getDisplayName());
        model.addAttribute("email", user.getEmail() != null ? user.getEmail() : "chris.smith@email.com");
        model.addAttribute("phone", "(555) 123-4567");
        model.addAttribute("dateOfBirth", "15-05-1983");
        model.addAttribute("currentAge", 42);
        model.addAttribute("annualSalary", 78000);
        model.addAttribute("riskTolerance", "Moderate (Balanced)");
        model.addAttribute("employmentStatus", "Full-time Employee");
        model.addAttribute("yearsWithEmployer", 8);
        model.addAttribute("maritalStatus", "Married");
        
        return "profile";
    }

    /**
     * Handle profile updates
     */
    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam("fullName") String fullName,
                               @RequestParam("email") String email,
                               @RequestParam("phone") String phone,
                               @RequestParam("dateOfBirth") String dateOfBirth,
                               @RequestParam("annualSalary") BigDecimal annualSalary,
                               @RequestParam("riskTolerance") String riskTolerance,
                               @RequestParam("employmentStatus") String employmentStatus,
                               @RequestParam("yearsWithEmployer") int yearsWithEmployer,
                               @RequestParam("maritalStatus") String maritalStatus,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        // In a real application, you would save these updates to the database
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Update basic user info
        user.setEmail(email);
        userRepository.save(user);
        
        redirectAttributes.addFlashAttribute("message", "Profile updated successfully!");
        return "redirect:/profile";
    }

    /**
     * Display Contact Us & Support page
     * Based on screenshot 11 showing contact options and support resources
     */
    @GetMapping("/contact-support")
    public String contactSupport(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        model.addAttribute("phoneNumber", "1-800-FINOVA-123");
        model.addAttribute("supportEmail", "support@finova.com");
        model.addAttribute("operatingHours", "Monday - Friday, 8am - 8pm ET");
        model.addAttribute("chatStatus", "Online");
        
        return "contact-support";
    }

    /**
     * Display Privacy & How This Works page
     * Based on screenshot 12 showing privacy policy and calculator methodology
     */
    @GetMapping("/privacy-how-it-works")
    public String privacyHowItWorks(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        
        return "privacy-how-it-works";
    }

    /**
     * Create sample contributions for demo purposes
     */
    private List<Contribution> getSampleContributions() {
        List<Contribution> contributions = new ArrayList<>();
        
        // Pre-Tax Contribution
        Contribution preTax = new Contribution();
        preTax.setContributionType("pre_tax");
        preTax.setPercentage(new BigDecimal("8"));
        preTax.setMonthlyAmount(new BigDecimal("520"));
        preTax.setAnnualAmount(new BigDecimal("7800"));
        contributions.add(preTax);
        
        // Roth Contribution
        Contribution roth = new Contribution();
        roth.setContributionType("roth");
        roth.setPercentage(new BigDecimal("2"));
        roth.setMonthlyAmount(new BigDecimal("130"));
        roth.setAnnualAmount(new BigDecimal("1560"));
        contributions.add(roth);
        
        // Employer Match
        Contribution employerMatch = new Contribution();
        employerMatch.setContributionType("employer_match");
        employerMatch.setPercentage(new BigDecimal("5"));
        employerMatch.setMonthlyAmount(new BigDecimal("325"));
        employerMatch.setAnnualAmount(new BigDecimal("3900"));
        contributions.add(employerMatch);
        
        return contributions;
    }

    /**
     * Create sample income sources for demo purposes
     */
    private List<IncomeSource> getSampleIncomeSources() {
        List<IncomeSource> sources = new ArrayList<>();
        
        // 401k - Finova
        IncomeSource source1 = new IncomeSource();
        source1.setSourceType("401k");
        source1.setSourceName("401(k) - Finova");
        source1.setCurrentBalance(new BigDecimal("106965.67"));
        source1.setProjectedMonthlyIncome(new BigDecimal("2980"));
        source1.setProvider("Finova");
        sources.add(source1);
        
        // Traditional IRA - Fidelity
        IncomeSource source2 = new IncomeSource();
        source2.setSourceType("ira");
        source2.setSourceName("Traditional IRA - Fidelity");
        source2.setCurrentBalance(new BigDecimal("45230.00"));
        source2.setProjectedMonthlyIncome(new BigDecimal("1285"));
        source2.setProvider("Fidelity");
        sources.add(source2);
        
        // Pension
        IncomeSource source3 = new IncomeSource();
        source3.setSourceType("pension");
        source3.setSourceName("Pension (estimated monthly)");
        source3.setCurrentBalance(new BigDecimal("0"));
        source3.setProjectedMonthlyIncome(new BigDecimal("1850"));
        sources.add(source3);
        
        return sources;
    }
}
