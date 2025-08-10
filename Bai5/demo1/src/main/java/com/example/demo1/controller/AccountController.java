package com.example.demo1.controller;

import com.example.demo1.model.Account;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class AccountController {
    @GetMapping
    public String AccountForm(Model model) {
        model.addAttribute("account", new Account());
        return "login";
    }
    @PostMapping("/submitAccount")
    public String AccountPost(@Valid @ModelAttribute("account") Account account, BindingResult result, Model model) {
        if(result.hasErrors()) {
            return "login";
        }
        return "success";
    }
}
