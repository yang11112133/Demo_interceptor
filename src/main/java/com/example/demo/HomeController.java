package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage(HttpSession session, Model model) {
        String user = (String) session.getAttribute("user");
        model.addAttribute("username", user);
        return "home"; // file home.html (nếu bạn muốn thêm)
    }
}
