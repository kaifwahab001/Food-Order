package com.example.onlinefoorordersystem.foodorder.response;

import com.example.onlinefoorordersystem.foodorder.entity.USER_ROLE;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwt ;
    private String message;
    private USER_ROLE role;
    private int status;
}
