package com.AuthForEcommerce.Authentication.Controller;

import com.AuthForEcommerce.Authentication.BuiltInException.UserAlreadyExist;
import com.AuthForEcommerce.Authentication.BuiltInException.UserNotFound;
import com.AuthForEcommerce.Authentication.DTO.LoginRequestDto;
import com.AuthForEcommerce.Authentication.DTO.SignUpDto;
import com.AuthForEcommerce.Authentication.DTO.TokenDto;
import com.AuthForEcommerce.Authentication.DTO.UserDto;
import com.AuthForEcommerce.Authentication.Services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<UserDto> login(@RequestBody LoginRequestDto request) throws UserNotFound {
        return  authService.loginUser(request.getEmail(),request.getPassWord());

    }
    @PostMapping("signup")
    public ResponseEntity<UserDto> signup(@RequestBody SignUpDto request) throws UserAlreadyExist {
        UserDto user= authService.signUpUser(request.getName(),request.getPassWord(),request.getEmail());
        ResponseEntity<UserDto> response=new ResponseEntity<>(user, HttpStatus.OK);
        return response;

    }
    public ResponseEntity<UserDto> logout(@RequestBody LoginRequestDto request){
        return null;
    }
    @PostMapping("/validate")
    public ResponseEntity<UserDto> validate(@RequestBody TokenDto token){

        return new ResponseEntity<>(authService.validateToken(token.getId(), token.getToken()),HttpStatus.OK);
    }

}
