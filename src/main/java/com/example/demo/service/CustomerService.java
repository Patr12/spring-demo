package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CustomerRequest;
import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;


@Service
public class CustomerService {
    private  final CustomerRepository repo;

    public CustomerService(CustomerRepository repo){
        this.repo=repo;

    }

    public Customer create(CustomerRequest request){
        Customer customer = new Customer();

        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());

        return repo.save(customer);
        
    }

    public List<Customer> findAll(){
        return  repo.findAll();
    }

    public Customer findById(Long id){
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }

    
}
