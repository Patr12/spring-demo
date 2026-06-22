package com.example.demo.controller;


import java.util.List;


import org.springframework.web.bind.annotation.*;


import com.example.demo.dto.CustomerRequest;
import com.example.demo.model.Customer;
import com.example.demo.service.CustomerService;



@RestController
@RequestMapping("/customers")
public class CustomerController {



private final CustomerService service;



public CustomerController(CustomerService service){

    this.service = service;

}




@PostMapping
public Customer create(
        @RequestBody CustomerRequest request
){

    return service.create(request);

}





@GetMapping
public List<Customer> all(){

    return service.findAll();

}





@GetMapping("/{id}")
public Customer one(
        @PathVariable Long id
){

    return service.findById(id);

}





@DeleteMapping("/{id}")
public String delete(
        @PathVariable Long id
){

    service.delete(id);

    return "Customer deleted";

}



}