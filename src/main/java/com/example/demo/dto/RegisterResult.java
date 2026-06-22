package com.example.demo.dto;

public class RegisterResult {

    private final boolean success;
    private final String error;


    public RegisterResult(boolean success, String error) {
        this.success = success;
        this.error = error;
    }


    public boolean success() {
        return success;
    }


    public String error() {
        return error;
    }


    public static RegisterResult ok() {
        return new RegisterResult(true, null);
    }


    public static RegisterResult fail(String message) {
        return new RegisterResult(false, message);
    }

}