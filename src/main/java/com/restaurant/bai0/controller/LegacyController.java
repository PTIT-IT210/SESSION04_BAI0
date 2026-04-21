package com.restaurant.bai0.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.restaurant.bai0.service.OlderService;

@Controller
public class LegacyController {

    private final OlderService homeService;

    public LegacyController(OlderService homeService) {
        this.homeService = homeService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", homeService.getMessage());
        return "home"; // -> /WEB-INF/views/home.jsp
    }
}