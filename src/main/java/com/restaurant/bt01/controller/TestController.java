package com.restaurant.bt01.controller;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Controller
@RequestMapping("/")
public class TestController {
    @GetMapping
    public String test(Model model) {
        model.addAttribute("message", "Hello World");
        return "bt01";
    }
}
