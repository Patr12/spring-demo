package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/teller")
public class TellerController {

    @GetMapping
    public  String dasboard(){
        return  "teller/dashboard";
    }
    
}
