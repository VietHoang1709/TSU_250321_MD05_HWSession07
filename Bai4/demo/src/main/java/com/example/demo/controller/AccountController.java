package com.example.demo.controller;

import com.example.demo.model.Account;
import com.example.demo.repo.AccountRepo;
import com.example.demo.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
@RequestMapping("/")
@Controller
public class AccountController {
    @Autowired
    private AccountService accountService;
//    @GetMapping
//    public String AccountList(Model model) {
//        List<Account> accounts = accountService.findAll();
//        model.addAttribute("accounts", accounts);
//        return "login";
//    }
    @GetMapping
    public String getAccounts(Model model) {
        model.addAttribute("user", new Account());
        return "Login";
    }
    @PostMapping("/submitForm")
    public String saveAccount(@Valid @ModelAttribute("user") Account account, BindingResult Result,Model model) {
        if(Result.hasErrors()) {
            System.out.println("Hello");
//            model.addAttribute("user", account);
            return "Login";
        }
       return "Success";
    }

}
