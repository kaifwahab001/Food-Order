package com.example.onlinefoorordersystem.foodorder.contoller;

import com.example.onlinefoorordersystem.foodorder.entity.User;
import com.example.onlinefoorordersystem.foodorder.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<User> getUserFromToken(@RequestHeader("Authorization") String token) throws Exception {
        if (token == null || token.isEmpty()) {
            throw new BadCredentialsException("Authorization header is missing");
        }
        User user = userService.userFindWithJwt(token);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @GetMapping("/email")
    public ResponseEntity<User> getUserbyEmail(@RequestBody Map<String, String> payload) throws Exception {
        String email = payload.get("email");
        System.out.println(email);
        User user = userService.userFindWithEmail(email);
        if(user == null){
            throw new BadCredentialsException("User not found with this email");
        }
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
}
