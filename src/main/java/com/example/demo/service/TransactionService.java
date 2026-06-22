package com.example.demo.service;

import com.example.demo.model.Transaction;
import com.example.demo.repository.TransactionRepository;


public class TransactionService {


private final TransactionRepository repo;



public TransactionService(TransactionRepository repo){

this.repo=repo;

}



public Transaction save(Transaction t){

return repo.save(t);

}



}
