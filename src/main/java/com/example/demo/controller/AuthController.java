package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;

import com.example.demo.service.UserService;
import com.example.demo.dto.RegisterResult;

import com.example.demo.model.Role;

@Controller
public class AuthController {

    private static final String SESSION_USER = "currentUser";

    private final UserService userService;


    public AuthController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/")
    public String index(HttpSession session) {

        if(session.getAttribute(SESSION_USER) != null){
            return "redirect:/home";
        }

        return "redirect:/login";
    }


    @GetMapping("/register")
    public String registerPage(Model model){

        model.addAttribute(
            "registerRequest",
            new RegisterRequest()
        );

        return "register";
    }


    @PostMapping("/register")
    public String register(
        @ModelAttribute RegisterRequest registerRequest,
        Model model
    ){

        RegisterResult result =
            userService.register(registerRequest);


        if(!result.success()){

            model.addAttribute(
                "error",
                result.error()
            );

            return "register";
        }


        return "redirect:/login?registered";
    }


    @GetMapping("/login")
    public String loginPage(
        @RequestParam(required=false) String registered,
        Model model
    ){

        model.addAttribute(
            "loginRequest",
            new LoginRequest()
        );


        if(registered != null){

            model.addAttribute(
                "message",
                "Account created. Please login."
            );
        }


        return "login";
    }



    @PostMapping("/login")
    public String login(
        @ModelAttribute LoginRequest loginRequest,
        HttpSession session,
        Model model
    ){

        return userService.login(loginRequest)
        .map(user -> {
        // ku save user kulingana na session
            session.setAttribute(
                SESSION_USER,
                user
            );

        // redirect kulingana na role ya user 
            if(user.getRole() == Role.ADMIN){
                return "redirect:/admin";
               }

            if(user.getRole() == Role.TELLER){
            return "redirect:/teller";
             }    

            return "redirect:/home";

        })
        .orElseGet(() -> {

            model.addAttribute(
                "error",
                "Invalid email or password."
            );

            return "login";
        });
    }



    @PostMapping("/logout")
    public String logout(HttpSession session){

        session.invalidate();

        return "redirect:/login";
    }

}
