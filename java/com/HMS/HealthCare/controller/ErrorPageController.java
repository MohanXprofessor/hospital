package com.HMS.HealthCare.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ErrorPageController {

    @GetMapping("/403")
    public String forbidden() {
        return "403"; // looks for templates/403.html
    }
}
