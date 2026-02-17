package com.wldpjt.springbootnew.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.wldpjt.springbootnew.studentreger;
import com.wldpjt.springbootnew.homeser.service;

@Controller
public class Homecontroller {

    @Autowired
    private service serv;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/home")
    public String registerPage() {
        return "reger";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password) {

        studentreger s = new studentreger();
        s.setUsername(username);
        s.setEmailId(email);
        s.setPassword(password);

        serv.add(s);
        return "success";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        studentreger s = serv.loginCheck(username, password);

        if (s != null) {
            model.addAttribute("username", s.getUsername());
            return "welcome";
        } else {
            model.addAttribute("error", "Invalid Username or Password");
            return "login";
        }
    }
}
