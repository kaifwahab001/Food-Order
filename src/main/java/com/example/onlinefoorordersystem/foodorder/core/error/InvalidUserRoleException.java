package com.example.onlinefoorordersystem.foodorder.core.error;

public class InvalidUserRoleException extends RuntimeException {
    public InvalidUserRoleException(String role) {
        super("Invalid user role: " + role);
    }
}
