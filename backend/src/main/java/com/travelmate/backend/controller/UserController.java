package com.travelmate.backend.controller;

import com.travelmate.backend.entity.User;
import com.travelmate.backend.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Show login page
    @GetMapping("/login")
    public String showLogin(Model model, HttpSession session) {

        String error = (String) session.getAttribute("loginError");

        if (error != null) {
            model.addAttribute("error", error);
            session.removeAttribute("loginError");
        }

        return "user/login";
    }

    // Handle login
    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            HttpSession session,
                            Model model) {

        System.out.println("USER LOGIN ATTEMPT: " + email);

        User user = userService.login(email, password);

        if (user == null) {
            System.out.println("INVALID LOGIN");
            session.setAttribute("loginError", "Invalid email or password!");
            return "redirect:/user/login";
        }

        // Save user in session
        System.out.println("USER LOGGED IN: " + user.getFullName());
        session.setAttribute("user", user);

        return "redirect:/"; // redirect to homepage
    }

    // Show signup page
    @GetMapping("/signup")
    public String showSignup() {
        return "user/signup";
    }

    // Handle signup
    @PostMapping("/signup")
    public String doSignup(User user, Model model) {

        if (userService.register(user) != null) {
            model.addAttribute("success", "Account created successfully. Please login.");
            return "redirect:/user/login";
        }

        model.addAttribute("error", "Something went wrong!");
        return "user/signup";
    }

    // LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        System.out.println("USER LOGGED OUT");
        session.invalidate();
        return "redirect:/user/login";
    }
}
