package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.model.Account;
import com.example.demo.model.Transaction;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

     @Autowired
     private TransactionRepository transactionRepository;

    public AccountService(
        AccountRepository accountRepository,
        TransactionRepository transactionRepository){
        this.accountRepository=accountRepository;
        this.transactionRepository=transactionRepository;

     }

    public Account deposit(String accountNumber, BigDecimal amount){
        Account account = accountRepository.findByAccountNumber(accountNumber);

        account.setBalance(account.getBalance().add(amount));

        Transaction transaction = new Transaction();
        transaction.setTransactionId(UUID.randomUUID().toString());
        transaction.setAmount(amount);
        transaction.setType("DEPOSIT");

        transaction.setCreatedAt(LocalDateTime.now());
        transaction.setAccount(account);
        transactionRepository.save(transaction);
        return accountRepository.save(account);
    }

    public Account withdraw(String accountNumber, BigDecimal amount){
        Account account = accountRepository.findByAccountNumber(accountNumber);
        if(account.getBalance().compareTo(amount) < 0){
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        Transaction transaction = new Transaction();
        transaction.setTransactionId(UUID.randomUUID().toString());

        transaction.setAmount(amount);
        transaction.setType("WITHDRAW");
        transaction.setCreatedAt(LocalDateTime.now());
        transaction.setAccount(account);
        transactionRepository.save(transaction);
        return accountRepository.save(account);
        
    }

    public Account create(Account account){

    return accountRepository.save(account);

    }

}