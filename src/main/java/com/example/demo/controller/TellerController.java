package com.example.demo.controller;

// import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.User;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.LoanRepository;
import com.example.demo.repository.TransactionRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/teller")
public class TellerController {
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final LoanRepository loanRepository;
    private final TransactionRepository transactionRepository;

    public TellerController(
        CustomerRepository customerRepository,
        AccountRepository accountRepository,
        LoanRepository loanRepository,
        TransactionRepository transactionRepository
    ) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.loanRepository = loanRepository;
        this.transactionRepository = transactionRepository;
    }

    @GetMapping("/teller")
    public String teller(HttpSession session, Model model){
        User user = (User) session.getAttribute("currentUser");
        if(user == null){
            return "redirect:/login";
        }

        model.addAttribute("user", user);
        model.addAttribute("totalCustomers", customerRepository.count());
        model.addAttribute("totalLoans", loanRepository.count());
        model.addAttribute("totalTransactionRepository", transactionRepository.count());

        return  "teller";

    }

    @GetMapping
    public  String dasboard(){
        return  "teller/dashboard";
    }
    
}
