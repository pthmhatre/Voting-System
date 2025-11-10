
package com.votingproject.votingprojectaastha.register;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegisterController {

    @Autowired
    private RegisterService service;

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(Register user, Model model) {
        String message = service.saveUser(user);
        model.addAttribute("message", message);
        if (message.equals("Registration successful! Please login.")) {
            return "login";
        } else {
            return "register";
        }
    }
    
    @GetMapping("/login")
    public String loginUser() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email, 
                            @RequestParam String password, 
                            Model model, 
                            HttpSession session) {
        Register user = service.authenticate(email, password);
        if (user != null) {
            session.setAttribute("userId", user.getId());  // Store user ID in session
            return "redirect:/dashboard"; // Redirect to dashboard
        }
        model.addAttribute("error", "Invalid email or password!");
        return "login";
    }
}
