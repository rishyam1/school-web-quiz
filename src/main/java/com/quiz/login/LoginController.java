package com.quiz.login;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String name, HttpSession session) {
        session.setAttribute("studentName", name);
        return "redirect:/categories";
    }

    @GetMapping("/categories")
    public String showCategories(HttpSession session, Model model) {
        String name = (String) session.getAttribute("studentName");
        model.addAttribute("name", name);
        return "categories";
    }
}
