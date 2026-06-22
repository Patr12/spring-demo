package com.example.demo.model;


import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="loan_payments")
public class LoanPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private double amount;


    private LocalDateTime paymentDate;



   @ManyToOne
   @JoinColumn(name="loan_id")
   private Loan loan;

   public Long getId(){
    return id;
   }

   public double getAmount(){
    return amount;
   }
   public void setAmount(double amount){
    this.amount=amount;
   }

   public LocalDateTime getLocalTimeDate(){
    return paymentDate;
   }

   public Loan getLoan(){
    return loan;
   }
   public void setLoan(Loan loan){
    this.loan=loan;
   }
    
}
