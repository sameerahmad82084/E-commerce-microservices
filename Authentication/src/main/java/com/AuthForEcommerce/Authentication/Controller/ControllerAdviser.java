package com.AuthForEcommerce.Authentication.Controller;

import com.AuthForEcommerce.Authentication.BuiltInException.UserAlreadyExist;
import com.AuthForEcommerce.Authentication.BuiltInException.UserNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerAdviser {
    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<String> userExist(Exception ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<String>notFound(Exception ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }

}
