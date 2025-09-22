package com.trackerpro.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StaticController {
    
    @GetMapping("/")
    public String index() {
        return "redirect:/index.html";
    }
    
    @GetMapping("/login")
    public String login() {
        return "redirect:/index.html";
    }
    
    @GetMapping("/register")
    public String register() {
        return "redirect:/Registration.html";
    }
    
    @GetMapping("/admin")
    public String admin() {
        return "redirect:/adminDashboard.html";
    }
}