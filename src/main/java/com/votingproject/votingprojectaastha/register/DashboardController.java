package com.votingproject.votingprojectaastha.register;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DashboardController {

    @Autowired
    private VoteService voteService;

    @Autowired
    private RegisterService service;

    @GetMapping("/dashboard")
    public String dashboardPage(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            model.addAttribute("message", "Please login to access the dashboard.");
            return "login";
        }

        Register user = service.getUserById(userId);
        if (user == null) {
            model.addAttribute("message", "User not found.");
            return "login";
        }

        // Check if the user is under 18
        if (user.getAge() < 18) {
            model.addAttribute("message", "You are not eligible to vote as your age is below 18.");
            return "dashboard"; // Redirect to dashboard with eligibility message
        }

        String district = user.getDistrict();
        if ("Delhi".equalsIgnoreCase(district)) {
            model.addAttribute("level1Votes", voteService.getVotes("Level1"));
            model.addAttribute("level2Votes", voteService.getVotes("Level2"));
            model.addAttribute("level3Votes", voteService.getVotes("Level3"));
            model.addAttribute("message", "Welcome to the Delhi Dashboard!");
            return "dashboard-delhi"; // New Delhi dashboard page
        } else if ("Mumbai".equalsIgnoreCase(district)) {
            model.addAttribute("level4Votes", voteService.getVotes("Level4"));
            model.addAttribute("level5Votes", voteService.getVotes("Level5"));
            model.addAttribute("level6Votes", voteService.getVotes("Level6"));
            model.addAttribute("message", "Welcome to the Mumbai Dashboard!");
            return "dashboard-mumbai"; // New Mumbai dashboard page
        } else {
            model.addAttribute("message", "District not recognized.");
            return "login";
        }
    }

    @PostMapping("/vote")
    public String vote(@RequestParam String level, HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            model.addAttribute("message", "Please login to vote.");
            return "login";
        }

        Register user = service.getUserById(userId);

        // Check if the user is under 18
        if (user.getAge() < 18) {
            model.addAttribute("message", "You are not eligible to vote as your age is below 18.");
            return "dashboard"; // Redirect to dashboard with eligibility message
        }

        if (user.isHasVoted()) {
            model.addAttribute("message", "You have already voted.");
            return "dashboard"; // This message will be displayed on the dashboard
        }

        voteService.incrementVote(level);
        user.setHasVoted(true); // Mark the user as having voted
        service.updateUser(user);

        model.addAttribute("message", "Vote submitted successfully!");
        return "dashboard";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Clears the session
        return "redirect:/login"; // Redirects to the login page after logout
    }
}
