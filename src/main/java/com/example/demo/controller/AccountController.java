package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.AccountService;
import com.example.demo.model.Account;
import java.math.BigDecimal;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/deposit")
    public Account deposit(@RequestParam String accountNumber, @RequestParam BigDecimal amount){
        return accountService.deposit(accountNumber, amount);
    }


    @PostMapping("/withdraw")
    public Account withdraw(@RequestParam String accountNumber, @RequestParam BigDecimal amount){
        return accountService.withdraw(accountNumber, amount);
    }


    
}
