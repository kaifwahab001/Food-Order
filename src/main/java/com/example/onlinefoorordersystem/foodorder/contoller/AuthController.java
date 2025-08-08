package com.example.onlinefoorordersystem.foodorder.contoller;

import com.example.onlinefoorordersystem.foodorder.config.JwtProvider;
import com.example.onlinefoorordersystem.foodorder.core.error.UserFoundWithEmailException;
import com.example.onlinefoorordersystem.foodorder.request.LoginRequest;
import com.example.onlinefoorordersystem.foodorder.entity.Cart;
import com.example.onlinefoorordersystem.foodorder.entity.USER_ROLE;
import com.example.onlinefoorordersystem.foodorder.entity.User;
import com.example.onlinefoorordersystem.foodorder.repo.CartRepo;
import com.example.onlinefoorordersystem.foodorder.repo.UserRepo;
import com.example.onlinefoorordersystem.foodorder.response.AuthResponse;
import com.example.onlinefoorordersystem.foodorder.service.CustomerUserDetailsService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.util.Collection;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final HandlerExceptionResolver handlerExceptionResolver;

    private final UserRepo userRepo;
    private final PasswordEncoder encoder;

    private final CustomerUserDetailsService customerUserDetailsService;
    private final JwtProvider jwtProvider;
    private final CorsConfigurationSource corsConfigurationSource;

    private CartRepo cartRepo;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> createUseHandler(@RequestBody User user) {
        User isEmailExist = userRepo.findByEmail(user.getEmail());

        // validate email
        if (isEmailExist != null) {
            throw new UserFoundWithEmailException();  // there is no need for handlerExceptionResolver;
        }

        // validate user role
        String role = String.valueOf(user.getRole());
        if (!role.equals("ROLE_RESTAURANT_OWNER") && !role.equals("ROLE_ADMIN") && !role.equals("ROLE_CUSTOMER")) {
            throw new HttpMessageNotReadableException("");
        }

        User creatUser = new User();
        creatUser.setFullName(user.getFullName());
        creatUser.setEmail(user.getEmail());
        creatUser.setRole(user.getRole());
        creatUser.setPassword(encoder.encode(user.getPassword()));

        User savedUser = userRepo.save(creatUser);

        // for every customer have its own cart
        Cart cart = new Cart();
        cart.setCustomer(savedUser);
        cartRepo.save(cart);  // saved in user

        // now create authentication for generating jwt token
        Authentication authentication = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage("Register success");
        authResponse.setRole(savedUser.getRole());
        authResponse.setStatus(HttpStatus.CREATED.value());

        return new ResponseEntity<>(authResponse, HttpStatus.CREATED);
    }


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest user) {
        String userName = user.getEmail();
        String password = user.getPassword();


        Authentication authentication = authenticate(userName, password);
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        String role = authorities.isEmpty()?null:authorities.iterator().next().toString();
        String jwtToken = jwtProvider.generateToken(authentication);

        AuthResponse auth = new AuthResponse();
        auth.setJwt(jwtToken);
        auth.setMessage("Success login");
        auth.setStatus(HttpStatus.OK.value());
        auth.setRole(USER_ROLE.valueOf(role));  // set the use role
        return new ResponseEntity<>(auth,HttpStatus.OK);
    }

    private Authentication authenticate(String userName, String password) {
        UserDetails userDetails = customerUserDetailsService.loadUserByUsername(userName);

        if (userDetails == null) {
            throw new BadCredentialsException("Invalid User...");
        }
        // check password with the database password
        if (!encoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Invalid password");
        }

        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }


//    hell

}
