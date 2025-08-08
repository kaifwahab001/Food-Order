package com.example.onlinefoorordersystem.foodorder.core.exception;

import com.example.onlinefoorordersystem.foodorder.core.error.InvalidUserRoleException;
import com.example.onlinefoorordersystem.foodorder.core.error.UserFoundWithEmailException;
import com.example.onlinefoorordersystem.foodorder.dto.ErrorResponse;
import com.example.onlinefoorordersystem.foodorder.response.AuthResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {


    @ExceptionHandler(UserFoundWithEmailException.class)
    public ResponseEntity<ErrorResponse> handleUserFoundWithEmail(UserFoundWithEmailException ex){
        ErrorResponse error = new ErrorResponse(ex.getMessage(),HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(InvalidUserRoleException.class)
    public ResponseEntity<ErrorResponse> handleInvalidUserRole(InvalidUserRoleException ex){
        ErrorResponse error= new ErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
       ErrorResponse error = new ErrorResponse("Bad credentials :", HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentials(BadCredentialsException ex) {
        ErrorResponse error = new ErrorResponse("Bad credentials : "+ex.getMessage(),401);
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }

}
