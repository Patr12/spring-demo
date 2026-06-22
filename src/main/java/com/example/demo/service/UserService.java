package com.example.demo.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.RegisterResult;
import com.example.demo.model.User;
import com.example.demo.model.Role;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.model.Customer;


@Service
public class UserService {


    private final UserRepository repo;
    private final CustomerRepository customerRepository;


    public UserService(UserRepository repo, CustomerRepository customerRepository) {
        this.repo = repo;
        this.customerRepository = customerRepository;
    }



    public RegisterResult register(RegisterRequest request) {


        if (repo.existsByEmail(request.getEmail())) {

            return RegisterResult.fail(
                "Email already exists"
            );
        }


        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        user.setRole(Role.CUSTOMER);


        repo.save(user);

        // tengeneza customer profile

        Customer customer = new Customer();
        customer.setUser(user);
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customerRepository.save(customer);


        return RegisterResult.ok();

    }




    public Optional<User> login(LoginRequest request) {


        return repo.findByEmail(request.getEmail())
                .filter(user ->
                    user.getPassword()
                    .equals(request.getPassword())
                );

    }

}