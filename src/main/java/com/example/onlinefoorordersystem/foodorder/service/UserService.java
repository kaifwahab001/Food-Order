package com.example.onlinefoorordersystem.foodorder.service;

import com.example.onlinefoorordersystem.foodorder.entity.User;

public interface UserService {

    public User userFindWithJwt(String jwt) throws Exception;

    public User userFindWithEmail(String email) throws Exception;

}
