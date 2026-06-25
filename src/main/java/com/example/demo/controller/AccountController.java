package com.example.demo.controller;
import java.math.BigDecimal;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Account;
import com.example.demo.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/deposit")
    public Account deposit(@RequestParam String accountNumber, @RequestParam BigDecimal amount){
        return accountService.deposit(accountNumber, amount);
    }


    @PostMapping("/withdraw")
    public Account withdraw(@RequestParam String accountNumber, @RequestParam BigDecimal amount){
        return accountService.withdraw(accountNumber, amount);
    }


    
}
