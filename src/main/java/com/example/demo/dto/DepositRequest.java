package com.example.demo.dto;

public class DepositRequest {


private String accountNumber;


private double amount;


// getters setters

public String getAccountNumber(){
    return accountNumber;
}

public void  setAccountNumber(String accountNumber){
    this.accountNumber=accountNumber;
}

public double getAmount(){
    return amount;
}
public void getAmount(double amount){
    this.amount=amount;
}

}
