package com.AuthForEcommerce.Authentication.Controller;

import com.AuthForEcommerce.Authentication.DTO.UserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("user")
public class UserController {
    @GetMapping("/get/{id}")
    public ResponseEntity<UserDto>getUserDetails(){
        return null;
    }
    @PutMapping("/update")
    public ResponseEntity<UserDto>setUserDetails(){
        return null;
    }
}
