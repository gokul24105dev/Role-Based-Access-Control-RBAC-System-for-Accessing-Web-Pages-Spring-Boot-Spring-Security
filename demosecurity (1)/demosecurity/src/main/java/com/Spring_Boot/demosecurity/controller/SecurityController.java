package com.Spring_Boot.demosecurity.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SecurityController {

    @GetMapping("/showLoginPage")
    public String showLofinForm()
    {
        return "plain-login1";
    }

    @GetMapping("/access-denied")
    public String accessDenied()
    {
        return "access-denied";
    }
}
