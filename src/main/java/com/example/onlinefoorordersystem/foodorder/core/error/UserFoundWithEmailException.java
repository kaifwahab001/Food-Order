package com.example.onlinefoorordersystem.foodorder.core.error;

public class UserFoundWithEmailException extends RuntimeException{
    public UserFoundWithEmailException(){
        super("Email already use in another account");
    }
}
