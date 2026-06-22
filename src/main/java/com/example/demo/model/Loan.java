package com.example.demo.model;
import  jakarta.persistence.*;

@Entity
@Table(name="loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private double amount;

    private double interest;

    private String status;

    @OneToOne
    @JoinColumn(name="customer_id")
    private Customer customer;


    public Long getId(){
        return  id;
    }

    public double getAmount(){
        return  amount;
    }
    public void setAmount(double amount){
        this.amount=amount;
    }

    public double getInterest(){
        return interest;
    }
    public void setInterest(double interest){
        this.interest=interest;

    }

    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }

    public Customer getcustomer(){
        return customer;
    }
    public void setCustomer(Customer customer){
        this.customer=customer;
    }


    
}
