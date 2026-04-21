package com.medisoft.ss12bt03.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.db.ip}")
    private String hospitalDbIp;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("hospitalName", hospitalName);
        model.addAttribute("hospitalDbIp", hospitalDbIp);
        model.addAttribute("hospitalHotline", hospitalHotline);
        return "home";
    }
}
