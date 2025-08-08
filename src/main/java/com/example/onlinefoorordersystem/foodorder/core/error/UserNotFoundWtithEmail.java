package com.example.onlinefoorordersystem.foodorder.core.error;

public class UserNotFoundWtithEmail extends RuntimeException {
    public UserNotFoundWtithEmail() {
        super("Email is not valid");
    }
}
