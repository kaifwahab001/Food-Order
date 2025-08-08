package com.example.onlinefoorordersystem.foodorder.service.impl;

import com.example.onlinefoorordersystem.foodorder.config.JwtProvider;
import com.example.onlinefoorordersystem.foodorder.entity.User;
import com.example.onlinefoorordersystem.foodorder.repo.UserRepo;
import com.example.onlinefoorordersystem.foodorder.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final JwtProvider jwtProvider;
    private final UserRepo userRepo;


    @Override
    public User userFindWithJwt(String jwt) throws Exception {
        String email =jwtProvider.getEmailFromToken(jwt);
        return userRepo.findByEmail(email);
    }

    @Override
    public User userFindWithEmail(String email) throws Exception {
        User user = userRepo.findByEmail(email);
        System.out.println(user);
        if(user==null){
            throw new BadCredentialsException("User not found with this email");
        }
        return user;
    }
}
