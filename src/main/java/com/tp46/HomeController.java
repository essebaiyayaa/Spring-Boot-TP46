package com.tp46;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Model model, Principal principal) {
        model.addAttribute("message",
                "Welcome " + principal.getName());
        return "index";
    }
    @GetMapping("/login")
    public String login(@RequestParam(required = false)
                        String error,
                        @RequestParam(required = false)
                        String logout) {
        return "login";
    }
}
